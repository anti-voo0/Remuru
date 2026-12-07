package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.p6;
import androidx.compose.foundation.text.q8;
import androidx.compose.foundation.text.q9;
import androidx.compose.foundation.text.r6;
import androidx.compose.foundation.text.r8;
import androidx.compose.foundation.text.selection.s4;
import androidx.compose.foundation.text.u9;
import androidx.compose.foundation.text.v6;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import o0.g;

/* JADX INFO: compiled from: TextFieldSelectionManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JI\u0010$\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020\u000fH\u0000¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020.H\u0000¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u00020\b2\b\b\u0002\u00103\u001a\u00020\u000fH\u0000¢\u0006\u0004\b4\u0010\u0012J\u000f\u00105\u001a\u00020\bH\u0000¢\u0006\u0004\b5\u00106J\u001b\u00108\u001a\u00020\b2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u0006H\u0000¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u0006H\u0000¢\u0006\u0004\b=\u0010<J\u000f\u0010>\u001a\u00020\bH\u0000¢\u0006\u0004\b>\u00106J\u000f\u0010?\u001a\u00020\u000fH\u0000¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020\u000fH\u0080\b¢\u0006\u0004\bA\u0010@J\u0010\u0010B\u001a\u00020\bH\u0080@¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u000fH\u0000¢\u0006\u0004\bD\u0010@J\u0010\u0010E\u001a\u00020\u000fH\u0080\b¢\u0006\u0004\bE\u0010@J\u000f\u0010F\u001a\u00020\u000fH\u0000¢\u0006\u0004\bF\u0010@J\u0010\u0010G\u001a\u00020\u000fH\u0080\b¢\u0006\u0004\bG\u0010@J\u000f\u0010H\u001a\u00020\u000fH\u0000¢\u0006\u0004\bH\u0010@J\u000f\u0010I\u001a\u00020\u000fH\u0000¢\u0006\u0004\bI\u0010@J\u001b\u0010K\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010J\u001a\u00020\u000fH\u0000¢\u0006\u0004\bK\u0010LJ\u001b\u0010M\u001a\u0004\u0018\u00010*2\b\b\u0002\u0010J\u001a\u00020\u000fH\u0000¢\u0006\u0004\bM\u0010NJ\u0011\u0010O\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\bO\u0010\u0015J\u0017\u0010Q\u001a\u00020\b2\u0006\u0010P\u001a\u00020*H\u0000¢\u0006\u0004\bQ\u0010RJ\u0011\u0010S\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\bS\u0010\u0015J\u0011\u0010T\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\bH\u0000¢\u0006\u0004\bV\u00106J\u000f\u0010W\u001a\u00020\bH\u0000¢\u0006\u0004\bW\u00106J\u0017\u0010X\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u000fH\u0000¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020Z2\u0006\u0010\u001e\u001a\u00020\u000fH\u0000¢\u0006\u0004\b[\u0010\\J\u0017\u0010_\u001a\u00020\u001b2\u0006\u0010^\u001a\u00020]H\u0000¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\bH\u0000¢\u0006\u0004\ba\u00106J\u000f\u0010b\u001a\u00020\bH\u0000¢\u0006\u0004\bb\u00106J\u0015\u0010c\u001a\u00020\b2\u0006\u00107\u001a\u00020\u001b¢\u0006\u0004\bc\u0010<J\u000f\u0010d\u001a\u00020\u000fH\u0000¢\u0006\u0004\bd\u0010@R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\"\u0010p\u001a\u00020i8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR.\u0010x\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\b0q8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR%\u0010\u0080\u0001\u001a\u0004\u0018\u00010y8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u001e\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020\u00190\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u008c\u0001\u001a\u00030\u0085\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R2\u0010\u0094\u0001\u001a\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010\u008d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R,\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R,\u0010¤\u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R,\u0010¬\u0001\u001a\u0005\u0018\u00010¥\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R,\u0010´\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R,\u0010¼\u0001\u001a\u0005\u0018\u00010µ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R,\u0010Ä\u0001\u001a\u0005\u0018\u00010½\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R1\u0010É\u0001\u001a\u00020\u000f2\u0007\u0010Å\u0001\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\bÆ\u0001\u0010\u0083\u0001\u001a\u0005\bÇ\u0001\u0010@\"\u0005\bÈ\u0001\u0010\u0012R1\u0010Í\u0001\u001a\u00020\u000f2\u0007\u0010Å\u0001\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0016\n\u0006\bÊ\u0001\u0010\u0083\u0001\u001a\u0005\bË\u0001\u0010@\"\u0005\bÌ\u0001\u0010\u0012R\u0018\u0010Ï\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÎ\u0001\u0010TR\u001b\u0010Ò\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u0018\u0010Ô\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÓ\u0001\u0010TR9\u0010Û\u0001\u001a\u0005\u0018\u00010Õ\u00012\n\u0010Å\u0001\u001a\u0005\u0018\u00010Õ\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\bÖ\u0001\u0010\u0083\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0006\bÙ\u0001\u0010Ú\u0001R6\u0010à\u0001\u001a\u0004\u0018\u00010\u001b2\t\u0010Å\u0001\u001a\u0004\u0018\u00010\u001b8F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0006\bÜ\u0001\u0010\u0083\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0005\bß\u0001\u00109R\u0019\u0010ã\u0001\u001a\u00030á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bâ\u0001\u0010SR\u0018\u0010å\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bW\u0010ä\u0001R\u001b\u0010è\u0001\u001a\u0005\u0018\u00010æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bI\u0010ç\u0001R)\u0010ì\u0001\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b?\u0010Ñ\u0001\u001a\u0006\bé\u0001\u0010ê\u0001\"\u0005\bë\u0001\u0010\nR0\u0010ï\u0001\u001a\u00020\u000f2\u0007\u0010Å\u0001\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\bF\u0010\u0083\u0001\u001a\u0005\bí\u0001\u0010@\"\u0005\bî\u0001\u0010\u0012R0\u0010÷\u0001\u001a\u00030ð\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001e\n\u0005\bD\u0010ñ\u0001\u0012\u0005\bö\u0001\u00106\u001a\u0006\bò\u0001\u0010ó\u0001\"\u0006\bô\u0001\u0010õ\u0001R\u001d\u0010ú\u0001\u001a\u00020.8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\bH\u0010ø\u0001\u001a\u0005\bù\u0001\u00102R\u001f\u0010ÿ\u0001\u001a\u00030û\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b>\u0010ü\u0001\u001a\u0006\bý\u0001\u0010þ\u0001R&\u0010\u0082\u0002\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\bK\u0010À\u0001\u001a\u0005\b\u0080\u0002\u0010@\"\u0005\b\u0081\u0002\u0010\u0012R\u001d\u0010\u0085\u0002\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u000e\u0012\u0005\b\u0084\u0002\u00106\u001a\u0005\b\u0083\u0002\u0010@R\u0016\u0010\u0087\u0002\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0002\u0010@R\u0016\u0010\u0089\u0002\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0002\u0010@R(\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002\"\u0006\b\u008c\u0002\u0010\u008d\u0002R\u0018\u0010\u008f\u0002\u001a\u0004\u0018\u00010*8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008e\u0002\u0010UR\u0015\u0010\u0093\u0002\u001a\u00030\u0090\u00028F¢\u0006\b\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002¨\u0006\u0094\u0002"}, d2 = {"Landroidx/compose/foundation/text/selection/s4;", "", "Landroidx/compose/foundation/text/q9;", "undoManager", "<init>", "(Landroidx/compose/foundation/text/q9;)V", "Landroidx/compose/ui/text/t4;", "selection", "", "E0", "(Landroidx/compose/ui/text/t4;)V", "Lkotlin/Pair;", "", "S", "()Lkotlin/Pair;", "", "show", "k1", "(Z)V", "Lkotlinx/coroutines/m2;", "i1", "()Lkotlinx/coroutines/m2;", "Lo0/j;", "Q", "()Lo0/j;", "Landroidx/compose/ui/text/input/y0;", "value", "Lo0/g;", "currentPosition", "isStartOfSelection", "isStartHandle", "Landroidx/compose/foundation/text/selection/c1;", "adjustment", "isTouchBasedSelection", "Lq0/b;", "hapticFeedbackType", "l1", "(Landroidx/compose/ui/text/input/y0;JZZLandroidx/compose/foundation/text/selection/c1;ZLq0/b;)J", "Landroidx/compose/foundation/text/n4;", "handleState", "S0", "(Landroidx/compose/foundation/text/n4;)V", "Landroidx/compose/ui/text/f;", "annotatedString", "G", "(Landroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/input/y0;", "Landroidx/compose/foundation/text/r6;", "x0", "(Z)Landroidx/compose/foundation/text/r6;", "H", "()Landroidx/compose/foundation/text/r6;", "showFloatingToolbar", "M", "O", "()V", "position", "K", "(Lo0/g;)V", "range", "a1", "(J)V", "N0", "B", "x", "()Z", "z0", "j1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "C0", "y", "A0", "A", "w", "cancelSelection", "C", "(Z)Lkotlinx/coroutines/m2;", "E", "(Z)Landroidx/compose/ui/text/f;", "G0", "text", "H0", "(Landroidx/compose/ui/text/f;)V", "I", "J", "()Landroidx/compose/ui/text/f;", "I0", "v", "b0", "(Z)J", "", "a0", "(Z)F", "Landroidx/compose/ui/unit/e;", "density", "V", "(Landroidx/compose/ui/unit/e;)J", "h1", "y0", "J0", "D0", "a", "Landroidx/compose/foundation/text/q9;", "u0", "()Landroidx/compose/foundation/text/q9;", "Landroidx/compose/ui/text/input/m0;", "b", "Landroidx/compose/ui/text/input/m0;", "h0", "()Landroidx/compose/ui/text/input/m0;", "W0", "(Landroidx/compose/ui/text/input/m0;)V", "offsetMapping", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "i0", "()Lkotlin/jvm/functions/Function1;", "X0", "(Lkotlin/jvm/functions/Function1;)V", "onValueChange", "Landroidx/compose/foundation/text/s5;", "d", "Landroidx/compose/foundation/text/s5;", "l0", "()Landroidx/compose/foundation/text/s5;", "b1", "(Landroidx/compose/foundation/text/s5;)V", "state", "Landroidx/compose/runtime/e5;", "e", "Landroidx/compose/runtime/e5;", "valueState", "Landroidx/compose/ui/text/input/j1;", "f", "Landroidx/compose/ui/text/input/j1;", "w0", "()Landroidx/compose/ui/text/input/j1;", "g1", "(Landroidx/compose/ui/text/input/j1;)V", "visualTransformation", "Lkotlin/Function0;", "g", "Lkotlin/jvm/functions/Function0;", "k0", "()Lkotlin/jvm/functions/Function0;", "Z0", "(Lkotlin/jvm/functions/Function0;)V", "requestAutofillAction", "Landroidx/compose/ui/platform/h1;", "h", "Landroidx/compose/ui/platform/h1;", "P", "()Landroidx/compose/ui/platform/h1;", "K0", "(Landroidx/compose/ui/platform/h1;)V", "clipboard", "Lkotlinx/coroutines/r0;", "i", "Lkotlinx/coroutines/r0;", "T", "()Lkotlinx/coroutines/r0;", "L0", "(Lkotlinx/coroutines/r0;)V", "coroutineScope", "Landroidx/compose/foundation/text/selection/b0;", "j", "Landroidx/compose/foundation/text/selection/b0;", "j0", "()Landroidx/compose/foundation/text/selection/b0;", "Y0", "(Landroidx/compose/foundation/text/selection/b0;)V", "platformSelectionBehaviors", "Landroidx/compose/ui/platform/b5;", "k", "Landroidx/compose/ui/platform/b5;", "m0", "()Landroidx/compose/ui/platform/b5;", "c1", "(Landroidx/compose/ui/platform/b5;)V", "textToolbar", "Lq0/a;", "l", "Lq0/a;", "c0", "()Lq0/a;", "T0", "(Lq0/a;)V", "hapticFeedBack", "Landroidx/compose/ui/focus/k0;", "m", "Landroidx/compose/ui/focus/k0;", "Z", "()Landroidx/compose/ui/focus/k0;", "R0", "(Landroidx/compose/ui/focus/k0;)V", "focusRequester", "<set-?>", "n", "X", "P0", "editable", "o", "Y", "Q0", "enabled", "p", "dragBeginPosition", "q", "Landroidx/compose/ui/text/t4;", "dragBeginSelection", "r", "dragTotalDistance", "Landroidx/compose/foundation/text/m4;", "s", "W", "()Landroidx/compose/foundation/text/m4;", "O0", "(Landroidx/compose/foundation/text/m4;)V", "draggingHandle", "t", "U", "()Lo0/g;", "M0", "currentDragPosition", "", "u", "previousRawDragOffset", "Landroidx/compose/ui/text/input/y0;", "oldValue", "Landroidx/compose/foundation/text/selection/f2;", "Landroidx/compose/foundation/text/selection/f2;", "previousSelectionLayout", "f0", "()Landroidx/compose/ui/text/t4;", "V0", "latestSelection", "d0", "U0", "hasAvailableTextToPaste", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "q0", "()Landroidx/compose/foundation/text/contextmenu/modifier/u;", "e1", "(Landroidx/compose/foundation/text/contextmenu/modifier/u;)V", "r0", "toolbarRequester", "Landroidx/compose/foundation/text/r6;", "s0", "touchSelectionObserver", "Landroidx/compose/foundation/text/selection/v;", "Landroidx/compose/foundation/text/selection/v;", "g0", "()Landroidx/compose/foundation/text/selection/v;", "mouseSelectionObserver", "p0", "d1", "textToolbarShownViaProvider", "n0", "o0", "textToolbarShown", "B0", "isPassword", "e0", "hasSelection", "v0", "()Landroidx/compose/ui/text/input/y0;", "f1", "(Landroidx/compose/ui/text/input/y0;)V", "t0", "transformedText", "Landroidx/compose/ui/g0;", "R", "()Landroidx/compose/ui/g0;", "contextMenuAreaModifier", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1496:1\n823#1:1512\n853#1:1513\n872#1:1514\n823#1:1515\n853#1:1516\n872#1:1517\n85#2:1497\n117#2,2:1498\n85#2:1500\n117#2,2:1501\n85#2:1503\n117#2,2:1504\n85#2:1506\n117#2,2:1507\n85#2:1509\n117#2,2:1510\n1#3:1518\n30#4:1519\n30#4:1530\n30#4:1537\n53#5,3:1520\n53#5,3:1531\n70#5:1535\n53#5,3:1538\n70#5:1542\n60#5:1545\n60#5:1548\n70#5:1551\n614#6,7:1523\n69#7:1534\n69#7:1541\n65#7:1544\n65#7:1547\n69#7:1550\n23#8:1536\n23#8:1543\n23#8:1546\n23#8:1549\n23#8:1552\n118#9:1553\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager\n*L\n813#1:1512\n846#1:1513\n861#1:1514\n902#1:1515\n942#1:1516\n981#1:1517\n151#1:1497\n151#1:1498,2\n154#1:1500\n154#1:1501,2\n182#1:1503\n182#1:1504,2\n186#1:1506\n186#1:1507,2\n218#1:1509\n218#1:1510,2\n1047#1:1519\n1201#1:1530\n1211#1:1537\n1047#1:1520,3\n1201#1:1531,3\n1206#1:1535\n1211#1:1538,3\n1216#1:1542\n1218#1:1545\n1219#1:1548\n1222#1:1551\n1067#1:1523,7\n1206#1:1534\n1216#1:1541\n1218#1:1544\n1219#1:1547\n1222#1:1550\n1206#1:1536\n1216#1:1543\n1218#1:1546\n1219#1:1549\n1222#1:1552\n1222#1:1553\n*E\n"})
public final class s4 {
    public static final int D = 8;

    @qd.l
    private final r6 A;

    @qd.l
    private final v B;
    private boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final q9 f15615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.input.m0 f15616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.text.input.y0, Unit> f15617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.text.s5 f15618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> f15619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.input.j1 f15620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f15621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.platform.h1 f15622h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.r0 f15623i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private b0 f15624j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.platform.b5 f15625k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private q0.a f15626l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.focus.k0 f15627m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15628n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15629o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f15630p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.t4 f15631q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f15632r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15633s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15634t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f15635u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.input.y0 f15636v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private f2 f15637w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.t4 f15638x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15639y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.text.contextmenu.modifier.u f15640z;

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo0/g;", "clickLocation", "", "<anonymous>", "(Lo0/g;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$1", f = "TextFieldSelectionManager.kt", i = {0}, l = {228, 230}, m = "invokeSuspend", n = {"clickLocation"}, s = {"J$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<o0.g, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ long f15642b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = s4.this.new a(continuation);
            aVar.f15642b = ((o0.g) obj).B();
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(o0.g gVar, Continuation<? super Unit> continuation) {
            return j(gVar.B(), continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
        
            if (r6.a(r7, r8, r10, r12) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            long j10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15641a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long j11 = this.f15642b;
                s4 s4Var = s4.this;
                this.f15642b = j11;
                this.f15641a = 1;
                if (s4Var.j1(this) != coroutineSingletons) {
                    j10 = j11;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            j10 = this.f15642b;
            ResultKt.n(obj);
            Pair pairS = s4.this.S();
            if (pairS != null) {
                s4 s4Var2 = s4.this;
                String str = (String) pairS.a();
                long jR = ((androidx.compose.ui.text.t4) pairS.b()).r();
                b0 b0VarJ0 = s4Var2.j0();
                if (b0VarJ0 != null) {
                    o0.g gVarD = o0.g.d(j10);
                    this.f15641a = 2;
                }
            }
            return Unit.f107790a;
        }

        public final Object j(long j10, Continuation<? super Unit> continuation) {
            return ((a) create(o0.g.d(j10), continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$2", f = "TextFieldSelectionManager.kt", i = {}, l = {241, 243}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15644a;

        b(Continuation<? super b> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return s4.this.new b(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
        
            if (r8.b(r4, r5, r7) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15644a;
            if (i10 == 0) {
                ResultKt.n(obj);
                s4 s4Var = s4.this;
                this.f15644a = 1;
                if (s4Var.j1(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                s4.this.d1(true);
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            Pair pairS = s4.this.S();
            if (pairS != null) {
                s4 s4Var2 = s4.this;
                String str = (String) pairS.a();
                long jR = ((androidx.compose.ui.text.t4) pairS.b()).r();
                b0 b0VarJ0 = s4Var2.j0();
                if (b0VarJ0 != null) {
                    this.f15644a = 2;
                }
            }
            s4.this.d1(true);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$3", f = "TextFieldSelectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15646a;

        c(Continuation<? super c> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return s4.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f15646a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            s4.this.d1(false);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$copy$1", f = "TextFieldSelectionManager.kt", i = {}, l = {891}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15648a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f15650c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z10, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f15650c = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s4.this.new d(this.f15650c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15648a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.text.f fVarE = s4.this.E(this.f15650c);
                if (fVarE == null) {
                    return Unit.f107790a;
                }
                androidx.compose.ui.platform.h1 h1VarP = s4.this.P();
                if (h1VarP != null) {
                    androidx.compose.ui.platform.f1 f1VarE = androidx.compose.foundation.internal.a.e(fVarE);
                    this.f15648a = 1;
                    if (h1VarP.c(f1VarE, this) == coroutineSingletons) {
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
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"androidx/compose/foundation/text/selection/s4$e", "Landroidx/compose/foundation/text/r6;", "Lo0/g;", "point", "", "a", "(J)V", "d", "()V", "startPoint", "Landroidx/compose/foundation/text/selection/c1;", "selectionAdjustment", "c", "(JLandroidx/compose/foundation/text/selection/c1;)V", "delta", "b", "onStop", "onCancel", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements r6 {
        e() {
        }

        @Override // androidx.compose.foundation.text.r6
        public void a(long j10) {
        }

        @Override // androidx.compose.foundation.text.r6
        public void b(long j10) {
            r8 r8VarN;
            q0.a aVarC0;
            s4 s4Var = s4.this;
            s4Var.f15632r = o0.g.w(s4Var.f15632r, j10);
            androidx.compose.foundation.text.s5 s5VarL0 = s4.this.l0();
            if (s5VarL0 == null || (r8VarN = s5VarL0.n()) == null) {
                return;
            }
            s4 s4Var2 = s4.this;
            s4Var2.M0(o0.g.d(o0.g.w(s4Var2.f15630p, s4Var2.f15632r)));
            androidx.compose.ui.text.input.m0 m0VarH0 = s4Var2.h0();
            o0.g gVarU = s4Var2.U();
            Intrinsics.m(gVarU);
            int iA = m0VarH0.a(r8.h(r8VarN, gVarU.B(), false, 2, null));
            long jB = androidx.compose.ui.text.u4.b(iA, iA);
            if (androidx.compose.ui.text.t4.g(jB, s4Var2.v0().l())) {
                return;
            }
            androidx.compose.foundation.text.s5 s5VarL02 = s4Var2.l0();
            if ((s5VarL02 == null || s5VarL02.D()) && (aVarC0 = s4Var2.c0()) != null) {
                q0.b.f118198b.getClass();
                aVarC0.a(q0.d.f118202a.j());
            }
            s4Var2.i0().invoke(s4Var2.G(s4Var2.v0().j(), jB));
            s4Var2.V0(androidx.compose.ui.text.t4.b(jB));
        }

        @Override // androidx.compose.foundation.text.r6
        public void c(long j10, c1 c1Var) {
            r8 r8VarN;
            long jA = d2.a(s4.this.b0(true));
            androidx.compose.foundation.text.s5 s5VarL0 = s4.this.l0();
            if (s5VarL0 == null || (r8VarN = s5VarL0.n()) == null) {
                return;
            }
            long jN = r8VarN.n(jA);
            s4.this.f15630p = jN;
            s4.this.M0(o0.g.d(jN));
            s4 s4Var = s4.this;
            o0.g.f114490b.getClass();
            s4Var.f15632r = o0.g.f114491c;
            s4.this.O0(androidx.compose.foundation.text.m4.Cursor);
            s4.this.k1(false);
        }

        @Override // androidx.compose.foundation.text.r6
        public void d() {
            s4.this.O0(null);
            s4.this.M0(null);
        }

        @Override // androidx.compose.foundation.text.r6
        public void onCancel() {
        }

        @Override // androidx.compose.foundation.text.r6
        public void onStop() {
            s4.this.O0(null);
            s4.this.M0(null);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$cut$1", f = "TextFieldSelectionManager.kt", i = {}, l = {971}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15652a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s4.this.new f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15652a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.text.f fVarJ = s4.this.J();
                if (fVarJ == null) {
                    return Unit.f107790a;
                }
                androidx.compose.ui.platform.h1 h1VarP = s4.this.P();
                if (h1VarP != null) {
                    androidx.compose.ui.platform.f1 f1VarE = androidx.compose.foundation.internal.a.e(fVarJ);
                    this.f15652a = 1;
                    if (h1VarP.c(f1VarE, this) == coroutineSingletons) {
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
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"androidx/compose/foundation/text/selection/s4$g", "Landroidx/compose/foundation/text/r6;", "Lo0/g;", "point", "", "a", "(J)V", "d", "()V", "startPoint", "Landroidx/compose/foundation/text/selection/c1;", "selectionAdjustment", "c", "(JLandroidx/compose/foundation/text/selection/c1;)V", "delta", "b", "onStop", "onCancel", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements r6 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f15655b;

        g(boolean z10) {
            this.f15655b = z10;
        }

        @Override // androidx.compose.foundation.text.r6
        public void a(long j10) {
            r8 r8VarN;
            s4.this.O0(this.f15655b ? androidx.compose.foundation.text.m4.SelectionStart : androidx.compose.foundation.text.m4.SelectionEnd);
            long jA = d2.a(s4.this.b0(this.f15655b));
            androidx.compose.foundation.text.s5 s5VarL0 = s4.this.l0();
            if (s5VarL0 == null || (r8VarN = s5VarL0.n()) == null) {
                return;
            }
            long jN = r8VarN.n(jA);
            s4.this.f15630p = jN;
            s4.this.M0(o0.g.d(jN));
            s4 s4Var = s4.this;
            o0.g.f114490b.getClass();
            s4Var.f15632r = o0.g.f114491c;
            s4.this.f15635u = -1;
            androidx.compose.foundation.text.s5 s5VarL02 = s4.this.l0();
            if (s5VarL02 != null) {
                s5VarL02.N(true);
            }
            s4.this.k1(false);
        }

        @Override // androidx.compose.foundation.text.r6
        public void b(long j10) {
            s4 s4Var = s4.this;
            s4Var.f15632r = o0.g.w(s4Var.f15632r, j10);
            s4 s4Var2 = s4.this;
            s4Var2.M0(o0.g.d(o0.g.w(s4Var2.f15630p, s4.this.f15632r)));
            s4 s4Var3 = s4.this;
            androidx.compose.ui.text.input.y0 y0VarV0 = s4Var3.v0();
            o0.g gVarU = s4.this.U();
            Intrinsics.m(gVarU);
            long jB = gVarU.B();
            boolean z10 = this.f15655b;
            c1 c1VarL = c1.f15314a.l();
            q0.b.f118198b.getClass();
            s4Var3.l1(y0VarV0, jB, false, z10, c1VarL, true, q0.b.a(q0.d.f118202a.j()));
            s4.this.k1(false);
        }

        @Override // androidx.compose.foundation.text.r6
        public void c(long j10, c1 c1Var) {
        }

        @Override // androidx.compose.foundation.text.r6
        public void d() {
            s4.this.O0(null);
            s4.this.M0(null);
            s4.this.k1(true);
        }

        @Override // androidx.compose.foundation.text.r6
        public void onCancel() {
        }

        @Override // androidx.compose.foundation.text.r6
        public void onStop() {
            s4.this.O0(null);
            s4.this.M0(null);
            s4.this.k1(true);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$maybeSuggestSelection$1", f = "TextFieldSelectionManager.kt", i = {}, l = {571}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b0 f15657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f15658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f15659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.t4 f15660e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ s4 f15661f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.m0 f15662g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(b0 b0Var, String str, long j10, androidx.compose.ui.text.t4 t4Var, s4 s4Var, androidx.compose.ui.text.input.m0 m0Var, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f15657b = b0Var;
            this.f15658c = str;
            this.f15659d = j10;
            this.f15660e = t4Var;
            this.f15661f = s4Var;
            this.f15662g = m0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f15657b, this.f15658c, this.f15659d, this.f15660e, this.f15661f, this.f15662g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15656a;
            if (i10 == 0) {
                ResultKt.n(obj);
                b0 b0Var = this.f15657b;
                String str = this.f15658c;
                long j10 = this.f15659d;
                this.f15656a = 1;
                obj = b0Var.c(str, j10, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            androidx.compose.ui.text.t4 t4Var = (androidx.compose.ui.text.t4) obj;
            if (t4Var == null) {
                return Unit.f107790a;
            }
            androidx.compose.ui.text.input.m0 m0Var = this.f15662g;
            long jR = t4Var.r();
            long jB = androidx.compose.ui.text.u4.b(m0Var.a((int) (jR >> 32)), m0Var.a((int) (jR & 4294967295L)));
            if (!androidx.compose.ui.text.t4.f(jB, this.f15660e) && Intrinsics.g(this.f15661f.v0().m(), this.f15658c) && this.f15662g == this.f15661f.h0()) {
                Function1<androidx.compose.ui.text.input.y0, Unit> function1I0 = this.f15661f.i0();
                s4 s4Var = this.f15661f;
                function1I0.invoke(s4Var.G(s4Var.v0().j(), jB));
                this.f15661f.V0(androidx.compose.ui.text.t4.b(jB));
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010 \u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"androidx/compose/foundation/text/selection/s4$i", "Landroidx/compose/foundation/text/selection/v;", "Lo0/g;", "downPosition", "", "e", "(J)Z", "dragPosition", "d", "Landroidx/compose/foundation/text/selection/c1;", "adjustment", "", "clickCount", "b", "(JLandroidx/compose/foundation/text/selection/c1;I)Z", "a", "(JLandroidx/compose/foundation/text/selection/c1;)Z", "Landroidx/compose/ui/text/input/y0;", "value", "currentPosition", "isStartOfSelection", "Landroidx/compose/ui/text/t4;", "j", "(Landroidx/compose/ui/text/input/y0;JZLandroidx/compose/foundation/text/selection/c1;)J", "", "c", "()V", "Z", "g", "()Z", "h", "(Z)V", "isDoubleOrTripleClickSelectionOnly", "Landroidx/compose/ui/text/t4;", "f", "()Landroidx/compose/ui/text/t4;", "i", "(Landroidx/compose/ui/text/t4;)V", "initialSelection", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f15663a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.compose.ui.text.t4 f15664b;

        i() {
        }

        @Override // androidx.compose.foundation.text.selection.v
        public boolean a(long j10, c1 c1Var) {
            androidx.compose.foundation.text.s5 s5VarL0;
            if (!s4.this.Y() || s4.this.v0().m().length() == 0 || (s5VarL0 = s4.this.l0()) == null || s5VarL0.n() == null) {
                return false;
            }
            j(s4.this.v0(), j10, false, c1Var);
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.v
        public boolean b(long j10, c1 c1Var, int i10) {
            androidx.compose.foundation.text.s5 s5VarL0;
            if (!s4.this.Y() || s4.this.v0().m().length() == 0 || (s5VarL0 = s4.this.l0()) == null || s5VarL0.n() == null) {
                return false;
            }
            androidx.compose.ui.focus.k0 k0VarZ = s4.this.Z();
            if (k0VarZ != null) {
                androidx.compose.ui.focus.k0.j(k0VarZ, 0, 1, null);
            }
            s4.this.f15630p = j10;
            s4.this.f15635u = -1;
            s4.N(s4.this, false, 1, null);
            long j11 = j(s4.this.v0(), s4.this.f15630p, true, c1Var);
            if (i10 >= 2) {
                this.f15663a = true;
                this.f15664b = androidx.compose.ui.text.t4.b(j11);
            }
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.v
        public void c() {
            if (this.f15663a) {
                s4.this.E0(this.f15664b);
            }
        }

        @Override // androidx.compose.foundation.text.selection.v
        public boolean d(long j10) {
            androidx.compose.foundation.text.s5 s5VarL0;
            if (!s4.this.Y() || s4.this.v0().m().length() == 0 || (s5VarL0 = s4.this.l0()) == null || s5VarL0.n() == null) {
                return false;
            }
            j(s4.this.v0(), j10, false, c1.f15314a.m());
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.v
        public boolean e(long j10) {
            androidx.compose.foundation.text.s5 s5VarL0 = s4.this.l0();
            if (s5VarL0 == null || s5VarL0.n() == null || !s4.this.Y()) {
                return false;
            }
            s4.this.f15635u = -1;
            androidx.compose.ui.focus.k0 k0VarZ = s4.this.Z();
            if (k0VarZ != null) {
                androidx.compose.ui.focus.k0.j(k0VarZ, 0, 1, null);
            }
            j(s4.this.v0(), j10, false, c1.f15314a.m());
            return true;
        }

        public final androidx.compose.ui.text.t4 f() {
            return this.f15664b;
        }

        public final boolean g() {
            return this.f15663a;
        }

        public final void h(boolean z10) {
            this.f15663a = z10;
        }

        public final void i(androidx.compose.ui.text.t4 t4Var) {
            this.f15664b = t4Var;
        }

        public final long j(androidx.compose.ui.text.input.y0 y0Var, long j10, boolean z10, c1 c1Var) {
            long jL1 = s4.this.l1(y0Var, j10, z10, false, c1Var, false, null);
            if (!androidx.compose.ui.text.t4.f(jL1, this.f15664b)) {
                this.f15663a = false;
            }
            s4.this.S0(androidx.compose.ui.text.t4.h(jL1) ? androidx.compose.foundation.text.n4.Cursor : androidx.compose.foundation.text.n4.Selection);
            return jL1;
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$paste$1", f = "TextFieldSelectionManager.kt", i = {}, l = {l7.a.f111179b, l7.a.f111179b}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15666a;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s4.this.new j(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
        
            if (r5 == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15666a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.platform.h1 h1VarP = s4.this.P();
                if (h1VarP != null) {
                    this.f15666a = 1;
                    obj = h1VarP.b(this);
                    if (obj != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                return Unit.f107790a;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) obj;
                if (fVar != null) {
                    s4.this.H0(fVar);
                    return Unit.f107790a;
                }
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            androidx.compose.ui.platform.f1 f1Var = (androidx.compose.ui.platform.f1) obj;
            if (f1Var != null) {
                this.f15666a = 2;
                obj = androidx.compose.foundation.internal.a.c(f1Var);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((j) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1", f = "TextFieldSelectionManager.kt", i = {}, l = {1083}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,1496:1\n614#2,7:1497\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1\n*L\n1088#1:1497,7\n*E\n"})
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15668a;

        /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1$1$copy$1$1", f = "TextFieldSelectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f15670a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s4 f15671b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(s4 s4Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f15671b = s4Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f15671b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f15670a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                s4.D(this.f15671b, false, 1, null);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1$1$cut$1$1", f = "TextFieldSelectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f15672a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s4 f15673b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(s4 s4Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f15673b = s4Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f15673b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f15672a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                this.f15673b.I();
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1$1$paste$1$1", f = "TextFieldSelectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f15674a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s4 f15675b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(s4 s4Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f15675b = s4Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f15675b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f15674a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                this.f15675b.G0();
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit B(s4 s4Var) {
            kotlinx.coroutines.r0 r0VarT = s4Var.T();
            if (r0VarT != null) {
                kotlinx.coroutines.k.f(r0VarT, null, kotlinx.coroutines.t0.UNDISPATCHED, new a(s4Var, null), 1, null);
            }
            s4Var.y0();
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit C(s4 s4Var) {
            kotlinx.coroutines.r0 r0VarT = s4Var.T();
            if (r0VarT != null) {
                kotlinx.coroutines.k.f(r0VarT, null, kotlinx.coroutines.t0.UNDISPATCHED, new b(s4Var, null), 1, null);
            }
            s4Var.y0();
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit D(s4 s4Var) {
            kotlinx.coroutines.r0 r0VarT = s4Var.T();
            if (r0VarT != null) {
                kotlinx.coroutines.k.f(r0VarT, null, kotlinx.coroutines.t0.UNDISPATCHED, new c(s4Var, null), 1, null);
            }
            s4Var.y0();
            return Unit.f107790a;
        }

        private static final Unit E(s4 s4Var) {
            s4Var.I0();
            return Unit.f107790a;
        }

        private static final Unit F(s4 s4Var) {
            s4Var.v();
            return Unit.f107790a;
        }

        public static Unit q(s4 s4Var) {
            s4Var.v();
            return Unit.f107790a;
        }

        public static Unit z(s4 s4Var) {
            s4Var.I0();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((k) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s4.this.new k(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15668a;
            if (i10 == 0) {
                ResultKt.n(obj);
                s4 s4Var = s4.this;
                this.f15668a = 1;
                if (s4Var.j1(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            final s4 s4Var2 = s4.this;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                Function0<Unit> function0 = s4Var2.x() ? new Function0() { // from class: androidx.compose.foundation.text.selection.t4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return s4.k.B(s4Var2);
                    }
                } : null;
                Function0<Unit> function02 = s4Var2.y() ? new Function0() { // from class: androidx.compose.foundation.text.selection.u4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return s4.k.C(s4Var2);
                    }
                } : null;
                Function0<Unit> function03 = s4Var2.z() ? new Function0() { // from class: androidx.compose.foundation.text.selection.v4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return s4.k.D(s4Var2);
                    }
                } : null;
                Function0<Unit> function04 = s4Var2.A() ? new Function0() { // from class: androidx.compose.foundation.text.selection.w4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        s4Var2.I0();
                        return Unit.f107790a;
                    }
                } : null;
                Function0<Unit> function05 = s4Var2.w() ? new Function0() { // from class: androidx.compose.foundation.text.selection.x4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        s4Var2.v();
                        return Unit.f107790a;
                    }
                } : null;
                androidx.compose.ui.platform.b5 b5VarM0 = s4Var2.m0();
                if (b5VarM0 != null) {
                    b5VarM0.d(s4Var2.Q(), function0, function03, function02, function04, function05);
                }
                Unit unit = Unit.f107790a;
                aVar.z(mVarG, mVarM, function1L);
                return unit;
            } catch (Throwable th) {
                aVar.z(mVarG, mVarM, function1L);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0004R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0019¨\u0006\u001b"}, d2 = {"androidx/compose/foundation/text/selection/s4$l", "Landroidx/compose/foundation/text/r6;", "", "e", "()V", "Lo0/g;", "point", "a", "(J)V", "d", "startPoint", "Landroidx/compose/foundation/text/selection/c1;", "selectionAdjustment", "c", "(JLandroidx/compose/foundation/text/selection/c1;)V", "delta", "b", "onStop", "onCancel", "", "Z", "isLongPressSelectionOnly", "Landroidx/compose/ui/text/t4;", "Landroidx/compose/ui/text/t4;", "runningSelection", "Landroidx/compose/foundation/text/selection/c1;", "selectionAdjustmentMode", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class l implements r6 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.compose.ui.text.t4 f15677b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f15676a = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c1 f15678c = c1.f15314a.m();

        l() {
        }

        private final void e() {
            s4.this.O0(null);
            s4.this.M0(null);
            this.f15678c = c1.f15314a.m();
            s4.this.k1(true);
            androidx.compose.ui.text.t4 t4Var = this.f15677b;
            boolean zH = androidx.compose.ui.text.t4.h(t4Var != null ? t4Var.r() : s4.this.v0().l());
            s4.this.S0(zH ? androidx.compose.foundation.text.n4.Cursor : androidx.compose.foundation.text.n4.Selection);
            androidx.compose.foundation.text.s5 s5VarL0 = s4.this.l0();
            if (s5VarL0 != null) {
                s5VarL0.Y(!zH && f5.s(s4.this, true));
            }
            androidx.compose.foundation.text.s5 s5VarL02 = s4.this.l0();
            if (s5VarL02 != null) {
                s5VarL02.X(!zH && f5.s(s4.this, false));
            }
            androidx.compose.foundation.text.s5 s5VarL03 = s4.this.l0();
            if (s5VarL03 != null) {
                s5VarL03.V(zH && f5.s(s4.this, true));
            }
            if (this.f15676a) {
                s4 s4Var = s4.this;
                s4Var.E0(s4Var.f15631q);
            }
            s4.this.f15631q = null;
        }

        @Override // androidx.compose.foundation.text.r6
        public void a(long j10) {
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x00c3  */
        @Override // androidx.compose.foundation.text.r6
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void b(long j10) {
            r8 r8VarN;
            s4 s4Var;
            long jL1;
            if (!s4.this.Y() || s4.this.v0().m().length() == 0) {
                return;
            }
            s4 s4Var2 = s4.this;
            s4Var2.f15632r = o0.g.w(s4Var2.f15632r, j10);
            androidx.compose.foundation.text.s5 s5VarL0 = s4.this.l0();
            if (s5VarL0 != null && (r8VarN = s5VarL0.n()) != null) {
                s4 s4Var3 = s4.this;
                s4Var3.M0(o0.g.d(o0.g.w(s4Var3.f15630p, s4Var3.f15632r)));
                if (s4Var3.f15631q == null) {
                    o0.g gVarU = s4Var3.U();
                    Intrinsics.m(gVarU);
                    if (r8VarN.j(gVarU.B())) {
                        s4Var = s4Var3;
                        androidx.compose.ui.text.t4 t4Var = s4Var.f15631q;
                        int iR = t4Var != null ? (int) (t4Var.r() >> 32) : r8VarN.g(s4Var.f15630p, false);
                        o0.g gVarU2 = s4Var.U();
                        Intrinsics.m(gVarU2);
                        int iG = r8VarN.g(gVarU2.B(), false);
                        if (s4Var.f15631q == null && iR == iG) {
                            return;
                        }
                        androidx.compose.ui.text.input.y0 y0VarV0 = s4Var.v0();
                        o0.g gVarU3 = s4Var.U();
                        Intrinsics.m(gVarU3);
                        long jB = gVarU3.B();
                        c1 c1Var = this.f15678c;
                        q0.b.f118198b.getClass();
                        jL1 = s4Var.l1(y0VarV0, jB, false, false, c1Var, true, q0.b.a(q0.d.f118202a.j()));
                    } else {
                        int iA = s4Var3.h0().a(r8.h(r8VarN, s4Var3.f15630p, false, 2, null));
                        androidx.compose.ui.text.input.m0 m0VarH0 = s4Var3.h0();
                        o0.g gVarU4 = s4Var3.U();
                        Intrinsics.m(gVarU4);
                        c1 c1VarM = iA == m0VarH0.a(r8.h(r8VarN, gVarU4.B(), false, 2, null)) ? c1.f15314a.m() : c1.f15314a.o();
                        androidx.compose.ui.text.input.y0 y0VarV02 = s4Var3.v0();
                        o0.g gVarU5 = s4Var3.U();
                        Intrinsics.m(gVarU5);
                        long jB2 = gVarU5.B();
                        q0.b.f118198b.getClass();
                        s4Var = s4Var3;
                        jL1 = s4Var.l1(y0VarV02, jB2, false, false, c1VarM, true, q0.b.a(q0.d.f118202a.j()));
                    }
                    this.f15677b = androidx.compose.ui.text.t4.b(jL1);
                    if (!androidx.compose.ui.text.t4.f(jL1, s4Var.f15631q)) {
                        this.f15676a = false;
                    }
                }
            }
            s4.this.k1(false);
        }

        @Override // androidx.compose.foundation.text.r6
        public void c(long j10, c1 c1Var) {
            long j11;
            r8 r8VarN;
            r8 r8VarN2;
            if (s4.this.Y() && s4.this.W() == null) {
                s4.this.O0(androidx.compose.foundation.text.m4.SelectionEnd);
                s4.this.f15635u = -1;
                this.f15676a = true;
                this.f15678c = c1Var;
                s4.this.y0();
                androidx.compose.foundation.text.s5 s5VarL0 = s4.this.l0();
                if (s5VarL0 == null || (r8VarN2 = s5VarL0.n()) == null || !r8VarN2.j(j10)) {
                    j11 = j10;
                    androidx.compose.foundation.text.s5 s5VarL02 = s4.this.l0();
                    if (s5VarL02 != null && (r8VarN = s5VarL02.n()) != null) {
                        s4 s4Var = s4.this;
                        int iA = s4Var.h0().a(r8.h(r8VarN, j11, false, 2, null));
                        androidx.compose.ui.text.input.y0 y0VarG = s4Var.G(s4Var.v0().j(), androidx.compose.ui.text.u4.b(iA, iA));
                        s4Var.M(false);
                        q0.a aVarC0 = s4Var.c0();
                        if (aVarC0 != null) {
                            q0.b.f118198b.getClass();
                            aVarC0.a(q0.d.f118202a.f());
                        }
                        s4Var.i0().invoke(y0VarG);
                        s4Var.V0(androidx.compose.ui.text.t4.b(y0VarG.l()));
                    }
                    this.f15676a = false;
                } else {
                    if (s4.this.v0().m().length() == 0) {
                        return;
                    }
                    s4.this.M(false);
                    s4 s4Var2 = s4.this;
                    androidx.compose.ui.text.input.y0 y0VarV0 = s4Var2.v0();
                    androidx.compose.ui.text.t4.f37106b.getClass();
                    androidx.compose.ui.text.input.y0 y0VarH = androidx.compose.ui.text.input.y0.h(y0VarV0, null, androidx.compose.ui.text.t4.f37107c, null, 5, null);
                    c1 c1Var2 = this.f15678c;
                    q0.b.f118198b.getClass();
                    long jL1 = s4Var2.l1(y0VarH, j10, true, false, c1Var2, true, q0.b.a(q0.d.f118202a.f()));
                    j11 = j10;
                    s4.this.f15631q = androidx.compose.ui.text.t4.b(jL1);
                    this.f15677b = androidx.compose.ui.text.t4.b(jL1);
                }
                s4.this.S0(androidx.compose.foundation.text.n4.None);
                s4.this.f15630p = j11;
                s4 s4Var3 = s4.this;
                s4Var3.M0(o0.g.d(s4Var3.f15630p));
                s4 s4Var4 = s4.this;
                o0.g.f114490b.getClass();
                s4Var4.f15632r = o0.g.f114491c;
            }
        }

        @Override // androidx.compose.foundation.text.r6
        public void d() {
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

    /* JADX INFO: compiled from: TextFieldSelectionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager", f = "TextFieldSelectionManager.kt", i = {}, l = {827}, m = "updateClipboardEntry$foundation", n = {}, s = {}, v = 1)
    static final class m extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f15680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f15681b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f15683d;

        m(Continuation<? super m> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f15681b = obj;
            this.f15683d |= Integer.MIN_VALUE;
            return s4.this.j1(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s4() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final boolean B0() {
        return this.f15620f instanceof androidx.compose.ui.text.input.o0;
    }

    public static /* synthetic */ kotlinx.coroutines.m2 D(s4 s4Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return s4Var.C(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E0(androidx.compose.ui.text.t4 t4Var) {
        b0 b0Var;
        androidx.compose.ui.text.f fVarT0;
        String strM;
        kotlinx.coroutines.r0 r0Var;
        if (t4Var == null || (b0Var = this.f15624j) == null || (fVarT0 = t0()) == null || (strM = fVarT0.m()) == null) {
            return;
        }
        androidx.compose.ui.text.input.m0 m0Var = this.f15616b;
        long jB = androidx.compose.ui.text.u4.b(m0Var.b((int) (t4Var.r() >> 32)), m0Var.b((int) (t4Var.r() & 4294967295L)));
        if (strM.length() <= 0 || androidx.compose.ui.text.t4.h(jB) || (r0Var = this.f15623i) == null) {
            return;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new h(b0Var, strM, jB, t4Var, this, m0Var, null), 3, null);
    }

    public static /* synthetic */ androidx.compose.ui.text.f F(s4 s4Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return s4Var.E(z10);
    }

    private static final Unit F0(androidx.compose.ui.text.input.y0 y0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.text.input.y0 G(androidx.compose.ui.text.f fVar, long j10) {
        return new androidx.compose.ui.text.input.y0(fVar, j10, (androidx.compose.ui.text.t4) null, 4, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ void L(s4 s4Var, o0.g gVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = null;
        }
        s4Var.K(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M0(o0.g gVar) {
        this.f15634t.setValue(gVar);
    }

    public static /* synthetic */ void N(s4 s4Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        s4Var.M(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O0(androidx.compose.foundation.text.m4 m4Var) {
        this.f15633s.setValue(m4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o0.j Q() {
        long jJ0;
        long jJ02;
        long j10;
        float fIntBitsToFloat;
        char c10;
        androidx.compose.ui.layout.j0 j0VarM;
        androidx.compose.ui.text.m4 m4VarI;
        androidx.compose.ui.layout.j0 j0VarM2;
        androidx.compose.ui.text.m4 m4VarI2;
        androidx.compose.ui.layout.j0 j0VarM3;
        androidx.compose.ui.layout.j0 j0VarM4;
        androidx.compose.foundation.text.s5 s5Var = this.f15618d;
        if (s5Var != null) {
            if (s5Var.E()) {
                s5Var = null;
            }
            if (s5Var != null) {
                int iB = this.f15616b.b(androidx.compose.ui.text.t4.n(v0().l()));
                int iB2 = this.f15616b.b((int) (v0().l() & 4294967295L));
                androidx.compose.foundation.text.s5 s5Var2 = this.f15618d;
                if (s5Var2 == null || (j0VarM4 = s5Var2.m()) == null) {
                    o0.g.f114490b.getClass();
                    jJ0 = o0.g.f114491c;
                } else {
                    jJ0 = j0VarM4.j0(b0(true));
                }
                androidx.compose.foundation.text.s5 s5Var3 = this.f15618d;
                if (s5Var3 == null || (j0VarM3 = s5Var3.m()) == null) {
                    o0.g.f114490b.getClass();
                    jJ02 = o0.g.f114491c;
                } else {
                    jJ02 = j0VarM3.j0(b0(false));
                }
                androidx.compose.foundation.text.s5 s5Var4 = this.f15618d;
                float fIntBitsToFloat2 = 0.0f;
                if (s5Var4 == null || (j0VarM2 = s5Var4.m()) == null) {
                    j10 = 4294967295L;
                    fIntBitsToFloat = 0.0f;
                } else {
                    r8 r8VarN = s5Var.n();
                    j10 = 4294967295L;
                    fIntBitsToFloat = Float.intBitsToFloat((int) (j0VarM2.j0((((long) Float.floatToRawIntBits((r8VarN == null || (m4VarI2 = r8VarN.i()) == null) ? 0.0f : m4VarI2.e(iB).B())) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32)) & 4294967295L));
                }
                androidx.compose.foundation.text.s5 s5Var5 = this.f15618d;
                if (s5Var5 == null || (j0VarM = s5Var5.m()) == null) {
                    c10 = ' ';
                } else {
                    r8 r8VarN2 = s5Var.n();
                    float fB = (r8VarN2 == null || (m4VarI = r8VarN2.i()) == null) ? 0.0f : m4VarI.e(iB2).B();
                    c10 = ' ';
                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (j0VarM.j0((((long) Float.floatToRawIntBits(fB)) & j10) | (((long) Float.floatToRawIntBits(0.0f)) << 32)) & j10));
                }
                int i10 = (int) (jJ0 >> c10);
                int i11 = (int) (jJ02 >> c10);
                return new o0.j(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), (s5Var.A().a().a() * 25) + Math.max(Float.intBitsToFloat((int) (jJ0 & j10)), Float.intBitsToFloat((int) (jJ02 & j10))));
            }
        }
        o0.j.f114495e.getClass();
        return o0.j.f114497g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<String, androidx.compose.ui.text.t4> S() {
        String strM;
        androidx.compose.ui.text.t4 t4Var;
        androidx.compose.ui.text.f fVarT0 = t0();
        if (fVarT0 == null || (strM = fVarT0.m()) == null || (t4Var = this.f15638x) == null) {
            return null;
        }
        long jR = t4Var.r();
        return new Pair<>(strM, androidx.compose.ui.text.t4.b(androidx.compose.ui.text.u4.b(this.f15616b.b((int) (jR >> 32)), this.f15616b.b((int) (jR & 4294967295L)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S0(androidx.compose.foundation.text.n4 n4Var) {
        androidx.compose.foundation.text.s5 s5Var = this.f15618d;
        if (s5Var != null) {
            if (s5Var.g() == n4Var) {
                s5Var = null;
            }
            if (s5Var != null) {
                s5Var.L(n4Var);
            }
        }
    }

    private final void U0(boolean z10) {
        this.f15639y.setValue(Boolean.valueOf(z10));
    }

    public static Unit a(androidx.compose.ui.text.input.y0 y0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.j c(s4 s4Var, androidx.compose.ui.layout.j0 j0Var) {
        androidx.compose.ui.layout.j0 j0VarM;
        o0.j jVarQ = s4Var.Q();
        androidx.compose.foundation.text.s5 s5Var = s4Var.f15618d;
        if (s5Var == null || (j0VarM = s5Var.m()) == null) {
            return null;
        }
        return androidx.compose.foundation.text.contextmenu.modifier.q.c(jVarQ, j0VarM, j0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean d0() {
        return ((Boolean) this.f15639y.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e0() {
        return !androidx.compose.ui.text.t4.h(v0().l());
    }

    private final kotlinx.coroutines.m2 i1() {
        kotlinx.coroutines.r0 r0Var = this.f15623i;
        if (r0Var != null) {
            return kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new k(null), 1, null);
        }
        return null;
    }

    public static final boolean k(s4 s4Var) {
        return s4Var.f15620f instanceof androidx.compose.ui.text.input.o0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k1(boolean z10) {
        androidx.compose.foundation.text.s5 s5Var = this.f15618d;
        if (s5Var != null) {
            s5Var.W(z10);
        }
        if (z10) {
            h1();
        } else {
            y0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long l1(androidx.compose.ui.text.input.y0 y0Var, long j10, boolean z10, boolean z11, c1 c1Var, boolean z12, q0.b bVar) {
        r8 r8VarN;
        int i10;
        q0.a aVar;
        androidx.compose.foundation.text.s5 s5Var = this.f15618d;
        if (s5Var == null || (r8VarN = s5Var.n()) == null) {
            androidx.compose.ui.text.t4.f37106b.getClass();
            return androidx.compose.ui.text.t4.f37107c;
        }
        long jB = androidx.compose.ui.text.u4.b(this.f15616b.b(androidx.compose.ui.text.t4.n(y0Var.l())), this.f15616b.b((int) (y0Var.l() & 4294967295L)));
        boolean z13 = false;
        int iG = r8VarN.g(j10, false);
        int i11 = (z11 || z10) ? iG : (int) (jB >> 32);
        int i12 = (!z11 || z10) ? iG : (int) (jB & 4294967295L);
        f2 f2Var = this.f15637w;
        if (z10 || f2Var == null || (i10 = this.f15635u) == -1) {
            i10 = -1;
        }
        f2 f2VarB = i2.b(r8VarN.i(), i11, i12, i10, jB, z10, z11);
        if (!((i4) f2VarB).f(f2Var)) {
            return y0Var.l();
        }
        this.f15637w = f2VarB;
        this.f15635u = iG;
        w0 w0VarA = c1Var.a(f2VarB);
        long jB2 = androidx.compose.ui.text.u4.b(this.f15616b.a(w0VarA.h().g()), this.f15616b.a(w0VarA.f().g()));
        if (androidx.compose.ui.text.t4.g(jB2, y0Var.l())) {
            return y0Var.l();
        }
        boolean z14 = androidx.compose.ui.text.t4.m(jB2) != androidx.compose.ui.text.t4.m(y0Var.l()) && androidx.compose.ui.text.t4.g(androidx.compose.ui.text.u4.b((int) (4294967295L & jB2), (int) (jB2 >> 32)), y0Var.l());
        boolean z15 = androidx.compose.ui.text.t4.h(jB2) && androidx.compose.ui.text.t4.h(y0Var.l());
        if (z12 && y0Var.m().length() > 0 && !z14 && !z15 && bVar != null && (aVar = this.f15626l) != null) {
            aVar.a(bVar.g());
        }
        this.f15617c.invoke(G(y0Var.j(), jB2));
        this.f15638x = androidx.compose.ui.text.t4.b(jB2);
        if (!z12) {
            k1(!androidx.compose.ui.text.t4.h(jB2));
        }
        androidx.compose.foundation.text.s5 s5Var2 = this.f15618d;
        if (s5Var2 != null) {
            s5Var2.N(z12);
        }
        androidx.compose.foundation.text.s5 s5Var3 = this.f15618d;
        if (s5Var3 != null) {
            s5Var3.Y(!androidx.compose.ui.text.t4.h(jB2) && f5.s(this, true));
        }
        androidx.compose.foundation.text.s5 s5Var4 = this.f15618d;
        if (s5Var4 != null) {
            s5Var4.X(!androidx.compose.ui.text.t4.h(jB2) && f5.s(this, false));
        }
        androidx.compose.foundation.text.s5 s5Var5 = this.f15618d;
        if (s5Var5 != null) {
            if (androidx.compose.ui.text.t4.h(jB2) && f5.s(this, true)) {
                z13 = true;
            }
            s5Var5.V(z13);
        }
        return jB2;
    }

    public static /* synthetic */ void o0() {
    }

    @androidx.annotation.m1
    public static /* synthetic */ void r0() {
    }

    public final boolean A() {
        return androidx.compose.ui.text.t4.j(v0().l()) != v0().m().length();
    }

    public final boolean A0() {
        return e0() && X() && !(this.f15620f instanceof androidx.compose.ui.text.input.o0);
    }

    public final void B() {
        androidx.compose.foundation.text.s5 s5Var = this.f15618d;
        if (s5Var != null) {
            androidx.compose.ui.text.t4.f37106b.getClass();
            s5Var.K(androidx.compose.ui.text.t4.f37107c);
        }
        androidx.compose.foundation.text.s5 s5Var2 = this.f15618d;
        if (s5Var2 != null) {
            androidx.compose.ui.text.t4.f37106b.getClass();
            s5Var2.U(androidx.compose.ui.text.t4.f37107c);
        }
    }

    @qd.m
    public final kotlinx.coroutines.m2 C(boolean z10) {
        kotlinx.coroutines.r0 r0Var = this.f15623i;
        if (r0Var != null) {
            return kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new d(z10, null), 1, null);
        }
        return null;
    }

    public final boolean C0() {
        return X();
    }

    public final boolean D0() {
        return !Intrinsics.g(this.f15636v.m(), v0().m());
    }

    @qd.m
    public final androidx.compose.ui.text.f E(boolean z10) {
        if (!e0() || (this.f15620f instanceof androidx.compose.ui.text.input.o0)) {
            return null;
        }
        androidx.compose.ui.text.f fVarA = androidx.compose.ui.text.input.z0.a(v0());
        if (!z10) {
            return fVarA;
        }
        int iK = androidx.compose.ui.text.t4.k(v0().l());
        this.f15617c.invoke(G(v0().j(), androidx.compose.ui.text.u4.b(iK, iK)));
        S0(androidx.compose.foundation.text.n4.None);
        return fVarA;
    }

    @qd.m
    public final kotlinx.coroutines.m2 G0() {
        kotlinx.coroutines.r0 r0Var = this.f15623i;
        if (r0Var != null) {
            return kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new j(null), 1, null);
        }
        return null;
    }

    @qd.l
    public final r6 H() {
        return new e();
    }

    public final void H0(@qd.l androidx.compose.ui.text.f fVar) {
        if (X()) {
            androidx.compose.ui.text.f fVarT = androidx.compose.ui.text.input.z0.c(v0(), v0().m().length()).t(fVar).t(androidx.compose.ui.text.input.z0.b(v0(), v0().m().length()));
            int length = fVar.length() + androidx.compose.ui.text.t4.l(v0().l());
            this.f15617c.invoke(G(fVarT, androidx.compose.ui.text.u4.b(length, length)));
            S0(androidx.compose.foundation.text.n4.None);
            q9 q9Var = this.f15615a;
            if (q9Var != null) {
                q9Var.a();
            }
        }
    }

    @qd.m
    public final kotlinx.coroutines.m2 I() {
        kotlinx.coroutines.r0 r0Var = this.f15623i;
        if (r0Var != null) {
            return kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new f(null), 1, null);
        }
        return null;
    }

    public final void I0() {
        androidx.compose.ui.text.input.y0 y0VarG = G(v0().j(), androidx.compose.ui.text.u4.b(0, v0().m().length()));
        this.f15617c.invoke(y0VarG);
        this.f15638x = androidx.compose.ui.text.t4.b(y0VarG.l());
        this.f15636v = androidx.compose.ui.text.input.y0.h(this.f15636v, null, y0VarG.l(), null, 5, null);
        M(true);
    }

    @qd.m
    public final androidx.compose.ui.text.f J() {
        if (!e0() || !X() || (this.f15620f instanceof androidx.compose.ui.text.input.o0)) {
            return null;
        }
        androidx.compose.ui.text.f fVarA = androidx.compose.ui.text.input.z0.a(v0());
        androidx.compose.ui.text.f fVarT = androidx.compose.ui.text.input.z0.c(v0(), v0().m().length()).t(androidx.compose.ui.text.input.z0.b(v0(), v0().m().length()));
        int iL = androidx.compose.ui.text.t4.l(v0().l());
        this.f15617c.invoke(G(fVarT, androidx.compose.ui.text.u4.b(iL, iL)));
        S0(androidx.compose.foundation.text.n4.None);
        q9 q9Var = this.f15615a;
        if (q9Var != null) {
            q9Var.a();
        }
        return fVarA;
    }

    public final void J0(long j10) {
        r8 r8VarN;
        androidx.compose.foundation.text.s5 s5Var = this.f15618d;
        if (s5Var == null || (r8VarN = s5Var.n()) == null || q8.c(r8VarN.i(), r8VarN.m(j10), androidx.compose.ui.text.t4.b(v0().l()))) {
            return;
        }
        l1(v0(), j10, true, false, c1.f15314a.o(), false, null);
    }

    public final void K(@qd.m o0.g gVar) {
        if (!androidx.compose.ui.text.t4.h(v0().l())) {
            androidx.compose.foundation.text.s5 s5Var = this.f15618d;
            r8 r8VarN = s5Var != null ? s5Var.n() : null;
            int iK = (gVar == null || r8VarN == null) ? androidx.compose.ui.text.t4.k(v0().l()) : this.f15616b.a(r8.h(r8VarN, gVar.B(), false, 2, null));
            androidx.compose.ui.text.input.y0 y0VarH = androidx.compose.ui.text.input.y0.h(v0(), null, androidx.compose.ui.text.u4.b(iK, iK), null, 5, null);
            this.f15617c.invoke(y0VarH);
            this.f15638x = androidx.compose.ui.text.t4.b(y0VarH.l());
        }
        S0((gVar == null || v0().m().length() <= 0) ? androidx.compose.foundation.text.n4.None : androidx.compose.foundation.text.n4.Cursor);
        k1(false);
    }

    public final void K0(@qd.m androidx.compose.ui.platform.h1 h1Var) {
        this.f15622h = h1Var;
    }

    public final void L0(@qd.m kotlinx.coroutines.r0 r0Var) {
        this.f15623i = r0Var;
    }

    public final void M(boolean z10) {
        androidx.compose.ui.focus.k0 k0Var;
        androidx.compose.foundation.text.s5 s5Var = this.f15618d;
        if (s5Var != null && !s5Var.h() && (k0Var = this.f15627m) != null) {
            androidx.compose.ui.focus.k0.j(k0Var, 0, 1, null);
        }
        this.f15636v = v0();
        k1(z10);
        S0(androidx.compose.foundation.text.n4.Selection);
    }

    public final void N0(long j10) {
        androidx.compose.foundation.text.s5 s5Var = this.f15618d;
        if (s5Var != null) {
            s5Var.K(j10);
        }
        androidx.compose.foundation.text.s5 s5Var2 = this.f15618d;
        if (s5Var2 != null) {
            androidx.compose.ui.text.t4.f37106b.getClass();
            s5Var2.U(androidx.compose.ui.text.t4.f37107c);
        }
        if (androidx.compose.ui.text.t4.h(j10)) {
            return;
        }
        O();
    }

    public final void O() {
        k1(false);
        S0(androidx.compose.foundation.text.n4.None);
    }

    @qd.m
    public final androidx.compose.ui.platform.h1 P() {
        return this.f15622h;
    }

    public final void P0(boolean z10) {
        this.f15628n.setValue(Boolean.valueOf(z10));
    }

    public final void Q0(boolean z10) {
        this.f15629o.setValue(Boolean.valueOf(z10));
    }

    @qd.l
    public final androidx.compose.ui.g0 R() {
        return !Y() ? androidx.compose.ui.g0.O : androidx.compose.foundation.text.contextmenu.modifier.q.a(androidx.compose.foundation.text.contextmenu.modifier.k.a(androidx.compose.ui.g0.O, new a(null)), this.f15640z, new b(null), new c(null), new Function1() { // from class: androidx.compose.foundation.text.selection.r4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return s4.c(this.f15603a, (androidx.compose.ui.layout.j0) obj);
            }
        });
    }

    public final void R0(@qd.m androidx.compose.ui.focus.k0 k0Var) {
        this.f15627m = k0Var;
    }

    @qd.m
    public final kotlinx.coroutines.r0 T() {
        return this.f15623i;
    }

    public final void T0(@qd.m q0.a aVar) {
        this.f15626l = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final o0.g U() {
        return (o0.g) this.f15634t.getValue();
    }

    public final long V(@qd.l androidx.compose.ui.unit.e eVar) {
        int iB = this.f15616b.b(androidx.compose.ui.text.t4.n(v0().l()));
        androidx.compose.foundation.text.s5 s5Var = this.f15618d;
        r8 r8VarN = s5Var != null ? s5Var.n() : null;
        Intrinsics.m(r8VarN);
        androidx.compose.ui.text.m4 m4VarI = r8VarN.i();
        o0.j jVarE = m4VarI.e(RangesKt.I(iB, 0, m4VarI.l().n().length()));
        return (((long) Float.floatToRawIntBits((eVar.va(v6.a()) / 2) + jVarE.t())) << 32) | (((long) Float.floatToRawIntBits(jVarE.j())) & 4294967295L);
    }

    public final void V0(@qd.m androidx.compose.ui.text.t4 t4Var) {
        this.f15638x = t4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final androidx.compose.foundation.text.m4 W() {
        return (androidx.compose.foundation.text.m4) this.f15633s.getValue();
    }

    public final void W0(@qd.l androidx.compose.ui.text.input.m0 m0Var) {
        this.f15616b = m0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean X() {
        return ((Boolean) this.f15628n.getValue()).booleanValue();
    }

    public final void X0(@qd.l Function1<? super androidx.compose.ui.text.input.y0, Unit> function1) {
        this.f15617c = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Y() {
        return ((Boolean) this.f15629o.getValue()).booleanValue();
    }

    public final void Y0(@qd.m b0 b0Var) {
        this.f15624j = b0Var;
    }

    @qd.m
    public final androidx.compose.ui.focus.k0 Z() {
        return this.f15627m;
    }

    public final void Z0(@qd.m Function0<Unit> function0) {
        this.f15621g = function0;
    }

    public final float a0(boolean z10) {
        r8 r8VarN;
        androidx.compose.ui.text.m4 m4VarI;
        int iN = z10 ? androidx.compose.ui.text.t4.n(v0().l()) : androidx.compose.ui.text.t4.i(v0().l());
        androidx.compose.foundation.text.s5 s5Var = this.f15618d;
        if (s5Var == null || (r8VarN = s5Var.n()) == null || (m4VarI = r8VarN.i()) == null) {
            return 0.0f;
        }
        return q8.b(m4VarI, iN);
    }

    public final void a1(long j10) {
        androidx.compose.foundation.text.s5 s5Var = this.f15618d;
        if (s5Var != null) {
            s5Var.U(j10);
        }
        androidx.compose.foundation.text.s5 s5Var2 = this.f15618d;
        if (s5Var2 != null) {
            androidx.compose.ui.text.t4.f37106b.getClass();
            s5Var2.K(androidx.compose.ui.text.t4.f37107c);
        }
        if (androidx.compose.ui.text.t4.h(j10)) {
            return;
        }
        O();
    }

    public final long b0(boolean z10) {
        r8 r8VarN;
        androidx.compose.ui.text.m4 m4VarI;
        androidx.compose.foundation.text.s5 s5Var = this.f15618d;
        if (s5Var == null || (r8VarN = s5Var.n()) == null || (m4VarI = r8VarN.i()) == null) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        androidx.compose.ui.text.f fVarT0 = t0();
        if (fVarT0 == null) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        if (Intrinsics.g(fVarT0.m(), m4VarI.l().n().m())) {
            long jL = v0().l();
            return y5.b(m4VarI, this.f15616b.b(z10 ? androidx.compose.ui.text.t4.n(jL) : androidx.compose.ui.text.t4.i(jL)), z10, androidx.compose.ui.text.t4.m(v0().l()));
        }
        o0.g.f114490b.getClass();
        return o0.g.f114493e;
    }

    public final void b1(@qd.m androidx.compose.foundation.text.s5 s5Var) {
        this.f15618d = s5Var;
    }

    @qd.m
    public final q0.a c0() {
        return this.f15626l;
    }

    public final void c1(@qd.m androidx.compose.ui.platform.b5 b5Var) {
        this.f15625k = b5Var;
    }

    public final void d1(boolean z10) {
        this.C = z10;
    }

    public final void e1(@qd.l androidx.compose.foundation.text.contextmenu.modifier.u uVar) {
        this.f15640z = uVar;
    }

    @qd.m
    public final androidx.compose.ui.text.t4 f0() {
        return this.f15638x;
    }

    public final void f1(@qd.l androidx.compose.ui.text.input.y0 y0Var) {
        this.f15619e.setValue(y0Var);
        this.f15638x = androidx.compose.ui.text.t4.b(y0Var.l());
    }

    @qd.l
    public final v g0() {
        return this.B;
    }

    public final void g1(@qd.l androidx.compose.ui.text.input.j1 j1Var) {
        this.f15620f = j1Var;
    }

    @qd.l
    public final androidx.compose.ui.text.input.m0 h0() {
        return this.f15616b;
    }

    public final void h1() {
        androidx.compose.foundation.text.s5 s5Var;
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            if (Y() && ((s5Var = this.f15618d) == null || s5Var.D())) {
                Unit unit = Unit.f107790a;
                aVar.z(mVarG, mVarM, function1L);
                if (androidx.compose.foundation.k2.f9690b) {
                    this.f15640z.g();
                } else {
                    i1();
                }
            }
        } finally {
            aVar.z(mVarG, mVarM, function1L);
        }
    }

    @qd.l
    public final Function1<androidx.compose.ui.text.input.y0, Unit> i0() {
        return this.f15617c;
    }

    @qd.m
    public final b0 j0() {
        return this.f15624j;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j1(@qd.l Continuation<? super Unit> continuation) {
        m mVar;
        s4 s4Var;
        if (continuation instanceof m) {
            mVar = (m) continuation;
            int i10 = mVar.f15683d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f15683d = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(continuation);
            }
        }
        Object objX = mVar.f15681b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = mVar.f15683d;
        if (i11 == 0) {
            ResultKt.n(objX);
            if (this.f15622h != null) {
                mVar.f15680a = this;
                mVar.f15683d = 1;
                objX = s5.x(this, mVar);
                if (objX == coroutineSingletons) {
                    return coroutineSingletons;
                }
                s4Var = this;
            }
            return Unit.f107790a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        s4Var = (s4) mVar.f15680a;
        ResultKt.n(objX);
        Boolean bool = (Boolean) objX;
        bool.booleanValue();
        s4Var.f15639y.setValue(bool);
        return Unit.f107790a;
    }

    @qd.m
    public final Function0<Unit> k0() {
        return this.f15621g;
    }

    @qd.m
    public final androidx.compose.foundation.text.s5 l0() {
        return this.f15618d;
    }

    @qd.m
    public final androidx.compose.ui.platform.b5 m0() {
        return this.f15625k;
    }

    public final boolean n0() {
        if (androidx.compose.foundation.k2.f9690b) {
            return this.C;
        }
        androidx.compose.ui.platform.b5 b5Var = this.f15625k;
        return (b5Var != null ? b5Var.getStatus() : null) == androidx.compose.ui.platform.d5.Shown;
    }

    public final boolean p0() {
        return this.C;
    }

    @qd.l
    public final androidx.compose.foundation.text.contextmenu.modifier.u q0() {
        return this.f15640z;
    }

    @qd.l
    public final r6 s0() {
        return this.A;
    }

    @qd.m
    public final androidx.compose.ui.text.f t0() {
        p6 p6VarA;
        androidx.compose.foundation.text.s5 s5Var = this.f15618d;
        if (s5Var == null || (p6VarA = s5Var.A()) == null) {
            return null;
        }
        return p6VarA.n();
    }

    @qd.m
    public final q9 u0() {
        return this.f15615a;
    }

    public final void v() {
        Function0<Unit> function0 = this.f15621g;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @qd.l
    public final androidx.compose.ui.text.input.y0 v0() {
        return this.f15619e.getValue();
    }

    public final boolean w() {
        return X() && androidx.compose.ui.text.t4.h(v0().l());
    }

    @qd.l
    public final androidx.compose.ui.text.input.j1 w0() {
        return this.f15620f;
    }

    public final boolean x() {
        return (!e0() || (this.f15620f instanceof androidx.compose.ui.text.input.o0) || this.f15622h == null) ? false : true;
    }

    @qd.l
    public final r6 x0(boolean z10) {
        return new g(z10);
    }

    public final boolean y() {
        return e0() && X() && !(this.f15620f instanceof androidx.compose.ui.text.input.o0) && this.f15622h != null;
    }

    public final void y0() {
        androidx.compose.ui.platform.b5 b5Var;
        if (androidx.compose.foundation.k2.f9690b) {
            this.f15640z.c();
            return;
        }
        androidx.compose.ui.platform.b5 b5Var2 = this.f15625k;
        if ((b5Var2 != null ? b5Var2.getStatus() : null) != androidx.compose.ui.platform.d5.Shown || (b5Var = this.f15625k) == null) {
            return;
        }
        b5Var.c();
    }

    public final boolean z() {
        return X() && d0() && this.f15622h != null;
    }

    public final boolean z0() {
        return e0() && !(this.f15620f instanceof androidx.compose.ui.text.input.o0);
    }

    public s4(@qd.m q9 q9Var) {
        this.f15615a = q9Var;
        this.f15616b = u9.d();
        this.f15617c = new q4();
        this.f15619e = y8.g(new androidx.compose.ui.text.input.y0((String) null, 0L, (androidx.compose.ui.text.t4) null, 7, (DefaultConstructorMarker) null), null, 2, null);
        this.f15620f = androidx.compose.ui.text.input.j1.f36709a.c();
        Boolean bool = Boolean.TRUE;
        this.f15628n = y8.g(bool, null, 2, null);
        this.f15629o = y8.g(bool, null, 2, null);
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        this.f15630p = o0.g.f114491c;
        aVar.getClass();
        this.f15632r = o0.g.f114491c;
        this.f15633s = y8.g(null, null, 2, null);
        this.f15634t = y8.g(null, null, 2, null);
        this.f15635u = -1;
        this.f15636v = new androidx.compose.ui.text.input.y0((String) null, 0L, (androidx.compose.ui.text.t4) null, 7, (DefaultConstructorMarker) null);
        this.f15639y = y8.g(Boolean.FALSE, null, 2, null);
        this.f15640z = new androidx.compose.foundation.text.contextmenu.modifier.v();
        this.A = new l();
        this.B = new i();
    }

    public /* synthetic */ s4(q9 q9Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : q9Var);
    }
}