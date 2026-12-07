package androidx.compose.ui.node;

import android.view.View;
import androidx.annotation.c1;
import androidx.compose.ui.graphics.f3;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.platform.b5;
import androidx.compose.ui.platform.i3;
import androidx.compose.ui.platform.l5;
import androidx.compose.ui.platform.s5;
import androidx.compose.ui.platform.v4;
import androidx.compose.ui.text.font.x;
import androidx.compose.ui.text.font.y;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Owner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¢\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u0000 ê\u00012\u00020\u0001:\u0004\u0097\u0001§\u0001J5\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H&¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u000eJ\u0019\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b!\u0010\"Jc\u0010/\u001a\u00020.28\u0010*\u001a4\u0012\u0013\u0012\u00110$¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0015\u0012\u0013\u0018\u00010(¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\b0#2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010(H&¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH&¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b3\u0010\u000eJ\u0017\u00104\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b4\u0010\u000eJ\u001f\u00107\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b9\u00108J\u001b\u0010=\u001a\u00020\b2\n\u0010<\u001a\u00060:j\u0002`;H'¢\u0006\u0004\b=\u0010>J\u001d\u0010@\u001a\u00020\b2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\b0+H&¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\bH&¢\u0006\u0004\bB\u00102J\u0017\u0010D\u001a\u00020\b2\u0006\u0010?\u001a\u00020CH&¢\u0006\u0004\bD\u0010EJ9\u0010L\u001a\u00020H2'\u0010K\u001a#\b\u0001\u0012\u0004\u0012\u00020F\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0G\u0012\u0006\u0012\u0004\u0018\u00010I0#¢\u0006\u0002\bJH¦@¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\bH\u0016¢\u0006\u0004\bN\u00102J\u000f\u0010O\u001a\u00020\bH\u0016¢\u0006\u0004\bO\u00102J\u000f\u0010P\u001a\u00020\bH\u0016¢\u0006\u0004\bP\u00102J\u000f\u0010Q\u001a\u00020\bH\u0016¢\u0006\u0004\bQ\u00102J\u0017\u0010T\u001a\u00020\b2\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\b2\u0006\u0010V\u001a\u00020\u0013H\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\bH\u0016¢\u0006\u0004\bY\u00102R\u001a\u0010^\u001a\u00020Z8&X§\u0004¢\u0006\f\u0012\u0004\b]\u00102\u001a\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00020b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0014\u0010i\u001a\u00020f8&X¦\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8&X¦\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0014\u0010q\u001a\u00020n8&X¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0014\u0010u\u001a\u00020r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0014\u0010y\u001a\u00020v8&X¦\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0014\u0010}\u001a\u00020z8&X¦\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|R\u0016\u0010\u0081\u0001\u001a\u00020~8&X¦\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0086\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001a\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001a\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0092\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009a\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010¡\u0001\u001a\u00030\u009e\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¥\u0001\u001a\u00030¢\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u0018\u0010©\u0001\u001a\u00030¦\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010¨\u0001R\u0018\u0010\u00ad\u0001\u001a\u00030ª\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001R\u0018\u0010±\u0001\u001a\u00030®\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¯\u0001\u0010°\u0001R\u0018\u0010µ\u0001\u001a\u00030²\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b³\u0001\u0010´\u0001R\u0018\u0010¹\u0001\u001a\u00030¶\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b·\u0001\u0010¸\u0001R\u0018\u0010½\u0001\u001a\u00030º\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b»\u0001\u0010¼\u0001R\u0018\u0010Á\u0001\u001a\u00030¾\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¿\u0001\u0010À\u0001R\u0018\u0010Å\u0001\u001a\u00030Â\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010Ä\u0001R \u0010É\u0001\u001a\u00020\u00048&@'X¦\u000e¢\u0006\u000f\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0005\bÈ\u0001\u0010\u001cR\u0018\u0010Í\u0001\u001a\u00030Ê\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bË\u0001\u0010Ì\u0001R\u0018\u0010Ñ\u0001\u001a\u00030Î\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÏ\u0001\u0010Ð\u0001R\u0018\u0010Õ\u0001\u001a\u00030Ò\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÓ\u0001\u0010Ô\u0001R\u0018\u0010Ù\u0001\u001a\u00030Ö\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b×\u0001\u0010Ø\u0001R\u0018\u0010Ý\u0001\u001a\u00030Ú\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÛ\u0001\u0010Ü\u0001R\u0018\u0010á\u0001\u001a\u00030Þ\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bß\u0001\u0010à\u0001R\u0018\u0010å\u0001\u001a\u00030â\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bã\u0001\u0010ä\u0001R\u001a\u0010é\u0001\u001a\u0005\u0018\u00010æ\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bç\u0001\u0010è\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006ë\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/z1;", "Landroidx/compose/ui/input/pointer/u0;", "Landroidx/compose/ui/node/l0;", "layoutNode", "", "affectsLookahead", "forceRequest", "scheduleMeasureAndLayout", "", "N", "(Landroidx/compose/ui/node/l0;ZZZ)V", "a0", "(Landroidx/compose/ui/node/l0;ZZ)V", "l", "(Landroidx/compose/ui/node/l0;)V", "node", "r0", "o0", "C0", "Lo0/g;", "localPosition", "d0", "(J)J", "positionInWindow", "M", "u", "sendPointerUpdate", "i", "(Z)V", "Landroidx/compose/ui/unit/c;", "constraints", "J", "(Landroidx/compose/ui/node/l0;J)V", "l0", "(Landroidx/compose/ui/node/l0;Z)V", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/z1;", "Lkotlin/ParameterName;", "name", "canvas", "Landroidx/compose/ui/graphics/layer/c;", "parentLayer", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "explicitLayer", "Landroidx/compose/ui/node/y1;", "I", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/layer/c;)Landroidx/compose/ui/node/y1;", "M0", "()V", "h0", "O0", "", "oldSemanticsId", "e0", "(Landroidx/compose/ui/node/l0;I)V", "m", "Landroid/view/View;", "Landroidx/compose/ui/viewinterop/InteropView;", "view", "q", "(Landroid/view/View;)V", "listener", "K0", "(Lkotlin/jvm/functions/Function0;)V", "R", "Landroidx/compose/ui/node/z1$b;", "v", "(Landroidx/compose/ui/node/z1$b;)V", "Landroidx/compose/ui/platform/i3;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "session", "w0", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P", "U", "b0", "g0", "", "frameRate", "B0", "(F)V", "delta", "n0", "(J)V", "r", "Landroidx/compose/ui/text/font/x$b;", "x0", "()Landroidx/compose/ui/text/font/x$b;", "v0", "fontLoader", "getRoot", "()Landroidx/compose/ui/node/l0;", "root", "Landroidx/collection/q0;", "J0", "()Landroidx/collection/q0;", "layoutNodes", "Landroidx/compose/ui/node/n0;", "D0", "()Landroidx/compose/ui/node/n0;", "sharedDrawScope", "Landroidx/compose/ui/node/i2;", "F", "()Landroidx/compose/ui/node/i2;", "rootForTest", "Lq0/a;", "L0", "()Lq0/a;", "hapticFeedBack", "Lr0/c;", "z", "()Lr0/c;", "inputModeManager", "Landroidx/compose/ui/platform/j1;", "E0", "()Landroidx/compose/ui/platform/j1;", "clipboardManager", "Landroidx/compose/ui/platform/h1;", "A", "()Landroidx/compose/ui/platform/h1;", "clipboard", "Landroidx/compose/ui/platform/c;", "p", "()Landroidx/compose/ui/platform/c;", "accessibilityManager", "Landroidx/compose/ui/graphics/f3;", "q0", "()Landroidx/compose/ui/graphics/f3;", "graphicsContext", "Landroidx/compose/ui/platform/b5;", "E", "()Landroidx/compose/ui/platform/b5;", "textToolbar", "Landroidx/compose/ui/autofill/u;", "S", "()Landroidx/compose/ui/autofill/u;", "autofillTree", "Landroidx/compose/ui/autofill/j;", "w", "()Landroidx/compose/ui/autofill/j;", "autofill", "Landroidx/compose/ui/autofill/q;", "Q", "()Landroidx/compose/ui/autofill/q;", "autofillManager", "Landroidx/compose/ui/unit/e;", "a", "()Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/input/a1;", "h", "()Landroidx/compose/ui/text/input/a1;", "textInputService", "Landroidx/compose/ui/platform/v4;", "W", "()Landroidx/compose/ui/platform/v4;", "softwareKeyboardController", "Landroidx/compose/ui/input/pointer/c0;", "f0", "()Landroidx/compose/ui/input/pointer/c0;", "pointerIconService", "Landroidx/compose/ui/semantics/d0;", "b", "()Landroidx/compose/ui/semantics/d0;", "semanticsOwner", "Landroidx/compose/ui/focus/y;", "Y", "()Landroidx/compose/ui/focus/y;", "focusOwner", "Landroidx/compose/ui/platform/s5;", "F0", "()Landroidx/compose/ui/platform/s5;", "windowInfo", "Landroidx/compose/runtime/retain/z;", "y0", "()Landroidx/compose/runtime/retain/z;", "retainedValuesStore", "Landroidx/compose/ui/spatial/j;", "m0", "()Landroidx/compose/ui/spatial/j;", "rectManager", "Landroidx/compose/ui/text/font/y$b;", "s0", "()Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "layoutDirection", "La1/e;", "e", "()La1/e;", "localeList", "V", "()Z", "i0", "showLayoutBounds", "", "t0", "()J", "measureIteration", "Landroidx/compose/ui/platform/l5;", "c", "()Landroidx/compose/ui/platform/l5;", "viewConfiguration", "Landroidx/compose/ui/node/b2;", "B", "()Landroidx/compose/ui/node/b2;", "snapshotObserver", "Landroidx/compose/ui/modifier/h;", "D", "()Landroidx/compose/ui/modifier/h;", "modifierLocalManager", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroidx/compose/ui/layout/t2$a;", "k0", "()Landroidx/compose/ui/layout/t2$a;", "placementScope", "Landroidx/compose/ui/draganddrop/d;", "z0", "()Landroidx/compose/ui/draganddrop/d;", "dragAndDropManager", "Landroidx/compose/ui/node/x1;", "y", "()Landroidx/compose/ui/node/x1;", "outOfFrameExecutor", "T", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface z1 extends androidx.compose.ui.input.pointer.u0 {

    @qd.l
    public static final a T = a.f34915a;

    /* JADX INFO: compiled from: Owner.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\u0005\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/node/z1$a;", "", "<init>", "()V", "", "b", "Z", "a", "()Z", "(Z)V", "enableExtraAssertions", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f34915a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static boolean f34916b;

        private a() {
        }

        public final boolean a() {
            return f34916b;
        }

        public final void b(boolean z10) {
            f34916b = z10;
        }
    }

    /* JADX INFO: compiled from: Owner.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/z1$b;", "", "", "r", "()V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {
        void r();
    }

    static /* synthetic */ void P0(z1 z1Var, l0 l0Var, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestMeasure");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        if ((i10 & 8) != 0) {
            z12 = true;
        }
        z1Var.N(l0Var, z10, z11, z12);
    }

    static /* synthetic */ void c0(z1 z1Var, l0 l0Var, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestRelayout");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        z1Var.a0(l0Var, z10, z11);
    }

    static /* synthetic */ void j(z1 z1Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: measureAndLayout");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        z1Var.i(z10);
    }

    static /* synthetic */ y1 p0(z1 z1Var, Function2 function2, Function0 function0, androidx.compose.ui.graphics.layer.c cVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLayer");
        }
        if ((i10 & 4) != 0) {
            cVar = null;
        }
        return z1Var.I(function2, function0, cVar);
    }

    static /* synthetic */ void s(z1 z1Var, l0 l0Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceMeasureTheSubtree");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        z1Var.l0(l0Var, z10);
    }

    @Deprecated(message = "fontLoader is deprecated, use fontFamilyResolver", replaceWith = @ReplaceWith(expression = "fontFamilyResolver", imports = {}))
    static /* synthetic */ void v0() {
    }

    @qd.l
    androidx.compose.ui.platform.h1 A();

    @qd.l
    b2 B();

    default void B0(float f10) {
    }

    void C0(@qd.l l0 l0Var);

    @qd.l
    androidx.compose.ui.modifier.h D();

    @qd.l
    n0 D0();

    @qd.l
    b5 E();

    @qd.l
    androidx.compose.ui.platform.j1 E0();

    @qd.l
    i2 F();

    @qd.l
    s5 F0();

    @qd.l
    y1 I(@qd.l Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> function2, @qd.l Function0<Unit> function0, @qd.m androidx.compose.ui.graphics.layer.c cVar);

    void J(@qd.l l0 l0Var, long j10);

    @qd.l
    androidx.collection.q0<l0> J0();

    void K0(@qd.l Function0<Unit> function0);

    @qd.l
    q0.a L0();

    long M(long j10);

    void M0();

    void N(@qd.l l0 l0Var, boolean z10, boolean z11, boolean z12);

    void O0(@qd.l l0 l0Var);

    default void P() {
    }

    @qd.m
    androidx.compose.ui.autofill.q Q();

    void R();

    @qd.l
    androidx.compose.ui.autofill.u S();

    default void U() {
    }

    boolean V();

    @qd.l
    v4 W();

    @qd.l
    androidx.compose.ui.focus.y Y();

    @qd.l
    androidx.compose.ui.unit.e a();

    void a0(@qd.l l0 l0Var, boolean z10, boolean z11);

    @qd.l
    androidx.compose.ui.semantics.d0 b();

    default void b0() {
    }

    @qd.l
    l5 c();

    long d0(long j10);

    @qd.l
    a1.e e();

    default void e0(@qd.l l0 l0Var, int i10) {
    }

    @qd.l
    androidx.compose.ui.input.pointer.c0 f0();

    default void g0() {
    }

    @qd.l
    CoroutineContext getCoroutineContext();

    @qd.l
    androidx.compose.ui.unit.x getLayoutDirection();

    @qd.l
    l0 getRoot();

    @qd.l
    androidx.compose.ui.text.input.a1 h();

    void h0(@qd.l l0 l0Var);

    void i(boolean z10);

    @androidx.annotation.c1({c1.a.LIBRARY})
    @a0
    void i0(boolean z10);

    @qd.l
    default t2.a k0() {
        return androidx.compose.ui.layout.u2.b(this);
    }

    void l(@qd.l l0 l0Var);

    void l0(@qd.l l0 l0Var, boolean z10);

    default void m(@qd.l l0 l0Var, int i10) {
    }

    @qd.l
    androidx.compose.ui.spatial.j m0();

    default void n0(long j10) {
    }

    void o0(@qd.l l0 l0Var);

    @qd.l
    androidx.compose.ui.platform.c p();

    @androidx.compose.ui.x
    void q(@qd.l View view);

    @qd.l
    f3 q0();

    default void r() {
    }

    void r0(@qd.l l0 l0Var);

    @qd.l
    y.b s0();

    long t0();

    void u(@qd.l l0 l0Var);

    void v(@qd.l b bVar);

    @qd.m
    androidx.compose.ui.autofill.j w();

    @qd.m
    Object w0(@qd.l Function2<? super i3, ? super Continuation<?>, ? extends Object> function2, @qd.l Continuation<?> continuation);

    @qd.l
    x.b x0();

    @qd.m
    default x1 y() {
        return null;
    }

    @qd.l
    androidx.compose.runtime.retain.z y0();

    @qd.l
    r0.c z();

    @qd.l
    androidx.compose.ui.draganddrop.d z0();
}