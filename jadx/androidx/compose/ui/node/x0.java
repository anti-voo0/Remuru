package androidx.compose.ui.node;

import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.l0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LookaheadPassDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002Þ\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\tH\u0082\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013JD\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u000fJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\u000fJ\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\u000fJ\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\u000fJ\u000f\u0010#\u001a\u00020\nH\u0000¢\u0006\u0004\b#\u0010\u000fJ\u000f\u0010$\u001a\u00020\nH\u0000¢\u0006\u0004\b$\u0010\u000fJ\u000f\u0010%\u001a\u00020\nH\u0000¢\u0006\u0004\b%\u0010\u000fJ\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\u000fJ\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0004\b)\u0010*J\u001b\u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+H\u0016¢\u0006\u0004\b.\u0010/J#\u00100\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b0\u0010\rJ\u000f\u00101\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u0010\u000fJ\u000f\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u000fJ\r\u00103\u001a\u00020\n¢\u0006\u0004\b3\u0010\u000fJ\u0017\u00106\u001a\u00020\u00012\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\n2\u0006\u00105\u001a\u000204H\u0000¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020'2\u0006\u00105\u001a\u000204¢\u0006\u0004\b:\u0010;J:\u0010<\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u0019H\u0014¢\u0006\u0004\b<\u0010=J'\u0010>\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020'H\u0016¢\u0006\u0004\bA\u0010*J\u0018\u0010C\u001a\u00020-2\u0006\u0010B\u001a\u00020,H\u0096\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020-2\u0006\u0010E\u001a\u00020-H\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020-2\u0006\u0010E\u001a\u00020-H\u0016¢\u0006\u0004\bH\u0010GJ\u0017\u0010J\u001a\u00020-2\u0006\u0010I\u001a\u00020-H\u0016¢\u0006\u0004\bJ\u0010GJ\u0017\u0010K\u001a\u00020-2\u0006\u0010I\u001a\u00020-H\u0016¢\u0006\u0004\bK\u0010GJ\u0015\u0010M\u001a\u00020\n2\u0006\u0010L\u001a\u00020'¢\u0006\u0004\bM\u0010*J\r\u0010N\u001a\u00020\n¢\u0006\u0004\bN\u0010\u000fJ\r\u0010O\u001a\u00020'¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\nH\u0000¢\u0006\u0004\bQ\u0010\u000fJ\r\u0010R\u001a\u00020\n¢\u0006\u0004\bR\u0010\u000fJ\r\u0010S\u001a\u00020\n¢\u0006\u0004\bS\u0010\u000fJ\r\u0010T\u001a\u00020\n¢\u0006\u0004\bT\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010\\\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R*\u0010c\u001a\u00020-2\u0006\u0010]\u001a\u00020-8\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b^\u0010[\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010k\u001a\u00020d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010XR\"\u0010q\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bn\u0010X\u001a\u0004\bo\u0010P\"\u0004\bp\u0010*R\u0016\u0010s\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010XR\u0018\u0010v\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010y\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010|\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R)\u0010\u007f\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001a\u0010\u0086\u0001\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R \u0010\u008c\u0001\u001a\u00030\u0087\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001e\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R&\u0010\u0093\u0001\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010X\u001a\u0005\b\u0091\u0001\u0010P\"\u0005\b\u0092\u0001\u0010*R'\u0010\u0096\u0001\u001a\u00020'2\u0006\u0010]\u001a\u00020'8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010X\u001a\u0005\b\u0095\u0001\u0010PR\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009c\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010XR.\u0010¡\u0001\u001a\u0005\u0018\u00010\u009d\u00012\t\u0010]\u001a\u0005\u0018\u00010\u009d\u00018\u0016@RX\u0096\u000e¢\u0006\u000f\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0005\bZ\u0010 \u0001R\u0018\u0010£\u0001\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¢\u0001\u0010xR&\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0097\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u0099\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R&\u0010«\u0001\u001a\u00020'8\u0016@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b¨\u0001\u0010X\u001a\u0005\b©\u0001\u0010P\"\u0005\bª\u0001\u0010*R\u001e\u0010\u00ad\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u0099\u0001R\u0017\u0010®\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010XR'\u0010±\u0001\u001a\u00020'2\u0006\u0010]\u001a\u00020'8B@BX\u0082\u000e¢\u0006\u000e\u001a\u0005\b¯\u0001\u0010P\"\u0005\b°\u0001\u0010*R'\u0010´\u0001\u001a\u00020'2\u0006\u0010]\u001a\u00020'8B@BX\u0082\u000e¢\u0006\u000e\u001a\u0005\b²\u0001\u0010P\"\u0005\b³\u0001\u0010*R'\u0010·\u0001\u001a\u00020'2\u0006\u0010]\u001a\u00020'8B@BX\u0082\u000e¢\u0006\u000e\u001a\u0005\bµ\u0001\u0010P\"\u0005\b¶\u0001\u0010*R\u0017\u0010º\u0001\u001a\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\b¸\u0001\u0010¹\u0001R\u0018\u0010¾\u0001\u001a\u00030»\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¼\u0001\u0010½\u0001R+\u0010Ä\u0001\u001a\u00030¿\u00012\u0007\u0010]\u001a\u00030¿\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R\u0016\u0010Æ\u0001\u001a\u00020'8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0001\u0010PR\u0018\u0010Ê\u0001\u001a\u00030Ç\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÈ\u0001\u0010É\u0001R\u0016\u0010Í\u0001\u001a\u0004\u0018\u0001048F¢\u0006\b\u001a\u0006\bË\u0001\u0010Ì\u0001R\u0016\u0010Ï\u0001\u001a\u00020'8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÎ\u0001\u0010PR\u0018\u0010Ñ\u0001\u001a\u00030»\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÐ\u0001\u0010½\u0001R\u0013\u0010Ó\u0001\u001a\u00020'8F¢\u0006\u0007\u001a\u0005\bÒ\u0001\u0010PR\u001e\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000Ô\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÕ\u0001\u0010Ö\u0001R\u0019\u0010Ú\u0001\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bØ\u0001\u0010Ù\u0001R\u0015\u0010Û\u0001\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010`R\u0016\u0010Ý\u0001\u001a\u00020-8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÜ\u0001\u0010`¨\u0006ß\u0001"}, d2 = {"Landroidx/compose/ui/node/x0;", "Landroidx/compose/ui/layout/t2;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/node/b;", "Landroidx/compose/ui/node/h1;", "Landroidx/compose/ui/node/q0;", "layoutNodeLayoutDelegate", "<init>", "(Landroidx/compose/ui/node/q0;)V", "Lkotlin/Function1;", "", "block", "k2", "(Lkotlin/jvm/functions/Function1;)V", "g2", "()V", "Landroidx/compose/ui/node/l0;", "node", "c5", "(Landroidx/compose/ui/node/l0;)V", "Landroidx/compose/ui/unit/r;", "position", "", "zIndex", "Landroidx/compose/ui/graphics/j3;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Landroidx/compose/ui/graphics/layer/c;", "layer", "s4", "(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V", "n4", "j2", "Z3", "l4", "L3", "W3", "b4", "H0", "", "inLookahead", "X3", "(Z)V", "", "Landroidx/compose/ui/layout/a;", "", "O", "()Ljava/util/Map;", "b1", "requestLayout", "q0", "a4", "Landroidx/compose/ui/unit/c;", "constraints", "Z0", "(J)Landroidx/compose/ui/layout/t2;", "r4", "(J)V", "v4", "(J)Z", "C1", "(JFLkotlin/jvm/functions/Function1;)V", "B1", "(JFLandroidx/compose/ui/graphics/layer/c;)V", "newMFR", "Y", "alignmentLine", "L", "(Landroidx/compose/ui/layout/a;)I", "height", "U0", "(I)I", "Y0", "width", "K0", "r0", "forceRequest", "w3", "C3", "g5", "()Z", "q4", "y4", "p4", "e4", "g", "Landroidx/compose/ui/node/q0;", "h", "Z", "relayoutWithoutParentInProgress", "i", "I", "previousPlaceOrder", "value", "j", "e0", "()I", "N4", "(I)V", "placeOrder", "Landroidx/compose/ui/node/l0$g;", "k", "Landroidx/compose/ui/node/l0$g;", "m3", "()Landroidx/compose/ui/node/l0$g;", "L4", "(Landroidx/compose/ui/node/l0$g;)V", "measuredByParent", "l", "duringAlignmentLinesQuery", "m", "v3", "Z4", "placedOnce", "n", "measuredOnce", "o", "Landroidx/compose/ui/unit/c;", "lookaheadConstraints", "p", "J", "lastPosition", "q", "F", "lastZIndex", "r", "Lkotlin/jvm/functions/Function1;", "lastLayerBlock", "s", "Landroidx/compose/ui/graphics/layer/c;", "lastExplicitLayer", "Landroidx/compose/ui/node/x0$a;", "t", "Landroidx/compose/ui/node/x0$a;", "_placedState", "Landroidx/compose/ui/node/a;", "u", "Landroidx/compose/ui/node/a;", "w", "()Landroidx/compose/ui/node/a;", "alignmentLines", "Landroidx/compose/runtime/collection/d;", "v", "Landroidx/compose/runtime/collection/d;", "_childDelegates", "q2", "C4", "childDelegatesDirty", "x", "A2", "layingOutChildren", "Lkotlin/Function0;", "y", "Lkotlin/jvm/functions/Function0;", "layoutChildrenBlock", "z", "parentDataDirty", "", "A", "Ljava/lang/Object;", "()Ljava/lang/Object;", "parentData", "B", "performMeasureConstraints", "C", "u3", "()Lkotlin/jvm/functions/Function0;", "performMeasureBlock", "D", "M0", "b5", "isPlacedUnderMotionFrameOfReference", "E", "layoutModifierBlock", "onNodePlacedCalled", "k3", "J4", "measurePending", "F2", "E4", "layoutPending", "L2", "F4", "layoutPendingForAlignment", "C5", "()Landroidx/compose/ui/node/l0;", "layoutNode", "Landroidx/compose/ui/node/m1;", "p3", "()Landroidx/compose/ui/node/m1;", "outerCoordinator", "Landroidx/compose/ui/node/l0$e;", "b3", "()Landroidx/compose/ui/node/l0$e;", "G4", "(Landroidx/compose/ui/node/l0$e;)V", "layoutState", "y2", "detachedFromParentLookaheadPlacement", "Landroidx/compose/ui/node/b1;", "g3", "()Landroidx/compose/ui/node/b1;", "measurePassDelegate", "z2", "()Landroidx/compose/ui/unit/c;", "lastConstraints", "H3", "isPlaced", "P0", "innerCoordinator", "n3", "needsToBePlacedInApproach", "", "l2", "()Ljava/util/List;", "childDelegates", "y0", "()Landroidx/compose/ui/node/b;", "parentAlignmentLinesOwner", "measuredWidth", "t0", "measuredHeight", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLookaheadPassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegateKt\n+ 4 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,874:1\n212#1:908\n212#1:918\n212#1:992\n1085#2,2:875\n391#3:877\n392#3,6:884\n398#3,2:893\n216#4:878\n213#4:895\n213#4:909\n213#4:919\n213#4:928\n213#4:937\n213#4:993\n213#4:1002\n213#4:1011\n436#5,5:879\n441#5,3:890\n424#5,8:896\n424#5,8:910\n424#5,8:920\n424#5,8:929\n424#5,8:938\n424#5,8:994\n424#5,8:1003\n424#5,8:1012\n87#6:904\n138#6,2:905\n88#6:907\n120#6:950\n138#6,2:951\n121#6:953\n105#6:981\n138#6,2:982\n106#6:984\n57#7,4:946\n103#7,4:956\n57#7,4:962\n103#7,4:977\n57#7,4:988\n57#7,4:1020\n1591#8,2:954\n1593#8,3:972\n1591#8,2:975\n1593#8,3:985\n30#9:960\n30#9:966\n80#10:961\n80#10:967\n85#10:969\n90#10:971\n54#11:968\n59#11:970\n*S KotlinDebug\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate\n*L\n281#1:908\n320#1:918\n760#1:992\n161#1:875,2\n201#1:877\n201#1:884,6\n201#1:893,2\n201#1:878\n212#1:895\n281#1:909\n320#1:919\n347#1:928\n371#1:937\n760#1:993\n793#1:1002\n828#1:1011\n201#1:879,5\n201#1:890,3\n212#1:896,8\n281#1:910,8\n320#1:920,8\n347#1:929,8\n371#1:938,8\n760#1:994,8\n793#1:1003,8\n828#1:1012,8\n259#1:904\n259#1:905,2\n259#1:907\n450#1:950\n450#1:951,2\n450#1:953\n589#1:981\n589#1:982,2\n589#1:984\n411#1:946,4\n467#1:956,4\n488#1:962,4\n565#1:977,4\n741#1:988,4\n847#1:1020,4\n466#1:954,2\n466#1:972,3\n560#1:975,2\n560#1:985,3\n485#1:960\n493#1:966\n485#1:961\n493#1:967\n495#1:969\n496#1:971\n495#1:968\n496#1:970\n*E\n"})
public final class x0 extends androidx.compose.ui.layout.t2 implements androidx.compose.ui.layout.e1, androidx.compose.ui.node.b, h1 {
    public static final int G = 8;

