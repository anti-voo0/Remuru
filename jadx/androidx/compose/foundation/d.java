package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.foundation.interaction.e;
import androidx.compose.foundation.interaction.l;
import com.amap.api.services.core.AMapException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\b!\u0018\u0000 §\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0002¨\u0001BM\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010\u001bJ\u0019\u0010&\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0016H\u0002¢\u0006\u0004\b+\u0010 J\u000f\u0010,\u001a\u00020\u0016H\u0002¢\u0006\u0004\b,\u0010 J\u0011\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\u00020\u0016*\u000200H\u0016¢\u0006\u0004\b1\u00102JU\u00103\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0004¢\u0006\u0004\b3\u00104J\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u000205H\u0004¢\u0006\u0004\b8\u00109J\u001f\u0010=\u001a\u00020\u00162\u0006\u0010%\u001a\u00020:2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0016¢\u0006\u0004\b?\u0010 J\u000f\u0010@\u001a\u00020\u0016H\u0016¢\u0006\u0004\b@\u0010 J\r\u0010A\u001a\u00020\u0016¢\u0006\u0004\bA\u0010 J\u000f\u0010B\u001a\u00020\u0016H\u0004¢\u0006\u0004\bB\u0010 J'\u0010F\u001a\u00020\u00162\u0006\u0010D\u001a\u00020C2\u0006\u0010<\u001a\u00020;2\u0006\u0010E\u001a\u000205H\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0016H\u0016¢\u0006\u0004\bH\u0010 J\u0015\u0010J\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020I¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020IH$¢\u0006\u0004\bL\u0010KJ\u0017\u0010M\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020IH$¢\u0006\u0004\bM\u0010KJ\u000f\u0010N\u001a\u00020\u0016H\u0014¢\u0006\u0004\bN\u0010 J\u0015\u0010O\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020I¢\u0006\u0004\bO\u0010KJ\u0011\u0010P\u001a\u00020\u0016*\u000200¢\u0006\u0004\bP\u00102J\u0011\u0010Q\u001a\u0004\u0018\u00010\u0016H\u0004¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u00162\u0006\u0010%\u001a\u00020(H\u0004¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$H\u0004¢\u0006\u0004\bU\u0010VJ\u001f\u0010Z\u001a\u00020\u00162\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020\u000eH\u0004¢\u0006\u0004\bZ\u0010[J\u001f\u0010\\\u001a\u00020\u00162\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\\\u0010[J\u0017\u0010]\u001a\u00020\u00162\u0006\u0010Y\u001a\u00020\u000eH\u0004¢\u0006\u0004\b]\u0010\u001eJ\u001c\u0010_\u001a\u00020\u0016*\u00020^2\u0006\u0010X\u001a\u00020WH\u0084@¢\u0006\u0004\b_\u0010`R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR$\u0010\u0010\u001a\u00020\u000e2\u0006\u0010k\u001a\u00020\u000e8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bl\u0010f\u001a\u0004\bm\u0010\u001bR0\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u001a\u0010t\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\br\u0010f\u001a\u0004\bs\u0010\u001bR\u0014\u0010x\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010z\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010dR\u0018\u0010}\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0080\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001f\u0010\u008f\u0001\u001a\n\u0012\u0005\u0012\u00030\u0084\u00010\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0019\u0010\u0092\u0001\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0086\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001a\u0010\u0099\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010bR\u0018\u0010\u009b\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010fR\u001c\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001f\u0010¤\u0001\u001a\u00030 \u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bf\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R\u0013\u0010¦\u0001\u001a\u00020\u000e8F¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010\u001b¨\u0006©\u0001"}, d2 = {"Landroidx/compose/foundation/d;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/f2;", "Landroidx/compose/ui/input/key/h;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/node/r2;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/s1;", "Ls0/g;", "Landroidx/compose/foundation/i3;", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/e4;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "", "onClickLabel", "Landroidx/compose/ui/semantics/n;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "fd", "()Z", "isFocused", "bd", "(Z)V", "dd", "()V", "Xc", "Wc", "Gc", "Landroidx/compose/ui/input/pointer/f0;", "event", "Hc", "(Landroidx/compose/ui/input/pointer/f0;)Z", "Ls0/f;", "Ic", "(Ls0/f;)Z", "Kc", "Lc", "Landroidx/compose/ui/input/pointer/c1;", "Fc", "()Landroidx/compose/ui/input/pointer/c1;", "Landroidx/compose/ui/semantics/k0;", "Dc", "(Landroidx/compose/ui/semantics/k0;)V", "gd", "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/unit/v;", "size", "Lo0/n;", "Nc", "(J)J", "Ls0/c;", "Landroidx/compose/ui/input/pointer/u;", "pass", "v8", "(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V", "Pb", "X7", "Qb", "Jc", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "bounds", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "s4", "Landroidx/compose/ui/input/key/c;", "G9", "(Landroid/view/KeyEvent;)Z", "Zc", "ad", "Yc", "p3", "w0", "ed", "()Lkotlin/Unit;", "Uc", "(Ls0/f;)V", "Tc", "(Landroidx/compose/ui/input/pointer/f0;)V", "Lo0/g;", "offset", "indirectPointer", "Vc", "(JZ)V", "Sc", "Qc", "Landroidx/compose/foundation/gestures/v3;", "Pc", "(Landroidx/compose/foundation/gestures/v3;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s", "Landroidx/compose/foundation/interaction/j;", "t", "Landroidx/compose/foundation/e4;", "u", "Z", "v", "Ljava/lang/String;", "w", "Landroidx/compose/ui/semantics/n;", "value", "x", "Mc", "y", "Lkotlin/jvm/functions/Function0;", "Oc", "()Lkotlin/jvm/functions/Function0;", "z", "Ib", "shouldAutoInvalidate", "Landroidx/compose/foundation/e3;", "A", "Landroidx/compose/foundation/e3;", "focusableNode", "B", "localIndicationNodeFactory", "C", "Landroidx/compose/ui/input/pointer/c1;", "pointerInputNode", "Landroidx/compose/ui/node/j;", "D", "Landroidx/compose/ui/node/j;", "gestureNode", "E", "indicationNode", "Landroidx/compose/foundation/interaction/l$b;", "F", "Landroidx/compose/foundation/interaction/l$b;", "pressInteraction", "Landroidx/compose/foundation/interaction/e$a;", "G", "Landroidx/compose/foundation/interaction/e$a;", "hoverInteraction", "Landroidx/collection/h2;", "H", "Landroidx/collection/h2;", "currentKeyPressInteractions", "I", "J", "centerOffset", "L", "indirectPointerPressInteraction", "M", "Lo0/g;", "indirectPointerEventPressPosition", "Q", "userProvidedInteractionSource", "X", "lazilyCreateIndication", "Lkotlinx/coroutines/m2;", "Y", "Lkotlinx/coroutines/m2;", "delayJob", "", "Ljava/lang/Object;", "v6", "()Ljava/lang/Object;", "traverseKey", "W5", "shouldMergeDescendantSemantics", "p0", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/AbstractClickableNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 8 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 9 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 10 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,2354:1\n1#2:2355\n57#3:2356\n61#3:2361\n60#4:2357\n85#4:2360\n70#4:2362\n90#4:2365\n53#4,3:2367\n53#4,3:2420\n23#5:2358\n23#5:2363\n54#6:2359\n59#6:2364\n33#7:2366\n397#8,3:2370\n354#8,6:2373\n364#8,3:2380\n367#8,9:2384\n400#8:2393\n397#8,3:2394\n354#8,6:2397\n364#8,3:2404\n367#8,9:2408\n400#8:2417\n1399#9:2379\n1270#9:2383\n1399#9:2403\n1270#9:2407\n159#10:2418\n30#11:2419\n97#12,4:2423\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/AbstractClickableNode\n*L\n1811#1:2356\n1812#1:2361\n1811#1:2357\n1811#1:2360\n1812#1:2362\n1812#1:2365\n1813#1:2367,3\n1950#1:2420,3\n1811#1:2358\n1812#1:2363\n1811#1:2359\n1812#1:2364\n1813#1:2366\n1881#1:2370,3\n1881#1:2373,6\n1881#1:2380,3\n1881#1:2384,9\n1881#1:2393\n1899#1:2394,3\n1899#1:2397,6\n1899#1:2404,3\n1899#1:2408,9\n1899#1:2417\n1881#1:2379\n1881#1:2383\n1899#1:2403\n1899#1:2407\n1950#1:2418\n1950#1:2419\n1837#1:2423,4\n*E\n"})
public abstract class d extends androidx.compose.ui.node.m implements androidx.compose.ui.node.f2, androidx.compose.ui.input.key.h, androidx.compose.ui.node.k2, androidx.compose.ui.node.r2, androidx.compose.ui.node.h, androidx.compose.ui.node.s1, s0.g, i3 {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @qd.l
    public static final a f7984p0 = new a();

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final int f7985p1 = 8;

