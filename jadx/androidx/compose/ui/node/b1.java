package androidx.compose.ui.node;

import android.os.Trace;
import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.unit.r;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MeasurePassDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\n\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ$\u0010\u0011\u001a\u00020\t2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\u000fH\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JD\u0010 \u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0019\u0010\u001d\u001a\u0015\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f¢\u0006\u0002\b\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!JD\u0010\"\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0019\u0010\u001d\u001a\u0015\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f¢\u0006\u0002\b\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\u000bJ\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\u000bJ\u000f\u0010%\u001a\u00020\tH\u0000¢\u0006\u0004\b%\u0010\u000bJ\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010\u000bJ\u000f\u0010'\u001a\u00020\tH\u0000¢\u0006\u0004\b'\u0010\u000bJ\u0018\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020(H\u0080\b¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020.2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b/\u00100J\u0018\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0096\u0002¢\u0006\u0004\b4\u00105J:\u00106\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0019\u0010\u001d\u001a\u0015\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f¢\u0006\u0002\b\u001cH\u0014¢\u0006\u0004\b6\u00107J'\u00108\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u00020.H\u0016¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\t¢\u0006\u0004\b=\u0010\u000bJ\u0017\u0010?\u001a\u0002032\u0006\u0010>\u001a\u000203H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u0002032\u0006\u0010>\u001a\u000203H\u0016¢\u0006\u0004\bA\u0010@J\u0017\u0010C\u001a\u0002032\u0006\u0010B\u001a\u000203H\u0016¢\u0006\u0004\bC\u0010@J\u0017\u0010D\u001a\u0002032\u0006\u0010B\u001a\u000203H\u0016¢\u0006\u0004\bD\u0010@J\r\u0010E\u001a\u00020\t¢\u0006\u0004\bE\u0010\u000bJ\r\u0010F\u001a\u00020.¢\u0006\u0004\bF\u0010GJ\u001b\u0010I\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002030HH\u0016¢\u0006\u0004\bI\u0010JJ#\u0010K\u001a\u00020\t2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u000fH\u0016¢\u0006\u0004\bK\u0010\u0012J\u000f\u0010L\u001a\u00020\tH\u0016¢\u0006\u0004\bL\u0010\u000bJ\u000f\u0010M\u001a\u00020\tH\u0016¢\u0006\u0004\bM\u0010\u000bJ\r\u0010N\u001a\u00020\t¢\u0006\u0004\bN\u0010\u000bJ\u0015\u0010P\u001a\u00020\t2\u0006\u0010O\u001a\u00020.¢\u0006\u0004\bP\u0010<J\r\u0010Q\u001a\u00020\t¢\u0006\u0004\bQ\u0010\u000bJ\r\u0010R\u001a\u00020\t¢\u0006\u0004\bR\u0010\u000bJ\u000f\u0010S\u001a\u00020\tH\u0000¢\u0006\u0004\bS\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR$\u0010^\u001a\u0002032\u0006\u0010Y\u001a\u0002038\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R$\u0010a\u001a\u0002032\u0006\u0010Y\u001a\u0002038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b_\u0010[\u001a\u0004\b`\u0010]R\u0016\u0010c\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010WR$\u0010f\u001a\u00020.2\u0006\u0010Y\u001a\u00020.8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bd\u0010W\u001a\u0004\be\u0010GR\"\u0010n\u001a\u00020g8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010r\u001a\u00020.8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bo\u0010W\u001a\u0004\bp\u0010G\"\u0004\bq\u0010<R$\u0010w\u001a\u00020\u00172\u0006\u0010Y\u001a\u00020\u00178\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR)\u0010z\u001a\u0015\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f¢\u0006\u0002\b\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010}\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0017\u0010\u0080\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0082\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010WR.\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0083\u00012\t\u0010Y\u001a\u0005\u0018\u00010\u0083\u00018\u0016@RX\u0096\u000e¢\u0006\u000f\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0005\bZ\u0010\u0086\u0001R&\u0010\u008b\u0001\u001a\u00020.8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010W\u001a\u0005\b\u0089\u0001\u0010G\"\u0005\b\u008a\u0001\u0010<R.\u0010\u008f\u0001\u001a\u00020.2\u0006\u0010Y\u001a\u00020.8\u0006@@X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010W\u001a\u0005\b\u008d\u0001\u0010G\"\u0005\b\u008e\u0001\u0010<R'\u0010\u0092\u0001\u001a\u00020.2\u0006\u0010Y\u001a\u00020.8\u0000@BX\u0080\u000e¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010W\u001a\u0005\b\u0091\u0001\u0010GR'\u0010\u0095\u0001\u001a\u00020.2\u0006\u0010Y\u001a\u00020.8\u0000@BX\u0080\u000e¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010W\u001a\u0005\b\u0094\u0001\u0010GR\u0018\u0010\u0097\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010WR \u0010\u009c\u0001\u001a\u00030\u0098\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u0090\u0001\u0010\u009b\u0001R\u001e\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R&\u0010¤\u0001\u001a\u00020.8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b¡\u0001\u0010W\u001a\u0005\b¢\u0001\u0010G\"\u0005\b£\u0001\u0010<R'\u0010§\u0001\u001a\u00020.2\u0006\u0010Y\u001a\u00020.8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b¥\u0001\u0010W\u001a\u0005\b¦\u0001\u0010GR\u0018\u0010©\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¨\u0001\u0010tR&\u0010¯\u0001\u001a\t\u0012\u0004\u0012\u00020\t0ª\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u001d\u0010°\u0001\u001a\t\u0012\u0004\u0012\u00020\t0ª\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010¬\u0001R'\u0010\u001a\u001a\u00020\u00192\u0006\u0010Y\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0005\b±\u0001\u0010\u007f\u001a\u0006\b²\u0001\u0010³\u0001R\u0018\u0010µ\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b´\u0001\u0010WR*\u0010¶\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f¢\u0006\u0002\b\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010yR\u0019\u0010·\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010|R\u0018\u0010¹\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¸\u0001\u0010tR\u0018\u0010»\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bº\u0001\u0010\u007fR\u001e\u0010½\u0001\u001a\t\u0012\u0004\u0012\u00020\t0ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010¬\u0001R\u0017\u0010¾\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010WR%\u0010Á\u0001\u001a\u00020.8\u0016@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\bW\u0010W\u001a\u0005\b¿\u0001\u0010G\"\u0005\bÀ\u0001\u0010<R\u001a\u0010Å\u0001\u001a\u0005\u0018\u00010Â\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010Ä\u0001R\u0016\u0010È\u0001\u001a\u0004\u0018\u00010(8F¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u0014\u0010Ë\u0001\u001a\u00020\u00138F¢\u0006\b\u001a\u0006\bÉ\u0001\u0010Ê\u0001R+\u0010Ñ\u0001\u001a\u00030Ì\u00012\u0007\u0010Y\u001a\u00030Ì\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R\u0015\u0010Õ\u0001\u001a\u00030Ò\u00018F¢\u0006\b\u001a\u0006\bÓ\u0001\u0010Ô\u0001R\u0018\u0010×\u0001\u001a\u00030Ò\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÖ\u0001\u0010Ô\u0001R\u001e\u0010Û\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000Ø\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÙ\u0001\u0010Ú\u0001R\u0015\u0010Ü\u0001\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010]R\u0016\u0010Þ\u0001\u001a\u0002038VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÝ\u0001\u0010]R\u0019\u0010á\u0001\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bß\u0001\u0010à\u0001¨\u0006â\u0001"}, d2 = {"Landroidx/compose/ui/node/b1;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/layout/t2;", "Landroidx/compose/ui/node/b;", "Landroidx/compose/ui/node/h1;", "Landroidx/compose/ui/node/q0;", "layoutNodeLayoutDelegate", "<init>", "(Landroidx/compose/ui/node/q0;)V", "", "k2", "()V", "n4", "l4", "l2", "Lkotlin/Function1;", "block", "q2", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/node/l0;", "node", "h5", "(Landroidx/compose/ui/node/l0;)V", "Landroidx/compose/ui/unit/r;", "position", "", "zIndex", "Landroidx/compose/ui/graphics/j3;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Landroidx/compose/ui/graphics/layer/c;", "layer", "C4", "(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V", "y4", "q4", "p4", "a4", "H0", "s4", "Landroidx/compose/ui/unit/c;", "constraints", "v4", "(J)V", "Z0", "(J)Landroidx/compose/ui/layout/t2;", "", "E4", "(J)Z", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "L", "(Landroidx/compose/ui/layout/a;)I", "C1", "(JFLkotlin/jvm/functions/Function1;)V", "B1", "(JFLandroidx/compose/ui/graphics/layer/c;)V", "newMFR", "Y", "(Z)V", "F4", "height", "U0", "(I)I", "Y0", "width", "K0", "r0", "W3", "k5", "()Z", "", "O", "()Ljava/util/Map;", "b1", "requestLayout", "q0", "G4", "forceRequest", "L3", "r4", "b4", "e4", "g", "Landroidx/compose/ui/node/q0;", "h", "Z", "relayoutWithoutParentInProgress", "value", "i", "I", "C3", "()I", "previousPlaceOrder", "j", "e0", "placeOrder", "k", "measuredOnce", "l", "w3", "placedOnce", "Landroidx/compose/ui/node/l0$g;", "m", "Landroidx/compose/ui/node/l0$g;", "p3", "()Landroidx/compose/ui/node/l0$g;", "Z4", "(Landroidx/compose/ui/node/l0$g;)V", "measuredByParent", "n", "A2", "L4", "duringAlignmentLinesQuery", "o", "J", "L2", "()J", "lastPosition", "p", "Lkotlin/jvm/functions/Function1;", "lastLayerBlock", "q", "Landroidx/compose/ui/graphics/layer/c;", "lastExplicitLayer", "r", "F", "lastZIndex", "s", "parentDataDirty", "", "t", "Ljava/lang/Object;", "()Ljava/lang/Object;", "parentData", "u", "X3", "b5", "isPlaced", "v", "Z3", "c5", "isPlacedByParent", "w", "n3", "measurePending", "x", "g3", "layoutPending", "y", "layoutPendingForAlignment", "Landroidx/compose/ui/node/a;", "z", "Landroidx/compose/ui/node/a;", "()Landroidx/compose/ui/node/a;", "alignmentLines", "Landroidx/compose/runtime/collection/d;", "A", "Landroidx/compose/runtime/collection/d;", "_childDelegates", "B", "z2", "J4", "childDelegatesDirty", "C", "b3", "layingOutChildren", "D", "performMeasureConstraints", "Lkotlin/Function0;", "E", "Lkotlin/jvm/functions/Function0;", "v3", "()Lkotlin/jvm/functions/Function0;", "performMeasureBlock", "layoutChildrenBlock", "G", "H3", "()F", "H", "onNodePlacedCalled", "placeOuterCoordinatorLayerBlock", "placeOuterCoordinatorLayer", "M", "placeOuterCoordinatorPosition", "Q", "placeOuterCoordinatorZIndex", "X", "placeOuterCoordinatorBlock", "needsCoordinatesUpdate", "M0", "g5", "isPlacedUnderMotionFrameOfReference", "Landroidx/compose/ui/node/x0;", "m3", "()Landroidx/compose/ui/node/x0;", "lookaheadPassDelegate", "F2", "()Landroidx/compose/ui/unit/c;", "lastConstraints", "C5", "()Landroidx/compose/ui/node/l0;", "layoutNode", "Landroidx/compose/ui/node/l0$e;", "k3", "()Landroidx/compose/ui/node/l0$e;", "N4", "(Landroidx/compose/ui/node/l0$e;)V", "layoutState", "Landroidx/compose/ui/node/m1;", "u3", "()Landroidx/compose/ui/node/m1;", "outerCoordinator", "P0", "innerCoordinator", "", "y2", "()Ljava/util/List;", "childDelegates", "measuredWidth", "t0", "measuredHeight", "y0", "()Landroidx/compose/ui/node/b;", "parentAlignmentLinesOwner", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMeasurePassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasurePassDelegate.kt\nandroidx/compose/ui/node/MeasurePassDelegate\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegateKt\n+ 4 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegateKt\n+ 9 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 10 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,942:1\n423#1:983\n424#1:993\n423#1:1021\n424#1:1031\n433#1:1064\n434#1:1067\n436#1,7:1069\n446#1,5:1080\n1085#2,2:943\n391#3:945\n392#3,6:952\n398#3,2:961\n216#4:946\n213#4:967\n1387#4,7:976\n213#4:984\n1387#4,7:994\n213#4:1001\n1377#4,7:1010\n213#4:1022\n213#4:1032\n213#4:1116\n213#4:1125\n213#4:1134\n436#5,5:947\n441#5,3:958\n424#5,8:968\n424#5,8:985\n424#5,8:1002\n424#5,8:1023\n424#5,8:1033\n424#5,8:1117\n424#5,8:1126\n424#5,8:1135\n78#6:963\n138#6,2:964\n79#6:966\n111#6:1045\n138#6,2:1046\n112#6:1048\n111#6:1076\n138#6,2:1077\n112#6:1079\n96#6:1108\n138#6,2:1109\n97#6:1111\n57#7,4:1017\n57#7,4:1041\n103#7,4:1060\n57#7,2:1065\n60#7:1068\n57#7,4:1090\n57#7,4:1097\n103#7,4:1104\n57#7,4:1112\n871#8,2:1049\n874#8,2:1056\n27#9,5:1051\n1591#10,2:1058\n1593#10,3:1087\n1591#10,2:1094\n1593#10,3:1101\n30#11:1085\n80#12:1086\n1#13:1096\n*S KotlinDebug\n*F\n+ 1 MeasurePassDelegate.kt\nandroidx/compose/ui/node/MeasurePassDelegate\n*L\n270#1:983\n270#1:993\n409#1:1021\n409#1:1031\n493#1:1064\n493#1:1067\n493#1:1069,7\n493#1:1080,5\n145#1:943,2\n155#1:945\n155#1:952,6\n155#1:961,2\n155#1:946\n233#1:967\n264#1:976,7\n270#1:984\n295#1:994,7\n300#1:1001\n353#1:1010,7\n409#1:1022\n423#1:1032\n834#1:1116\n868#1:1125\n892#1:1134\n155#1:947,5\n155#1:958,3\n233#1:968,8\n270#1:985,8\n300#1:1002,8\n409#1:1023,8\n423#1:1033,8\n834#1:1117,8\n868#1:1126,8\n892#1:1135,8\n217#1:963\n217#1:964,2\n217#1:966\n442#1:1045\n442#1:1046,2\n442#1:1048\n493#1:1076\n493#1:1077,2\n493#1:1079\n675#1:1108\n675#1:1109,2\n675#1:1111\n389#1:1017,4\n433#1:1041,4\n477#1:1060,4\n493#1:1065,2\n493#1:1068\n520#1:1090,4\n640#1:1097,4\n655#1:1104,4\n701#1:1112,4\n466#1:1049,2\n466#1:1056,2\n466#1:1051,5\n476#1:1058,2\n476#1:1087,3\n603#1:1094,2\n603#1:1101,3\n500#1:1085\n500#1:1086\n*E\n"})
public final class b1 extends androidx.compose.ui.layout.t2 implements androidx.compose.ui.layout.e1, androidx.compose.ui.node.b, h1 {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final int f34496p0 = 8;