    @qd.m
    private Object A;
    private long B;

    @qd.l
    private final Function0<Unit> C;
    private boolean D;

    @qd.l
    private final Function0<Unit> E;
    private boolean F;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final q0 f34866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f34867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f34868i = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f34869j = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private l0.g f34870k = l0.g.NotUsed;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f34871l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f34872m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f34873n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.c f34874o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f34875p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f34876q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private Function1<? super j3, Unit> f34877r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.layer.c f34878s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private a f34879t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.a f34880u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<x0> f34881v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f34882w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f34883x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f34884y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f34885z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/node/x0$a;", "", "<init>", "(Ljava/lang/String;I)V", "IsPlacedInLookahead", "IsPlacedInApproach", "IsNotPlaced", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a IsPlacedInLookahead = new a("IsPlacedInLookahead", 0);
        public static final a IsPlacedInApproach = new a("IsPlacedInApproach", 1);
        public static final a IsNotPlaced = new a("IsNotPlaced", 2);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{IsPlacedInLookahead, IsPlacedInApproach, IsNotPlaced};
        }

        @qd.l
        public static EnumEntries<a> b() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f34887b;

        static {
            int[] iArr = new int[l0.e.values().length];
            try {
                iArr[l0.e.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l0.e.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l0.e.LayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l0.e.LookaheadLayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f34886a = iArr;
            int[] iArr2 = new int[l0.g.values().length];
            try {
                iArr2[l0.g.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[l0.g.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f34887b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nLookaheadPassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate$layoutChildrenBlock$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,874:1\n35#2,5:875\n35#2,5:880\n*S KotlinDebug\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate$layoutChildrenBlock$1\n*L\n220#1:875,5\n226#1:880,5\n*E\n"})
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/b;", "child", "", "d", "(Landroidx/compose/ui/node/b;)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function1<androidx.compose.ui.node.b, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f34889b = new a(1);

            a() {
                super(1);
            }

            public final void d(androidx.compose.ui.node.b bVar) {
                bVar.w().y(false);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.node.b bVar) {
                d(bVar);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/b;", "child", "", "d", "(Landroidx/compose/ui/node/b;)V"}, k = 3, mv = {2, 1, 0})
        static final class b extends Lambda implements Function1<androidx.compose.ui.node.b, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final b f34890b = new b(1);

            b() {
                super(1);
            }

            public final void d(androidx.compose.ui.node.b bVar) {
                bVar.w().v(bVar.w().o());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.node.b bVar) {
                d(bVar);
                return Unit.f107790a;
            }
        }

        c() {
            super(0);
        }

        public final void d() {
            x0.this.j2();
            x0.this.b1(a.f34889b);
            v0 v0VarG6 = x0.this.P0().g6();
            if (v0VarG6 != null) {
                boolean zN3 = v0VarG6.n3();
                List<l0> listW = x0.R1(x0.this).W();
                int size = listW.size();
                for (int i10 = 0; i10 < size; i10++) {
                    v0 v0VarG62 = listW.get(i10).H0().g6();
                    if (v0VarG62 != null) {
                        v0VarG62.L3(zN3);
                    }
                }
            }
            v0 v0VarG63 = x0.this.P0().g6();
            Intrinsics.m(v0VarG63);
            v0VarG63.z2().y();
            if (x0.this.P0().g6() != null) {
                List<l0> listW2 = x0.R1(x0.this).W();
                int size2 = listW2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    v0 v0VarG64 = listW2.get(i11).H0().g6();
                    if (v0VarG64 != null) {
                        v0VarG64.L3(false);
                    }
                }
            }
            x0.this.g2();
            x0.this.b1(b.f34890b);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nLookaheadPassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadPassDelegate.kt\nandroidx/compose/ui/node/LookaheadPassDelegate$layoutModifierBlock$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,874:1\n1#2:875\n*E\n"})
    static final class d extends Lambda implements Function0<Unit> {
        d() {
            super(0);
        }

        public final void d() {
            v0 v0VarG6;
            t2.a aVarF2 = null;
            if (r0.a(x0.R1(x0.this)) || x0.this.f34866g.h()) {
                m1 m1VarY6 = x0.V1(x0.this).y6();
                if (m1VarY6 != null) {
                    aVarF2 = m1VarY6.F2();
                }
            } else {
                m1 m1VarY62 = x0.V1(x0.this).y6();
                if (m1VarY62 != null && (v0VarG6 = m1VarY62.g6()) != null) {
                    aVarF2 = v0VarG6.F2();
                }
            }
            if (aVarF2 == null) {
                aVarF2 = p0.c(x0.R1(x0.this)).k0();
            }
            x0 x0Var = x0.this;
            v0 v0VarG62 = x0.V1(x0Var).g6();
            Intrinsics.m(v0VarG62);
            t2.a.T(aVarF2, v0VarG62, x0Var.f34875p, 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function0<Unit> {
        e() {
            super(0);
        }

        public final void d() {
            v0 v0VarG6 = x0.V1(x0.this).g6();
            Intrinsics.m(v0VarG6);
            v0VarG6.Z0(x0.this.B);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LookaheadPassDelegate.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/b;", "it", "", "d", "(Landroidx/compose/ui/node/b;)V"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function1<androidx.compose.ui.node.b, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f34893b = new f(1);

        f() {
            super(1);
        }

        public final void d(androidx.compose.ui.node.b bVar) {
            bVar.w().z(false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.node.b bVar) {
            d(bVar);
            return Unit.f107790a;
        }
    }

    public x0(@qd.l q0 q0Var) {
        this.f34866g = q0Var;
        androidx.compose.ui.unit.r.f37255b.getClass();
        this.f34875p = androidx.compose.ui.unit.r.f37256c;
        this.f34879t = a.IsNotPlaced;
        this.f34880u = new t0(this, null);
        this.f34881v = new androidx.compose.runtime.collection.d<>(new x0[16], 0);
        this.f34882w = true;
        this.f34884y = new c();
        this.f34885z = true;
        this.A = q0Var.v().i();
        this.B = androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null);
        this.C = new e();
        this.E = new d();
    }

    private final l0 C5() {
        return this.f34866g.l();
    }

    private final void E4(boolean z10) {
        this.f34866g.U(z10);
    }

    private final boolean F2() {
        return this.f34866g.r();
    }

    private final void F4(boolean z10) {
        this.f34866g.V(z10);
    }

    private final void G4(l0.e eVar) {
        this.f34866g.R(eVar);
    }

    private final void J4(boolean z10) {
        this.f34866g.W(z10);
    }

    private final boolean L2() {
        return this.f34866g.s();
    }

    public static final l0 R1(x0 x0Var) {
        return x0Var.f34866g.l();
    }

    public static final m1 V1(x0 x0Var) {
        return x0Var.f34866g.z();
    }

    private final void Z3() {
        a aVar = this.f34879t;
        if (this.f34866g.h()) {
            this.f34879t = a.IsPlacedInApproach;
        } else {
            this.f34879t = a.IsPlacedInLookahead;
        }
        if (aVar != a.IsPlacedInLookahead && this.f34866g.t()) {
            l0.V1(this.f34866g.l(), true, false, false, 6, null);
        }
        androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34866g.l().T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var = (l0) objArr[i10];
            x0 x0VarS0 = l0Var.s0();
            if (x0VarS0 == null) {
                throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
            }
            if (x0VarS0.f34869j != Integer.MAX_VALUE) {
                x0VarS0.Z3();
                l0Var.a2(l0Var);
            }
        }
    }

    private final l0.e b3() {
        return this.f34866g.n();
    }

    private final void c5(l0 l0Var) {
        l0.g gVar;
        l0 l0VarL0 = l0Var.L0();
        if (l0VarL0 == null) {
            this.f34870k = l0.g.NotUsed;
            return;
        }
        if (!(this.f34870k == l0.g.NotUsed || l0Var.S())) {
            u0.a.i("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        }
        int i10 = b.f34886a[l0VarL0.p0().ordinal()];
        if (i10 == 1 || i10 == 2) {
            gVar = l0.g.InMeasureBlock;
        } else {
            if (i10 != 3 && i10 != 4) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + l0VarL0.p0());
            }
            gVar = l0.g.InLayoutBlock;
        }
        this.f34870k = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g2() {
        androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34866g.l().T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            x0 x0VarU = ((l0) objArr[i10]).n0().u();
            Intrinsics.m(x0VarU);
            int i11 = x0VarU.f34868i;
            int i12 = x0VarU.f34869j;
            if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                x0VarU.X3(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j2() {
        this.f34866g.X(0);
        androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34866g.l().T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            x0 x0VarU = ((l0) objArr[i10]).n0().u();
            Intrinsics.m(x0VarU);
            x0VarU.f34868i = x0VarU.f34869j;
            x0VarU.f34869j = Integer.MAX_VALUE;
            if (x0VarU.f34870k == l0.g.InLayoutBlock) {
                x0VarU.f34870k = l0.g.NotUsed;
            }
        }
    }

    private final void k2(Function1<? super x0, Unit> function1) {
        androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34866g.l().T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            x0 x0VarU = ((l0) objArr[i10]).n0().u();
            Intrinsics.m(x0VarU);
            function1.invoke(x0VarU);
        }
    }

    private final boolean k3() {
        return this.f34866g.t();
    }

    private final void l4() {
        androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34866g.l().T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var = (l0) objArr[i10];
            if (l0Var.r0() && l0Var.B0() == l0.g.InMeasureBlock) {
                x0 x0VarU = l0Var.n0().u();
                Intrinsics.m(x0VarU);
                androidx.compose.ui.unit.c cVarK = l0Var.n0().k();
                Intrinsics.m(cVarK);
                if (x0VarU.v4(cVarK.x())) {
                    l0.V1(this.f34866g.l(), false, false, false, 7, null);
                }
            }
        }
    }

    private final void n4() {
        l0.V1(this.f34866g.l(), false, false, false, 7, null);
        l0 l0VarL0 = this.f34866g.l().L0();
        if (l0VarL0 == null || this.f34866g.l().m0() != l0.g.NotUsed) {
            return;
        }
        l0 l0VarL = this.f34866g.l();
        int i10 = b.f34886a[l0VarL0.p0().ordinal()];
        l0VarL.l2(i10 != 2 ? i10 != 3 ? l0VarL0.m0() : l0.g.InLayoutBlock : l0.g.InMeasureBlock);
    }

    private final m1 p3() {
        return this.f34866g.z();
    }

    private final void s4(long j10, float f10, Function1<? super j3, Unit> function1, androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
        l0 l0VarL = this.f34866g.l();
        try {
            l0 l0VarL0 = this.f34866g.l().L0();
            l0.e eVarP0 = l0VarL0 != null ? l0VarL0.p0() : null;
            l0.e eVar = l0.e.LookaheadLayingOut;
            if (eVarP0 == eVar) {
                this.f34866g.Q(false);
            }
            if (this.f34866g.l().c0()) {
                u0.a.g("place is called on a deactivated node");
            }
            G4(eVar);
            this.f34872m = true;
            this.F = false;
            if (!androidx.compose.ui.unit.r.k(j10, this.f34875p)) {
                if (this.f34866g.p() || this.f34866g.q()) {
                    E4(true);
                }
                a4();
            }
            z1 z1VarC = p0.c(this.f34866g.l());
            this.f34875p = j10;
            if (this.f34866g.r() || !H3()) {
                this.f34866g.S(false);
                this.f34880u.w(false);
                b2 b2VarB = z1VarC.B();
                b2VarB.f34526a.m(this.f34866g.l(), b2VarB.f34532g, this.E);
            } else {
                v0 v0VarG6 = this.f34866g.z().g6();
                Intrinsics.m(v0VarG6);
                v0VarG6.v4(j10);
                q4();
            }
            this.f34876q = f10;
            this.f34877r = function1;
            this.f34878s = cVar;
            G4(l0.e.Idle);
            Unit unit = Unit.f107790a;
        } catch (Throwable th) {
            l0VarL.d2(th);
            throw null;
        }
    }

    private final boolean y2() {
        return this.f34866g.h();
    }

    public final boolean A2() {
        return this.f34883x;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.t2
    public void B1(long j10, float f10, @qd.l androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
        s4(j10, f10, null, cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.t2
    public void C1(long j10, float f10, @qd.m Function1<? super j3, Unit> function1) throws Throwable {
        s4(j10, f10, function1, null);
    }

    public final void C3() {
        this.f34885z = true;
    }

    public final void C4(boolean z10) {
        this.f34882w = z10;
    }

    @Override // androidx.compose.ui.node.b
    public void H0() {
        this.f34883x = true;
        this.f34880u.s();
        if (this.f34866g.r()) {
            l4();
        }
        v0 v0VarG6 = P0().g6();
        Intrinsics.m(v0VarG6);
        if (this.f34866g.s() || (!this.f34871l && !v0VarG6.n3() && this.f34866g.r())) {
            E4(false);
            l0.e eVarN = this.f34866g.n();
            G4(l0.e.LookaheadLayingOut);
            this.f34866g.T(false);
            b2 b2VarB = p0.c(this.f34866g.l()).B();
            l0 l0VarL = this.f34866g.l();
            Function0<Unit> function0 = this.f34884y;
            b2VarB.f34526a.m(l0VarL, b2VarB.f34533h, function0);
            G4(eVarN);
            if (this.f34866g.q() && v0VarG6.n3()) {
                requestLayout();
            }
            F4(false);
        }
        if (this.f34880u.o()) {
            this.f34880u.v(true);
        }
        if (this.f34880u.g() && this.f34880u.l()) {
            this.f34880u.r();
        }
        this.f34883x = false;
    }

    public final boolean H3() {
        return this.f34879t != a.IsNotPlaced;
    }

    @Override // androidx.compose.ui.layout.a0
    public int K0(int i10) {
        n4();
        v0 v0VarG6 = this.f34866g.z().g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.K0(i10);
    }

    @Override // androidx.compose.ui.layout.j1
    public int L(@qd.l androidx.compose.ui.layout.a aVar) {
        l0 l0VarL0 = this.f34866g.l().L0();
        if ((l0VarL0 != null ? l0VarL0.p0() : null) == l0.e.LookaheadMeasuring) {
            this.f34880u.z(true);
        } else {
            l0 l0VarL02 = this.f34866g.l().L0();
            if ((l0VarL02 != null ? l0VarL02.p0() : null) == l0.e.LookaheadLayingOut) {
                this.f34880u.y(true);
            }
        }
        this.f34871l = true;
        v0 v0VarG6 = this.f34866g.z().g6();
        Intrinsics.m(v0VarG6);
        int iL = v0VarG6.L(aVar);
        this.f34871l = false;
        return iL;
    }

    public final void L3() {
        E4(true);
        F4(true);
    }

    public final void L4(@qd.l l0.g gVar) {
        this.f34870k = gVar;
    }

    @Override // androidx.compose.ui.node.h1
    public boolean M0() {
        return this.D;
    }

    public void N4(int i10) {
        this.f34869j = i10;
    }

    @Override // androidx.compose.ui.node.b
    @qd.l
    public Map<androidx.compose.ui.layout.a, Integer> O() {
        if (!this.f34871l) {
            if (this.f34866g.n() == l0.e.LookaheadMeasuring) {
                this.f34880u.x(true);
                if (this.f34880u.g()) {
                    this.f34866g.E();
                }
            } else {
                this.f34880u.w(true);
            }
        }
        v0 v0VarG6 = P0().g6();
        if (v0VarG6 != null) {
            v0VarG6.L3(true);
        }
        H0();
        v0 v0VarG62 = P0().g6();
        if (v0VarG62 != null) {
            v0VarG62.L3(false);
        }
        return this.f34880u.h();
    }

    @Override // androidx.compose.ui.node.b
    @qd.l
    public m1 P0() {
        return this.f34866g.l().i0();
    }

    @Override // androidx.compose.ui.layout.a0
    public int U0(int i10) {
        n4();
        v0 v0VarG6 = this.f34866g.z().g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.U0(i10);
    }

    public final void W3() {
        J4(true);
    }

    public final void X3(boolean z10) {
        if (z10 && n3()) {
            return;
        }
        if (z10 || n3()) {
            this.f34879t = a.IsNotPlaced;
            androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34866g.l().T0();
            Object[] objArr = dVarT0.f29587a;
            int iJ = dVarT0.J();
            for (int i10 = 0; i10 < iJ; i10++) {
                x0 x0VarU = ((l0) objArr[i10]).n0().u();
                Intrinsics.m(x0VarU);
                x0VarU.X3(true);
            }
        }
    }

    @Override // androidx.compose.ui.node.h1
    public void Y(boolean z10) {
        v0 v0VarG6;
        v0 v0VarG62 = this.f34866g.z().g6();
        if (!Boolean.valueOf(z10).equals(v0VarG62 != null ? Boolean.valueOf(v0VarG62.M0()) : null) && (v0VarG6 = this.f34866g.z().g6()) != null) {
            v0VarG6.H3(z10);
        }
        this.D = z10;
    }

    @Override // androidx.compose.ui.layout.a0
    public int Y0(int i10) {
        n4();
        v0 v0VarG6 = this.f34866g.z().g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.Y0(i10);
    }

    @Override // androidx.compose.ui.layout.t2, androidx.compose.ui.layout.j1
    public int Z() {
        v0 v0VarG6 = this.f34866g.z().g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    @Override // androidx.compose.ui.layout.e1
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public androidx.compose.ui.layout.t2 Z0(long j10) {
        l0 l0VarL0 = this.f34866g.l().L0();
        if ((l0VarL0 != null ? l0VarL0.p0() : null) == l0.e.LookaheadMeasuring) {
            this.f34866g.P(false);
        } else {
            l0 l0VarL02 = this.f34866g.l().L0();
            if ((l0VarL02 != null ? l0VarL02.p0() : null) == l0.e.LookaheadLayingOut) {
            }
        }
        c5(this.f34866g.l());
        if (this.f34866g.l().m0() == l0.g.NotUsed) {
            this.f34866g.l().D();
        }
        v4(j10);
        return this;
    }

    public final void Z4(boolean z10) {
        this.f34872m = z10;
    }

    public final void a4() {
        if (this.f34866g.d() > 0) {
            androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34866g.l().T0();
            Object[] objArr = dVarT0.f29587a;
            int iJ = dVarT0.J();
            for (int i10 = 0; i10 < iJ; i10++) {
                l0 l0Var = (l0) objArr[i10];
                q0 q0VarN0 = l0Var.n0();
                if ((q0VarN0.q() || q0VarN0.p()) && !q0VarN0.r()) {
                    l0.T1(l0Var, false, 1, null);
                }
                x0 x0VarU = q0VarN0.u();
                if (x0VarU != null) {
                    x0VarU.a4();
                }
            }
        }
    }

    @Override // androidx.compose.ui.node.b
    public void b1(@qd.l Function1<? super androidx.compose.ui.node.b, Unit> function1) {
        androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34866g.l().T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            androidx.compose.ui.node.b bVarO = ((l0) objArr[i10]).n0().o();
            Intrinsics.m(bVarO);
            function1.invoke(bVarO);
        }
    }

    public final void b4() {
        if (this.f34879t != a.IsNotPlaced || r0.a(this.f34866g.l())) {
            return;
        }
        this.f34866g.Q(true);
    }

    public void b5(boolean z10) {
        this.D = z10;
    }

    @Override // androidx.compose.ui.node.b
    public int e0() {
        return this.f34869j;
    }

    public final void e4() {
        this.f34879t = a.IsPlacedInLookahead;
    }

    @qd.l
    public final b1 g3() {
        return this.f34866g.v();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g5() {
        if (this.A == null) {
            v0 v0VarG6 = this.f34866g.z().g6();
            Intrinsics.m(v0VarG6);
            if (v0VarG6.i() != null) {
                if (this.f34885z) {
                    this.f34885z = false;
                    v0 v0VarG62 = this.f34866g.z().g6();
                    Intrinsics.m(v0VarG62);
                    this.A = v0VarG62.i();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.layout.j1, androidx.compose.ui.layout.a0
    @qd.m
    public Object i() {
        return this.A;
    }

    @qd.l
    public final List<x0> l2() {
        this.f34866g.l().W();
        if (!this.f34882w) {
            return this.f34881v.i();
        }
        l0 l0VarL = this.f34866g.l();
        androidx.compose.runtime.collection.d<x0> dVar = this.f34881v;
        androidx.compose.runtime.collection.d<l0> dVarT0 = l0VarL.T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var = (l0) objArr[i10];
            if (dVar.J() <= i10) {
                x0 x0VarU = l0Var.n0().u();
                Intrinsics.m(x0VarU);
                dVar.add(x0VarU);
            } else {
                x0 x0VarU2 = l0Var.n0().u();
                Intrinsics.m(x0VarU2);
                dVar.set(i10, x0VarU2);
            }
        }
        dVar.i0(l0VarL.W().size(), dVar.J());
        this.f34882w = false;
        return this.f34881v.i();
    }

    @qd.l
    public final l0.g m3() {
        return this.f34870k;
    }

    public final boolean n3() {
        return r0.a(this.f34866g.l()) || this.f34866g.h();
    }

    public final void p4() {
        this.f34869j = Integer.MAX_VALUE;
        this.f34868i = Integer.MAX_VALUE;
        this.f34879t = a.IsNotPlaced;
    }

    @Override // androidx.compose.ui.node.b
    public void q0() {
        l0.V1(this.f34866g.l(), false, false, false, 7, null);
    }

    public final boolean q2() {
        return this.f34882w;
    }

    public final void q4() {
        this.F = true;
        l0 l0VarL0 = this.f34866g.l().L0();
        if ((this.f34879t != a.IsPlacedInLookahead && !this.f34866g.h()) || (this.f34879t != a.IsPlacedInApproach && this.f34866g.h())) {
            Z3();
            if (this.f34867h && l0VarL0 != null) {
                l0.T1(l0VarL0, false, 1, null);
            }
        }
        if (l0VarL0 == null) {
            this.f34869j = 0;
        } else if (!this.f34867h && (l0VarL0.p0() == l0.e.LayingOut || l0VarL0.p0() == l0.e.LookaheadLayingOut)) {
            if (!(this.f34869j == Integer.MAX_VALUE)) {
                u0.a.i("Place was called on a node which was placed already");
            }
            this.f34869j = l0VarL0.n0().x();
            q0 q0VarN0 = l0VarL0.n0();
            q0VarN0.X(q0VarN0.x() + 1);
        }
        H0();
    }

    @Override // androidx.compose.ui.layout.a0
    public int r0(int i10) {
        n4();
        v0 v0VarG6 = this.f34866g.z().g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.r0(i10);
    }

    public final void r4(long j10) {
        G4(l0.e.LookaheadMeasuring);
        J4(false);
        this.B = j10;
        b2 b2VarB = p0.c(this.f34866g.l()).B();
        l0 l0VarL = this.f34866g.l();
        Function0<Unit> function0 = this.C;
        b2VarB.f34526a.m(l0VarL, b2VarB.f34527b, function0);
        L3();
        if (r0.a(this.f34866g.l())) {
            this.f34866g.v().b4();
        } else {
            this.f34866g.v().e4();
        }
        G4(l0.e.Idle);
    }

    @Override // androidx.compose.ui.node.b
    public void requestLayout() {
        l0.T1(this.f34866g.l(), false, 1, null);
    }

    @Override // androidx.compose.ui.layout.t2, androidx.compose.ui.layout.j1
    public int t0() {
        v0 v0VarG6 = this.f34866g.z().g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.t0();
    }

    @qd.l
    public final Function0<Unit> u3() {
        return this.C;
    }

    public final boolean v3() {
        return this.f34872m;
    }

    public final boolean v4(long j10) throws Throwable {
        long jU1;
        l0 l0VarL = this.f34866g.l();
        try {
            if (this.f34866g.l().c0()) {
                u0.a.g("measure is called on a deactivated node");
            }
            l0 l0VarL0 = this.f34866g.l().L0();
            this.f34866g.l().f2(this.f34866g.l().S() || (l0VarL0 != null && l0VarL0.S()));
            if (!this.f34866g.l().r0()) {
                androidx.compose.ui.unit.c cVar = this.f34874o;
                if (cVar == null ? false : androidx.compose.ui.unit.c.g(cVar.x(), j10)) {
                    z1 z1VarK0 = this.f34866g.l().K0();
                    if (z1VarK0 != null) {
                        z1VarK0.l0(this.f34866g.l(), true);
                    }
                    this.f34866g.l().c2();
                    return false;
                }
            }
            this.f34874o = androidx.compose.ui.unit.c.a(j10);
            J1(j10);
            this.f34880u.x(false);
            b1(f.f34893b);
            if (this.f34873n) {
                jU1 = u1();
            } else {
                long j11 = Integer.MIN_VALUE;
                jU1 = (j11 & 4294967295L) | (j11 << 32);
            }
            this.f34873n = true;
            v0 v0VarG6 = this.f34866g.z().g6();
            if (!(v0VarG6 != null)) {
                u0.a.i("Lookahead result from lookaheadRemeasure cannot be null");
            }
            this.f34866g.J(j10);
            H1((((long) v0VarG6.t1()) & 4294967295L) | (((long) v0VarG6.w1()) << 32));
            return (((int) (jU1 >> 32)) == v0VarG6.w1() && ((int) (jU1 & 4294967295L)) == v0VarG6.t1()) ? false : true;
        } catch (Throwable th) {
            l0VarL.d2(th);
            throw null;
        }
    }

    @Override // androidx.compose.ui.node.b
    @qd.l
    public androidx.compose.ui.node.a w() {
        return this.f34880u;
    }

    public final void w3(boolean z10) {
        l0 l0Var;
        l0 l0VarL0 = this.f34866g.l().L0();
        l0.g gVarM0 = this.f34866g.l().m0();
        if (l0VarL0 == null || gVarM0 == l0.g.NotUsed) {
            return;
        }
        do {
            l0Var = l0VarL0;
            if (l0Var.m0() != gVarM0) {
                break;
            } else {
                l0VarL0 = l0Var.L0();
            }
        } while (l0VarL0 != null);
        int i10 = b.f34887b[gVarM0.ordinal()];
        if (i10 == 1) {
            if (l0Var.t0() != null) {
                l0.V1(l0Var, z10, false, false, 6, null);
                return;
            } else {
                l0.Z1(l0Var, z10, false, false, 6, null);
                return;
            }
        }
        if (i10 != 2) {
            throw new IllegalStateException("Intrinsics isn't used by the parent");
        }
        if (l0Var.t0() != null) {
            l0Var.S1(z10);
        } else {
            l0Var.W1(z10);
        }
    }

    @Override // androidx.compose.ui.node.b
    @qd.m
    public androidx.compose.ui.node.b y0() {
        q0 q0VarN0;
        l0 l0VarL0 = this.f34866g.l().L0();
        if (l0VarL0 == null || (q0VarN0 = l0VarL0.n0()) == null) {
            return null;
        }
        return q0VarN0.o();
    }

    public final void y4() {
        x0 x0Var;
        l0 l0VarL0;
        try {
            this.f34867h = true;
            if (!this.f34872m) {
                u0.a.i("replace() called on item that was not placed");
            }
            this.F = false;
            boolean zH3 = H3();
            x0Var = this;
            try {
                x0Var.s4(this.f34875p, 0.0f, this.f34877r, this.f34878s);
                if (zH3 && !x0Var.F && (l0VarL0 = x0Var.f34866g.l().L0()) != null) {
                    l0.T1(l0VarL0, false, 1, null);
                }
                x0Var.f34867h = false;
            } catch (Throwable th) {
                th = th;
                x0Var.f34867h = false;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            x0Var = this;
        }
    }

    @qd.m
    public final androidx.compose.ui.unit.c z2() {
        return this.f34874o;
    }
}