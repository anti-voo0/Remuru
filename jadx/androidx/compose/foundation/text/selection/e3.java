package androidx.compose.foundation.text.selection;

import android.view.KeyEvent;
import androidx.compose.foundation.text.input.internal.e7;
import androidx.compose.foundation.text.q8;
import androidx.compose.foundation.text.r6;
import androidx.compose.foundation.text.selection.w0;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.text.f;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;

/* JADX INFO: compiled from: SelectionManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u0010*\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\"\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J)\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\u00062\u0006\u0010(\u001a\u00020%2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010.\u001a\u00020-H\u0000¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0017H\u0000¢\u0006\u0004\b2\u00103J5\u00109\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\n\u0012\b\u0012\u0004\u0012\u00020)08072\u0006\u00105\u001a\u0002042\b\u00106\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u001eH\u0000¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0006H\u0000¢\u0006\u0004\b=\u0010\bJ\u000f\u0010>\u001a\u00020\u001eH\u0000¢\u0006\u0004\b>\u0010<J\u000f\u0010?\u001a\u00020\u001eH\u0000¢\u0006\u0004\b?\u0010<J\u0011\u0010A\u001a\u0004\u0018\u00010@H\u0000¢\u0006\u0004\bA\u0010BJ\u001d\u0010D\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020C\u0018\u000107H\u0000¢\u0006\u0004\bD\u0010EJt\u0010L\u001a\u00020\u00062b\b\u0004\u0010\u0014\u001a\\\u0012\u0013\u0012\u001104¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(5\u0012\u0013\u0012\u00110@¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(I\u0012\u0013\u0012\u00110C¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(J\u0012\u0013\u0012\u00110\u001e¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020\u001e0FH\u0080\b¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0006H\u0000¢\u0006\u0004\bN\u0010\bJ\u000f\u0010O\u001a\u00020\u001eH\u0000¢\u0006\u0004\bO\u0010<J\r\u0010P\u001a\u00020\u0006¢\u0006\u0004\bP\u0010\bJ\u0015\u0010R\u001a\u00020Q2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\bR\u0010SJ1\u0010V\u001a\u00020\u001e2\b\u0010T\u001a\u0004\u0018\u00010\u00192\u0006\u0010U\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\bV\u0010WJ/\u0010X\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u001eH\u0001¢\u0006\u0004\bZ\u0010<J\u0015\u0010[\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b[\u0010\\R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u001c\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u001e0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010aRF\u0010m\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020\u00060e2\u0014\u0010f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020\u00060e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR$\u0010u\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR0\u0010y\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0006\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010h\u001a\u0004\bw\u0010j\"\u0004\bx\u0010lR&\u0010\u0081\u0001\u001a\u0004\u0018\u00010z8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R1\u0010\u008a\u0001\u001a\u00030\u0082\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u0012\u0005\b\u0089\u0001\u0010\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R*\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R1\u0010\u0098\u0001\u001a\u00020\u001e2\u0007\u0010\u0093\u0001\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\b\u0094\u0001\u0010a\u001a\u0005\b\u0095\u0001\u0010<\"\u0006\b\u0096\u0001\u0010\u0097\u0001R(\u0010\u009d\u0001\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0005\b\u009b\u0001\u0010<\"\u0006\b\u009c\u0001\u0010\u0097\u0001R!\u0010¡\u0001\u001a\u0004\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0005\b \u0001\u0010\u000fR\u001a\u0010U\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R5\u0010ª\u0001\u001a\u0004\u0018\u00010\u00172\t\u0010¤\u0001\u001a\u0004\u0018\u00010\u00178\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0005\b§\u0001\u00103\"\u0006\b¨\u0001\u0010©\u0001R2\u0010°\u0001\u001a\u00020\u00062\u0007\u0010\u0093\u0001\u001a\u00020\u00068B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0005\b«\u0001\u0010a\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R1\u0010µ\u0001\u001a\u00020\u00192\u0007\u0010\u0093\u0001\u001a\u00020\u00198@@BX\u0080\u008e\u0002¢\u0006\u0016\n\u0005\b±\u0001\u0010a\u001a\u0006\b²\u0001\u0010³\u0001\"\u0005\b´\u0001\u0010\\R1\u0010¹\u0001\u001a\u00020\u00192\u0007\u0010\u0093\u0001\u001a\u00020\u00198@@BX\u0080\u008e\u0002¢\u0006\u0016\n\u0005\b¶\u0001\u0010a\u001a\u0006\b·\u0001\u0010³\u0001\"\u0005\b¸\u0001\u0010\\R6\u0010¿\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00198F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bº\u0001\u0010a\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R6\u0010Ã\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00198F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÀ\u0001\u0010a\u001a\u0006\bÁ\u0001\u0010¼\u0001\"\u0006\bÂ\u0001\u0010¾\u0001R8\u0010É\u0001\u001a\u0005\u0018\u00010Ä\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010Ä\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÅ\u0001\u0010a\u001a\u0006\b\u009a\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R6\u0010Í\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00198F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÊ\u0001\u0010a\u001a\u0006\bË\u0001\u0010¼\u0001\"\u0006\bÌ\u0001\u0010¾\u0001R2\u0010Õ\u0001\u001a\u0004\u0018\u00010%8\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bÎ\u0001\u0010Ï\u0001\u0012\u0005\bÔ\u0001\u0010\b\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R\u0019\u0010×\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010\u009a\u0001R,\u0010ß\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R,\u0010ç\u0001\u001a\u0005\u0018\u00010à\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0006\bå\u0001\u0010æ\u0001R1\u0010ë\u0001\u001a\u00020\u001e2\u0007\u0010¤\u0001\u001a\u00020\u001e8\u0000@@X\u0080\u000e¢\u0006\u0017\n\u0006\bè\u0001\u0010\u009a\u0001\u001a\u0005\bé\u0001\u0010<\"\u0006\bê\u0001\u0010\u0097\u0001R\u0016\u0010í\u0001\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bì\u0001\u0010<R\u0016\u0010ï\u0001\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bî\u0001\u0010<R-\u0010J\u001a\u0004\u0018\u00010)2\t\u0010¤\u0001\u001a\u0004\u0018\u00010)8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R)\u0010ö\u0001\u001a\u00020\u001e2\u0007\u0010¤\u0001\u001a\u00020\u001e8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bô\u0001\u0010<\"\u0006\bõ\u0001\u0010\u0097\u0001R\u0014\u0010ù\u0001\u001a\u00020\u00108F¢\u0006\b\u001a\u0006\b÷\u0001\u0010ø\u0001R\u0014\u0010û\u0001\u001a\u00020\u00108F¢\u0006\b\u001a\u0006\bú\u0001\u0010ø\u0001R\u0015\u0010ÿ\u0001\u001a\u00030ü\u00018F¢\u0006\b\u001a\u0006\bý\u0001\u0010þ\u0001R\u0015\u0010\u0081\u0002\u001a\u00030ü\u00018F¢\u0006\b\u001a\u0006\b\u0080\u0002\u0010þ\u0001¨\u0006\u0082\u0002"}, d2 = {"Landroidx/compose/foundation/text/selection/e3;", "", "Landroidx/compose/foundation/text/selection/b4;", "selectionRegistrar", "<init>", "(Landroidx/compose/foundation/text/selection/b4;)V", "", "j1", "()V", "l1", "k1", "p1", "o1", "Lo0/j;", "R", "()Lo0/j;", "Landroidx/compose/ui/g0;", "J", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "Lkotlin/Function0;", "block", "D0", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/j0;", "layoutCoordinates", "Lo0/g;", "offset", "L", "(Landroidx/compose/ui/layout/j0;J)J", "position", "", "isStartHandle", "Landroidx/compose/foundation/text/selection/c1;", "adjustment", "i1", "(JZLandroidx/compose/foundation/text/selection/c1;)V", "previousHandlePosition", "Landroidx/compose/foundation/text/selection/f2;", "o0", "(JJZ)Landroidx/compose/foundation/text/selection/f2;", "selectionLayout", "Landroidx/compose/foundation/text/selection/w0;", "newSelection", "K0", "(Landroidx/compose/foundation/text/selection/f2;Landroidx/compose/foundation/text/selection/w0;)V", "Landroidx/compose/foundation/text/selection/w0$a;", "anchor", "Landroidx/compose/foundation/text/selection/t0;", "P", "(Landroidx/compose/foundation/text/selection/w0$a;)Landroidx/compose/foundation/text/selection/t0;", "G0", "()Landroidx/compose/ui/layout/j0;", "", "selectableId", "previousSelection", "Lkotlin/Pair;", "Landroidx/collection/e1;", "I0", "(JLandroidx/compose/foundation/text/selection/w0;)Lkotlin/Pair;", "z0", "()Z", "H0", "C0", "B0", "Landroidx/compose/ui/text/f;", "m0", "()Landroidx/compose/ui/text/f;", "Landroidx/compose/ui/text/t4;", "T", "()Lkotlin/Pair;", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "text", "selection", "isLastSelectable", "O", "(Lkotlin/jvm/functions/Function4;)V", "M", "K", "E0", "Landroidx/compose/foundation/text/r6;", "x0", "(Z)Landroidx/compose/foundation/text/r6;", "newPosition", "previousPosition", "n1", "(Lo0/g;JZLandroidx/compose/foundation/text/selection/c1;)Z", "m1", "(JJZLandroidx/compose/foundation/text/selection/c1;)Z", "h1", "J0", "(J)V", "a", "Landroidx/compose/foundation/text/selection/b4;", "Landroidx/compose/runtime/e5;", "b", "Landroidx/compose/runtime/e5;", "_selection", "c", "_isInTouchMode", "Lkotlin/Function1;", "newOnSelectionChange", "d", "Lkotlin/jvm/functions/Function1;", "h0", "()Lkotlin/jvm/functions/Function1;", "X0", "(Lkotlin/jvm/functions/Function1;)V", "onSelectionChange", "Lq0/a;", "e", "Lq0/a;", "d0", "()Lq0/a;", "T0", "(Lq0/a;)V", "hapticFeedBack", "f", "g0", "W0", "onCopyHandler", "Landroidx/compose/ui/platform/b5;", "g", "Landroidx/compose/ui/platform/b5;", "u0", "()Landroidx/compose/ui/platform/b5;", "f1", "(Landroidx/compose/ui/platform/b5;)V", "textToolbar", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "h", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "v0", "()Landroidx/compose/foundation/text/contextmenu/modifier/u;", "g1", "(Landroidx/compose/foundation/text/contextmenu/modifier/u;)V", "w0", "toolbarRequester", "Landroidx/compose/ui/focus/k0;", "i", "Landroidx/compose/ui/focus/k0;", "c0", "()Landroidx/compose/ui/focus/k0;", "S0", "(Landroidx/compose/ui/focus/k0;)V", "focusRequester", "<set-?>", "j", "e0", "U0", "(Z)V", "hasFocus", "k", "Z", "p0", "c1", "shouldIgnoreCopyKeyEvent", "l", "Landroidx/compose/runtime/d9;", "W", "derivedContentRect", "m", "Lo0/g;", "value", "n", "Landroidx/compose/ui/layout/j0;", "Q", "L0", "(Landroidx/compose/ui/layout/j0;)V", "containerLayoutCoordinates", "o", "j0", "()Lkotlin/Unit;", "Z0", "(Lkotlin/Unit;)V", "positionChangeState", "p", "X", "()J", "O0", "dragBeginPosition", "q", "Y", "P0", "dragTotalDistance", "r", "t0", "()Lo0/g;", "e1", "(Lo0/g;)V", "startHandlePosition", "s", "b0", "R0", "endHandlePosition", "Landroidx/compose/foundation/text/m4;", "t", "()Landroidx/compose/foundation/text/m4;", "Q0", "(Landroidx/compose/foundation/text/m4;)V", "draggingHandle", "u", "V", "N0", "currentDragPosition", "v", "Landroidx/compose/foundation/text/selection/f2;", "k0", "()Landroidx/compose/foundation/text/selection/f2;", "a1", "(Landroidx/compose/foundation/text/selection/f2;)V", "l0", "previousSelectionLayout", "w", "isLongPressOrClickSelection", "Lkotlinx/coroutines/r0;", "x", "Lkotlinx/coroutines/r0;", "U", "()Lkotlinx/coroutines/r0;", "M0", "(Lkotlinx/coroutines/r0;)V", "coroutineScope", "Landroidx/compose/foundation/text/selection/b0;", "y", "Landroidx/compose/foundation/text/selection/b0;", "i0", "()Landroidx/compose/foundation/text/selection/b0;", "Y0", "(Landroidx/compose/foundation/text/selection/b0;)V", "platformSelectionBehaviors", "z", "r0", "d1", "showToolbar", "y0", "isDraggingInProgress", "q0", "shouldShowMagnifier", "n0", "()Landroidx/compose/foundation/text/selection/w0;", "b1", "(Landroidx/compose/foundation/text/selection/w0;)V", "A0", "V0", "isInTouchMode", "f0", "()Landroidx/compose/ui/g0;", "modifier", "S", "contextMenuAreaModifier", "", "s0", "()F", "startHandleLineHeight", "a0", "endHandleLineHeight", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 8 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 9 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 10 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1372:1\n766#1,3:1399\n769#1,2:1405\n767#1,9:1411\n776#1,9:1423\n785#1:1433\n766#1,3:1473\n769#1,2:1479\n767#1,9:1485\n776#1,9:1497\n785#1:1507\n766#1,3:1509\n769#1,2:1515\n767#1,9:1521\n776#1,9:1533\n785#1:1543\n85#2:1373\n117#2,2:1374\n85#2:1376\n85#2:1377\n117#2,2:1378\n85#2:1380\n117#2,2:1381\n85#2:1383\n117#2,2:1384\n85#2:1386\n117#2,2:1387\n85#2:1389\n117#2,2:1390\n85#2:1392\n117#2,2:1393\n85#2:1396\n117#2,2:1397\n1#3:1395\n1#3:1561\n388#4,3:1402\n391#4,4:1407\n388#4,3:1476\n391#4,4:1481\n388#4,3:1512\n391#4,4:1517\n388#4,7:1544\n71#5,3:1420\n75#5:1432\n270#5,2:1445\n35#5,5:1447\n272#5:1452\n88#5:1453\n35#5,5:1454\n89#5:1459\n35#5,5:1460\n103#5:1465\n35#5,5:1466\n104#5:1471\n71#5,3:1494\n75#5:1506\n71#5,3:1530\n75#5:1542\n71#5,5:1551\n440#5,2:1556\n35#5,3:1558\n39#5:1562\n442#5:1563\n71#5,5:1570\n35#5,5:1576\n103#5:1581\n35#5,5:1582\n104#5:1587\n103#5:1588\n35#5,5:1589\n104#5:1594\n278#6:1434\n278#6:1435\n278#6:1575\n273#6:1605\n109#7,5:1436\n97#7,4:1441\n85#7,5:1595\n1580#8:1472\n1580#8:1508\n57#9,6:1564\n425#10:1600\n425#10:1606\n425#10:1607\n54#11:1601\n59#11:1603\n85#12:1602\n90#12:1604\n*S KotlinDebug\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager\n*L\n435#1:1399,3\n435#1:1405,2\n435#1:1411,9\n435#1:1423,9\n435#1:1433\n692#1:1473,3\n692#1:1479,2\n692#1:1485,9\n692#1:1497,9\n692#1:1507\n723#1:1509,3\n723#1:1515,2\n723#1:1521,9\n723#1:1533,9\n723#1:1543\n150#1:1373\n150#1:1374,2\n188#1:1376\n237#1:1377\n237#1:1378,2\n243#1:1380\n243#1:1381,2\n250#1:1383\n250#1:1384,2\n258#1:1386\n258#1:1387,2\n266#1:1389\n266#1:1390,2\n273#1:1392\n273#1:1393,2\n296#1:1396\n296#1:1397,2\n860#1:1561\n435#1:1402,3\n435#1:1407,4\n692#1:1476,3\n692#1:1481,4\n723#1:1512,3\n723#1:1517,4\n768#1:1544,7\n435#1:1420,3\n435#1:1432\n569#1:1445,2\n569#1:1447,5\n569#1:1452\n592#1:1453\n592#1:1454,5\n592#1:1459\n619#1:1460,5\n679#1:1465\n679#1:1466,5\n679#1:1471\n692#1:1494,3\n692#1:1506\n723#1:1530,3\n723#1:1542\n775#1:1551,5\n860#1:1556,2\n860#1:1558,3\n860#1:1562\n860#1:1563\n1125#1:1570,5\n1143#1:1576,5\n1158#1:1581\n1158#1:1582,5\n1158#1:1587\n1170#1:1588\n1170#1:1589,5\n1170#1:1594\n534#1:1434\n546#1:1435\n1132#1:1575\n340#1:1605\n558#1:1436,5\n559#1:1441,4\n206#1:1595,5\n691#1:1472\n722#1:1508\n875#1:1564,6\n319#1:1600\n405#1:1606\n422#1:1607\n329#1:1601\n329#1:1603\n329#1:1602\n329#1:1604\n*E\n"})
public final class e3 {
    public static final int A = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b4 f15356a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private q0.a f15360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private Function1<? super androidx.compose.ui.text.f, Unit> f15361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.platform.b5 f15362g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f15366k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private o0.g f15368m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.j0 f15369n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15371p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15372q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15373r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15374s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15375t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15376u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private f2 f15377v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f15378w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.r0 f15379x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private b0 f15380y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f15381z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<w0> f15357b = y8.g(null, null, 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<Boolean> f15358c = y8.g(Boolean.TRUE, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private Function1<? super w0, Unit> f15359d = new Function1() { // from class: androidx.compose.foundation.text.selection.z2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            this.f15805a.b1((w0) obj);
            return Unit.f107790a;
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.text.contextmenu.modifier.u f15363h = new androidx.compose.foundation.text.contextmenu.modifier.v();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.focus.k0 f15364i = new androidx.compose.ui.focus.k0();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15365j = y8.g(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final d9 f15367l = t8.e(new Function0() { // from class: androidx.compose.foundation.text.selection.a3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return e3.a(this.f15290a);
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15370o = t8.k(Unit.f107790a, t8.o());

    /* JADX INFO: compiled from: SelectionManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo0/g;", "clickLocation", "", "<anonymous>", "(Lo0/g;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionManager$contextMenuAreaModifier$1", f = "SelectionManager.kt", i = {}, l = {org.objectweb.asm.w.C3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<o0.g, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ long f15383b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = e3.this.new a(continuation);
            aVar.f15383b = ((o0.g) obj).B();
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(o0.g gVar, Continuation<? super Unit> continuation) {
            return j(gVar.B(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15382a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long j10 = this.f15383b;
                Pair<androidx.compose.ui.text.f, androidx.compose.ui.text.t4> pairT = e3.this.T();
                if (pairT != null) {
                    e3 e3Var = e3.this;
                    androidx.compose.ui.text.f fVarA = pairT.a();
                    long jR = pairT.b().r();
                    b0 b0VarI0 = e3Var.i0();
                    if (b0VarI0 != null) {
                        o0.g gVarD = o0.g.d(j10);
                        this.f15382a = 1;
                        if (b0VarI0.a(fVarA, jR, gVarD, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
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

        public final Object j(long j10, Continuation<? super Unit> continuation) {
            return ((a) create(o0.g.d(j10), continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SelectionManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionManager$contextMenuAreaModifier$2", f = "SelectionManager.kt", i = {}, l = {215}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15385a;

        b(Continuation<? super b> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return e3.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15385a;
            if (i10 == 0) {
                ResultKt.n(obj);
                Pair<androidx.compose.ui.text.f, androidx.compose.ui.text.t4> pairT = e3.this.T();
                if (pairT != null) {
                    e3 e3Var = e3.this;
                    androidx.compose.ui.text.f fVarA = pairT.a();
                    long jR = pairT.b().r();
                    b0 b0VarI0 = e3Var.i0();
                    if (b0VarI0 != null) {
                        this.f15385a = 1;
                        if (b0VarI0.b(fVarA, jR, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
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

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager\n*L\n1#1,102:1\n1129#2:103\n*E\n"})
    public static final class c<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.collection.e2 f15387a;

        public c(androidx.collection.e2 e2Var) {
            this.f15387a = e2Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(Integer.valueOf(this.f15387a.n(((Number) t10).longValue())), Integer.valueOf(this.f15387a.n(((Number) t11).longValue())));
        }
    }

    /* JADX INFO: compiled from: SelectionManager.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"androidx/compose/foundation/text/selection/e3$d", "Landroidx/compose/foundation/text/r6;", "", "e", "()V", "Lo0/g;", "point", "a", "(J)V", "startPoint", "Landroidx/compose/foundation/text/selection/c1;", "selectionAdjustment", "c", "(JLandroidx/compose/foundation/text/selection/c1;)V", "delta", "b", "d", "onStop", "onCancel", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager$handleDragObserver$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,1372:1\n278#2:1373\n278#2:1384\n72#3,5:1374\n72#3,5:1379\n*S KotlinDebug\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager$handleDragObserver$1\n*L\n910#1:1373\n945#1:1384\n928#1:1374,5\n938#1:1379,5\n*E\n"})
    public static final class d implements r6 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f15388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e3 f15389b;

        d(boolean z10, e3 e3Var) {
            this.f15388a = z10;
            this.f15389b = e3Var;
        }

        private final void e() {
            this.f15389b.d1(true);
            this.f15389b.Q0(null);
            this.f15389b.N0(null);
        }

        @Override // androidx.compose.foundation.text.r6
        public void a(long j10) {
            w0 w0VarN0;
            androidx.compose.ui.layout.j0 j0VarO;
            if ((this.f15388a ? this.f15389b.t0() : this.f15389b.b0()) == null || (w0VarN0 = this.f15389b.n0()) == null) {
                return;
            }
            t0 t0VarP = this.f15389b.P(this.f15388a ? w0VarN0.h() : w0VarN0.f());
            if (t0VarP == null || (j0VarO = t0VarP.O()) == null) {
                return;
            }
            long jH = t0VarP.h(w0VarN0, this.f15388a);
            if ((9223372034707292159L & jH) == o0.d.f114479d) {
                return;
            }
            long jA = d2.a(jH);
            e3 e3Var = this.f15389b;
            e3Var.N0(o0.g.d(e3Var.G0().w0(j0VarO, jA)));
            this.f15389b.Q0(this.f15388a ? androidx.compose.foundation.text.m4.SelectionStart : androidx.compose.foundation.text.m4.SelectionEnd);
            this.f15389b.d1(false);
        }

        @Override // androidx.compose.foundation.text.r6
        public void b(long j10) {
            if (this.f15389b.Z() == null) {
                return;
            }
            e3 e3Var = this.f15389b;
            e3Var.P0(o0.g.w(e3Var.Y(), j10));
            long jW = o0.g.w(this.f15389b.X(), this.f15389b.Y());
            if (this.f15389b.n1(o0.g.d(jW), this.f15389b.X(), this.f15388a, c1.f15314a.l())) {
                this.f15389b.O0(jW);
                e3 e3Var2 = this.f15389b;
                o0.g.f114490b.getClass();
                e3Var2.P0(o0.g.f114491c);
            }
        }

        @Override // androidx.compose.foundation.text.r6
        public void c(long j10, c1 c1Var) {
            if (this.f15389b.Z() == null) {
                return;
            }
            w0 w0VarN0 = this.f15389b.n0();
            Intrinsics.m(w0VarN0);
            Object objN = this.f15389b.f15356a.y().n((this.f15388a ? w0VarN0.h() : w0VarN0.f()).h());
            if (objN == null) {
                androidx.compose.foundation.internal.g.j("SelectionRegistrar should contain the current selection's selectableIds");
                throw new KotlinNothingValueException();
            }
            t0 t0Var = (t0) objN;
            androidx.compose.ui.layout.j0 j0VarO = t0Var.O();
            if (j0VarO == null) {
                androidx.compose.foundation.internal.g.j("Current selectable should have layout coordinates.");
                throw new KotlinNothingValueException();
            }
            long jH = t0Var.h(w0VarN0, this.f15388a);
            if ((9223372034707292159L & jH) == o0.d.f114479d) {
                return;
            }
            long jA = d2.a(jH);
            e3 e3Var = this.f15389b;
            e3Var.O0(e3Var.G0().w0(j0VarO, jA));
            e3 e3Var2 = this.f15389b;
            o0.g.f114490b.getClass();
            e3Var2.P0(o0.g.f114491c);
        }

        @Override // androidx.compose.foundation.text.r6
        public void d() {
            e();
        }

        @Override // androidx.compose.foundation.text.r6
        public void onCancel() {
            e();
        }

        @Override // androidx.compose.foundation.text.r6
        public void onStop() {
            e();
        }
    }

    /* JADX INFO: compiled from: SelectionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class e implements Function1<androidx.compose.ui.input.key.c, Boolean> {
        e() {
        }

        public final Boolean d(KeyEvent keyEvent) {
            boolean z10;
            if (e3.this.p0() || !u3.u(keyEvent)) {
                z10 = false;
            } else {
                e3.this.M();
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.input.key.c cVar) {
            return d(cVar.h());
        }
    }

    /* JADX INFO: compiled from: SelectionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class f implements PointerInputEventHandler {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f15392b;

        /* JADX INFO: compiled from: SelectionManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1$1", f = "SelectionManager.kt", i = {0}, l = {1001, 1007}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"}, v = 1)
        static final class a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f15393b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private /* synthetic */ Object f15394c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e3 f15395d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f15396e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e3 e3Var, Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f15395d = e3Var;
                this.f15396e = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f15395d, this.f15396e, continuation);
                aVar.f15394c = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
            
                if (r11 == r0) goto L16;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                a aVar;
                androidx.compose.ui.input.pointer.c cVar;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f15393b;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) this.f15394c;
                    this.f15394c = cVar2;
                    this.f15393b = 1;
                    aVar = this;
                    obj = androidx.compose.foundation.gestures.j5.i(cVar2, false, null, aVar, 2, null);
                    if (obj != coroutineSingletons) {
                        cVar = cVar2;
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    aVar = this;
                    if (!((Boolean) obj).booleanValue() && !aVar.f15395d.y0()) {
                        aVar.f15396e.invoke();
                    }
                    return Unit.f107790a;
                }
                cVar = (androidx.compose.ui.input.pointer.c) this.f15394c;
                ResultKt.n(obj);
                aVar = this;
                androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Initial;
                aVar.f15394c = null;
                aVar.f15393b = 2;
                obj = androidx.compose.foundation.gestures.x1.u(cVar, (androidx.compose.ui.input.pointer.f0) obj, uVar, this);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                return ((a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        f(Function0<Unit> function0) {
            this.f15392b = function0;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objE = androidx.compose.foundation.gestures.z2.e(n0Var, new a(e3.this, this.f15392b, null), continuation);
            return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SelectionManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionManager$suggestSelectionForLongPressOrDoubleClick$2", f = "SelectionManager.kt", i = {}, l = {455}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15397a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<CharSequence> f15399c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<androidx.compose.ui.text.t4> f15400d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f15401e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Ref.ObjectRef<CharSequence> objectRef, Ref.ObjectRef<androidx.compose.ui.text.t4> objectRef2, Ref.LongRef longRef, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f15399c = objectRef;
            this.f15400d = objectRef2;
            this.f15401e = longRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e3.this.new g(this.f15399c, this.f15400d, this.f15401e, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            androidx.compose.ui.text.t4 t4Var;
            t0 t0Var;
            androidx.compose.ui.text.m4 m4VarG;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15397a;
            if (i10 == 0) {
                ResultKt.n(obj);
                b0 b0VarI0 = e3.this.i0();
                if (b0VarI0 == null) {
                    t4Var = null;
                    if (t4Var != null && !t4Var.equals(this.f15400d.f108336a) && (t0Var = (t0) e3.this.f15356a.y().n(this.f15401e.f108335a)) != null && t0Var.b() == this.f15399c.f108336a) {
                        m4VarG = t0Var.g();
                        if (m4VarG != null) {
                            return Unit.f107790a;
                        }
                        w0 w0Var = new w0(new w0.a(e2.a(m4VarG, (int) (t4Var.r() >> 32)), (int) (t4Var.r() >> 32), this.f15401e.f108335a), new w0.a(e2.a(m4VarG, (int) (t4Var.r() & 4294967295L)), (int) (t4Var.r() & 4294967295L), this.f15401e.f108335a), false, 4, null);
                        e3.this.f15356a.J(androidx.collection.f1.k(this.f15401e.f108335a, w0Var));
                        e3.this.h0().invoke(w0Var);
                        e3.this.a1(null);
                    }
                    return Unit.f107790a;
                }
                CharSequence charSequence = this.f15399c.f108336a;
                long jR = this.f15400d.f108336a.r();
                this.f15397a = 1;
                obj = b0VarI0.c(charSequence, jR, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            t4Var = (androidx.compose.ui.text.t4) obj;
            if (t4Var != null) {
                m4VarG = t0Var.g();
                if (m4VarG != null) {
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SelectionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {
        h(Object obj) {
            super(0, obj, e3.class, "toolbarCopy", "toolbarCopy()V", 0);
        }

        public final void i() {
            ((e3) this.receiver).k1();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            i();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SelectionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class i extends FunctionReferenceImpl implements Function0<Unit> {
        i(Object obj) {
            super(0, obj, e3.class, "selectAll", "selectAll$foundation()V", 0);
        }

        public final void i() {
            ((e3) this.receiver).H0();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            i();
            return Unit.f107790a;
        }
    }

    public e3(@qd.l b4 b4Var) {
        this.f15356a = b4Var;
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        this.f15371p = y8.g(o0.g.d(o0.g.f114491c), null, 2, null);
        aVar.getClass();
        this.f15372q = y8.g(o0.g.d(o0.g.f114491c), null, 2, null);
        this.f15373r = y8.g(null, null, 2, null);
        this.f15374s = y8.g(null, null, 2, null);
        this.f15375t = y8.g(null, null, 2, null);
        this.f15376u = y8.g(null, null, 2, null);
        b4Var.C(new Function1() { // from class: androidx.compose.foundation.text.selection.b3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e3.u(this.f15294a, ((Long) obj).longValue());
            }
        });
        b4Var.H(new Function4() { // from class: androidx.compose.foundation.text.selection.c3
            @Override // kotlin.jvm.functions.Function4
            public final Object H(Object obj, Object obj2, Object obj3, Object obj4) {
                return e3.v(this.f15328a, ((Boolean) obj).booleanValue(), (androidx.compose.ui.layout.j0) obj2, (o0.g) obj3, (c1) obj4);
            }
        });
        b4Var.G(new Function2() { // from class: androidx.compose.foundation.text.selection.d3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return e3.w(this.f15340a, ((Boolean) obj).booleanValue(), ((Long) obj2).longValue());
            }
        });
        b4Var.E(new Function6() { // from class: androidx.compose.foundation.text.selection.q2
            @Override // kotlin.jvm.functions.Function6
            public final Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return Boolean.valueOf(e3.x(this.f15594a, ((Boolean) obj).booleanValue(), (androidx.compose.ui.layout.j0) obj2, (o0.g) obj3, (o0.g) obj4, ((Boolean) obj5).booleanValue(), (c1) obj6));
            }
        });
        b4Var.F(new Function0() { // from class: androidx.compose.foundation.text.selection.r2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return e3.y(this.f15601a);
            }
        });
        b4Var.D(new Function1() { // from class: androidx.compose.foundation.text.selection.s2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e3.z(this.f15613a, ((Long) obj).longValue());
            }
        });
        b4Var.B(new Function1() { // from class: androidx.compose.foundation.text.selection.t2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e3.A(this.f15702a, ((Long) obj).longValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(e3 e3Var, long j10) {
        w0.a aVarF;
        w0.a aVarH;
        w0 w0VarN0 = e3Var.n0();
        if (w0VarN0 != null && (aVarH = w0VarN0.h()) != null && j10 == aVarH.h()) {
            e3Var.e1(null);
        }
        w0 w0VarN02 = e3Var.n0();
        if (w0VarN02 != null && (aVarF = w0VarN02.f()) != null && j10 == aVarF.h()) {
            e3Var.R0(null);
        }
        if (e3Var.f15356a.f().e(j10)) {
            e3Var.p1();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(e3 e3Var, Function1 function1, w0 w0Var) {
        e3Var.b1(w0Var);
        function1.invoke(w0Var);
        return Unit.f107790a;
    }

    private final androidx.compose.ui.g0 D0(androidx.compose.ui.g0 g0Var, Function0<Unit> function0) {
        return androidx.compose.ui.input.pointer.a1.e(g0Var, Unit.f107790a, new f(function0));
    }

    private static final Unit F0(e3 e3Var, w0 w0Var) {
        e3Var.b1(w0Var);
        return Unit.f107790a;
    }

    private final androidx.compose.ui.g0 J(androidx.compose.ui.g0 g0Var) {
        return androidx.compose.foundation.k2.f9690b ? u3.l(g0Var, this) : g0Var;
    }

    private final void K0(f2 f2Var, w0 w0Var) {
        q0.a aVar;
        if (h1() && (aVar = this.f15360e) != null) {
            q0.b.f118198b.getClass();
            aVar.a(q0.d.f118202a.j());
        }
        this.f15356a.J(f2Var.n(w0Var));
        this.f15359d.invoke(w0Var);
    }

    private final long L(androidx.compose.ui.layout.j0 j0Var, long j10) {
        androidx.compose.ui.layout.j0 j0Var2 = this.f15369n;
        if (j0Var2 != null && j0Var2.z()) {
            return G0().w0(j0Var, j10);
        }
        o0.g.f114490b.getClass();
        return o0.g.f114493e;
    }

    private static final o0.j N(e3 e3Var) {
        return e3Var.R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N0(o0.g gVar) {
        this.f15376u.setValue(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O0(long j10) {
        this.f15371p.setValue(o0.g.d(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P0(long j10) {
        this.f15372q.setValue(o0.g.d(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0(androidx.compose.foundation.text.m4 m4Var) {
        this.f15375t.setValue(m4Var);
    }

    private final o0.j R() {
        androidx.compose.ui.layout.j0 j0Var;
        j0();
        if (n0() != null && (j0Var = this.f15369n) != null && j0Var.z()) {
            List<t0> listK = this.f15356a.K(G0());
            ArrayList arrayList = new ArrayList(listK.size());
            int size = listK.size();
            for (int i10 = 0; i10 < size; i10++) {
                t0 t0Var = listK.get(i10);
                w0 w0Var = (w0) this.f15356a.f().n(t0Var.k());
                Pair pair = w0Var != null ? new Pair(t0Var, w0Var) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            List listM = i3.m(arrayList);
            if (!listM.isEmpty()) {
                o0.j jVarO = i3.o(listM, j0Var);
                if (!Intrinsics.g(jVarO, i3.f15494a)) {
                    o0.j jVarK = i3.q(j0Var).K(jVarO);
                    if (jVarK.x() - jVarK.t() >= 0.0f && jVarK.j() - jVarK.B() >= 0.0f) {
                        o0.j jVarT = jVarK.T(androidx.compose.ui.layout.k0.h(j0Var));
                        return o0.j.h(jVarT, 0.0f, 0.0f, 0.0f, (d2.b() * 4) + jVarT.j(), 7, null);
                    }
                }
            }
        }
        return null;
    }

    private final void R0(o0.g gVar) {
        this.f15374s.setValue(gVar);
    }

    private final o0.j W() {
        return (o0.j) this.f15367l.getValue();
    }

    private final void Z0(Unit unit) {
        this.f15370o.setValue(unit);
    }

    public static o0.j a(e3 e3Var) {
        return e3Var.R();
    }

    private final void e1(o0.g gVar) {
        this.f15373r.setValue(gVar);
    }

    public static Unit g(e3 e3Var, androidx.compose.ui.layout.j0 j0Var) {
        e3Var.L0(j0Var);
        return Unit.f107790a;
    }

    private final void i1(long j10, boolean z10, c1 c1Var) {
        this.f15377v = null;
        o0.g.f114490b.getClass();
        m1(j10, o0.g.f114493e, z10, c1Var);
    }

    private final Unit j0() {
        this.f15370o.getValue();
        return Unit.f107790a;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, androidx.compose.ui.text.f] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, androidx.compose.ui.text.t4] */
    private final void j1() {
        int iNextIndex;
        kotlinx.coroutines.r0 r0Var;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.LongRef longRef = new Ref.LongRef();
        List<t0> listK = this.f15356a.K(G0());
        ListIterator<t0> listIterator = listK.listIterator(listK.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            w0 w0Var = (w0) this.f15356a.f().n(listIterator.previous().k());
            if (w0Var != null && w0Var.h().g() != w0Var.f().g()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex != -1) {
            int size = listK.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                }
                t0 t0Var = listK.get(i10);
                w0 w0Var2 = (w0) this.f15356a.f().n(t0Var.k());
                if (w0Var2 != null) {
                    ?? B = t0Var.b();
                    long jB = androidx.compose.ui.text.u4.b(w0Var2.h().g(), w0Var2.f().g());
                    boolean z10 = i10 >= iNextIndex;
                    long jK = t0Var.k();
                    if (z10) {
                        objectRef.f108336a = B;
                        objectRef2.f108336a = androidx.compose.ui.text.t4.b(jB);
                        longRef.f108335a = jK;
                    }
                } else {
                    i10++;
                }
            }
        }
        T t10 = objectRef.f108336a;
        if (t10 == 0 || objectRef2.f108336a == 0 || longRef.f108335a == 0 || ((CharSequence) t10).length() <= 0 || (r0Var = this.f15379x) == null) {
            return;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new g(objectRef, objectRef2, longRef, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k1() {
        M();
        E0();
    }

    public static Unit l(e3 e3Var) {
        e3Var.E0();
        return Unit.f107790a;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void l0() {
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void l1() {
        o0.g gVarD;
        w0.a aVarF;
        w0.a aVarH;
        w0 w0VarN0 = n0();
        androidx.compose.ui.layout.j0 j0Var = this.f15369n;
        o0.g gVar = null;
        t0 t0VarP = (w0VarN0 == null || (aVarH = w0VarN0.h()) == null) ? null : P(aVarH);
        t0 t0VarP2 = (w0VarN0 == null || (aVarF = w0VarN0.f()) == null) ? null : P(aVarF);
        androidx.compose.ui.layout.j0 j0VarO = t0VarP != null ? t0VarP.O() : null;
        androidx.compose.ui.layout.j0 j0VarO2 = t0VarP2 != null ? t0VarP2.O() : null;
        if (w0VarN0 == null || j0Var == null || !j0Var.z() || (j0VarO == null && j0VarO2 == null)) {
            e1(null);
            R0(null);
            return;
        }
        o0.j jVarQ = i3.q(j0Var);
        if (j0VarO != null) {
            long jH = t0VarP.h(w0VarN0, true);
            if ((jH & 9223372034707292159L) == o0.d.f114479d) {
                gVarD = null;
            } else {
                gVarD = o0.g.d(j0Var.w0(j0VarO, jH));
                long jB = gVarD.B();
                if (Z() != androidx.compose.foundation.text.m4.SelectionStart && !i3.g(jVarQ, jB)) {
                }
            }
        }
        e1(gVarD);
        if (j0VarO2 != null) {
            long jH2 = t0VarP2.h(w0VarN0, false);
            if ((9223372034707292159L & jH2) != o0.d.f114479d) {
                o0.g gVarD2 = o0.g.d(j0Var.w0(j0VarO2, jH2));
                long jB2 = gVarD2.B();
                if (Z() == androidx.compose.foundation.text.m4.SelectionEnd || i3.g(jVarQ, jB2)) {
                    gVar = gVarD2;
                }
            }
        }
        R0(gVar);
    }

    public static Unit m(e3 e3Var, w0 w0Var) {
        e3Var.b1(w0Var);
        return Unit.f107790a;
    }

    public static Unit o(e3 e3Var, boolean z10) {
        e3Var.V0(z10);
        return Unit.f107790a;
    }

    private final f2 o0(long j10, long j11, boolean z10) {
        androidx.compose.ui.layout.j0 j0VarG0 = G0();
        List<t0> listK = this.f15356a.K(j0VarG0);
        androidx.collection.e2 e2VarJ = androidx.collection.y0.j();
        List<t0> list = listK;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            e2VarJ.k0(listK.get(i10).k(), i10);
        }
        g2 g2Var = new g2(j10, j11, j0VarG0, z10, (j11 & 9223372034707292159L) == o0.d.f114479d ? null : n0(), new c(e2VarJ), null);
        int size2 = list.size();
        for (int i11 = 0; i11 < size2; i11++) {
            listK.get(i11).m(g2Var);
        }
        return g2Var.b();
    }

    private final void o1() {
        androidx.compose.ui.platform.b5 b5Var = this.f15362g;
        if (b5Var == null) {
            return;
        }
        if (!this.f15381z || !A0()) {
            if (b5Var.getStatus() == androidx.compose.ui.platform.d5.Shown) {
                b5Var.c();
            }
        } else {
            o0.j jVarR = R();
            if (jVarR == null) {
                return;
            }
            androidx.compose.ui.platform.b5.e(b5Var, jVarR, K() ? new h(this) : null, null, null, z0() ? null : new i(this), null, 12, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.j p(e3 e3Var, androidx.compose.ui.layout.j0 j0Var) {
        o0.j jVarW = e3Var.W();
        if (jVarW == null) {
            return null;
        }
        androidx.compose.ui.layout.j0 j0Var2 = e3Var.f15369n;
        if (j0Var2 != null) {
            return androidx.compose.foundation.text.contextmenu.modifier.q.c(jVarW, j0Var2, j0Var);
        }
        androidx.compose.foundation.internal.g.j("Required value was null.");
        throw new KotlinNothingValueException();
    }

    private final void p1() {
        if (e0()) {
            if (!androidx.compose.foundation.k2.f9690b) {
                o1();
                return;
            }
            if (!this.f15381z || !A0()) {
                this.f15363h.c();
            } else {
                if (W() == null) {
                    return;
                }
                this.f15363h.g();
            }
        }
    }

    private static final Unit q(e3 e3Var) {
        e3Var.E0();
        return Unit.f107790a;
    }

    private final boolean q0() {
        return y0() && A0() && !C0();
    }

    private static final Unit r(e3 e3Var, androidx.compose.ui.layout.j0 j0Var) {
        e3Var.L0(j0Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(e3 e3Var, androidx.compose.ui.focus.v0 v0Var) {
        if (!v0Var.c() && e3Var.e0()) {
            e3Var.E0();
        }
        e3Var.U0(v0Var.c());
        return Unit.f107790a;
    }

    private static final Unit t(e3 e3Var, boolean z10) {
        e3Var.V0(z10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(e3 e3Var, long j10) {
        if (e3Var.f15356a.f().e(j10)) {
            e3Var.Z0(Unit.f107790a);
            e3Var.l1();
            e3Var.p1();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(e3 e3Var, boolean z10, androidx.compose.ui.layout.j0 j0Var, o0.g gVar, c1 c1Var) {
        long jB = j0Var.b();
        o0.j jVar = new o0.j(0.0f, 0.0f, (int) (jB >> 32), (int) (jB & 4294967295L));
        long jL = e3Var.L(j0Var, i3.g(jVar, gVar.B()) ? gVar.B() : e7.a(gVar.B(), jVar));
        if ((9223372034707292159L & jL) != o0.d.f114479d) {
            e3Var.V0(z10);
            e3Var.i1(jL, false, c1Var);
            androidx.compose.ui.focus.k0.j(e3Var.f15364i, 0, 1, null);
            e3Var.d1(false);
            e3Var.f15378w = true;
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(e3 e3Var, boolean z10, long j10) {
        Pair<w0, androidx.collection.e1<w0>> pairI0 = e3Var.I0(j10, e3Var.n0());
        w0 w0VarA = pairI0.a();
        androidx.collection.e1<w0> e1VarB = pairI0.b();
        if (!Intrinsics.g(w0VarA, e3Var.n0())) {
            e3Var.f15356a.J(e1VarB);
            e3Var.f15359d.invoke(w0VarA);
        }
        e3Var.V0(z10);
        androidx.compose.ui.focus.k0.j(e3Var.f15364i, 0, 1, null);
        e3Var.d1(false);
        return Unit.f107790a;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void w0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(e3 e3Var, boolean z10, androidx.compose.ui.layout.j0 j0Var, o0.g gVar, o0.g gVar2, boolean z11, c1 c1Var) {
        long jL = e3Var.L(j0Var, gVar.B());
        long jL2 = e3Var.L(j0Var, gVar2.B());
        e3Var.V0(z10);
        return e3Var.n1(o0.g.d(jL), jL2, z11, c1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(e3 e3Var) {
        e3Var.d1(true);
        e3Var.Q0(null);
        e3Var.N0(null);
        if (e3Var.f15378w && e3Var.B0()) {
            e3Var.j1();
        }
        e3Var.f15378w = false;
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean y0() {
        return Z() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(e3 e3Var, long j10) {
        if (e3Var.f15356a.f().e(j10)) {
            e3Var.E0();
            e3Var.b1(null);
        }
        return Unit.f107790a;
    }

    public final boolean A0() {
        return this.f15358c.getValue().booleanValue();
    }

    public final boolean B0() {
        w0 w0VarN0 = n0();
        if (w0VarN0 != null && !Intrinsics.g(w0VarN0.h(), w0VarN0.f())) {
            if (w0VarN0.h().h() == w0VarN0.f().h()) {
                return true;
            }
            List<t0> listK = this.f15356a.K(G0());
            int size = listK.size();
            for (int i10 = 0; i10 < size; i10++) {
                w0 w0Var = (w0) this.f15356a.f().n(listK.get(i10).k());
                if (w0Var != null && w0Var.h().g() != w0Var.f().g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean C0() {
        w0 w0VarN0 = n0();
        if (w0VarN0 == null) {
            return true;
        }
        return Intrinsics.g(w0VarN0.h(), w0VarN0.f());
    }

    public final void E0() {
        q0.a aVar;
        this.f15356a.J(androidx.collection.f1.c());
        d1(false);
        if (n0() != null) {
            this.f15359d.invoke(null);
            if (!A0() || (aVar = this.f15360e) == null) {
                return;
            }
            q0.b.f118198b.getClass();
            aVar.a(q0.d.f118202a.j());
        }
    }

    @qd.l
    public final androidx.compose.ui.layout.j0 G0() {
        androidx.compose.ui.layout.j0 j0Var = this.f15369n;
        if (j0Var == null) {
            throw androidx.compose.foundation.internal.f.a("null coordinates");
        }
        if (!j0Var.z()) {
            androidx.compose.foundation.internal.g.g("unattached coordinates");
        }
        return j0Var;
    }

    public final void H0() {
        List<t0> listK = this.f15356a.K(G0());
        if (listK.isEmpty()) {
            return;
        }
        androidx.collection.h2 h2VarJ = androidx.collection.f1.j();
        int size = listK.size();
        w0 w0Var = null;
        w0 w0Var2 = null;
        for (int i10 = 0; i10 < size; i10++) {
            t0 t0Var = listK.get(i10);
            w0 w0VarL = t0Var.l();
            if (w0VarL != null) {
                if (w0Var == null) {
                    w0Var = w0VarL;
                }
                h2VarJ.c0(t0Var.k(), w0VarL);
                w0Var2 = w0VarL;
            }
        }
        if (h2VarJ.x()) {
            return;
        }
        if (w0Var != w0Var2) {
            Intrinsics.m(w0Var);
            w0.a aVarH = w0Var.h();
            Intrinsics.m(w0Var2);
            w0Var = new w0(aVarH, w0Var2.f(), false);
        }
        this.f15356a.J(h2VarJ);
        this.f15359d.invoke(w0Var);
        this.f15377v = null;
    }

    @qd.l
    public final Pair<w0, androidx.collection.e1<w0>> I0(long j10, @qd.m w0 w0Var) {
        q0.a aVar;
        androidx.collection.h2 h2VarJ = androidx.collection.f1.j();
        List<t0> listK = this.f15356a.K(G0());
        int size = listK.size();
        w0 w0VarI = null;
        for (int i10 = 0; i10 < size; i10++) {
            t0 t0Var = listK.get(i10);
            w0 w0VarL = t0Var.k() == j10 ? t0Var.l() : null;
            if (w0VarL != null) {
                h2VarJ.j0(t0Var.k(), w0VarL);
            }
            w0VarI = w0VarI != null ? w0VarI.i(w0VarL) : w0VarL;
        }
        if (A0() && !Intrinsics.g(w0VarI, w0Var) && (aVar = this.f15360e) != null) {
            q0.b.f118198b.getClass();
            aVar.a(q0.d.f118202a.j());
        }
        return new Pair<>(w0VarI, h2VarJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0(long j10) {
        androidx.compose.ui.layout.j0 j0VarO;
        androidx.compose.ui.layout.j0 j0Var = this.f15369n;
        if (j0Var != null && j0Var.z()) {
            List<t0> listZ = this.f15356a.z();
            int size = listZ.size();
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                }
                t0 t0Var = listZ.get(i10);
                w0 w0Var = (w0) this.f15356a.f().n(t0Var.k());
                if (w0Var != null && (j0VarO = t0Var.O()) != null) {
                    long jW0 = j0VarO.w0(j0Var, j10);
                    androidx.compose.ui.text.m4 m4VarG = t0Var.g();
                    boolean zC = m4VarG == null ? false : q8.c(m4VarG, jW0, androidx.compose.ui.text.t4.b(w0Var.j()));
                    if (zC) {
                        z10 = true;
                        break;
                    }
                    i10++;
                }
            }
            if (z10) {
                return;
            }
            i1(j10, true, c1.f15314a.o());
        }
    }

    public final boolean K() {
        return this.f15361f != null && B0();
    }

    public final void L0(@qd.m androidx.compose.ui.layout.j0 j0Var) {
        this.f15369n = j0Var;
        if (!e0() || n0() == null) {
            return;
        }
        o0.g gVarD = j0Var != null ? o0.g.d(androidx.compose.ui.layout.k0.i(j0Var)) : null;
        if (Intrinsics.g(this.f15368m, gVarD)) {
            return;
        }
        this.f15368m = gVarD;
        l1();
        p1();
    }

    public final void M() {
        Function1<? super androidx.compose.ui.text.f, Unit> function1;
        androidx.compose.ui.text.f fVarM0 = m0();
        if (fVarM0 != null) {
            if (fVarM0.length() <= 0) {
                fVarM0 = null;
            }
            if (fVarM0 == null || (function1 = this.f15361f) == null) {
                return;
            }
            function1.invoke(fVarM0);
        }
    }

    public final void M0(@qd.m kotlinx.coroutines.r0 r0Var) {
        this.f15379x = r0Var;
    }

    public final void O(@qd.l Function4<? super Long, ? super androidx.compose.ui.text.f, ? super androidx.compose.ui.text.t4, ? super Boolean, Boolean> function4) {
        int iNextIndex;
        List<t0> listK = this.f15356a.K(G0());
        ListIterator<t0> listIterator = listK.listIterator(listK.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            w0 w0Var = (w0) this.f15356a.f().n(listIterator.previous().k());
            if (w0Var != null && w0Var.h().g() != w0Var.f().g()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex == -1) {
            return;
        }
        int size = listK.size();
        int i10 = 0;
        while (i10 < size) {
            t0 t0Var = listK.get(i10);
            w0 w0Var2 = (w0) this.f15356a.f().n(t0Var.k());
            if (w0Var2 != null) {
                if (!function4.H(Long.valueOf(t0Var.k()), t0Var.b(), androidx.compose.ui.text.t4.b(androidx.compose.ui.text.u4.b(w0Var2.h().g(), w0Var2.f().g())), Boolean.valueOf(i10 >= iNextIndex)).booleanValue()) {
                    return;
                }
            }
            i10++;
        }
    }

    @qd.m
    public final t0 P(@qd.l w0.a aVar) {
        return (t0) this.f15356a.y().n(aVar.h());
    }

    @qd.m
    public final androidx.compose.ui.layout.j0 Q() {
        return this.f15369n;
    }

    @qd.l
    public final androidx.compose.ui.g0 S() {
        return androidx.compose.foundation.text.contextmenu.modifier.q.b(androidx.compose.foundation.text.contextmenu.modifier.k.a(androidx.compose.ui.g0.O, new a(null)), this.f15363h, new b(null), null, new Function1() { // from class: androidx.compose.foundation.text.selection.y2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e3.p(this.f15800a, (androidx.compose.ui.layout.j0) obj);
            }
        }, 4, null);
    }

    public final void S0(@qd.l androidx.compose.ui.focus.k0 k0Var) {
        this.f15364i = k0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final Pair<androidx.compose.ui.text.f, androidx.compose.ui.text.t4> T() {
        int iNextIndex;
        int iL;
        int iR;
        DefaultConstructorMarker defaultConstructorMarker;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        if (n0() == null || this.f15356a.z().isEmpty()) {
            return null;
        }
        int i10 = 0;
        f.b bVar = new f.b(i10, 1, defaultConstructorMarker2);
        List<t0> listK = this.f15356a.K(G0());
        ListIterator<t0> listIterator = listK.listIterator(listK.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            w0 w0Var = (w0) this.f15356a.f().n(listIterator.previous().k());
            if (w0Var != null && w0Var.h().g() != w0Var.f().g()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex != -1) {
            int size = listK.size();
            int i11 = 0;
            iL = -1;
            iR = -1;
            while (i11 < size) {
                t0 t0Var = listK.get(i11);
                w0 w0Var2 = (w0) this.f15356a.f().n(t0Var.k());
                if (w0Var2 != null) {
                    androidx.compose.ui.text.f fVarB = t0Var.b();
                    long jB = androidx.compose.ui.text.u4.b(w0Var2.h().g(), w0Var2.f().g());
                    int i12 = i11 >= iNextIndex ? 1 : i10;
                    if (iL == -1) {
                        iL = androidx.compose.ui.text.t4.l(jB);
                        defaultConstructorMarker = defaultConstructorMarker2;
                        bVar.o(fVarB, i10, androidx.compose.ui.text.t4.l(jB));
                    } else {
                        defaultConstructorMarker = defaultConstructorMarker2;
                    }
                    bVar.o(fVarB, androidx.compose.ui.text.t4.l(jB), androidx.compose.ui.text.t4.k(jB));
                    if (i12 == 0) {
                        bVar.m('\n');
                    } else {
                        iR = bVar.r();
                        bVar.o(fVarB, androidx.compose.ui.text.t4.k(jB), fVarB.length());
                    }
                } else {
                    defaultConstructorMarker = defaultConstructorMarker2;
                }
                i11++;
                defaultConstructorMarker2 = defaultConstructorMarker;
                i10 = 0;
            }
        } else {
            iL = -1;
            iR = -1;
        }
        Pair<androidx.compose.ui.text.f, androidx.compose.ui.text.t4> pair = defaultConstructorMarker2;
        return (iL == -1 || iR == -1) ? pair : new Pair<>(bVar.C(), androidx.compose.ui.text.t4.b(androidx.compose.ui.text.u4.b(iL, iR)));
    }

    public final void T0(@qd.m q0.a aVar) {
        this.f15360e = aVar;
    }

    @qd.m
    public final kotlinx.coroutines.r0 U() {
        return this.f15379x;
    }

    public final void U0(boolean z10) {
        this.f15365j.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final o0.g V() {
        return (o0.g) this.f15376u.getValue();
    }

    public final void V0(boolean z10) {
        if (this.f15358c.getValue().booleanValue() != z10) {
            this.f15358c.setValue(Boolean.valueOf(z10));
            p1();
        }
    }

    public final void W0(@qd.m Function1<? super androidx.compose.ui.text.f, Unit> function1) {
        this.f15361f = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long X() {
        return ((o0.g) this.f15371p.getValue()).B();
    }

    public final void X0(@qd.l final Function1<? super w0, Unit> function1) {
        this.f15359d = new Function1() { // from class: androidx.compose.foundation.text.selection.u2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e3.B(this.f15718a, function1, (w0) obj);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long Y() {
        return ((o0.g) this.f15372q.getValue()).B();
    }

    public final void Y0(@qd.m b0 b0Var) {
        this.f15380y = b0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final androidx.compose.foundation.text.m4 Z() {
        return (androidx.compose.foundation.text.m4) this.f15375t.getValue();
    }

    public final float a0() {
        t0 t0VarP;
        w0 w0VarN0 = n0();
        if (w0VarN0 == null || (t0VarP = P(w0VarN0.f())) == null) {
            return 0.0f;
        }
        return t0VarP.a(w0VarN0.f().g());
    }

    public final void a1(@qd.m f2 f2Var) {
        this.f15377v = f2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final o0.g b0() {
        return (o0.g) this.f15374s.getValue();
    }

    public final void b1(@qd.m w0 w0Var) {
        this.f15357b.setValue(w0Var);
        if (w0Var != null) {
            l1();
        }
    }

    @qd.l
    public final androidx.compose.ui.focus.k0 c0() {
        return this.f15364i;
    }

    public final void c1(boolean z10) {
        this.f15366k = z10;
    }

    @qd.m
    public final q0.a d0() {
        return this.f15360e;
    }

    public final void d1(boolean z10) {
        this.f15381z = z10;
        p1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e0() {
        return ((Boolean) this.f15365j.getValue()).booleanValue();
    }

    @qd.l
    public final androidx.compose.ui.g0 f0() {
        androidx.compose.ui.g0 g0VarV = androidx.compose.ui.g0.O;
        androidx.compose.ui.g0 g0VarA = androidx.compose.ui.input.key.g.a(y1.r(androidx.compose.foundation.b3.c(androidx.compose.ui.focus.f.a(androidx.compose.ui.focus.o0.a(androidx.compose.ui.layout.x1.a(D0(g0VarV, new Function0() { // from class: androidx.compose.foundation.text.selection.p2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                this.f15584a.E0();
                return Unit.f107790a;
            }
        }), new Function1() { // from class: androidx.compose.foundation.text.selection.v2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                this.f15726a.L0((androidx.compose.ui.layout.j0) obj);
                return Unit.f107790a;
            }
        }), this.f15364i), new Function1() { // from class: androidx.compose.foundation.text.selection.w2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e3.s(this.f15743a, (androidx.compose.ui.focus.v0) obj);
            }
        }), false, null, 3, null), new Function1() { // from class: androidx.compose.foundation.text.selection.x2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                this.f15757a.V0(((Boolean) obj).booleanValue());
                return Unit.f107790a;
            }
        }), new e());
        if (q0()) {
            g0VarV = u3.v(g0VarV, this);
        }
        return J(g0VarA.w3(g0VarV));
    }

    public final void f1(@qd.m androidx.compose.ui.platform.b5 b5Var) {
        this.f15362g = b5Var;
    }

    @qd.m
    public final Function1<androidx.compose.ui.text.f, Unit> g0() {
        return this.f15361f;
    }

    public final void g1(@qd.l androidx.compose.foundation.text.contextmenu.modifier.u uVar) {
        this.f15363h = uVar;
    }

    @qd.l
    public final Function1<w0, Unit> h0() {
        return this.f15359d;
    }

    @androidx.annotation.m1
    public final boolean h1() {
        if (A0()) {
            List<t0> listZ = this.f15356a.z();
            int size = listZ.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (listZ.get(i10).b().length() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @qd.m
    public final b0 i0() {
        return this.f15380y;
    }

    @qd.m
    public final f2 k0() {
        return this.f15377v;
    }

    @qd.m
    public final androidx.compose.ui.text.f m0() {
        int iNextIndex;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (n0() == null || this.f15356a.f().x()) {
            return null;
        }
        f.b bVar = new f.b(0, 1, defaultConstructorMarker);
        List<t0> listK = this.f15356a.K(G0());
        ListIterator<t0> listIterator = listK.listIterator(listK.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            w0 w0Var = (w0) this.f15356a.f().n(listIterator.previous().k());
            if (w0Var != null && w0Var.h().g() != w0Var.f().g()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex != -1) {
            int size = listK.size();
            int i10 = 0;
            while (i10 < size) {
                t0 t0Var = listK.get(i10);
                w0 w0Var2 = (w0) this.f15356a.f().n(t0Var.k());
                if (w0Var2 != null) {
                    androidx.compose.ui.text.f fVarB = t0Var.b();
                    long jB = androidx.compose.ui.text.u4.b(w0Var2.h().g(), w0Var2.f().g());
                    boolean z10 = i10 >= iNextIndex;
                    bVar.o(fVarB, androidx.compose.ui.text.t4.l(jB), androidx.compose.ui.text.t4.k(jB));
                    if (!z10) {
                        bVar.m('\n');
                    }
                }
                i10++;
            }
        }
        return bVar.C();
    }

    public final boolean m1(long j10, long j11, boolean z10, @qd.l c1 c1Var) {
        Q0(z10 ? androidx.compose.foundation.text.m4.SelectionStart : androidx.compose.foundation.text.m4.SelectionEnd);
        N0(o0.g.d(j10));
        f2 f2VarO0 = o0(j10, j11, z10);
        if (f2VarO0 == null || !f2VarO0.f(this.f15377v)) {
            return false;
        }
        w0 w0VarA = c1Var.a(f2VarO0);
        if (!Intrinsics.g(w0VarA, n0())) {
            K0(f2VarO0, w0VarA);
            this.f15378w = false;
        }
        this.f15377v = f2VarO0;
        return true;
    }

    @qd.m
    public final w0 n0() {
        return this.f15357b.getValue();
    }

    public final boolean n1(@qd.m o0.g gVar, long j10, boolean z10, @qd.l c1 c1Var) {
        if (gVar == null) {
            return false;
        }
        return m1(gVar.B(), j10, z10, c1Var);
    }

    public final boolean p0() {
        return this.f15366k;
    }

    public final boolean r0() {
        return this.f15381z;
    }

    public final float s0() {
        t0 t0VarP;
        w0 w0VarN0 = n0();
        if (w0VarN0 == null || (t0VarP = P(w0VarN0.h())) == null) {
            return 0.0f;
        }
        return t0VarP.a(w0VarN0.h().g());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final o0.g t0() {
        return (o0.g) this.f15373r.getValue();
    }

    @qd.m
    public final androidx.compose.ui.platform.b5 u0() {
        return this.f15362g;
    }

    @qd.l
    public final androidx.compose.foundation.text.contextmenu.modifier.u v0() {
        return this.f15363h;
    }

    @qd.l
    public final r6 x0(boolean z10) {
        return new d(z10, this);
    }

    public final boolean z0() {
        w0 w0Var;
        List<t0> listK = this.f15356a.K(G0());
        if (listK.isEmpty()) {
            return true;
        }
        int size = listK.size();
        for (int i10 = 0; i10 < size; i10++) {
            t0 t0Var = listK.get(i10);
            androidx.compose.ui.text.f fVarB = t0Var.b();
            if (fVarB.length() != 0 && ((w0Var = (w0) this.f15356a.f().n(t0Var.k())) == null || Math.abs(w0Var.h().g() - w0Var.f().g()) != fVarB.length())) {
                return false;
            }
        }
        return true;
    }
}