    @qd.l
    private final androidx.compose.runtime.collection.d<b1> A;
    private boolean B;
    private boolean C;
    private long D;

    @qd.l
    private final Function0<Unit> E;

    @qd.l
    private final Function0<Unit> F;
    private float G;
    private boolean H;

    @qd.m
    private Function1<? super j3, Unit> I;

    @qd.m
    private androidx.compose.ui.graphics.layer.c L;
    private long M;
    private float Q;

    @qd.l
    private final Function0<Unit> X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final q0 f34497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f34498h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f34501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f34502l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f34504n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f34505o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private Function1<? super j3, Unit> f34506p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.layer.c f34507q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f34508r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f34509s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private Object f34510t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f34511u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f34512v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f34513w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f34514x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f34515y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.a f34516z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f34499i = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f34500j = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private l0.g f34503m = l0.g.NotUsed;

    /* JADX INFO: compiled from: MeasurePassDelegate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f34518b;

        static {
            int[] iArr = new int[l0.e.values().length];
            try {
                iArr[l0.e.Measuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l0.e.LayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f34517a = iArr;
            int[] iArr2 = new int[l0.g.values().length];
            try {
                iArr2[l0.g.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[l0.g.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f34518b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MeasurePassDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nMeasurePassDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasurePassDelegate.kt\nandroidx/compose/ui/node/MeasurePassDelegate$layoutChildrenBlock$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,942:1\n35#2,5:943\n35#2,5:948\n*S KotlinDebug\n*F\n+ 1 MeasurePassDelegate.kt\nandroidx/compose/ui/node/MeasurePassDelegate$layoutChildrenBlock$1\n*L\n181#1:943,5\n186#1:948,5\n*E\n"})
    static final class b extends Lambda implements Function0<Unit> {

        /* JADX INFO: compiled from: MeasurePassDelegate.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/b;", "it", "", "d", "(Landroidx/compose/ui/node/b;)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function1<androidx.compose.ui.node.b, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f34520b = new a(1);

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

        /* JADX INFO: renamed from: androidx.compose.ui.node.b1$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MeasurePassDelegate.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/b;", "it", "", "d", "(Landroidx/compose/ui/node/b;)V"}, k = 3, mv = {2, 1, 0})
        static final class C0254b extends Lambda implements Function1<androidx.compose.ui.node.b, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0254b f34521b = new C0254b(1);

            C0254b() {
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

        b() {
            super(0);
        }

        public final void d() throws Throwable {
            b1.this.l2();
            b1.this.b1(a.f34520b);
            if (b1.this.P0().n3()) {
                List<l0> listW = b1.this.C5().W();
                int size = listW.size();
                for (int i10 = 0; i10 < size; i10++) {
                    listW.get(i10).H0().L3(true);
                }
            }
            b1.this.P0().z2().y();
            if (b1.this.P0().n3()) {
                List<l0> listW2 = b1.this.C5().W();
                int size2 = listW2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    listW2.get(i11).H0().L3(false);
                }
            }
            b1.this.k2();
            b1.this.b1(C0254b.f34521b);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws Throwable {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MeasurePassDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function0<Unit> {
        c() {
            super(0);
        }

        public final void d() {
            b1.this.u3().Z0(b1.this.D);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MeasurePassDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function0<Unit> {
        d() {
            super(0);
        }

        public final void d() {
            t2.a aVarK0;
            m1 m1VarY6 = b1.this.u3().y6();
            if (m1VarY6 == null || (aVarK0 = m1VarY6.F2()) == null) {
                aVarK0 = p0.c(b1.this.C5()).k0();
            }
            t2.a aVar = aVarK0;
            b1 b1Var = b1.this;
            Function1 function1 = b1Var.I;
            androidx.compose.ui.graphics.layer.c cVar = b1Var.L;
            if (cVar != null) {
                aVar.L0(b1Var.u3(), b1Var.M, cVar, b1Var.Q);
            } else if (function1 == null) {
                aVar.S(b1Var.u3(), b1Var.M, b1Var.Q);
            } else {
                aVar.K0(b1Var.u3(), b1Var.M, b1Var.Q, function1);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MeasurePassDelegate.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/b;", "it", "", "d", "(Landroidx/compose/ui/node/b;)V"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function1<androidx.compose.ui.node.b, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f34524b = new e(1);

        e() {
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

    public b1(@qd.l q0 q0Var) {
        this.f34497g = q0Var;
        r.a aVar = androidx.compose.ui.unit.r.f37255b;
        aVar.getClass();
        this.f34505o = androidx.compose.ui.unit.r.f37256c;
        this.f34509s = true;
        this.f34516z = new m0(this, null);
        this.A = new androidx.compose.runtime.collection.d<>(new b1[16], 0);
        this.B = true;
        this.D = androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null);
        this.E = new c();
        this.F = new b();
        aVar.getClass();
        this.M = androidx.compose.ui.unit.r.f37256c;
        this.X = new d();
    }

    private final void C4(long j10, float f10, Function1<? super j3, Unit> function1, androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
        t2.a aVarK0;
        l0 l0VarL = this.f34497g.l();
        try {
            this.f34512v = true;
            if (!androidx.compose.ui.unit.r.k(j10, this.f34505o) || function1 != this.f34506p || this.Y) {
                if (this.f34497g.e() || this.f34497g.f() || this.Y) {
                    this.f34514x = true;
                    this.Y = false;
                }
            }
            x0 x0VarU = this.f34497g.u();
            if (x0VarU != null) {
                x0VarU.b4();
            }
            x0 x0VarU2 = this.f34497g.u();
            if (x0VarU2 != null && x0VarU2.n3()) {
                m1 m1VarY6 = this.f34497g.z().y6();
                if (m1VarY6 == null || (aVarK0 = m1VarY6.F2()) == null) {
                    aVarK0 = p0.c(this.f34497g.l()).k0();
                }
                t2.a aVar = aVarK0;
                x0 x0VarU3 = this.f34497g.u();
                Intrinsics.m(x0VarU3);
                l0 l0VarL0 = this.f34497g.l().L0();
                if (l0VarL0 != null) {
                    l0VarL0.n0().X(0);
                }
                x0VarU3.N4(Integer.MAX_VALUE);
                t2.a.P(aVar, x0VarU3, (int) (j10 >> 32), (int) (4294967295L & j10), 0.0f, 4, null);
            }
            x0 x0VarU4 = this.f34497g.u();
            if (x0VarU4 != null && !x0VarU4.v3()) {
                u0.a.i("Error: Placement happened before lookahead.");
            }
            y4(j10, f10, function1, cVar);
            Unit unit = Unit.f107790a;
        } catch (Throwable th) {
            l0VarL.d2(th);
            throw null;
        }
    }

    private final void h5(l0 l0Var) {
        l0.g gVar;
        l0 l0VarL0 = l0Var.L0();
        if (l0VarL0 == null) {
            this.f34503m = l0.g.NotUsed;
            return;
        }
        if (!(this.f34503m == l0.g.NotUsed || l0Var.S())) {
            u0.a.i("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        }
        int i10 = a.f34517a[l0VarL0.p0().ordinal()];
        if (i10 == 1) {
            gVar = l0.g.InMeasureBlock;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + l0VarL0.p0());
            }
            gVar = l0.g.InLayoutBlock;
        }
        this.f34503m = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k2() throws Throwable {
        l0 l0VarL = this.f34497g.l();
        androidx.compose.runtime.collection.d<l0> dVarT0 = l0VarL.T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var = (l0) objArr[i10];
            if (l0Var.v0().f34499i != l0Var.M0()) {
                l0VarL.J1();
                l0VarL.c1();
                if (l0Var.M0() == Integer.MAX_VALUE) {
                    if (l0Var.n0().h() || r0.a(l0Var)) {
                        x0 x0VarS0 = l0Var.s0();
                        Intrinsics.m(x0VarS0);
                        x0VarS0.X3(false);
                    }
                    l0Var.v0().n4();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l2() {
        this.f34497g.Y(0);
        androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34497g.l().T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            b1 b1VarV0 = ((l0) objArr[i10]).v0();
            b1VarV0.f34499i = b1VarV0.f34500j;
            b1VarV0.f34500j = Integer.MAX_VALUE;
            b1VarV0.f34512v = false;
            if (b1VarV0.f34503m == l0.g.InLayoutBlock) {
                b1VarV0.f34503m = l0.g.NotUsed;
            }
        }
    }

    private final void l4() {
        boolean z10 = this.f34511u;
        this.f34511u = true;
        l0 l0VarL = this.f34497g.l();
        if (!z10) {
            l0VarL.i0().U7();
            p0.c(l0VarL).m0().r(this.f34497g.l());
            if (l0VarL.w0()) {
                l0.Z1(l0VarL, true, false, false, 6, null);
            } else if (l0VarL.r0()) {
                l0.V1(l0VarL, true, false, false, 6, null);
            }
        }
        m1 m1VarV6 = l0VarL.i0().v6();
        for (m1 m1VarH0 = l0VarL.H0(); !Intrinsics.g(m1VarH0, m1VarV6) && m1VarH0 != null; m1VarH0 = m1VarH0.v6()) {
            if (m1VarH0.H5()) {
                m1VarH0.f7();
            }
        }
        androidx.compose.runtime.collection.d<l0> dVarT0 = l0VarL.T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var = (l0) objArr[i10];
            if (l0Var.M0() != Integer.MAX_VALUE) {
                l0Var.v0().l4();
                l0VarL.a2(l0Var);
            }
        }
    }

    private final x0 m3() {
        return this.f34497g.u();
    }

    private final void n4() throws Throwable {
        if (this.f34511u) {
            this.f34511u = false;
            p0.c(this.f34497g.l()).m0().v(this.f34497g.l());
            l0 l0VarL = this.f34497g.l();
            m1 m1VarV6 = l0VarL.i0().v6();
            for (m1 m1VarH0 = l0VarL.H0(); !Intrinsics.g(m1VarH0, m1VarV6) && m1VarH0 != null; m1VarH0 = m1VarH0.v6()) {
                m1VarH0.Y7();
                m1VarH0.y8();
            }
            androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34497g.l().T0();
            Object[] objArr = dVarT0.f29587a;
            int iJ = dVarT0.J();
            for (int i10 = 0; i10 < iJ; i10++) {
                ((l0) objArr[i10]).v0().n4();
            }
        }
    }

    private final void p4() {
        androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34497g.l().T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var = (l0) objArr[i10];
            if (l0Var.w0() && l0Var.A0() == l0.g.InMeasureBlock && l0.N1(l0Var, null, 1, null)) {
                l0.Z1(this.f34497g.l(), false, false, false, 7, null);
            }
        }
    }

    private final void q2(Function1<? super b1, Unit> function1) {
        androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34497g.l().T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            function1.invoke(((l0) objArr[i10]).v0());
        }
    }

    private final void q4() {
        l0.Z1(this.f34497g.l(), false, false, false, 7, null);
        l0 l0VarL0 = this.f34497g.l().L0();
        if (l0VarL0 == null || this.f34497g.l().m0() != l0.g.NotUsed) {
            return;
        }
        l0 l0VarL = this.f34497g.l();
        int i10 = a.f34517a[l0VarL0.p0().ordinal()];
        l0VarL.l2(i10 != 1 ? i10 != 2 ? l0VarL0.m0() : l0.g.InLayoutBlock : l0.g.InMeasureBlock);
    }

    private final void y4(long j10, float f10, Function1<? super j3, Unit> function1, androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
        if (this.f34497g.l().c0()) {
            u0.a.g("place is called on a deactivated node");
        }
        N4(l0.e.LayingOut);
        this.f34505o = j10;
        this.f34508r = f10;
        this.f34506p = function1;
        this.f34507q = cVar;
        this.H = false;
        z1 z1VarC = p0.c(this.f34497g.l());
        if (this.f34514x || !this.f34511u) {
            this.f34516z.w(false);
            this.f34497g.N(false);
            this.I = function1;
            this.M = j10;
            this.Q = f10;
            this.L = cVar;
            b2 b2VarB = z1VarC.B();
            l0 l0VarL = this.f34497g.l();
            Function0<Unit> function0 = this.X;
            b2VarB.f34526a.m(l0VarL, b2VarB.f34531f, function0);
        } else {
            this.f34497g.z().t8(j10, f10, function1, cVar);
            s4();
        }
        N4(l0.e.Idle);
        if (this.f34497g.z().n3() && (this.f34497g.e() || this.f34497g.f())) {
            requestLayout();
        }
        this.f34502l = true;
    }

    public final boolean A2() {
        return this.f34504n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.t2
    public void B1(long j10, float f10, @qd.l androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
        C4(j10, f10, null, cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.t2
    public void C1(long j10, float f10, @qd.m Function1<? super j3, Unit> function1) throws Throwable {
        C4(j10, f10, function1, null);
    }

    public final int C3() {
        return this.f34499i;
    }

    @qd.l
    public final l0 C5() {
        return this.f34497g.l();
    }

    public final boolean E4(long j10) throws Throwable {
        l0 l0VarL = this.f34497g.l();
        try {
            if (this.f34497g.l().c0()) {
                u0.a.g("measure is called on a deactivated node");
            }
            z1 z1VarC = p0.c(this.f34497g.l());
            l0 l0VarL0 = this.f34497g.l().L0();
            boolean z10 = true;
            this.f34497g.l().f2(this.f34497g.l().S() || (l0VarL0 != null && l0VarL0.S()));
            if (!this.f34497g.l().w0() && androidx.compose.ui.unit.c.g(v1(), j10)) {
                z1.s(z1VarC, this.f34497g.l(), false, 2, null);
                this.f34497g.l().c2();
                return false;
            }
            this.f34516z.x(false);
            b1(e.f34524b);
            this.f34501k = true;
            long jB = this.f34497g.z().b();
            J1(j10);
            l0.e eVarN = this.f34497g.n();
            l0.e eVar = l0.e.Idle;
            if (eVarN != eVar) {
                u0.a.i("layout state is not idle before measure starts");
            }
            this.D = j10;
            l0.e eVar2 = l0.e.Measuring;
            N4(eVar2);
            this.f34513w = false;
            b2 b2VarB = p0.c(this.f34497g.l()).B();
            b2VarB.f34526a.m(this.f34497g.l(), b2VarB.f34528c, this.E);
            if (this.f34497g.n() == eVar2) {
                b4();
                N4(eVar);
            }
            if (androidx.compose.ui.unit.v.h(this.f34497g.z().b(), jB) && this.f34497g.z().w1() == w1() && this.f34497g.z().t1() == t1()) {
                z10 = false;
            }
            H1((((long) this.f34497g.z().t1()) & 4294967295L) | (((long) this.f34497g.z().w1()) << 32));
            return z10;
        } catch (Throwable th) {
            l0VarL.d2(th);
            throw null;
        }
    }

    @qd.m
    public final androidx.compose.ui.unit.c F2() {
        if (this.f34501k) {
            return androidx.compose.ui.unit.c.a(v1());
        }
        return null;
    }

    public final void F4() {
        b1 b1Var;
        l0 l0VarL0;
        try {
            this.f34498h = true;
            if (!this.f34502l) {
                u0.a.i("replace called on unplaced item");
            }
            boolean z10 = this.f34511u;
            b1Var = this;
            try {
                b1Var.y4(this.f34505o, this.f34508r, this.f34506p, this.f34507q);
                if (z10 && !b1Var.H && (l0VarL0 = b1Var.f34497g.l().L0()) != null) {
                    l0.X1(l0VarL0, false, 1, null);
                }
            } catch (Throwable th) {
                th = th;
                try {
                    b1Var.f34497g.l().d2(th);
                    throw null;
                } finally {
                    b1Var.f34498h = false;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            b1Var = this;
        }
    }

    public final void G4() {
        if (!this.f34497g.l().b0() || this.f34497g.c() <= 0) {
            return;
        }
        q0 q0VarN0 = this.f34497g.l().n0();
        if ((q0VarN0.f() || q0VarN0.e()) && !q0VarN0.m()) {
            l0.X1(this.f34497g.l(), false, 1, null);
        }
        androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34497g.l().T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((l0) objArr[i10]).v0().G4();
        }
    }

    @Override // androidx.compose.ui.node.b
    public void H0() {
        this.C = true;
        this.f34516z.s();
        if (this.f34514x) {
            p4();
        }
        if (this.f34515y || (!this.f34504n && !P0().n3() && this.f34514x)) {
            this.f34514x = false;
            l0.e eVarN = this.f34497g.n();
            N4(l0.e.LayingOut);
            this.f34497g.O(false);
            l0 l0VarL = this.f34497g.l();
            b2 b2VarB = p0.c(l0VarL).B();
            Function0<Unit> function0 = this.F;
            b2VarB.f34526a.m(l0VarL, b2VarB.f34530e, function0);
            N4(eVarN);
            this.f34515y = false;
        }
        if (this.f34516z.o()) {
            this.f34516z.v(true);
        }
        if (this.f34516z.g() && this.f34516z.l()) {
            this.f34516z.r();
        }
        this.C = false;
    }

    public final float H3() {
        return this.G;
    }

    public final void J4(boolean z10) {
        this.B = z10;
    }

    @Override // androidx.compose.ui.layout.a0
    public int K0(int i10) {
        if (!r0.a(this.f34497g.l())) {
            q4();
            return this.f34497g.z().K0(i10);
        }
        x0 x0VarU = this.f34497g.u();
        Intrinsics.m(x0VarU);
        return x0VarU.K0(i10);
    }

    @Override // androidx.compose.ui.layout.j1
    public int L(@qd.l androidx.compose.ui.layout.a aVar) {
        l0 l0VarL0 = this.f34497g.l().L0();
        if ((l0VarL0 != null ? l0VarL0.p0() : null) == l0.e.Measuring) {
            this.f34516z.z(true);
        } else {
            l0 l0VarL02 = this.f34497g.l().L0();
            if ((l0VarL02 != null ? l0VarL02.p0() : null) == l0.e.LayingOut) {
                this.f34516z.y(true);
            }
        }
        this.f34504n = true;
        int iL = this.f34497g.z().L(aVar);
        this.f34504n = false;
        return iL;
    }

    public final long L2() {
        return this.f34505o;
    }

    public final void L3(boolean z10) {
        l0 l0Var;
        l0 l0VarL0 = this.f34497g.l().L0();
        l0.g gVarM0 = this.f34497g.l().m0();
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
        int i10 = a.f34518b[gVarM0.ordinal()];
        if (i10 == 1) {
            l0.Z1(l0Var, z10, false, false, 6, null);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            l0Var.W1(z10);
        }
    }

    public final void L4(boolean z10) {
        this.f34504n = z10;
    }

    @Override // androidx.compose.ui.node.h1
    public boolean M0() {
        return this.Z;
    }

    public final void N4(@qd.l l0.e eVar) {
        this.f34497g.R(eVar);
    }

    @Override // androidx.compose.ui.node.b
    @qd.l
    public Map<androidx.compose.ui.layout.a, Integer> O() {
        if (!this.f34504n) {
            if (this.f34497g.n() == l0.e.Measuring) {
                this.f34516z.x(true);
                if (this.f34516z.g()) {
                    b4();
                }
            } else {
                this.f34516z.w(true);
            }
        }
        m1 m1VarP0 = P0();
        boolean zN3 = m1VarP0.n3();
        m1VarP0.L3(true);
        H0();
        m1VarP0.L3(zN3);
        return this.f34516z.h();
    }

    @Override // androidx.compose.ui.node.b
    @qd.l
    public m1 P0() {
        return this.f34497g.l().i0();
    }

    @Override // androidx.compose.ui.layout.a0
    public int U0(int i10) {
        if (!r0.a(this.f34497g.l())) {
            q4();
            return this.f34497g.z().U0(i10);
        }
        x0 x0VarU = this.f34497g.u();
        Intrinsics.m(x0VarU);
        return x0VarU.U0(i10);
    }

    public final void W3() {
        this.f34509s = true;
    }

    public final boolean X3() {
        return this.f34511u;
    }

    @Override // androidx.compose.ui.node.h1
    public void Y(boolean z10) {
        if (z10 != this.f34497g.z().M0()) {
            this.f34497g.z().H3(z10);
            this.Y = true;
        }
        this.Z = z10;
    }

    @Override // androidx.compose.ui.layout.a0
    public int Y0(int i10) {
        if (!r0.a(this.f34497g.l())) {
            q4();
            return this.f34497g.z().Y0(i10);
        }
        x0 x0VarU = this.f34497g.u();
        Intrinsics.m(x0VarU);
        return x0VarU.Y0(i10);
    }

    @Override // androidx.compose.ui.layout.t2, androidx.compose.ui.layout.j1
    public int Z() {
        return this.f34497g.z().Z();
    }

    @Override // androidx.compose.ui.layout.e1
    @qd.l
    public androidx.compose.ui.layout.t2 Z0(long j10) throws Throwable {
        l0.g gVarM0 = this.f34497g.l().m0();
        l0.g gVar = l0.g.NotUsed;
        if (gVarM0 == gVar) {
            this.f34497g.l().D();
        }
        if (r0.a(this.f34497g.l())) {
            x0 x0VarU = this.f34497g.u();
            Intrinsics.m(x0VarU);
            x0VarU.L4(gVar);
            if (androidx.compose.runtime.tooling.h.f31399b) {
                Trace.beginSection("Compose:lookaheadMeasure");
                try {
                    x0VarU.Z0(j10);
                } finally {
                    Trace.endSection();
                }
            } else {
                x0VarU.Z0(j10);
            }
        }
        h5(this.f34497g.l());
        E4(j10);
        return this;
    }

    public final boolean Z3() {
        return this.f34512v;
    }

    public final void Z4(@qd.l l0.g gVar) {
        this.f34503m = gVar;
    }

    public final void a4() {
        this.f34497g.P(true);
    }

    @Override // androidx.compose.ui.node.b
    public void b1(@qd.l Function1<? super androidx.compose.ui.node.b, Unit> function1) {
        androidx.compose.runtime.collection.d<l0> dVarT0 = this.f34497g.l().T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            function1.invoke(((l0) objArr[i10]).n0().b());
        }
    }

    public final boolean b3() {
        return this.C;
    }

    public final void b4() {
        this.f34514x = true;
        this.f34515y = true;
    }

    public final void b5(boolean z10) {
        this.f34511u = z10;
    }

    public final void c5(boolean z10) {
        this.f34512v = z10;
    }

    @Override // androidx.compose.ui.node.b
    public int e0() {
        return this.f34500j;
    }

    public final void e4() {
        this.f34513w = true;
    }

    public final boolean g3() {
        return this.f34514x;
    }

    public void g5(boolean z10) {
        this.Z = z10;
    }

    @Override // androidx.compose.ui.layout.j1, androidx.compose.ui.layout.a0
    @qd.m
    public Object i() {
        return this.f34510t;
    }

    @qd.l
    public final l0.e k3() {
        return this.f34497g.n();
    }

    public final boolean k5() {
        if ((this.f34510t == null && this.f34497g.z().i() == null) || !this.f34509s) {
            return false;
        }
        this.f34509s = false;
        this.f34510t = this.f34497g.z().i();
        return true;
    }

    public final boolean n3() {
        return this.f34513w;
    }

    @qd.l
    public final l0.g p3() {
        return this.f34503m;
    }

    @Override // androidx.compose.ui.node.b
    public void q0() {
        l0.Z1(this.f34497g.l(), false, false, false, 7, null);
    }

    @Override // androidx.compose.ui.layout.a0
    public int r0(int i10) {
        if (!r0.a(this.f34497g.l())) {
            q4();
            return this.f34497g.z().r0(i10);
        }
        x0 x0VarU = this.f34497g.u();
        Intrinsics.m(x0VarU);
        return x0VarU.r0(i10);
    }

    public final void r4() {
        this.f34500j = Integer.MAX_VALUE;
        this.f34499i = Integer.MAX_VALUE;
        this.f34511u = false;
    }

    @Override // androidx.compose.ui.node.b
    public void requestLayout() {
        l0.X1(this.f34497g.l(), false, 1, null);
    }

    public final void s4() {
        this.H = true;
        l0 l0VarL0 = this.f34497g.l().L0();
        float fA6 = P0().A6();
        l0 l0VarL = this.f34497g.l();
        m1 m1VarH0 = l0VarL.H0();
        m1 m1VarI0 = l0VarL.i0();
        while (m1VarH0 != m1VarI0) {
            Intrinsics.n(m1VarH0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            h0 h0Var = (h0) m1VarH0;
            fA6 += h0Var.A6();
            m1VarH0 = h0Var.v6();
        }
        if (fA6 != this.G) {
            this.G = fA6;
            if (l0VarL0 != null) {
                l0VarL0.J1();
            }
            if (l0VarL0 != null) {
                l0VarL0.c1();
            }
        }
        if (!P0().n3()) {
            boolean z10 = this.f34511u;
            if (!z10 || this.f34516z.k()) {
                l4();
            }
            if (z10) {
                this.f34497g.l().i0().U7();
            } else {
                if (l0VarL0 != null) {
                    l0VarL0.c1();
                }
                if (this.f34498h && l0VarL0 != null) {
                    l0.X1(l0VarL0, false, 1, null);
                }
            }
        }
        if (l0VarL0 == null) {
            this.f34500j = 0;
        } else if (!this.f34498h && l0VarL0.p0() == l0.e.LayingOut) {
            if (!(this.f34500j == Integer.MAX_VALUE)) {
                u0.a.i("Place was called on a node which was placed already");
            }
            this.f34500j = l0VarL0.n0().y();
            q0 q0VarN0 = l0VarL0.n0();
            q0VarN0.Y(q0VarN0.y() + 1);
        }
        H0();
    }

    @Override // androidx.compose.ui.layout.t2, androidx.compose.ui.layout.j1
    public int t0() {
        return this.f34497g.z().t0();
    }

    @qd.l
    public final m1 u3() {
        return this.f34497g.z();
    }

    @qd.l
    public final Function0<Unit> v3() {
        return this.E;
    }

    public final void v4(long j10) {
        l0.e eVarN = this.f34497g.n();
        l0.e eVar = l0.e.Idle;
        if (eVarN != eVar) {
            u0.a.i("layout state is not idle before measure starts");
        }
        this.D = j10;
        l0.e eVar2 = l0.e.Measuring;
        N4(eVar2);
        this.f34513w = false;
        b2 b2VarB = p0.c(this.f34497g.l()).B();
        l0 l0VarL = this.f34497g.l();
        Function0<Unit> function0 = this.E;
        b2VarB.f34526a.m(l0VarL, b2VarB.f34528c, function0);
        if (this.f34497g.n() == eVar2) {
            b4();
            N4(eVar);
        }
    }

    @Override // androidx.compose.ui.node.b
    @qd.l
    public androidx.compose.ui.node.a w() {
        return this.f34516z;
    }

    public final boolean w3() {
        return this.f34502l;
    }

    @Override // androidx.compose.ui.node.b
    @qd.m
    public androidx.compose.ui.node.b y0() {
        q0 q0VarN0;
        l0 l0VarL0 = this.f34497g.l().L0();
        if (l0VarL0 == null || (q0VarN0 = l0VarL0.n0()) == null) {
            return null;
        }
        return q0VarN0.b();
    }

    @qd.l
    public final List<b1> y2() {
        this.f34497g.l().x2();
        if (!this.B) {
            return this.A.i();
        }
        l0 l0VarL = this.f34497g.l();
        androidx.compose.runtime.collection.d<b1> dVar = this.A;
        androidx.compose.runtime.collection.d<l0> dVarT0 = l0VarL.T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var = (l0) objArr[i10];
            if (dVar.J() <= i10) {
                dVar.add(l0Var.n0().v());
            } else {
                dVar.set(i10, l0Var.n0().v());
            }
        }
        dVar.i0(l0VarL.W().size(), dVar.J());
        this.B = false;
        return this.A.i();
    }

    public final boolean z2() {
        return this.B;
    }
}