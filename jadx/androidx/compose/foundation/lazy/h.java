package androidx.compose.foundation.lazy;

import androidx.compose.foundation.f5;
import androidx.compose.foundation.gestures.q4;
import androidx.compose.foundation.gestures.y2;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.g8;
import androidx.compose.foundation.layout.t;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.ui.e;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a«\u0001\u0010\u0011\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022%\b\n\u0010\t\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00042%\b\n\u0010\n\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000423\b\u0004\u0010\u0010\u001a-\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0087\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0084\u0001\u0010\u0013\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022%\b\n\u0010\t\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u000423\b\u0004\u0010\u0010\u001a-\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0087\b¢\u0006\u0004\b\u0013\u0010\u0014\u001aê\u0001\u0010\u0018\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022:\b\n\u0010\t\u001a4\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2:\b\u0006\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000b2H\b\u0004\u0010\u0010\u001aB\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0087\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a®\u0001\u0010\u001a\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022:\b\n\u0010\t\u001a4\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2H\b\u0004\u0010\u0010\u001aB\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0087\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a«\u0001\u0010\u001d\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2%\b\n\u0010\t\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00042%\b\n\u0010\n\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000423\b\u0004\u0010\u0010\u001a-\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0087\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0084\u0001\u0010\u001f\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2%\b\n\u0010\t\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u000423\b\u0004\u0010\u0010\u001a-\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0087\b¢\u0006\u0004\b\u001f\u0010 \u001aê\u0001\u0010!\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2:\b\n\u0010\t\u001a4\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2:\b\u0006\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000b2H\b\u0004\u0010\u0010\u001aB\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0087\b¢\u0006\u0004\b!\u0010\"\u001a®\u0001\u0010#\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2:\b\n\u0010\t\u001a4\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2H\b\u0004\u0010\u0010\u001aB\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0087\b¢\u0006\u0004\b#\u0010$\u001a\u0084\u0001\u00107\u001a\u00020\r2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00103\u001a\u00020+2\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\u0017\u00106\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b7\u00108\u001a\u0084\u0001\u0010=\u001a\u00020\r2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010:\u001a\u0002092\b\b\u0002\u0010<\u001a\u00020;2\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00103\u001a\u00020+2\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\u0017\u00106\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b=\u0010>\u001ax\u0010?\u001a\u00020\r2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010:\u001a\u0002092\b\b\u0002\u0010<\u001a\u00020;2\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00103\u001a\u00020+2\u0017\u00106\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b?\u0010@\u001an\u0010A\u001a\u00020\r2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010:\u001a\u0002092\b\b\u0002\u0010<\u001a\u00020;2\b\b\u0002\u00102\u001a\u0002012\u0017\u00106\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\bA\u0010B\u001ax\u0010C\u001a\u00020\r2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00103\u001a\u00020+2\u0017\u00106\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\bC\u0010D\u001an\u0010E\u001a\u00020\r2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00102\u001a\u0002012\u0017\u00106\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\bE\u0010F¨\u0006G"}, d2 = {"T", "Landroidx/compose/foundation/lazy/b1;", "", "items", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "", "key", "contentType", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/i;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "itemContent", "s", "(Landroidx/compose/foundation/lazy/b1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "t", "(Landroidx/compose/foundation/lazy/b1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "", "index", "Lkotlin/Function3;", "A", "(Landroidx/compose/foundation/lazy/b1;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "B", "(Landroidx/compose/foundation/lazy/b1;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "", "u", "(Landroidx/compose/foundation/lazy/b1;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "v", "(Landroidx/compose/foundation/lazy/b1;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "C", "(Landroidx/compose/foundation/lazy/b1;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "D", "(Landroidx/compose/foundation/lazy/b1;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/lazy/o1;", "state", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "Landroidx/compose/ui/e$c;", "verticalAlignment", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/f5;", "overscrollEffect", "content", "n", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "Landroidx/compose/ui/e$b;", "horizontalAlignment", "h", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "i", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "g", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/y2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "o", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/y2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "m", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/y2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,523:1\n168#1,13:524\n204#1,13:537\n240#1,13:550\n276#1,13:563\n118#2:576\n118#2:577\n118#2:578\n118#2:579\n118#2:580\n118#2:581\n*S KotlinDebug\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n187#1:524,13\n223#1:537,13\n259#1:550,13\n295#1:563,13\n331#1:576\n391#1:577\n421#1:578\n449#1:579\n475#1:580\n503#1:581\n*E\n"})
public final class h {

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$1\n*L\n1#1,523:1\n*E\n"})
    public static final class a implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11240a = new a();

        public final Void d(Object obj) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$2\n*L\n1#1,523:1\n*E\n"})
    public static final class b implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f11241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11242b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super T, ? extends Object> function1, List<? extends T> list) {
            this.f11241a = function1;
            this.f11242b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object d(int i10) {
            return this.f11241a.invoke((T) this.f11242b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$3\n*L\n1#1,523:1\n*E\n"})
    public static final class c implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f11243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11244b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super T, ? extends Object> function1, List<? extends T> list) {
            this.f11243a = function1;
            this.f11244b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object d(int i10) {
            return this.f11243a.invoke((T) this.f11244b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$4\n*L\n1#1,523:1\n*E\n"})
    public static final class d implements Function4<androidx.compose.foundation.lazy.i, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function4<androidx.compose.foundation.lazy.i, T, androidx.compose.runtime.h0, Integer, Unit> f11245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11246b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function4<? super androidx.compose.foundation.lazy.i, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, List<? extends T> list) {
            this.f11245a = function4;
            this.f11246b = list;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(androidx.compose.foundation.lazy.i iVar, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(iVar, num.intValue(), h0Var, num2.intValue());
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @androidx.compose.runtime.internal.k0(endOffset = 8862, key = 802480018, startOffset = 8824)
        @androidx.compose.runtime.q
        public final void d(androidx.compose.foundation.lazy.i iVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (h0Var.M(iVar) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= h0Var.T(i10) ? 32 : 16;
            }
            if (!h0Var.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(802480018, i12, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            this.f11245a.H(iVar, (T) this.f11246b.get(i10), h0Var, Integer.valueOf(i12 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$5\n*L\n1#1,523:1\n*E\n"})
    public static final class e implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f11247a = new e();

        public final Void d(Object obj) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$6\n*L\n1#1,523:1\n*E\n"})
    public static final class f implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f11248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11249b;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super T, ? extends Object> function1, T[] tArr) {
            this.f11248a = function1;
            this.f11249b = tArr;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object d(int i10) {
            return this.f11248a.invoke(this.f11249b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$7\n*L\n1#1,523:1\n*E\n"})
    public static final class g implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<T, Object> f11250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11251b;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Function1<? super T, ? extends Object> function1, T[] tArr) {
            this.f11250a = function1;
            this.f11251b = tArr;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object d(int i10) {
            return this.f11250a.invoke(this.f11251b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$8\n*L\n1#1,523:1\n*E\n"})
    public static final class C0080h implements Function4<androidx.compose.foundation.lazy.i, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function4<androidx.compose.foundation.lazy.i, T, androidx.compose.runtime.h0, Integer, Unit> f11252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11253b;

        /* JADX WARN: Multi-variable type inference failed */
        public C0080h(Function4<? super androidx.compose.foundation.lazy.i, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, T[] tArr) {
            this.f11252a = function4;
            this.f11253b = tArr;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(androidx.compose.foundation.lazy.i iVar, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(iVar, num.intValue(), h0Var, num2.intValue());
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @androidx.compose.runtime.internal.k0(endOffset = 12462, key = -1781742563, startOffset = 12424)
        @androidx.compose.runtime.q
        public final void d(androidx.compose.foundation.lazy.i iVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (h0Var.M(iVar) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= h0Var.T(i10) ? 32 : 16;
            }
            if (!h0Var.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1781742563, i12, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:250)");
            }
            this.f11252a.H(iVar, this.f11253b[i10], h0Var, Integer.valueOf(i12 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$3\n+ 2 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$1\n*L\n1#1,523:1\n207#2:524\n*E\n"})
    public static final class i implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f11254a;

        public i(List list) {
            this.f11254a = list;
        }

        public final Object d(int i10) {
            this.f11254a.get(i10);
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            d(num.intValue());
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$7\n+ 2 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$5\n*L\n1#1,523:1\n279#2:524\n*E\n"})
    public static final class j implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object[] f11255a;

        public j(Object[] objArr) {
            this.f11255a = objArr;
        }

        public final Object d(int i10) {
            Object obj = this.f11255a[i10];
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            d(num.intValue());
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$1\n*L\n1#1,523:1\n*E\n"})
    public static final class k implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f11256a = new k();

        public final Void d(int i10, Object obj) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            ((Number) obj).intValue();
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$2\n*L\n1#1,523:1\n*E\n"})
    public static final class l implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, Object> f11257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11258b;

        /* JADX WARN: Multi-variable type inference failed */
        public l(Function2<? super Integer, ? super T, ? extends Object> function2, List<? extends T> list) {
            this.f11257a = function2;
            this.f11258b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object d(int i10) {
            return this.f11257a.invoke(Integer.valueOf(i10), (T) this.f11258b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$3\n*L\n1#1,523:1\n*E\n"})
    public static final class m implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, Object> f11259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11260b;

        /* JADX WARN: Multi-variable type inference failed */
        public m(Function2<? super Integer, ? super T, ? extends Object> function2, List<? extends T> list) {
            this.f11259a = function2;
            this.f11260b = list;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object d(int i10) {
            return this.f11259a.invoke(Integer.valueOf(i10), (T) this.f11260b.get(i10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$4\n*L\n1#1,523:1\n*E\n"})
    public static final class n implements Function4<androidx.compose.foundation.lazy.i, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function5<androidx.compose.foundation.lazy.i, Integer, T, androidx.compose.runtime.h0, Integer, Unit> f11261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<T> f11262b;

        /* JADX WARN: Multi-variable type inference failed */
        public n(Function5<? super androidx.compose.foundation.lazy.i, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5, List<? extends T> list) {
            this.f11261a = function5;
            this.f11262b = list;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(androidx.compose.foundation.lazy.i iVar, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(iVar, num.intValue(), h0Var, num2.intValue());
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @androidx.compose.runtime.internal.k0(endOffset = 10700, key = 2039820996, startOffset = 10658)
        @androidx.compose.runtime.q
        public final void d(androidx.compose.foundation.lazy.i iVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (h0Var.M(iVar) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= h0Var.T(i10) ? 32 : 16;
            }
            if (!h0Var.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2039820996, i12, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
            }
            this.f11261a.v(iVar, Integer.valueOf(i10), (T) this.f11262b.get(i10), h0Var, Integer.valueOf(i12 & 126));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$5\n*L\n1#1,523:1\n*E\n"})
    public static final class o implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f11263a = new o();

        public final Void d(int i10, Object obj) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            ((Number) obj).intValue();
            return null;
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$6\n*L\n1#1,523:1\n*E\n"})
    public static final class p implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, Object> f11264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11265b;

        /* JADX WARN: Multi-variable type inference failed */
        public p(Function2<? super Integer, ? super T, ? extends Object> function2, T[] tArr) {
            this.f11264a = function2;
            this.f11265b = tArr;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object d(int i10) {
            return this.f11264a.invoke(Integer.valueOf(i10), this.f11265b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$7\n*L\n1#1,523:1\n*E\n"})
    public static final class q implements Function1<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Integer, T, Object> f11266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11267b;

        /* JADX WARN: Multi-variable type inference failed */
        public q(Function2<? super Integer, ? super T, ? extends Object> function2, T[] tArr) {
            this.f11266a = function2;
            this.f11267b = tArr;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object d(int i10) {
            return this.f11266a.invoke(Integer.valueOf(i10), this.f11267b[i10]);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$8\n*L\n1#1,523:1\n*E\n"})
    public static final class r implements Function4<androidx.compose.foundation.lazy.i, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function5<androidx.compose.foundation.lazy.i, Integer, T, androidx.compose.runtime.h0, Integer, Unit> f11268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ T[] f11269b;

        /* JADX WARN: Multi-variable type inference failed */
        public r(Function5<? super androidx.compose.foundation.lazy.i, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5, T[] tArr) {
            this.f11268a = function5;
            this.f11269b = tArr;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(androidx.compose.foundation.lazy.i iVar, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            d(iVar, num.intValue(), h0Var, num2.intValue());
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @androidx.compose.runtime.internal.k0(endOffset = 14305, key = 1763000017, startOffset = 14263)
        @androidx.compose.runtime.q
        public final void d(androidx.compose.foundation.lazy.i iVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (h0Var.M(iVar) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= h0Var.T(i10) ? 32 : 16;
            }
            if (!h0Var.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1763000017, i12, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:286)");
            }
            this.f11268a.v(iVar, Integer.valueOf(i10), this.f11269b[i10], h0Var, Integer.valueOf(i12 & 126));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void A(@qd.l b1 b1Var, @qd.l List<? extends T> list, @qd.m Function2<? super Integer, ? super T, ? extends Object> function2, @qd.l Function2<? super Integer, ? super T, ? extends Object> function22, @qd.l Function5<? super androidx.compose.foundation.lazy.i, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5) {
        b1Var.n(list.size(), function2 != null ? new l(function2, list) : null, new m(function22, list), new androidx.compose.runtime.internal.z(2039820996, true, new n(function5, list)));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void B(b1 b1Var, List<? extends T> list, Function2<? super Integer, ? super T, ? extends Object> function2, Function5<? super androidx.compose.foundation.lazy.i, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5) {
        b1Var.n(list.size(), function2 != null ? new l(function2, list) : null, new i(list), new androidx.compose.runtime.internal.z(2039820996, true, new n(function5, list)));
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void C(@qd.l b1 b1Var, @qd.l T[] tArr, @qd.m Function2<? super Integer, ? super T, ? extends Object> function2, @qd.l Function2<? super Integer, ? super T, ? extends Object> function22, @qd.l Function5<? super androidx.compose.foundation.lazy.i, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5) {
        b1Var.n(tArr.length, function2 != null ? new p(function2, tArr) : null, new q(function22, tArr), new androidx.compose.runtime.internal.z(1763000017, true, new r(function5, tArr)));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void D(b1 b1Var, T[] tArr, Function2<? super Integer, ? super T, ? extends Object> function2, Function5<? super androidx.compose.foundation.lazy.i, ? super Integer, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function5) {
        b1Var.n(tArr.length, function2 != null ? new p(function2, tArr) : null, new j(tArr), new androidx.compose.runtime.internal.z(1763000017, true, new r(function5, tArr)));
    }

    public static void E(b1 b1Var, List list, Function2 function2, Function2 function22, Function5 function5, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        if ((i10 & 4) != 0) {
            function22 = k.f11256a;
        }
        b1Var.n(list.size(), function2 != null ? new l(function2, list) : null, new m(function22, list), new androidx.compose.runtime.internal.z(2039820996, true, new n(function5, list)));
    }

    public static void F(b1 b1Var, List list, Function2 function2, Function5 function5, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        b1Var.n(list.size(), function2 != null ? new l(function2, list) : null, new i(list), new androidx.compose.runtime.internal.z(2039820996, true, new n(function5, list)));
    }

    public static void G(b1 b1Var, Object[] objArr, Function2 function2, Function2 function22, Function5 function5, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        if ((i10 & 4) != 0) {
            function22 = o.f11263a;
        }
        b1Var.n(objArr.length, function2 != null ? new p(function2, objArr) : null, new q(function22, objArr), new androidx.compose.runtime.internal.z(1763000017, true, new r(function5, objArr)));
    }

    public static void H(b1 b1Var, Object[] objArr, Function2 function2, Function5 function5, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        b1Var.n(objArr.length, function2 != null ? new p(function2, objArr) : null, new j(objArr), new androidx.compose.runtime.internal.z(1763000017, true, new r(function5, objArr)));
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    @androidx.compose.runtime.internal.k0(endOffset = 23235, key = -563353797, startOffset = 22386)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(androidx.compose.ui.g0 g0Var, o1 o1Var, g8 g8Var, boolean z10, t.n nVar, e.b bVar, y2 y2Var, final Function1 function1, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        o1 o1VarF;
        g8 g8Var2;
        int i13;
        boolean z11;
        t.n nVarY;
        int i14;
        e.b bVarU;
        y2 y2Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final o1 o1Var2;
        final g8 g8Var3;
        final boolean z12;
        final t.n nVar2;
        final e.b bVar2;
        final y2 y2Var3;
        o7 o7VarC0;
        g8 g8Var4;
        e.b bVar3;
        y2 y2VarA;
        boolean z13;
        t.n nVar3;
        androidx.compose.ui.g0 g0Var3;
        o1 o1Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-563353797);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                o1VarF = o1Var;
                int i16 = h0VarA0.M(o1VarF) ? 32 : 16;
                i12 |= i16;
            } else {
                o1VarF = o1Var;
            }
            i12 |= i16;
        } else {
            o1VarF = o1Var;
        }
        int i17 = i11 & 4;
        if (i17 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g8Var2 = g8Var;
                i12 |= h0VarA0.M(g8Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        nVarY = nVar;
                        int i18 = h0VarA0.M(nVarY) ? 16384 : 8192;
                        i12 |= i18;
                    } else {
                        nVarY = nVar;
                    }
                    i12 |= i18;
                } else {
                    nVarY = nVar;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        bVarU = bVar;
                        i12 |= h0VarA0.M(bVarU) ? 131072 : 65536;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            y2Var2 = y2Var;
                            int i19 = h0VarA0.M(y2Var2) ? 1048576 : 524288;
                            i12 |= i19;
                        } else {
                            y2Var2 = y2Var;
                        }
                        i12 |= i19;
                    } else {
                        y2Var2 = y2Var;
                    }
                    if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.t0(function1) ? 8388608 : 4194304;
                    }
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var2 = g0Var;
                        o1Var2 = o1VarF;
                        g8Var3 = g8Var2;
                        z12 = z11;
                        nVar2 = nVarY;
                        bVar2 = bVarU;
                        y2Var3 = y2Var2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var4 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var;
                            if ((i11 & 2) != 0) {
                                o1VarF = t1.f(0, 0, h0VarA0, 0, 3);
                                i12 &= -113;
                            }
                            g8 g8VarF = i17 != 0 ? d8.f(0) : g8Var2;
                            if (i13 != 0) {
                                z11 = false;
                            }
                            if ((i11 & 16) != 0) {
                                androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                                i12 &= -57345;
                                nVarY = !z11 ? tVar.y() : tVar.k();
                            }
                            if (i14 != 0) {
                                bVarU = androidx.compose.ui.e.f31990a.u();
                            }
                            if ((i11 & 64) != 0) {
                                i12 &= -3670017;
                                y2VarA = q4.f8984a.a(h0VarA0, 6);
                                g8Var4 = g8VarF;
                                nVar3 = nVarY;
                                bVar3 = bVarU;
                                o1Var3 = o1VarF;
                                z13 = z11;
                                g0Var3 = g0Var4;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-563353797, i12, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:455)");
                                }
                                h0Var2 = h0VarA0;
                                h(g0Var3, o1Var3, g8Var4, z13, nVar3, bVar3, y2VarA, true, null, function1, h0Var2, (i12 & 14) | 12582912 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | ((i12 << 6) & androidx.media3.common.z.J), 256);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var2 = g0Var3;
                                o1Var2 = o1Var3;
                                g8Var3 = g8Var4;
                                z12 = z13;
                                nVar2 = nVar3;
                                bVar2 = bVar3;
                                y2Var3 = y2VarA;
                            } else {
                                g8Var4 = g8VarF;
                                bVar3 = bVarU;
                                y2VarA = y2Var2;
                                z13 = z11;
                                nVar3 = nVarY;
                                g0Var3 = g0Var4;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 2) != 0) {
                                i12 &= -113;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            if ((i11 & 64) != 0) {
                                i12 &= -3670017;
                            }
                            g8Var4 = g8Var2;
                            bVar3 = bVarU;
                            y2VarA = y2Var2;
                            z13 = z11;
                            nVar3 = nVarY;
                            g0Var3 = g0Var;
                        }
                        o1Var3 = o1VarF;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        h0Var2 = h0VarA0;
                        h(g0Var3, o1Var3, g8Var4, z13, nVar3, bVar3, y2VarA, true, null, function1, h0Var2, (i12 & 14) | 12582912 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | ((i12 << 6) & androidx.media3.common.z.J), 256);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var2 = g0Var3;
                        o1Var2 = o1Var3;
                        g8Var3 = g8Var4;
                        z12 = z13;
                        nVar2 = nVar3;
                        bVar2 = bVar3;
                        y2Var3 = y2VarA;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return h.l(g0Var2, o1Var2, g8Var3, z12, nVar2, bVar2, y2Var3, function1, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                bVarU = bVar;
                if ((1572864 & i10) != 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            bVarU = bVar;
            if ((1572864 & i10) != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g8Var2 = g8Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        bVarU = bVar;
        if ((1572864 & i10) != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f7  */
    @androidx.compose.runtime.internal.k0(endOffset = 21242, key = 53695811, startOffset = 20201)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(@qd.m androidx.compose.ui.g0 g0Var, @qd.m o1 o1Var, @qd.m g8 g8Var, boolean z10, @qd.m t.n nVar, @qd.m e.b bVar, @qd.m y2 y2Var, boolean z11, @qd.m f5 f5Var, @qd.l final Function1<? super b1, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        o1 o1VarF;
        g8 g8Var2;
        int i13;
        boolean z12;
        t.n nVar2;
        int i14;
        e.b bVar2;
        y2 y2Var2;
        int i15;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final boolean z13;
        final o1 o1Var2;
        final g8 g8Var3;
        final boolean z14;
        final t.n nVar3;
        final e.b bVar3;
        final y2 y2Var3;
        final f5 f5Var2;
        o7 o7VarC0;
        t.n nVarY;
        y2 y2VarA;
        f5 f5VarE;
        androidx.compose.ui.g0 g0Var3;
        o1 o1Var3;
        g8 g8Var4;
        t.n nVar4;
        e.b bVar4;
        boolean z15;
        boolean z16;
        int i17;
        y2 y2Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(53695811);
        int i18 = i11 & 1;
        if (i18 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                o1VarF = o1Var;
                int i19 = h0VarA0.M(o1VarF) ? 32 : 16;
                i12 |= i19;
            } else {
                o1VarF = o1Var;
            }
            i12 |= i19;
        } else {
            o1VarF = o1Var;
        }
        int i20 = i11 & 4;
        if (i20 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g8Var2 = g8Var;
                i12 |= h0VarA0.M(g8Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z10;
                    i12 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        nVar2 = nVar;
                        int i21 = h0VarA0.M(nVar2) ? 16384 : 8192;
                        i12 |= i21;
                    } else {
                        nVar2 = nVar;
                    }
                    i12 |= i21;
                } else {
                    nVar2 = nVar;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        bVar2 = bVar;
                        i12 |= h0VarA0.M(bVar2) ? 131072 : 65536;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            y2Var2 = y2Var;
                            int i22 = h0VarA0.M(y2Var2) ? 1048576 : 524288;
                            i12 |= i22;
                        } else {
                            y2Var2 = y2Var;
                        }
                        i12 |= i22;
                    } else {
                        y2Var2 = y2Var;
                    }
                    i15 = i11 & 128;
                    if (i15 != 0) {
                        if ((i10 & 12582912) == 0) {
                            i16 = i15;
                            i12 |= h0VarA0.P(z11) ? 8388608 : 4194304;
                        }
                        if ((i10 & 100663296) == 0) {
                            i12 |= ((i11 & 256) == 0 && h0VarA0.M(f5Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i10 & 805306368) == 0) {
                            i12 |= h0VarA0.t0(function1) ? 536870912 : 268435456;
                        }
                        if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var4 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                if ((i11 & 2) != 0) {
                                    o1VarF = t1.f(0, 0, h0VarA0, 0, 3);
                                    i12 &= -113;
                                }
                                g8 g8VarF = i20 != 0 ? d8.f(0) : g8Var2;
                                if (i13 != 0) {
                                    z12 = false;
                                }
                                if ((i11 & 16) != 0) {
                                    androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                                    nVarY = !z12 ? tVar.y() : tVar.k();
                                    i12 &= -57345;
                                } else {
                                    nVarY = nVar2;
                                }
                                e.b bVarU = i14 != 0 ? androidx.compose.ui.e.f31990a.u() : bVar2;
                                if ((i11 & 64) != 0) {
                                    y2VarA = q4.f8984a.a(h0VarA0, 6);
                                    i12 &= -3670017;
                                } else {
                                    y2VarA = y2Var2;
                                }
                                boolean z17 = i16 == 0 ? z11 : true;
                                if ((i11 & 256) != 0) {
                                    i12 &= -234881025;
                                    g0Var3 = g0Var4;
                                    f5VarE = androidx.compose.foundation.i5.e(h0VarA0, 0);
                                } else {
                                    f5VarE = f5Var;
                                    g0Var3 = g0Var4;
                                }
                                o1Var3 = o1VarF;
                                g8Var4 = g8VarF;
                                nVar4 = nVarY;
                                bVar4 = bVarU;
                                z15 = z12;
                                z16 = z17;
                                i17 = 53695811;
                                y2Var4 = y2VarA;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 2) != 0) {
                                    i12 &= -113;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 64) != 0) {
                                    i12 &= -3670017;
                                }
                                if ((i11 & 256) != 0) {
                                    i12 &= -234881025;
                                }
                                g0Var3 = g0Var;
                                z16 = z11;
                                f5VarE = f5Var;
                                z15 = z12;
                                nVar4 = nVar2;
                                bVar4 = bVar2;
                                y2Var4 = y2Var2;
                                i17 = 53695811;
                                o1Var3 = o1VarF;
                                g8Var4 = g8Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i17, i12, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:399)");
                            }
                            int i23 = i12 >> 3;
                            h0Var2 = h0VarA0;
                            h0.b(g0Var3, o1Var3, g8Var4, z15, true, y2Var4, z16, f5VarE, 0, bVar4, nVar4, null, null, function1, h0Var2, (i12 & 14) | 24576 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (458752 & i23) | (3670016 & i23) | (i23 & 29360128) | ((i12 << 12) & androidx.media3.common.z.J), ((i12 >> 12) & 14) | ((i12 >> 18) & 7168), 6400);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var2 = g0Var3;
                            o1Var2 = o1Var3;
                            g8Var3 = g8Var4;
                            z14 = z15;
                            y2Var3 = y2Var4;
                            z13 = z16;
                            f5Var2 = f5VarE;
                            bVar3 = bVar4;
                            nVar3 = nVar4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var2 = g0Var;
                            z13 = z11;
                            o1Var2 = o1VarF;
                            g8Var3 = g8Var2;
                            z14 = z12;
                            nVar3 = nVar2;
                            bVar3 = bVar2;
                            y2Var3 = y2Var2;
                            f5Var2 = f5Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.b
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return h.j(g0Var2, o1Var2, g8Var3, z14, nVar3, bVar3, y2Var3, z13, f5Var2, function1, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 12582912;
                    i16 = i15;
                    if ((i10 & 100663296) == 0) {
                    }
                    if ((i10 & 805306368) == 0) {
                    }
                    if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                bVar2 = bVar;
                if ((1572864 & i10) != 0) {
                }
                i15 = i11 & 128;
                if (i15 != 0) {
                }
                i16 = i15;
                if ((i10 & 100663296) == 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z12 = z10;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            bVar2 = bVar;
            if ((1572864 & i10) != 0) {
            }
            i15 = i11 & 128;
            if (i15 != 0) {
            }
            i16 = i15;
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g8Var2 = g8Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z12 = z10;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        bVar2 = bVar;
        if ((1572864 & i10) != 0) {
        }
        i15 = i11 & 128;
        if (i15 != 0) {
        }
        i16 = i15;
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0115  */
    @androidx.compose.runtime.internal.k0(endOffset = 22292, key = -740714857, startOffset = 21336)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(androidx.compose.ui.g0 g0Var, o1 o1Var, g8 g8Var, boolean z10, t.n nVar, e.b bVar, y2 y2Var, boolean z11, final Function1 function1, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        o1 o1VarF;
        g8 g8Var2;
        int i13;
        boolean z12;
        t.n nVar2;
        int i14;
        e.b bVar2;
        y2 y2Var2;
        int i15;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final boolean z13;
        final o1 o1Var2;
        final g8 g8Var3;
        final boolean z14;
        final t.n nVar3;
        final e.b bVar3;
        final y2 y2Var3;
        o7 o7VarC0;
        t.n nVarY;
        y2 y2VarA;
        boolean z15;
        o1 o1Var3;
        g8 g8Var4;
        t.n nVar4;
        e.b bVar4;
        boolean z16;
        y2 y2Var4;
        androidx.compose.ui.g0 g0Var3;
        int i17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-740714857);
        int i18 = i11 & 1;
        if (i18 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                o1VarF = o1Var;
                int i19 = h0VarA0.M(o1VarF) ? 32 : 16;
                i12 |= i19;
            } else {
                o1VarF = o1Var;
            }
            i12 |= i19;
        } else {
            o1VarF = o1Var;
        }
        int i20 = i11 & 4;
        if (i20 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g8Var2 = g8Var;
                i12 |= h0VarA0.M(g8Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z10;
                    i12 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        nVar2 = nVar;
                        int i21 = h0VarA0.M(nVar2) ? 16384 : 8192;
                        i12 |= i21;
                    } else {
                        nVar2 = nVar;
                    }
                    i12 |= i21;
                } else {
                    nVar2 = nVar;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        bVar2 = bVar;
                        i12 |= h0VarA0.M(bVar2) ? 131072 : 65536;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            y2Var2 = y2Var;
                            int i22 = h0VarA0.M(y2Var2) ? 1048576 : 524288;
                            i12 |= i22;
                        } else {
                            y2Var2 = y2Var;
                        }
                        i12 |= i22;
                    } else {
                        y2Var2 = y2Var;
                    }
                    i15 = i11 & 128;
                    if (i15 != 0) {
                        if ((i10 & 12582912) == 0) {
                            i16 = i15;
                            i12 |= h0VarA0.P(z11) ? 8388608 : 4194304;
                        }
                        if ((i10 & 100663296) == 0) {
                            i12 |= h0VarA0.t0(function1) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var4 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                if ((i11 & 2) != 0) {
                                    o1VarF = t1.f(0, 0, h0VarA0, 0, 3);
                                    i12 &= -113;
                                }
                                g8 g8VarF = i20 != 0 ? d8.f(0) : g8Var2;
                                if (i13 != 0) {
                                    z12 = false;
                                }
                                if ((i11 & 16) != 0) {
                                    androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                                    nVarY = !z12 ? tVar.y() : tVar.k();
                                    i12 &= -57345;
                                } else {
                                    nVarY = nVar2;
                                }
                                e.b bVarU = i14 != 0 ? androidx.compose.ui.e.f31990a.u() : bVar2;
                                if ((i11 & 64) != 0) {
                                    y2VarA = q4.f8984a.a(h0VarA0, 6);
                                    i12 &= -3670017;
                                } else {
                                    y2VarA = y2Var2;
                                }
                                if (i16 != 0) {
                                    o1Var3 = o1VarF;
                                    g8Var4 = g8VarF;
                                    nVar4 = nVarY;
                                    bVar4 = bVarU;
                                    z16 = z12;
                                    z15 = true;
                                } else {
                                    z15 = z11;
                                    o1Var3 = o1VarF;
                                    g8Var4 = g8VarF;
                                    nVar4 = nVarY;
                                    bVar4 = bVarU;
                                    z16 = z12;
                                }
                                y2Var4 = y2VarA;
                                g0Var3 = g0Var4;
                                i17 = -740714857;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 2) != 0) {
                                    i12 &= -113;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 64) != 0) {
                                    i12 &= -3670017;
                                }
                                z15 = z11;
                                o1Var3 = o1VarF;
                                nVar4 = nVar2;
                                bVar4 = bVar2;
                                y2Var4 = y2Var2;
                                i17 = -740714857;
                                g0Var3 = g0Var;
                                g8Var4 = g8Var2;
                                z16 = z12;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i17, i12, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:428)");
                            }
                            h0Var2 = h0VarA0;
                            h(g0Var3, o1Var3, g8Var4, z16, nVar4, bVar4, y2Var4, z15, androidx.compose.foundation.i5.e(h0VarA0, 0), function1, h0Var2, (33554430 & i12) | ((i12 << 3) & androidx.media3.common.z.J), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var2 = g0Var3;
                            o1Var2 = o1Var3;
                            g8Var3 = g8Var4;
                            z14 = z16;
                            nVar3 = nVar4;
                            bVar3 = bVar4;
                            y2Var3 = y2Var4;
                            z13 = z15;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var2 = g0Var;
                            z13 = z11;
                            o1Var2 = o1VarF;
                            g8Var3 = g8Var2;
                            z14 = z12;
                            nVar3 = nVar2;
                            bVar3 = bVar2;
                            y2Var3 = y2Var2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.e
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return h.k(g0Var2, o1Var2, g8Var3, z14, nVar3, bVar3, y2Var3, z13, function1, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 12582912;
                    i16 = i15;
                    if ((i10 & 100663296) == 0) {
                    }
                    if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                bVar2 = bVar;
                if ((1572864 & i10) != 0) {
                }
                i15 = i11 & 128;
                if (i15 != 0) {
                }
                i16 = i15;
                if ((i10 & 100663296) == 0) {
                }
                if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z12 = z10;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            bVar2 = bVar;
            if ((1572864 & i10) != 0) {
            }
            i15 = i11 & 128;
            if (i15 != 0) {
            }
            i16 = i15;
            if ((i10 & 100663296) == 0) {
            }
            if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g8Var2 = g8Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z12 = z10;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        bVar2 = bVar;
        if ((1572864 & i10) != 0) {
        }
        i15 = i11 & 128;
        if (i15 != 0) {
        }
        i16 = i15;
        if ((i10 & 100663296) == 0) {
        }
        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(androidx.compose.ui.g0 g0Var, o1 o1Var, g8 g8Var, boolean z10, t.n nVar, e.b bVar, y2 y2Var, boolean z11, f5 f5Var, Function1 function1, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(g0Var, o1Var, g8Var, z10, nVar, bVar, y2Var, z11, f5Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.g0 g0Var, o1 o1Var, g8 g8Var, boolean z10, t.n nVar, e.b bVar, y2 y2Var, boolean z11, Function1 function1, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        i(g0Var, o1Var, g8Var, z10, nVar, bVar, y2Var, z11, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.g0 g0Var, o1 o1Var, g8 g8Var, boolean z10, t.n nVar, e.b bVar, y2 y2Var, Function1 function1, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(g0Var, o1Var, g8Var, z10, nVar, bVar, y2Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    @androidx.compose.runtime.internal.k0(endOffset = 25210, key = 407929823, startOffset = 24370)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(androidx.compose.ui.g0 g0Var, o1 o1Var, g8 g8Var, boolean z10, t.e eVar, e.c cVar, y2 y2Var, final Function1 function1, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        o1 o1VarF;
        g8 g8Var2;
        int i13;
        boolean z11;
        t.e eVarW;
        int i14;
        e.c cVarW;
        y2 y2Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final o1 o1Var2;
        final g8 g8Var3;
        final boolean z12;
        final t.e eVar2;
        final e.c cVar2;
        final y2 y2Var3;
        o7 o7VarC0;
        g8 g8Var4;
        e.c cVar3;
        y2 y2VarA;
        boolean z13;
        t.e eVar3;
        androidx.compose.ui.g0 g0Var3;
        o1 o1Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(407929823);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                o1VarF = o1Var;
                int i16 = h0VarA0.M(o1VarF) ? 32 : 16;
                i12 |= i16;
            } else {
                o1VarF = o1Var;
            }
            i12 |= i16;
        } else {
            o1VarF = o1Var;
        }
        int i17 = i11 & 4;
        if (i17 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g8Var2 = g8Var;
                i12 |= h0VarA0.M(g8Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        eVarW = eVar;
                        int i18 = h0VarA0.M(eVarW) ? 16384 : 8192;
                        i12 |= i18;
                    } else {
                        eVarW = eVar;
                    }
                    i12 |= i18;
                } else {
                    eVarW = eVar;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        cVarW = cVar;
                        i12 |= h0VarA0.M(cVarW) ? 131072 : 65536;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            y2Var2 = y2Var;
                            int i19 = h0VarA0.M(y2Var2) ? 1048576 : 524288;
                            i12 |= i19;
                        } else {
                            y2Var2 = y2Var;
                        }
                        i12 |= i19;
                    } else {
                        y2Var2 = y2Var;
                    }
                    if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.t0(function1) ? 8388608 : 4194304;
                    }
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var2 = g0Var;
                        o1Var2 = o1VarF;
                        g8Var3 = g8Var2;
                        z12 = z11;
                        eVar2 = eVarW;
                        cVar2 = cVarW;
                        y2Var3 = y2Var2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var4 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var;
                            if ((i11 & 2) != 0) {
                                o1VarF = t1.f(0, 0, h0VarA0, 0, 3);
                                i12 &= -113;
                            }
                            g8 g8VarF = i17 != 0 ? d8.f(0) : g8Var2;
                            if (i13 != 0) {
                                z11 = false;
                            }
                            if ((i11 & 16) != 0) {
                                androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                                i12 &= -57345;
                                eVarW = !z11 ? tVar.w() : tVar.o();
                            }
                            if (i14 != 0) {
                                cVarW = androidx.compose.ui.e.f31990a.w();
                            }
                            if ((i11 & 64) != 0) {
                                i12 &= -3670017;
                                y2VarA = q4.f8984a.a(h0VarA0, 6);
                                g8Var4 = g8VarF;
                                eVar3 = eVarW;
                                cVar3 = cVarW;
                                o1Var3 = o1VarF;
                                z13 = z11;
                                g0Var3 = g0Var4;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(407929823, i12, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:509)");
                                }
                                h0Var2 = h0VarA0;
                                n(g0Var3, o1Var3, g8Var4, z13, eVar3, cVar3, y2VarA, true, null, function1, h0Var2, (i12 & 14) | 12582912 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | ((i12 << 6) & androidx.media3.common.z.J), 256);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var2 = g0Var3;
                                o1Var2 = o1Var3;
                                g8Var3 = g8Var4;
                                z12 = z13;
                                eVar2 = eVar3;
                                cVar2 = cVar3;
                                y2Var3 = y2VarA;
                            } else {
                                g8Var4 = g8VarF;
                                cVar3 = cVarW;
                                y2VarA = y2Var2;
                                z13 = z11;
                                eVar3 = eVarW;
                                g0Var3 = g0Var4;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 2) != 0) {
                                i12 &= -113;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            if ((i11 & 64) != 0) {
                                i12 &= -3670017;
                            }
                            g8Var4 = g8Var2;
                            cVar3 = cVarW;
                            y2VarA = y2Var2;
                            z13 = z11;
                            eVar3 = eVarW;
                            g0Var3 = g0Var;
                        }
                        o1Var3 = o1VarF;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        h0Var2 = h0VarA0;
                        n(g0Var3, o1Var3, g8Var4, z13, eVar3, cVar3, y2VarA, true, null, function1, h0Var2, (i12 & 14) | 12582912 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | ((i12 << 6) & androidx.media3.common.z.J), 256);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var2 = g0Var3;
                        o1Var2 = o1Var3;
                        g8Var3 = g8Var4;
                        z12 = z13;
                        eVar2 = eVar3;
                        cVar2 = cVar3;
                        y2Var3 = y2VarA;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.g
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return h.r(g0Var2, o1Var2, g8Var3, z12, eVar2, cVar2, y2Var3, function1, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                cVarW = cVar;
                if ((1572864 & i10) != 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            cVarW = cVar;
            if ((1572864 & i10) != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g8Var2 = g8Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        cVarW = cVar;
        if ((1572864 & i10) != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f7  */
    @androidx.compose.runtime.internal.k0(endOffset = 17926, key = -1884325601, startOffset = 16890)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(@qd.m androidx.compose.ui.g0 g0Var, @qd.m o1 o1Var, @qd.m g8 g8Var, boolean z10, @qd.m t.e eVar, @qd.m e.c cVar, @qd.m y2 y2Var, boolean z11, @qd.m f5 f5Var, @qd.l final Function1<? super b1, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        o1 o1VarF;
        g8 g8Var2;
        int i13;
        boolean z12;
        t.e eVar2;
        int i14;
        e.c cVar2;
        y2 y2Var2;
        int i15;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final boolean z13;
        final o1 o1Var2;
        final g8 g8Var3;
        final boolean z14;
        final t.e eVar3;
        final e.c cVar3;
        final y2 y2Var3;
        final f5 f5Var2;
        o7 o7VarC0;
        t.e eVarW;
        y2 y2VarA;
        f5 f5VarE;
        androidx.compose.ui.g0 g0Var3;
        o1 o1Var3;
        g8 g8Var4;
        t.e eVar4;
        e.c cVar4;
        boolean z15;
        boolean z16;
        int i17;
        y2 y2Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1884325601);
        int i18 = i11 & 1;
        if (i18 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                o1VarF = o1Var;
                int i19 = h0VarA0.M(o1VarF) ? 32 : 16;
                i12 |= i19;
            } else {
                o1VarF = o1Var;
            }
            i12 |= i19;
        } else {
            o1VarF = o1Var;
        }
        int i20 = i11 & 4;
        if (i20 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g8Var2 = g8Var;
                i12 |= h0VarA0.M(g8Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z10;
                    i12 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        eVar2 = eVar;
                        int i21 = h0VarA0.M(eVar2) ? 16384 : 8192;
                        i12 |= i21;
                    } else {
                        eVar2 = eVar;
                    }
                    i12 |= i21;
                } else {
                    eVar2 = eVar;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        cVar2 = cVar;
                        i12 |= h0VarA0.M(cVar2) ? 131072 : 65536;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            y2Var2 = y2Var;
                            int i22 = h0VarA0.M(y2Var2) ? 1048576 : 524288;
                            i12 |= i22;
                        } else {
                            y2Var2 = y2Var;
                        }
                        i12 |= i22;
                    } else {
                        y2Var2 = y2Var;
                    }
                    i15 = i11 & 128;
                    if (i15 != 0) {
                        if ((i10 & 12582912) == 0) {
                            i16 = i15;
                            i12 |= h0VarA0.P(z11) ? 8388608 : 4194304;
                        }
                        if ((i10 & 100663296) == 0) {
                            i12 |= ((i11 & 256) == 0 && h0VarA0.M(f5Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i10 & 805306368) == 0) {
                            i12 |= h0VarA0.t0(function1) ? 536870912 : 268435456;
                        }
                        if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var4 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                if ((i11 & 2) != 0) {
                                    o1VarF = t1.f(0, 0, h0VarA0, 0, 3);
                                    i12 &= -113;
                                }
                                g8 g8VarF = i20 != 0 ? d8.f(0) : g8Var2;
                                if (i13 != 0) {
                                    z12 = false;
                                }
                                if ((i11 & 16) != 0) {
                                    androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                                    eVarW = !z12 ? tVar.w() : tVar.o();
                                    i12 &= -57345;
                                } else {
                                    eVarW = eVar2;
                                }
                                e.c cVarW = i14 != 0 ? androidx.compose.ui.e.f31990a.w() : cVar2;
                                if ((i11 & 64) != 0) {
                                    y2VarA = q4.f8984a.a(h0VarA0, 6);
                                    i12 &= -3670017;
                                } else {
                                    y2VarA = y2Var2;
                                }
                                boolean z17 = i16 == 0 ? z11 : true;
                                if ((i11 & 256) != 0) {
                                    i12 &= -234881025;
                                    g0Var3 = g0Var4;
                                    f5VarE = androidx.compose.foundation.i5.e(h0VarA0, 0);
                                } else {
                                    f5VarE = f5Var;
                                    g0Var3 = g0Var4;
                                }
                                o1Var3 = o1VarF;
                                g8Var4 = g8VarF;
                                eVar4 = eVarW;
                                cVar4 = cVarW;
                                z15 = z12;
                                z16 = z17;
                                i17 = -1884325601;
                                y2Var4 = y2VarA;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 2) != 0) {
                                    i12 &= -113;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 64) != 0) {
                                    i12 &= -3670017;
                                }
                                if ((i11 & 256) != 0) {
                                    i12 &= -234881025;
                                }
                                g0Var3 = g0Var;
                                z16 = z11;
                                f5VarE = f5Var;
                                z15 = z12;
                                eVar4 = eVar2;
                                cVar4 = cVar2;
                                y2Var4 = y2Var2;
                                i17 = -1884325601;
                                o1Var3 = o1VarF;
                                g8Var4 = g8Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i17, i12, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:339)");
                            }
                            int i23 = i12 >> 3;
                            h0Var2 = h0VarA0;
                            h0.b(g0Var3, o1Var3, g8Var4, z15, false, y2Var4, z16, f5VarE, 0, null, null, cVar4, eVar4, function1, h0Var2, (i12 & 14) | 24576 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (458752 & i23) | (3670016 & i23) | (i23 & 29360128), ((i12 >> 12) & org.objectweb.asm.w.Y1) | ((i12 >> 6) & 896) | ((i12 >> 18) & 7168), 1792);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var2 = g0Var3;
                            o1Var2 = o1Var3;
                            g8Var3 = g8Var4;
                            z14 = z15;
                            y2Var3 = y2Var4;
                            z13 = z16;
                            f5Var2 = f5VarE;
                            cVar3 = cVar4;
                            eVar3 = eVar4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var2 = g0Var;
                            z13 = z11;
                            o1Var2 = o1VarF;
                            g8Var3 = g8Var2;
                            z14 = z12;
                            eVar3 = eVar2;
                            cVar3 = cVar2;
                            y2Var3 = y2Var2;
                            f5Var2 = f5Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.d
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return h.p(g0Var2, o1Var2, g8Var3, z14, eVar3, cVar3, y2Var3, z13, f5Var2, function1, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 12582912;
                    i16 = i15;
                    if ((i10 & 100663296) == 0) {
                    }
                    if ((i10 & 805306368) == 0) {
                    }
                    if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                cVar2 = cVar;
                if ((1572864 & i10) != 0) {
                }
                i15 = i11 & 128;
                if (i15 != 0) {
                }
                i16 = i15;
                if ((i10 & 100663296) == 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z12 = z10;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            cVar2 = cVar;
            if ((1572864 & i10) != 0) {
            }
            i15 = i11 & 128;
            if (i15 != 0) {
            }
            i16 = i15;
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g8Var2 = g8Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z12 = z10;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        cVar2 = cVar;
        if ((1572864 & i10) != 0) {
        }
        i15 = i11 & 128;
        if (i15 != 0) {
        }
        i16 = i15;
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0115  */
    @androidx.compose.runtime.internal.k0(endOffset = 24276, key = -1724297413, startOffset = 23329)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(androidx.compose.ui.g0 g0Var, o1 o1Var, g8 g8Var, boolean z10, t.e eVar, e.c cVar, y2 y2Var, boolean z11, final Function1 function1, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        o1 o1VarF;
        g8 g8Var2;
        int i13;
        boolean z12;
        t.e eVar2;
        int i14;
        e.c cVar2;
        y2 y2Var2;
        int i15;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final boolean z13;
        final o1 o1Var2;
        final g8 g8Var3;
        final boolean z14;
        final t.e eVar3;
        final e.c cVar3;
        final y2 y2Var3;
        o7 o7VarC0;
        t.e eVarW;
        y2 y2VarA;
        boolean z15;
        o1 o1Var3;
        g8 g8Var4;
        t.e eVar4;
        e.c cVar4;
        boolean z16;
        y2 y2Var4;
        androidx.compose.ui.g0 g0Var3;
        int i17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1724297413);
        int i18 = i11 & 1;
        if (i18 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                o1VarF = o1Var;
                int i19 = h0VarA0.M(o1VarF) ? 32 : 16;
                i12 |= i19;
            } else {
                o1VarF = o1Var;
            }
            i12 |= i19;
        } else {
            o1VarF = o1Var;
        }
        int i20 = i11 & 4;
        if (i20 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g8Var2 = g8Var;
                i12 |= h0VarA0.M(g8Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z10;
                    i12 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        eVar2 = eVar;
                        int i21 = h0VarA0.M(eVar2) ? 16384 : 8192;
                        i12 |= i21;
                    } else {
                        eVar2 = eVar;
                    }
                    i12 |= i21;
                } else {
                    eVar2 = eVar;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        cVar2 = cVar;
                        i12 |= h0VarA0.M(cVar2) ? 131072 : 65536;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            y2Var2 = y2Var;
                            int i22 = h0VarA0.M(y2Var2) ? 1048576 : 524288;
                            i12 |= i22;
                        } else {
                            y2Var2 = y2Var;
                        }
                        i12 |= i22;
                    } else {
                        y2Var2 = y2Var;
                    }
                    i15 = i11 & 128;
                    if (i15 != 0) {
                        if ((i10 & 12582912) == 0) {
                            i16 = i15;
                            i12 |= h0VarA0.P(z11) ? 8388608 : 4194304;
                        }
                        if ((i10 & 100663296) == 0) {
                            i12 |= h0VarA0.t0(function1) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var4 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                if ((i11 & 2) != 0) {
                                    o1VarF = t1.f(0, 0, h0VarA0, 0, 3);
                                    i12 &= -113;
                                }
                                g8 g8VarF = i20 != 0 ? d8.f(0) : g8Var2;
                                if (i13 != 0) {
                                    z12 = false;
                                }
                                if ((i11 & 16) != 0) {
                                    androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
                                    eVarW = !z12 ? tVar.w() : tVar.o();
                                    i12 &= -57345;
                                } else {
                                    eVarW = eVar2;
                                }
                                e.c cVarW = i14 != 0 ? androidx.compose.ui.e.f31990a.w() : cVar2;
                                if ((i11 & 64) != 0) {
                                    y2VarA = q4.f8984a.a(h0VarA0, 6);
                                    i12 &= -3670017;
                                } else {
                                    y2VarA = y2Var2;
                                }
                                if (i16 != 0) {
                                    o1Var3 = o1VarF;
                                    g8Var4 = g8VarF;
                                    eVar4 = eVarW;
                                    cVar4 = cVarW;
                                    z16 = z12;
                                    z15 = true;
                                } else {
                                    z15 = z11;
                                    o1Var3 = o1VarF;
                                    g8Var4 = g8VarF;
                                    eVar4 = eVarW;
                                    cVar4 = cVarW;
                                    z16 = z12;
                                }
                                y2Var4 = y2VarA;
                                g0Var3 = g0Var4;
                                i17 = -1724297413;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 2) != 0) {
                                    i12 &= -113;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 64) != 0) {
                                    i12 &= -3670017;
                                }
                                z15 = z11;
                                o1Var3 = o1VarF;
                                eVar4 = eVar2;
                                cVar4 = cVar2;
                                y2Var4 = y2Var2;
                                i17 = -1724297413;
                                g0Var3 = g0Var;
                                g8Var4 = g8Var2;
                                z16 = z12;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i17, i12, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:482)");
                            }
                            h0Var2 = h0VarA0;
                            n(g0Var3, o1Var3, g8Var4, z16, eVar4, cVar4, y2Var4, z15, androidx.compose.foundation.i5.e(h0VarA0, 0), function1, h0Var2, (33554430 & i12) | ((i12 << 3) & androidx.media3.common.z.J), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var2 = g0Var3;
                            o1Var2 = o1Var3;
                            g8Var3 = g8Var4;
                            z14 = z16;
                            eVar3 = eVar4;
                            cVar3 = cVar4;
                            y2Var3 = y2Var4;
                            z13 = z15;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var2 = g0Var;
                            z13 = z11;
                            o1Var2 = o1VarF;
                            g8Var3 = g8Var2;
                            z14 = z12;
                            eVar3 = eVar2;
                            cVar3 = cVar2;
                            y2Var3 = y2Var2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.f
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return h.q(g0Var2, o1Var2, g8Var3, z14, eVar3, cVar3, y2Var3, z13, function1, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 12582912;
                    i16 = i15;
                    if ((i10 & 100663296) == 0) {
                    }
                    if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                cVar2 = cVar;
                if ((1572864 & i10) != 0) {
                }
                i15 = i11 & 128;
                if (i15 != 0) {
                }
                i16 = i15;
                if ((i10 & 100663296) == 0) {
                }
                if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z12 = z10;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            cVar2 = cVar;
            if ((1572864 & i10) != 0) {
            }
            i15 = i11 & 128;
            if (i15 != 0) {
            }
            i16 = i15;
            if ((i10 & 100663296) == 0) {
            }
            if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g8Var2 = g8Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z12 = z10;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        cVar2 = cVar;
        if ((1572864 & i10) != 0) {
        }
        i15 = i11 & 128;
        if (i15 != 0) {
        }
        i16 = i15;
        if ((i10 & 100663296) == 0) {
        }
        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.g0 g0Var, o1 o1Var, g8 g8Var, boolean z10, t.e eVar, e.c cVar, y2 y2Var, boolean z11, f5 f5Var, Function1 function1, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        n(g0Var, o1Var, g8Var, z10, eVar, cVar, y2Var, z11, f5Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.g0 g0Var, o1 o1Var, g8 g8Var, boolean z10, t.e eVar, e.c cVar, y2 y2Var, boolean z11, Function1 function1, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        o(g0Var, o1Var, g8Var, z10, eVar, cVar, y2Var, z11, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(androidx.compose.ui.g0 g0Var, o1 o1Var, g8 g8Var, boolean z10, t.e eVar, e.c cVar, y2 y2Var, Function1 function1, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        m(g0Var, o1Var, g8Var, z10, eVar, cVar, y2Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void s(@qd.l b1 b1Var, @qd.l List<? extends T> list, @qd.m Function1<? super T, ? extends Object> function1, @qd.l Function1<? super T, ? extends Object> function12, @qd.l Function4<? super androidx.compose.foundation.lazy.i, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        b1Var.n(list.size(), function1 != null ? new b(function1, list) : null, new c(function12, list), new androidx.compose.runtime.internal.z(802480018, true, new d(function4, list)));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void t(b1 b1Var, List<? extends T> list, Function1<? super T, ? extends Object> function1, Function4<? super androidx.compose.foundation.lazy.i, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        b1Var.n(list.size(), function1 != null ? new b(function1, list) : null, new c(a.f11240a, list), new androidx.compose.runtime.internal.z(802480018, true, new d(function4, list)));
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void u(@qd.l b1 b1Var, @qd.l T[] tArr, @qd.m Function1<? super T, ? extends Object> function1, @qd.l Function1<? super T, ? extends Object> function12, @qd.l Function4<? super androidx.compose.foundation.lazy.i, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        b1Var.n(tArr.length, function1 != null ? new f(function1, tArr) : null, new g(function12, tArr), new androidx.compose.runtime.internal.z(-1781742563, true, new C0080h(function4, tArr)));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public static final <T> void v(b1 b1Var, T[] tArr, Function1<? super T, ? extends Object> function1, Function4<? super androidx.compose.foundation.lazy.i, ? super T, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        b1Var.n(tArr.length, function1 != null ? new f(function1, tArr) : null, new g(e.f11247a, tArr), new androidx.compose.runtime.internal.z(-1781742563, true, new C0080h(function4, tArr)));
    }

    public static void w(b1 b1Var, List list, Function1 function1, Function1 function12, Function4 function4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        if ((i10 & 4) != 0) {
            function12 = a.f11240a;
        }
        b1Var.n(list.size(), function1 != null ? new b(function1, list) : null, new c(function12, list), new androidx.compose.runtime.internal.z(802480018, true, new d(function4, list)));
    }

    public static void x(b1 b1Var, List list, Function1 function1, Function4 function4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        b1Var.n(list.size(), function1 != null ? new b(function1, list) : null, new c(a.f11240a, list), new androidx.compose.runtime.internal.z(802480018, true, new d(function4, list)));
    }

    public static void y(b1 b1Var, Object[] objArr, Function1 function1, Function1 function12, Function4 function4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        if ((i10 & 4) != 0) {
            function12 = e.f11247a;
        }
        b1Var.n(objArr.length, function1 != null ? new f(function1, objArr) : null, new g(function12, objArr), new androidx.compose.runtime.internal.z(-1781742563, true, new C0080h(function4, objArr)));
    }

    public static void z(b1 b1Var, Object[] objArr, Function1 function1, Function4 function4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        b1Var.n(objArr.length, function1 != null ? new f(function1, objArr) : null, new g(e.f11247a, objArr), new androidx.compose.runtime.internal.z(-1781742563, true, new C0080h(function4, objArr)));
    }
}