    @qd.l
    private final e3 A;

    @qd.m
    private e4 B;

    @qd.m
    private androidx.compose.ui.input.pointer.c1 C;

    @qd.m
    private androidx.compose.ui.node.j D;

    @qd.m
    private androidx.compose.ui.node.j E;

    @qd.m
    private l.b F;

    @qd.m
    private e.a G;

    @qd.l
    private final androidx.collection.h2<l.b> H;
    private long I;

    @qd.m
    private l.b L;

    @qd.m
    private o0.g M;

    @qd.m
    private androidx.compose.foundation.interaction.j Q;
    private boolean X;

    @qd.m
    private kotlinx.coroutines.m2 Y;

    @qd.l
    private final Object Z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.interaction.j f7986s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private e4 f7987t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f7988u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private String f7989v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.semantics.n f7990w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f7991x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f7992y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final boolean f7993z;

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/d$a;", "", "<init>", "()V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$emitHoverEnter$1$1", f = "Clickable.kt", i = {}, l = {2293}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f7995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e.a f7996c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.foundation.interaction.j jVar, e.a aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f7995b = jVar;
            this.f7996c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f7995b, this.f7996c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f7994a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVar = this.f7995b;
                e.a aVar = this.f7996c;
                this.f7994a = 1;
                if (jVar.b(aVar, this) == coroutineSingletons) {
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
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$emitHoverExit$1$1$1", f = "Clickable.kt", i = {}, l = {2303}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f7998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e.b f7999c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.foundation.interaction.j jVar, e.b bVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f7998b = jVar;
            this.f7999c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f7998b, this.f7999c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f7997a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVar = this.f7998b;
                e.b bVar = this.f7999c;
                this.f7997a = 1;
                if (jVar.b(bVar, this) == coroutineSingletons) {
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
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class C0049d extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        C0049d(Object obj) {
            super(1, obj, d.class, "onFocusChange", "onFocusChange(Z)V", 0);
        }

        public final void i(boolean z10) {
            ((d) this.receiver).bd(z10);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            i(bool.booleanValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1", f = "Clickable.kt", i = {0, 1, 2}, l = {2245, 2247, 2254, 2255, 2265}, m = "invokeSuspend", n = {"delayJob", "success", "release"}, s = {"L$0", "Z$0", "L$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f8000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f8002c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.gestures.v3 f8003d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f8004e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f8005f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ d f8006g;

        /* JADX INFO: compiled from: Clickable.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1", f = "Clickable.kt", i = {1}, l = {2239, 2242}, m = "invokeSuspend", n = {"press"}, s = {"L$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f8007a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f8008b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d f8009c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f8010d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.interaction.j f8011e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, long j10, androidx.compose.foundation.interaction.j jVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f8009c = dVar;
                this.f8010d = j10;
                this.f8011e = jVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f8009c, this.f8010d, this.f8011e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                l.b bVar;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f8008b;
                DefaultConstructorMarker defaultConstructorMarker = null;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    if (k2.f9698j ? this.f8009c.Hc(null) : this.f8009c.Gc()) {
                        long jA = c2.a();
                        this.f8008b = 1;
                        if (kotlinx.coroutines.c1.b(jA, this) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar = (l.b) this.f8007a;
                        ResultKt.n(obj);
                        this.f8009c.F = bVar;
                        return Unit.f107790a;
                    }
                    ResultKt.n(obj);
                }
                l.b bVar2 = new l.b(this.f8010d, defaultConstructorMarker);
                androidx.compose.foundation.interaction.j jVar = this.f8011e;
                this.f8007a = bVar2;
                this.f8008b = 2;
                if (jVar.b(bVar2, this) != coroutineSingletons) {
                    bVar = bVar2;
                    this.f8009c.F = bVar;
                    return Unit.f107790a;
                }
                return coroutineSingletons;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.compose.foundation.gestures.v3 v3Var, long j10, androidx.compose.foundation.interaction.j jVar, d dVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f8003d = v3Var;
            this.f8004e = j10;
            this.f8005f = jVar;
            this.f8006g = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f8003d, this.f8004e, this.f8005f, this.f8006g, continuation);
            eVar.f8002c = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x00aa, code lost:
        
            if (r3.b(r2, r16) != r1) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cc, code lost:
        
            if (r4.b(r5, r16) == r1) goto L41;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.m2 m2VarF;
            Object objL8;
            boolean z10;
            l.c cVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8001b;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (i10 == 0) {
                ResultKt.n(obj);
                m2VarF = kotlinx.coroutines.k.f((kotlinx.coroutines.r0) this.f8002c, null, null, new a(this.f8006g, this.f8004e, this.f8005f, null), 3, null);
                androidx.compose.foundation.gestures.v3 v3Var = this.f8003d;
                this.f8002c = m2VarF;
                this.f8001b = 1;
                objL8 = v3Var.l8(this);
                if (objL8 != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 == 1) {
                m2VarF = (kotlinx.coroutines.m2) this.f8002c;
                ResultKt.n(obj);
                objL8 = obj;
            } else {
                if (i10 == 2) {
                    z10 = this.f8000a;
                    ResultKt.n(obj);
                    if (z10) {
                        l.b bVar = new l.b(this.f8004e, defaultConstructorMarker);
                        l.c cVar2 = new l.c(bVar);
                        androidx.compose.foundation.interaction.j jVar = this.f8005f;
                        this.f8002c = cVar2;
                        this.f8001b = 3;
                        if (jVar.b(bVar, this) != coroutineSingletons) {
                            cVar = cVar2;
                            androidx.compose.foundation.interaction.j jVar2 = this.f8005f;
                            this.f8002c = null;
                            this.f8001b = 4;
                        }
                        return coroutineSingletons;
                    }
                    this.f8006g.F = null;
                    return Unit.f107790a;
                }
                if (i10 != 3) {
                    if (i10 != 4 && i10 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    this.f8006g.F = null;
                    return Unit.f107790a;
                }
                cVar = (l.c) this.f8002c;
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVar22 = this.f8005f;
                this.f8002c = null;
                this.f8001b = 4;
            }
            boolean zBooleanValue = ((Boolean) objL8).booleanValue();
            if (!m2VarF.isActive()) {
                l.b bVar2 = this.f8006g.F;
                if (bVar2 != null) {
                    androidx.compose.foundation.interaction.j jVar3 = this.f8005f;
                    androidx.compose.foundation.interaction.g cVar3 = zBooleanValue ? new l.c(bVar2) : new l.a(bVar2);
                    this.f8002c = null;
                    this.f8001b = 5;
                }
                this.f8006g.F = null;
                return Unit.f107790a;
            }
            this.f8002c = null;
            this.f8000a = zBooleanValue;
            this.f8001b = 2;
            if (kotlinx.coroutines.o2.l(m2VarF, this) != coroutineSingletons) {
                z10 = zBooleanValue;
                if (z10) {
                }
                this.f8006g.F = null;
                return Unit.f107790a;
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionCancel$1$1$1", f = "Clickable.kt", i = {}, l = {2214}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f8013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l.a f8014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.m1 f8015d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(androidx.compose.foundation.interaction.j jVar, l.a aVar, kotlinx.coroutines.m1 m1Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f8013b = jVar;
            this.f8014c = aVar;
            this.f8015d = m1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f8013b, this.f8014c, this.f8015d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8012a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVar = this.f8013b;
                l.a aVar = this.f8014c;
                this.f8012a = 1;
                if (jVar.b(aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            kotlinx.coroutines.m1 m1Var = this.f8015d;
            if (m1Var != null) {
                m1Var.dispose();
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$1", f = "Clickable.kt", i = {1}, l = {2157, 2162, 2163}, m = "invokeSuspend", n = {"release"}, s = {"L$0"}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.m2 f8018c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f8019d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f8020e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(kotlinx.coroutines.m2 m2Var, long j10, androidx.compose.foundation.interaction.j jVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f8018c = m2Var;
            this.f8019d = j10;
            this.f8020e = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f8018c, this.f8019d, this.f8020e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
        
            if (r8.b(r1, r7) != r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            l.c cVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8017b;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.m2 m2Var = this.f8018c;
                this.f8017b = 1;
                if (m2Var.o0(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 == 1) {
                ResultKt.n(obj);
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                cVar = (l.c) this.f8016a;
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVar = this.f8020e;
                this.f8016a = null;
                this.f8017b = 3;
            }
            l.b bVar = new l.b(this.f8019d, defaultConstructorMarker);
            cVar = new l.c(bVar);
            androidx.compose.foundation.interaction.j jVar2 = this.f8020e;
            this.f8016a = cVar;
            this.f8017b = 2;
            if (jVar2.b(bVar, this) != coroutineSingletons) {
                androidx.compose.foundation.interaction.j jVar3 = this.f8020e;
                this.f8016a = null;
                this.f8017b = 3;
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$2$1", f = "Clickable.kt", i = {}, l = {2174}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l.b f8022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f8023c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(l.b bVar, androidx.compose.foundation.interaction.j jVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f8022b = bVar;
            this.f8023c = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f8022b, this.f8023c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8021a;
            if (i10 == 0) {
                ResultKt.n(obj);
                l.c cVar = new l.c(this.f8022b);
                androidx.compose.foundation.interaction.j jVar = this.f8023c;
                this.f8021a = 1;
                if (jVar.b(cVar, this) == coroutineSingletons) {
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
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$1$1", f = "Clickable.kt", i = {}, l = {2071, 2072}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f8025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l.b f8026c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f8027d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(androidx.compose.foundation.interaction.j jVar, l.b bVar, d dVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f8025b = jVar;
            this.f8026c = bVar;
            this.f8027d = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f8025b, this.f8026c, this.f8027d, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
        
            if (r7.b(r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8024a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long jA = c2.a();
                this.f8024a = 1;
                if (kotlinx.coroutines.c1.b(jA, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                this.f8027d.L = this.f8026c;
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            androidx.compose.foundation.interaction.j jVar = this.f8025b;
            l.b bVar = this.f8026c;
            this.f8024a = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((i) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$1$2", f = "Clickable.kt", i = {}, l = {2077}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f8029b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l.b f8030c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(androidx.compose.foundation.interaction.j jVar, l.b bVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f8029b = jVar;
            this.f8030c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f8029b, this.f8030c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8028a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVar = this.f8029b;
                l.b bVar = this.f8030c;
                this.f8028a = 1;
                if (jVar.b(bVar, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$2$1", f = "Clickable.kt", i = {}, l = {2088, 2089}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f8032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l.b f8033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f8034d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(androidx.compose.foundation.interaction.j jVar, l.b bVar, d dVar, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f8032b = jVar;
            this.f8033c = bVar;
            this.f8034d = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f8032b, this.f8033c, this.f8034d, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
        
            if (r7.b(r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8031a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long jA = c2.a();
                this.f8031a = 1;
                if (kotlinx.coroutines.c1.b(jA, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                this.f8034d.F = this.f8033c;
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            androidx.compose.foundation.interaction.j jVar = this.f8032b;
            l.b bVar = this.f8033c;
            this.f8031a = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((k) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$2$2", f = "Clickable.kt", i = {}, l = {2094}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f8036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l.b f8037c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(androidx.compose.foundation.interaction.j jVar, l.b bVar, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f8036b = jVar;
            this.f8037c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f8036b, this.f8037c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8035a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVar = this.f8036b;
                l.b bVar = this.f8037c;
                this.f8035a = 1;
                if (jVar.b(bVar, this) == coroutineSingletons) {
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
            return ((l) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$3$1", f = "Clickable.kt", i = {}, l = {2112, 2113}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class m extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f8039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l.b f8040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f8041d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f8042e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(androidx.compose.foundation.interaction.j jVar, l.b bVar, boolean z10, d dVar, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f8039b = jVar;
            this.f8040c = bVar;
            this.f8041d = z10;
            this.f8042e = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.f8039b, this.f8040c, this.f8041d, this.f8042e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
        
            if (r7.b(r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8038a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long jA = c2.a();
                this.f8038a = 1;
                if (kotlinx.coroutines.c1.b(jA, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                if (this.f8041d) {
                    this.f8042e.L = this.f8040c;
                } else {
                    this.f8042e.F = this.f8040c;
                }
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            androidx.compose.foundation.interaction.j jVar = this.f8039b;
            l.b bVar = this.f8040c;
            this.f8038a = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((m) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$3$2", f = "Clickable.kt", i = {}, l = {2126}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class n extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f8044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l.b f8045c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(androidx.compose.foundation.interaction.j jVar, l.b bVar, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f8044b = jVar;
            this.f8045c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.f8044b, this.f8045c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8043a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVar = this.f8044b;
                l.b bVar = this.f8045c;
                this.f8043a = 1;
                if (jVar.b(bVar, this) == coroutineSingletons) {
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
            return ((n) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$onFocusChange$1$1", f = "Clickable.kt", i = {}, l = {AMapException.f71899s3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class o extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8046a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l.b f8048c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(l.b bVar, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f8048c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new o(this.f8048c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8046a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVar = d.this.f7986s;
                if (jVar != null) {
                    l.a aVar = new l.a(this.f8048c);
                    this.f8046a = 1;
                    if (jVar.b(aVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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
            return ((o) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$onFocusChange$2$1", f = "Clickable.kt", i = {}, l = {AMapException.f71905v3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class p extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8049a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l.b f8051c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(l.b bVar, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f8051c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new p(this.f8051c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8049a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVar = d.this.f7986s;
                if (jVar != null) {
                    l.a aVar = new l.a(this.f8051c);
                    this.f8049a = 1;
                    if (jVar.b(aVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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
            return ((p) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1", f = "Clickable.kt", i = {}, l = {1999}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class q extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8052a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l.b f8054c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(l.b bVar, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f8054c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new q(this.f8054c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8052a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVar = d.this.f7986s;
                if (jVar != null) {
                    l.b bVar = this.f8054c;
                    this.f8052a = 1;
                    if (jVar.b(bVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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
            return ((q) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2", f = "Clickable.kt", i = {}, l = {2011}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class r extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8055a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l.b f8057c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(l.b bVar, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f8057c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new r(this.f8057c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8055a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVar = d.this.f7986s;
                if (jVar != null) {
                    l.c cVar = new l.c(this.f8057c);
                    this.f8055a = 1;
                    if (jVar.b(cVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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
            return ((r) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$1", f = "Clickable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class s extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8058a;

        s(Continuation<? super s> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new s(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8058a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            d.this.Kc();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((s) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$2", f = "Clickable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class t extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8060a;

        t(Continuation<? super t> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new t(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8060a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            d.this.Lc();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((t) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ d(androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z10, boolean z11, String str, androidx.compose.ui.semantics.n nVar, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, e4Var, z10, z11, str, nVar, function0);
    }

    private static final boolean Ec(d dVar) {
        dVar.f7992y.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Gc() {
        return a2.L(this) || c2.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Hc(androidx.compose.ui.input.pointer.f0 f0Var) {
        return (f0Var == null ? l3.c(this) != null : a2.H(this, f0Var)) || c2.b(this);
    }

    private final boolean Ic(s0.f fVar) {
        return a2.I(this, fVar) || c2.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Kc() {
        if (this.G == null) {
            e.a aVar = new e.a();
            androidx.compose.foundation.interaction.j jVar = this.f7986s;
            if (jVar != null) {
                kotlinx.coroutines.k.f(Bb(), null, null, new b(jVar, aVar, null), 3, null);
            }
            this.G = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Lc() {
        e.a aVar = this.G;
        if (aVar != null) {
            e.b bVar = new e.b(aVar);
            androidx.compose.foundation.interaction.j jVar = this.f7986s;
            if (jVar != null) {
                kotlinx.coroutines.k.f(Bb(), null, null, new c(jVar, bVar, null), 3, null);
            }
            this.G = null;
        }
    }

    private static final Unit Rc(androidx.compose.foundation.interaction.j jVar, l.a aVar, Throwable th) {
        jVar.a(aVar);
        return Unit.f107790a;
    }

    private final void Wc() {
        if (k2.f9698j && this.D == null) {
            j3 j3Var = new j3(this);
            gc(j3Var);
            this.D = j3Var;
        }
    }

    private final void Xc() {
        if (this.E != null) {
            return;
        }
        e4 e4Var = this.f7988u ? this.B : this.f7987t;
        if (e4Var != null) {
            if (this.f7986s == null) {
                this.f7986s = androidx.compose.foundation.interaction.i.a();
            }
            this.A.Dc(this.f7986s);
            androidx.compose.foundation.interaction.j jVar = this.f7986s;
            Intrinsics.m(jVar);
            androidx.compose.ui.node.j jVarA = e4Var.a(jVar);
            gc(jVarA);
            this.E = jVarA;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bd(boolean z10) {
        if (z10) {
            Xc();
            return;
        }
        if (this.f7986s != null) {
            androidx.collection.h2<l.b> h2Var = this.H;
            Object[] objArr = h2Var.f5959c;
            long[] jArr = h2Var.f5957a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                kotlinx.coroutines.k.f(Bb(), null, null, new o((l.b) objArr[(i10 << 3) + i12], null), 3, null);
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
            l.b bVar = this.L;
            if (bVar != null) {
                kotlinx.coroutines.k.f(Bb(), null, null, new p(bVar, null), 3, null);
            }
        }
        this.H.P();
        this.L = null;
        Yc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cd(d dVar) {
        w3 w3Var = (w3) androidx.compose.ui.node.i.a(dVar, a4.d());
        if (!(w3Var instanceof e4)) {
            androidx.compose.foundation.internal.g.g(a2.k(w3Var));
        }
        e4 e4Var = dVar.B;
        e4 e4Var2 = (e4) w3Var;
        dVar.B = e4Var2;
        if (e4Var != null && !Intrinsics.g(e4Var2, e4Var)) {
            dVar.dd();
        }
        return Unit.f107790a;
    }

    private final void dd() {
        androidx.compose.ui.node.j jVar = this.E;
        if (jVar == null && this.X) {
            return;
        }
        if (jVar != null) {
            nc(jVar);
        }
        this.E = null;
        Xc();
    }

    private final boolean fd() {
        return this.Q == null;
    }

    public static /* synthetic */ boolean sc(d dVar) {
        Ec(dVar);
        return true;
    }

    public static Unit tc(androidx.compose.foundation.interaction.j jVar, l.a aVar, Throwable th) {
        jVar.a(aVar);
        return Unit.f107790a;
    }

    public void Dc(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
    }

    @qd.m
    public androidx.compose.ui.input.pointer.c1 Fc() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0075 A[RETURN] */
    @Override // androidx.compose.ui.input.key.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G9(@qd.l KeyEvent keyEvent) {
        boolean z10;
        Xc();
        long jA = androidx.compose.ui.input.key.e.a(keyEvent);
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (!this.f7991x || !a2.j(keyEvent)) {
            if (this.f7991x && a2.i(keyEvent)) {
                l.b bVar = (l.b) this.H.e0(jA);
                if (bVar != null) {
                    if (this.f7986s != null) {
                        kotlinx.coroutines.k.f(Bb(), null, null, new r(bVar, null), 3, null);
                    }
                    ad(keyEvent);
                }
                if (bVar != null) {
                    return true;
                }
            }
            return false;
        }
        if (this.H.e(jA)) {
            z10 = false;
        } else {
            l.b bVar2 = new l.b(this.I, defaultConstructorMarker);
            this.H.j0(jA, bVar2);
            if (this.f7986s != null) {
                kotlinx.coroutines.k.f(Bb(), null, null, new q(bVar2, null), 3, null);
            }
            z10 = true;
        }
        if (!Zc(keyEvent) && !z10) {
            return false;
        }
    }

    @Override // androidx.compose.ui.g0.d
    public final boolean Ib() {
        return this.f7993z;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void Jc() {
        androidx.compose.foundation.interaction.j jVar = this.f7986s;
        if (jVar != null) {
            l.b bVar = this.F;
            if (bVar != null) {
                jVar.a(new l.a(bVar));
            }
            l.b bVar2 = this.L;
            if (bVar2 != null) {
                jVar.a(new l.a(bVar2));
            }
            e.a aVar = this.G;
            if (aVar != null) {
                jVar.a(new e.b(aVar));
            }
            androidx.collection.h2<l.b> h2Var = this.H;
            Object[] objArr = h2Var.f5959c;
            long[] jArr = h2Var.f5957a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                jVar.a(new l.a((l.b) objArr[(i10 << 3) + i12]));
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
        this.F = null;
        this.L = null;
        this.M = null;
        this.G = null;
        this.H.P();
    }

    protected final boolean Mc() {
        return this.f7991x;
    }

    protected final long Nc(long j10) {
        long jE5 = androidx.compose.ui.node.k.z(this).a().E5(((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.G())).l());
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jE5 >> 32)) - ((int) (j10 >> 32))) / 2.0f;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jE5 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
    }

    @qd.l
    protected final Function0<Unit> Oc() {
        return this.f7992y;
    }

    @Override // androidx.compose.ui.g0.d
    public final void Pb() {
        X7();
        if (!this.X) {
            Xc();
        }
        if (this.f7991x) {
            gc(this.A);
        }
    }

    @qd.m
    protected final Object Pc(@qd.l androidx.compose.foundation.gestures.v3 v3Var, long j10, @qd.l Continuation<? super Unit> continuation) {
        Object objG;
        androidx.compose.foundation.interaction.j jVar = this.f7986s;
        return (jVar == null || (objG = kotlinx.coroutines.s0.g(new e(v3Var, j10, jVar, this, null), continuation)) != CoroutineSingletons.COROUTINE_SUSPENDED) ? Unit.f107790a : objG;
    }

    @Override // androidx.compose.ui.g0.d
    public final void Qb() {
        Jc();
        if (this.Q == null) {
            this.f7986s = null;
        }
        androidx.compose.ui.node.j jVar = this.E;
        if (jVar != null) {
            nc(jVar);
        }
        this.E = null;
        androidx.compose.ui.node.j jVar2 = this.D;
        if (jVar2 != null) {
            nc(jVar2);
        }
        this.D = null;
    }

    protected final void Qc(boolean z10) {
        final androidx.compose.foundation.interaction.j jVar = this.f7986s;
        if (jVar != null) {
            kotlinx.coroutines.m2 m2Var = this.Y;
            if (m2Var == null || !m2Var.isActive()) {
                l.b bVar = z10 ? this.L : this.F;
                if (bVar != null) {
                    final l.a aVar = new l.a(bVar);
                    kotlinx.coroutines.m2 m2Var2 = (kotlinx.coroutines.m2) Bb().getCoroutineContext().e(kotlinx.coroutines.m2.Z1);
                    kotlinx.coroutines.k.f(Bb(), null, null, new f(jVar, aVar, m2Var2 != null ? m2Var2.A(new Function1() { // from class: androidx.compose.foundation.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            jVar.a(aVar);
                            return Unit.f107790a;
                        }
                    }) : null, null), 3, null);
                }
            } else {
                kotlinx.coroutines.m2 m2Var3 = this.Y;
                if (m2Var3 != null) {
                    m2.a.b(m2Var3, null, 1, null);
                }
            }
            if (z10) {
                this.L = null;
            } else {
                this.F = null;
            }
        }
    }

    protected final void Sc(long j10, boolean z10) {
        androidx.compose.foundation.interaction.j jVar = this.f7986s;
        if (jVar != null) {
            kotlinx.coroutines.m2 m2Var = this.Y;
            if (m2Var == null || !m2Var.isActive()) {
                l.b bVar = z10 ? this.L : this.F;
                if (bVar != null) {
                    kotlinx.coroutines.k.f(Bb(), null, null, new h(bVar, jVar, null), 3, null);
                }
            } else {
                m2.a.b(m2Var, null, 1, null);
                kotlinx.coroutines.k.f(Bb(), null, null, new g(m2Var, j10, jVar, null), 3, null);
            }
            if (z10) {
                this.L = null;
            } else {
                this.F = null;
            }
        }
    }

    protected final void Tc(@qd.l androidx.compose.ui.input.pointer.f0 f0Var) {
        androidx.compose.foundation.interaction.j jVar = this.f7986s;
        if (jVar != null) {
            l.b bVar = new l.b(f0Var.x(), null);
            if (Hc(f0Var)) {
                this.Y = kotlinx.coroutines.k.f(Bb(), null, null, new k(jVar, bVar, this, null), 3, null);
            } else {
                this.F = bVar;
                kotlinx.coroutines.k.f(Bb(), null, null, new l(jVar, bVar, null), 3, null);
            }
        }
    }

    protected final void Uc(@qd.l s0.f fVar) {
        androidx.compose.foundation.interaction.j jVar = this.f7986s;
        if (jVar != null) {
            l.b bVar = new l.b(fVar.c(), null);
            if (Ic(fVar)) {
                this.Y = kotlinx.coroutines.k.f(Bb(), null, null, new i(jVar, bVar, this, null), 3, null);
            } else {
                this.L = bVar;
                kotlinx.coroutines.k.f(Bb(), null, null, new j(jVar, bVar, null), 3, null);
            }
        }
    }

    protected final void Vc(long j10, boolean z10) {
        androidx.compose.foundation.interaction.j jVar = this.f7986s;
        if (jVar != null) {
            l.b bVar = new l.b(j10, null);
            if (k2.f9698j ? Hc(null) : Gc()) {
                this.Y = kotlinx.coroutines.k.f(Bb(), null, null, new m(jVar, bVar, z10, this, null), 3, null);
                return;
            }
            if (z10) {
                this.L = bVar;
            } else {
                this.F = bVar;
            }
            kotlinx.coroutines.k.f(Bb(), null, null, new n(jVar, bVar, null), 3, null);
        }
    }

    @Override // androidx.compose.ui.node.k2
    public final boolean W5() {
        return true;
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        if (this.f7988u) {
            androidx.compose.ui.node.t1.a(this, new Function0() { // from class: androidx.compose.foundation.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return d.cd(this.f7729a);
                }
            });
        }
    }

    protected void Yc() {
    }

    protected abstract boolean Zc(@qd.l KeyEvent keyEvent);

    protected abstract boolean ad(@qd.l KeyEvent keyEvent);

    @qd.m
    protected final Unit ed() {
        androidx.compose.ui.input.pointer.c1 c1Var = this.C;
        if (c1Var == null) {
            return null;
        }
        c1Var.L8();
        return Unit.f107790a;
    }

    public void f7(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        androidx.compose.ui.input.pointer.c1 c1VarFc;
        long jB = androidx.compose.ui.unit.w.b(j10);
        this.I = (((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (jB >> 32))) << 32);
        Xc();
        if (this.f7991x) {
            Wc();
            if (uVar == androidx.compose.ui.input.pointer.u.Main) {
                int iJ = sVar.j();
                androidx.compose.ui.input.pointer.w.f33972b.getClass();
                if (iJ == androidx.compose.ui.input.pointer.w.f33977g) {
                    kotlinx.coroutines.k.f(Bb(), null, null, new s(null), 3, null);
                } else if (iJ == androidx.compose.ui.input.pointer.w.f33978h) {
                    kotlinx.coroutines.k.f(Bb(), null, null, new t(null), 3, null);
                }
            }
        }
        if (this.C == null && (c1VarFc = Fc()) != null) {
            gc(c1VarFc);
            this.C = c1VarFc;
        }
        androidx.compose.ui.input.pointer.c1 c1Var = this.C;
        if (c1Var != null) {
            c1Var.f7(sVar, uVar, j10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void gd(@qd.m androidx.compose.foundation.interaction.j jVar, @qd.m e4 e4Var, boolean z10, boolean z11, @qd.m String str, @qd.m androidx.compose.ui.semantics.n nVar, @qd.l Function0<Unit> function0) {
        boolean z12;
        boolean z13;
        if (Intrinsics.g(this.Q, jVar)) {
            z12 = false;
        } else {
            Jc();
            this.Q = jVar;
            this.f7986s = jVar;
            z12 = true;
        }
        if (!Intrinsics.g(this.f7987t, e4Var)) {
            this.f7987t = e4Var;
            z12 = true;
        }
        if (this.f7988u != z10) {
            this.f7988u = z10;
            if (z10) {
                X7();
            }
            z12 = true;
        }
        if (this.f7991x != z11) {
            if (z11) {
                gc(this.A);
            } else {
                nc(this.A);
                Jc();
            }
            androidx.compose.ui.node.k.z(this).i1();
            this.f7991x = z11;
        }
        if (!Intrinsics.g(this.f7989v, str)) {
            this.f7989v = str;
            androidx.compose.ui.node.k.z(this).i1();
        }
        if (!Intrinsics.g(this.f7990w, nVar)) {
            this.f7990w = nVar;
            androidx.compose.ui.node.k.z(this).i1();
        }
        this.f7992y = function0;
        if (this.X != fd()) {
            boolean zFd = fd();
            this.X = zFd;
            z13 = (zFd || this.E != null) ? z12 : true;
        }
        if (z13) {
            dd();
        }
        this.A.Dc(this.f7986s);
    }

    @Override // androidx.compose.ui.input.key.h
    public final boolean p3(@qd.l KeyEvent keyEvent) {
        return false;
    }

    public void s4() {
        e.a aVar;
        androidx.compose.foundation.interaction.j jVar = this.f7986s;
        if (jVar != null && (aVar = this.G) != null) {
            jVar.a(new e.b(aVar));
        }
        this.G = null;
        androidx.compose.ui.input.pointer.c1 c1Var = this.C;
        if (c1Var != null) {
            c1Var.s4();
        }
    }

    @Override // androidx.compose.ui.node.r2
    @qd.l
    public Object v6() {
        return this.Z;
    }

    public void v8(@qd.l s0.c cVar, @qd.l androidx.compose.ui.input.pointer.u uVar) {
        Xc();
        if (this.f7991x) {
            Wc();
        }
    }

    @Override // androidx.compose.ui.node.k2
    public final void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n nVar = this.f7990w;
        if (nVar != null) {
            Intrinsics.m(nVar);
            androidx.compose.ui.semantics.h0.U1(k0Var, nVar.p());
        }
        androidx.compose.ui.semantics.h0.V0(k0Var, this.f7989v, new Function0() { // from class: androidx.compose.foundation.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                d.sc(this.f7838a);
                return Boolean.TRUE;
            }
        });
        if (this.f7991x) {
            this.A.w0(k0Var);
        } else {
            androidx.compose.ui.semantics.h0.n(k0Var);
        }
        Dc(k0Var);
    }

    private d(androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z10, boolean z11, String str, androidx.compose.ui.semantics.n nVar, Function0<Unit> function0) {
        this.f7986s = jVar;
        this.f7987t = e4Var;
        this.f7988u = z10;
        this.f7989v = str;
        this.f7990w = nVar;
        this.f7991x = z11;
        this.f7992y = function0;
        androidx.compose.ui.focus.d1.f32041b.getClass();
        this.A = new e3(jVar, androidx.compose.ui.focus.d1.f32043d, new C0049d(this), null);
        this.H = androidx.collection.f1.j();
        o0.g.f114490b.getClass();
        this.I = o0.g.f114491c;
        this.Q = this.f7986s;
        this.X = fd();
        this.Z = f7984p0;
    }
}