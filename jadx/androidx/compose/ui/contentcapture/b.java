package androidx.compose.ui.contentcapture;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.LongSparseArray;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.annotation.m1;
import androidx.annotation.x0;
import androidx.collection.a2;
import androidx.collection.q0;
import androidx.collection.r0;
import androidx.collection.r2;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.contentcapture.b;
import androidx.compose.ui.node.z1;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.s4;
import androidx.compose.ui.platform.t4;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.c0;
import androidx.compose.ui.semantics.e0;
import androidx.compose.ui.semantics.f0;
import androidx.compose.ui.semantics.j0;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.z;
import androidx.compose.ui.text.l4;
import androidx.compose.ui.text.m4;
import androidx.compose.ui.unit.a0;
import androidx.lifecycle.o0;
import androidx.lifecycle.p;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.s;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 \u0092\u00012\u00020\u00012\u00020\u0002:\u0003bh^B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\fJ\u001d\u0010\"\u001a\u0004\u0018\u00010!*\u00020\r2\u0006\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010#J-\u0010&\u001a\u00020\n*\u00020\r2\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0$H\u0002¢\u0006\u0004\b&\u0010'JN\u0010-\u001a\u00020\n\"\u0004\b\u0000\u0010(*\b\u0012\u0004\u0012\u00028\u00000)2\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0$2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020+0*H\u0082\b¢\u0006\u0004\b-\u0010.J!\u00101\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u00182\b\u00100\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u0018H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u0010\fJ\u001f\u00107\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u00182\u0006\u00106\u001a\u00020\rH\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\n2\u0006\u00106\u001a\u00020\rH\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\n2\u0006\u00106\u001a\u00020\rH\u0002¢\u0006\u0004\b;\u0010:J\u000f\u0010<\u001a\u00020\nH\u0002¢\u0006\u0004\b<\u0010\fJ\u000f\u0010=\u001a\u00020\nH\u0002¢\u0006\u0004\b=\u0010\fJ\u000f\u0010>\u001a\u00020\nH\u0002¢\u0006\u0004\b>\u0010\fJ\u0017\u0010@\u001a\u00020\n2\u0006\u00105\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\n2\u0006\u00105\u001a\u00020?H\u0016¢\u0006\u0004\bB\u0010AJ\u0017\u0010E\u001a\u00020\n2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\n2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bG\u0010FJ\u0010\u0010H\u001a\u00020\nH\u0080@¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\nH\u0000¢\u0006\u0004\bJ\u0010\fJ\u000f\u0010K\u001a\u00020\nH\u0000¢\u0006\u0004\bK\u0010\fJ\u000f\u0010L\u001a\u00020\nH\u0000¢\u0006\u0004\bL\u0010\fJ\u000f\u0010M\u001a\u00020\nH\u0000¢\u0006\u0004\bM\u0010\fJ\u000f\u0010N\u001a\u00020\nH\u0000¢\u0006\u0004\bN\u0010\fJ/\u0010V\u001a\u00020\n2\u0006\u0010P\u001a\u00020O2\u0006\u0010R\u001a\u00020Q2\u000e\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010T0SH\u0001¢\u0006\u0004\bV\u0010WJ'\u0010\\\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u00002\u000e\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Z0YH\u0001¢\u0006\u0004\b\\\u0010]R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR*\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR*\u0010o\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bh\u0010i\u0012\u0004\bn\u0010\f\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020q0p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010rR\u0016\u0010u\u001a\u00020t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010fR\u0016\u0010x\u001a\u00020v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010wR\u0016\u0010z\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010yR\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020\n0{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010|R\u0016\u0010\u0081\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R-\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138@@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b-\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0005\b\u0085\u0001\u0010\u0017R\u0018\u0010\u0088\u0001\u001a\u00020t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010fR\u001f\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010\u008a\u0001R\u0018\u0010\u008d\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bj\u0010\u008c\u0001R\u0017\u0010\u008e\u0001\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010yR\u0018\u0010\u0091\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0090\u0001R \u0010\u0095\u0001\u001a\u0004\u0018\u00010~8@X\u0080\u0004¢\u0006\u000f\u0012\u0005\b\u0094\u0001\u0010\f\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0017\u0010\u0098\u0001\u001a\u00020+8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001¨\u0006\u0099\u0001"}, d2 = {"Landroidx/compose/ui/contentcapture/b;", "Landroidx/lifecycle/p;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/compose/ui/platform/AndroidComposeView;", "view", "Lkotlin/Function0;", "Landroidx/compose/ui/contentcapture/o;", "onContentCaptureSession", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function0;)V", "", "F", "()V", "Landroidx/compose/ui/semantics/z;", "newNode", "Landroidx/compose/ui/platform/s4;", "oldNode", "E", "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/platform/s4;)V", "Landroidx/collection/q0;", "Landroidx/compose/ui/semantics/b0;", "newSemanticsNodes", "g", "(Landroidx/collection/q0;)V", "", "id", "", "newText", "G", "(ILjava/lang/String;)V", "O", "w", "index", "Landroidx/compose/ui/platform/coreshims/e;", "L", "(Landroidx/compose/ui/semantics/z;I)Landroidx/compose/ui/platform/coreshims/e;", "Lkotlin/Function2;", "action", "l", "(Landroidx/compose/ui/semantics/z;Lkotlin/jvm/functions/Function2;)V", "T", "", "Lkotlin/Function1;", "", "predicate", "j", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "virtualId", "viewStructure", "e", "(ILandroidx/compose/ui/platform/coreshims/e;)V", "f", "(I)V", "v", "node", "M", "(ILandroidx/compose/ui/semantics/z;)V", "N", "(Landroidx/compose/ui/semantics/z;)V", "P", "K", "t", "h", "Landroid/view/View;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "Landroidx/lifecycle/o0;", "owner", "onStart", "(Landroidx/lifecycle/o0;)V", "onStop", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B", "A", "C", "z", "x", "", "virtualIds", "", "supportedFormats", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "y", "([J[ILjava/util/function/Consumer;)V", "contentCaptureManager", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", "response", "D", "(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V", "a", "Landroidx/compose/ui/platform/AndroidComposeView;", "s", "()Landroidx/compose/ui/platform/AndroidComposeView;", "b", "Lkotlin/jvm/functions/Function0;", "r", "()Lkotlin/jvm/functions/Function0;", "J", "(Lkotlin/jvm/functions/Function0;)V", "c", "Landroidx/compose/ui/contentcapture/o;", "m", "()Landroidx/compose/ui/contentcapture/o;", "H", "(Landroidx/compose/ui/contentcapture/o;)V", "n", "contentCaptureSession", "", "Landroidx/compose/ui/contentcapture/l;", "Ljava/util/List;", "bufferedEvents", "", "SendRecurringContentCaptureEventsIntervalMillis", "Landroidx/compose/ui/contentcapture/b$b;", "Landroidx/compose/ui/contentcapture/b$b;", "translateStatus", "Z", "currentSemanticsNodesInvalidated", "Lkotlinx/coroutines/channels/p;", "Lkotlinx/coroutines/channels/p;", "boundsUpdateChannel", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "legacyMainHandler", "Landroidx/collection/q0;", "o", "()Landroidx/collection/q0;", "I", "currentSemanticsNodes", "k", "currentSemanticsNodesSnapshotTimestampMillis", "Landroidx/collection/a2;", "Landroidx/collection/a2;", "previousSemanticsNodes", "Landroidx/compose/ui/platform/s4;", "previousSemanticsRoot", "checkingForSemanticsChanges", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "contentCaptureChangeChecker", "p", "()Landroid/os/Handler;", "q", "handler", "u", "()Z", "isEnabled", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidContentCaptureManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager\n+ 2 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 7 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 8 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,684:1\n425#1,4:832\n429#1,5:837\n390#2,3:685\n354#2,6:688\n364#2,3:695\n367#2,2:699\n425#2:701\n370#2,6:702\n393#2:708\n425#2:712\n425#2:713\n390#2,3:720\n354#2,6:723\n364#2,3:730\n367#2,2:734\n370#2,6:789\n393#2:795\n382#2,4:801\n354#2,6:805\n364#2,3:812\n367#2,9:816\n386#2:825\n425#2:836\n397#2,3:852\n354#2,6:855\n364#2,3:862\n367#2,9:866\n400#2:875\n397#2,3:876\n354#2,6:879\n364#2,3:886\n367#2,9:890\n400#2:899\n397#2,3:900\n354#2,6:903\n364#2,3:910\n367#2,9:914\n400#2:923\n1399#3:694\n1270#3:698\n1399#3:729\n1270#3:733\n1399#3:750\n1270#3:754\n1399#3:774\n1270#3:778\n1399#3:811\n1270#3:815\n1399#3:861\n1270#3:865\n1399#3:885\n1270#3:889\n1399#3:909\n1270#3:913\n35#4,3:709\n39#4:719\n35#4,5:842\n35#4,5:847\n78#5,5:714\n78#5,5:736\n78#5,5:796\n365#6,3:741\n329#6,6:744\n339#6,3:751\n342#6,9:755\n368#6:764\n365#6,3:765\n329#6,6:768\n339#6,3:775\n342#6,9:779\n368#6:788\n57#7,6:826\n27#8,3:924\n27#8,5:927\n31#8:932\n*S KotlinDebug\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager\n*L\n417#1:832,4\n417#1:837,5\n245#1:685,3\n245#1:688,6\n245#1:695,3\n245#1:699,2\n246#1:701\n245#1:702,6\n245#1:708\n264#1:712\n265#1:713\n280#1:720,3\n280#1:723,6\n280#1:730,3\n280#1:734,2\n280#1:789,6\n280#1:795\n335#1:801,4\n335#1:805,6\n335#1:812,3\n335#1:816,9\n335#1:825\n418#1:836\n542#1:852,3\n542#1:855,6\n542#1:862,3\n542#1:866,9\n542#1:875\n551#1:876,3\n551#1:879,6\n551#1:886,3\n551#1:890,9\n551#1:899\n560#1:900,3\n560#1:903,6\n560#1:910,3\n560#1:914,9\n560#1:923\n245#1:694\n245#1:698\n280#1:729\n280#1:733\n291#1:750\n291#1:754\n301#1:774\n301#1:778\n335#1:811\n335#1:815\n542#1:861\n542#1:865\n551#1:885\n551#1:889\n560#1:909\n560#1:913\n262#1:709,3\n262#1:719\n471#1:842,5\n506#1:847,5\n268#1:714,5\n285#1:736,5\n328#1:796,5\n291#1:741,3\n291#1:744,6\n291#1:751,3\n291#1:755,9\n291#1:764\n301#1:765,3\n301#1:768,6\n301#1:775,3\n301#1:779,9\n301#1:788\n409#1:826,6\n152#1:924,3\n161#1:927,5\n152#1:932\n*E\n"})
public final class b implements p, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f31795q = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AndroidComposeView f31798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private Function0<? extends o> f31799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private o f31800c;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f31808k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private s4 f31810m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f31811n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    public static final String f31796r = "android.view.contentcapture.EventTimestamp";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    public static final String f31797s = "android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    public static final a f31794p = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<l> f31801d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f31802e = 100;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private EnumC0226b f31803f = EnumC0226b.SHOW_ORIGINAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f31804g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.channels.p<Unit> f31805h = s.d(1, null, null, 6, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final Handler f31806i = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private q0<b0> f31807j = r0.d();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private a2<s4> f31809l = r0.j();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final Runnable f31812o = new Runnable() { // from class: androidx.compose.ui.contentcapture.a
        @Override // java.lang.Runnable
        public final void run() {
            b.i(this.f31793a);
        }
    };

    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/compose/ui/contentcapture/b$a;", "", "<init>", "()V", "", "VIEW_STRUCTURE_BUNDLE_KEY_TIMESTAMP", "Ljava/lang/String;", "VIEW_STRUCTURE_BUNDLE_KEY_ADDITIONAL_INDEX", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: androidx.compose.ui.contentcapture.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/contentcapture/b$b;", "", "<init>", "(Ljava/lang/String;I)V", "SHOW_ORIGINAL", "SHOW_TRANSLATED", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class EnumC0226b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC0226b[] $VALUES;
        public static final EnumC0226b SHOW_ORIGINAL = new EnumC0226b("SHOW_ORIGINAL", 0);
        public static final EnumC0226b SHOW_TRANSLATED = new EnumC0226b("SHOW_TRANSLATED", 1);

        static {
            EnumC0226b[] enumC0226bArrA = a();
            $VALUES = enumC0226bArrA;
            $ENTRIES = EnumEntriesKt.c(enumC0226bArrA);
        }

        private EnumC0226b(String str, int i10) {
        }

        private static final /* synthetic */ EnumC0226b[] a() {
            return new EnumC0226b[]{SHOW_ORIGINAL, SHOW_TRANSLATED};
        }

        @qd.l
        public static EnumEntries<EnumC0226b> b() {
            return $ENTRIES;
        }

        public static EnumC0226b valueOf(String str) {
            return (EnumC0226b) Enum.valueOf(EnumC0226b.class, str);
        }

        public static EnumC0226b[] values() {
            return (EnumC0226b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u000b¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/contentcapture/b$c;", "", "<init>", "()V", "Landroidx/compose/ui/contentcapture/b;", "contentCaptureManager", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", "response", "", "b", "(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V", "", "virtualIds", "", "supportedFormats", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "c", "(Landroidx/compose/ui/contentcapture/b;[J[ILjava/util/function/Consumer;)V", "d", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @x0(31)
    @SourceDebugExtension({"SMAP\nAndroidContentCaptureManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager$ViewTranslationHelperMethods\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,684:1\n13500#2,2:685\n*S KotlinDebug\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager$ViewTranslationHelperMethods\n*L\n578#1:685,2\n*E\n"})
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final c f31813a = new c();

        private c() {
        }

        private final void b(b bVar, LongSparseArray<ViewTranslationResponse> longSparseArray) {
            TranslationResponseValue value;
            CharSequence text;
            b0 b0Var;
            z zVarB;
            androidx.compose.ui.semantics.a aVar;
            Function1 function1;
            int size = longSparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                long jKeyAt = longSparseArray.keyAt(i10);
                ViewTranslationResponse viewTranslationResponseA = androidx.compose.ui.contentcapture.c.a(longSparseArray.get(jKeyAt));
                if (viewTranslationResponseA != null && (value = viewTranslationResponseA.getValue("android:text")) != null && (text = value.getText()) != null && (b0Var = (b0) bVar.o().n((int) jKeyAt)) != null && (zVarB = b0Var.b()) != null && (aVar = (androidx.compose.ui.semantics.a) t.a(zVarB.G(), r.f36017a.E())) != null && (function1 = (Function1) aVar.a()) != null) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(b bVar, LongSparseArray longSparseArray) {
            f31813a.b(bVar, longSparseArray);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
        @x0(31)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void c(@qd.l b bVar, @qd.l long[] jArr, @qd.l int[] iArr, @qd.l Consumer<ViewTranslationRequest> consumer) {
            z zVarB;
            String strR;
            for (long j10 : jArr) {
                b0 b0Var = (b0) bVar.o().n((int) j10);
                if (b0Var != null && (zVarB = b0Var.b()) != null) {
                    j.a();
                    ViewTranslationRequest.Builder builderA = i.a(bVar.s().getAutofillId(), zVarB.s());
                    List list = (List) t.a(zVarB.G(), f0.f35911a.N());
                    if (list != null && (strR = androidx.compose.ui.util.e.r(list, "\n", null, null, 0, null, null, 62, null)) != null) {
                        builderA.setValue("android:text", TranslationRequestValue.forText(new androidx.compose.ui.text.f(strR, null, 2, null)));
                        consumer.accept(builderA.build());
                    }
                }
            }
        }

        @x0(31)
        public final void d(@qd.l final b bVar, @qd.l final LongSparseArray<ViewTranslationResponse> longSparseArray) {
            if (Build.VERSION.SDK_INT < 31) {
                return;
            }
            if (Intrinsics.g(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                b(bVar, longSparseArray);
            } else {
                bVar.s().post(new Runnable() { // from class: androidx.compose.ui.contentcapture.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.c.e(bVar, longSparseArray);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31814a;

        static {
            int[] iArr = new int[m.values().length];
            try {
                iArr[m.VIEW_APPEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m.VIEW_DISAPPEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f31814a = iArr;
        }
    }

    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.contentcapture.AndroidContentCaptureManager", f = "AndroidContentCaptureManager.android.kt", i = {}, l = {HttpStatus.SC_RESET_CONTENT, 215}, m = "boundsUpdatesEventLoop$ui", n = {}, s = {}, v = 1)
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f31815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f31816b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f31818d;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f31816b = obj;
            this.f31818d |= Integer.MIN_VALUE;
            return b.this.d(this);
        }
    }

    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/semantics/z;", "it", "", "d", "(Landroidx/compose/ui/semantics/z;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function1<z, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f31819b = new f(1);

        f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(z zVar) {
            return Boolean.valueOf(c0.a(zVar));
        }
    }

    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "index", "Landroidx/compose/ui/semantics/z;", "child", "", "d", "(ILandroidx/compose/ui/semantics/z;)V"}, k = 3, mv = {2, 1, 0})
    static final class g extends Lambda implements Function2<Integer, z, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s4 f31820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f31821c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(s4 s4Var, b bVar) {
            super(2);
            this.f31820b = s4Var;
            this.f31821c = bVar;
        }

        public final void d(int i10, z zVar) {
            if (this.f31820b.a().d(zVar.s())) {
                return;
            }
            this.f31821c.M(i10, zVar);
            this.f31821c.w();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, z zVar) {
            d(num.intValue(), zVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidContentCaptureManager.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "i", "Landroidx/compose/ui/semantics/z;", "child", "", "d", "(ILandroidx/compose/ui/semantics/z;)V"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function2<Integer, z, Unit> {
        h() {
            super(2);
        }

        public final void d(int i10, z zVar) {
            b.this.M(i10, zVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, z zVar) {
            d(num.intValue(), zVar);
            return Unit.f107790a;
        }
    }

    public b(@qd.l AndroidComposeView androidComposeView, @qd.l Function0<? extends o> function0) {
        this.f31798a = androidComposeView;
        this.f31799b = function0;
        this.f31810m = new s4(androidComposeView.b().e(), r0.d());
    }

    private final void E(z zVar, s4 s4Var) {
        l(zVar, new g(s4Var, this));
        List<z> listB = zVar.B();
        int size = listB.size();
        for (int i10 = 0; i10 < size; i10++) {
            z zVar2 = listB.get(i10);
            if (o().e(zVar2.s()) && this.f31809l.e(zVar2.s())) {
                Object objN = this.f31809l.n(zVar2.s());
                if (objN == null) {
                    throw androidx.compose.ui.autofill.a.a("node not present in pruned tree before this change");
                }
                E(zVar2, (s4) objN);
            }
        }
    }

    private final void F() {
        a2<s4> a2Var = this.f31809l;
        int[] iArr = a2Var.f6156b;
        long[] jArr = a2Var.f6155a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = iArr[(i10 << 3) + i12];
                        if (!o().e(i13)) {
                            f(i13);
                            w();
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final void G(int i10, String str) {
        o oVar;
        if (Build.VERSION.SDK_INT >= 29 && (oVar = this.f31800c) != null) {
            AutofillId autofillIdA = oVar.a(i10);
            if (autofillIdA == null) {
                throw androidx.compose.ui.autofill.a.a("Invalid content capture ID");
            }
            oVar.b(autofillIdA, str);
        }
    }

    private final void K() {
        androidx.compose.ui.semantics.a aVar;
        Function1 function1;
        q0<b0> q0VarO = o();
        Object[] objArr = q0VarO.f6157c;
        long[] jArr = q0VarO.f6155a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        androidx.compose.ui.semantics.s sVarG = ((b0) objArr[(i10 << 3) + i12]).b().G();
                        if (Intrinsics.g(t.a(sVarG, f0.f35911a.z()), Boolean.FALSE) && (aVar = (androidx.compose.ui.semantics.a) t.a(sVarG, r.f36017a.F())) != null && (function1 = (Function1) aVar.a()) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final androidx.compose.ui.platform.coreshims.e L(z zVar, int i10) {
        AutofillId autofillIdA;
        String strE;
        o oVar = this.f31800c;
        if (oVar != null && Build.VERSION.SDK_INT >= 29) {
            androidx.compose.ui.platform.coreshims.a aVarA = androidx.compose.ui.platform.coreshims.d.a(this.f31798a);
            if (zVar.x() != null) {
                autofillIdA = oVar.a(r4.s());
                if (autofillIdA != null) {
                }
            } else {
                autofillIdA = aVarA.a();
            }
            androidx.compose.ui.platform.coreshims.e eVarD = oVar.d(autofillIdA, zVar.s());
            if (eVarD != null) {
                androidx.compose.ui.semantics.s sVarG = zVar.G();
                f0 f0Var = f0.f35911a;
                if (!sVarG.e(f0Var.F())) {
                    Bundle bundleA = eVarD.a();
                    if (bundleA != null) {
                        bundleA.putLong("android.view.contentcapture.EventTimestamp", this.f31808k);
                        bundleA.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i10);
                    }
                    String str = (String) t.a(sVarG, f0Var.M());
                    if (str != null) {
                        eVarD.e(zVar.s(), null, null, str);
                    }
                    if (((Boolean) t.a(sVarG, f0Var.A())) != null) {
                        eVarD.b("android.widget.ViewGroup");
                    }
                    List list = (List) t.a(sVarG, f0Var.N());
                    if (list != null) {
                        eVarD.b("android.widget.TextView");
                        eVarD.f(androidx.compose.ui.util.e.r(list, "\n", null, null, 0, null, null, 62, null));
                    }
                    androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) t.a(sVarG, f0Var.g());
                    if (fVar != null) {
                        eVarD.b("android.widget.EditText");
                        eVarD.f(fVar);
                    }
                    List list2 = (List) t.a(sVarG, f0Var.d());
                    if (list2 != null) {
                        eVarD.c(androidx.compose.ui.util.e.r(list2, "\n", null, null, 0, null, null, 62, null));
                    }
                    androidx.compose.ui.semantics.n nVar = (androidx.compose.ui.semantics.n) t.a(sVarG, f0Var.H());
                    if (nVar != null && (strE = t4.e(nVar.p())) != null) {
                        eVarD.b(strE);
                    }
                    m4 m4VarC = t4.c(sVarG);
                    if (m4VarC != null) {
                        l4 l4VarL = m4VarC.l();
                        eVarD.g(l4VarL.d().s0() * l4VarL.d().a() * a0.n(l4VarL.m().x()), 0, 0, 0);
                    }
                    o0.j jVarL = zVar.l();
                    eVarD.d((int) jVarL.t(), (int) jVarL.B(), 0, 0, (int) (jVarL.x() - jVarL.t()), (int) (jVarL.j() - jVarL.B()));
                    return eVarD;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(int i10, z zVar) {
        if (u()) {
            P(zVar);
            e(zVar.s(), L(zVar, i10));
            l(zVar, new h());
        }
    }

    private final void N(z zVar) {
        if (u()) {
            f(zVar.s());
            List<z> listB = zVar.B();
            int size = listB.size();
            for (int i10 = 0; i10 < size; i10++) {
                N(listB.get(i10));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void O() {
        this.f31809l.P();
        q0<b0> q0VarO = o();
        int[] iArr = q0VarO.f6156b;
        Object[] objArr = q0VarO.f6157c;
        long[] jArr = q0VarO.f6155a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            this.f31809l.j0(iArr[i13], new s4(((b0) objArr[i13]).b(), o()));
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
        this.f31810m = new s4(this.f31798a.b().e(), o());
    }

    private final void P(z zVar) {
        androidx.compose.ui.semantics.a aVar;
        Function1 function1;
        Function1 function12;
        androidx.compose.ui.semantics.s sVarG = zVar.G();
        Boolean bool = (Boolean) t.a(sVarG, f0.f35911a.z());
        if (this.f31803f == EnumC0226b.SHOW_ORIGINAL && Intrinsics.g(bool, Boolean.TRUE)) {
            androidx.compose.ui.semantics.a aVar2 = (androidx.compose.ui.semantics.a) t.a(sVarG, r.f36017a.F());
            if (aVar2 == null || (function12 = (Function1) aVar2.a()) == null) {
                return;
            }
            return;
        }
        if (this.f31803f != EnumC0226b.SHOW_TRANSLATED || !Intrinsics.g(bool, Boolean.FALSE) || (aVar = (androidx.compose.ui.semantics.a) t.a(sVarG, r.f36017a.F())) == null || (function1 = (Function1) aVar.a()) == null) {
            return;
        }
    }

    private final void e(int i10, androidx.compose.ui.platform.coreshims.e eVar) {
        if (eVar == null) {
            return;
        }
        this.f31801d.add(new l(i10, this.f31808k, m.VIEW_APPEAR, eVar));
    }

    private final void f(int i10) {
        this.f31801d.add(new l(i10, this.f31808k, m.VIEW_DISAPPEAR, null));
    }

    private final void g(q0<b0> q0Var) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j10;
        char c10;
        long j11;
        int i10;
        z zVar;
        int i11;
        z zVar2;
        long j12;
        int i12;
        long[] jArr3;
        q0<b0> q0Var2 = q0Var;
        int[] iArr3 = q0Var2.f6156b;
        long[] jArr4 = q0Var2.f6155a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i13 = 0;
        while (true) {
            long j13 = jArr4[i13];
            char c11 = 7;
            long j14 = -9187201950435737472L;
            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i14 = 8;
                int i15 = 8 - ((~(i13 - length)) >>> 31);
                int i16 = 0;
                while (i16 < i15) {
                    if ((j13 & 255) < 128) {
                        int i17 = iArr3[(i13 << 3) + i16];
                        c10 = c11;
                        s4 s4Var = (s4) this.f31809l.n(i17);
                        b0 b0Var = (b0) q0Var2.n(i17);
                        z zVarB = b0Var != null ? b0Var.b() : null;
                        if (zVarB == null) {
                            throw androidx.compose.ui.autofill.a.a("no value for specified key");
                        }
                        if (s4Var == null) {
                            r2<j0<?>, Object> r2VarQ = zVarB.G().q();
                            j11 = j14;
                            Object[] objArr = r2VarQ.f6001b;
                            long[] jArr5 = r2VarQ.f6000a;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                int i18 = 0;
                                int i19 = i14;
                                while (true) {
                                    long j15 = jArr5[i18];
                                    iArr2 = iArr3;
                                    if ((((~j15) << c10) & j15 & j11) != j11) {
                                        int i20 = 8 - ((~(i18 - length2)) >>> 31);
                                        int i21 = 0;
                                        while (i21 < i20) {
                                            if ((j15 & 255) < 128) {
                                                i12 = i21;
                                                j0 j0Var = (j0) objArr[(i18 << 3) + i21];
                                                f0 f0Var = f0.f35911a;
                                                jArr3 = jArr4;
                                                if (Intrinsics.g(j0Var, f0Var.N())) {
                                                    List list = (List) t.a(zVarB.G(), f0Var.N());
                                                    G(zVarB.s(), String.valueOf(list != null ? (androidx.compose.ui.text.f) CollectionsKt.L2(list) : null));
                                                }
                                            } else {
                                                i12 = i21;
                                                jArr3 = jArr4;
                                            }
                                            j15 >>= i19;
                                            i21 = i12 + 1;
                                            jArr4 = jArr3;
                                        }
                                        jArr2 = jArr4;
                                        if (i20 != i19) {
                                            break;
                                        }
                                    } else {
                                        jArr2 = jArr4;
                                    }
                                    if (i18 == length2) {
                                        break;
                                    }
                                    i18++;
                                    iArr3 = iArr2;
                                    jArr4 = jArr2;
                                    i19 = 8;
                                }
                            } else {
                                iArr2 = iArr3;
                                jArr2 = jArr4;
                            }
                        } else {
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            j11 = j14;
                            r2<j0<?>, Object> r2VarQ2 = zVarB.G().q();
                            Object[] objArr2 = r2VarQ2.f6001b;
                            long[] jArr6 = r2VarQ2.f6000a;
                            int length3 = jArr6.length - 2;
                            if (length3 >= 0) {
                                int i22 = 0;
                                while (true) {
                                    long j16 = jArr6[i22];
                                    long[] jArr7 = jArr6;
                                    Object[] objArr3 = objArr2;
                                    if ((((~j16) << c10) & j16 & j11) != j11) {
                                        int i23 = 8 - ((~(i22 - length3)) >>> 31);
                                        int i24 = 0;
                                        while (i24 < i23) {
                                            if ((j16 & 255) < 128) {
                                                i11 = i24;
                                                j0 j0Var2 = (j0) objArr3[(i22 << 3) + i24];
                                                f0 f0Var2 = f0.f35911a;
                                                zVar2 = zVarB;
                                                if (Intrinsics.g(j0Var2, f0Var2.N())) {
                                                    List list2 = (List) t.a(s4Var.b(), f0Var2.N());
                                                    androidx.compose.ui.text.f fVar = list2 != null ? (androidx.compose.ui.text.f) CollectionsKt.L2(list2) : null;
                                                    j12 = j13;
                                                    List list3 = (List) t.a(zVar2.G(), f0Var2.N());
                                                    androidx.compose.ui.text.f fVar2 = list3 != null ? (androidx.compose.ui.text.f) CollectionsKt.L2(list3) : null;
                                                    if (!Intrinsics.g(fVar, fVar2)) {
                                                        G(zVar2.s(), String.valueOf(fVar2));
                                                    }
                                                }
                                                j16 >>= 8;
                                                i24 = i11 + 1;
                                                zVarB = zVar2;
                                                j13 = j12;
                                            } else {
                                                i11 = i24;
                                                zVar2 = zVarB;
                                            }
                                            j12 = j13;
                                            j16 >>= 8;
                                            i24 = i11 + 1;
                                            zVarB = zVar2;
                                            j13 = j12;
                                        }
                                        zVar = zVarB;
                                        j10 = j13;
                                        if (i23 != 8) {
                                            break;
                                        }
                                    } else {
                                        zVar = zVarB;
                                        j10 = j13;
                                    }
                                    if (i22 == length3) {
                                        break;
                                    }
                                    i22++;
                                    objArr2 = objArr3;
                                    jArr6 = jArr7;
                                    zVarB = zVar;
                                    j13 = j10;
                                }
                            }
                            i10 = 8;
                        }
                        j10 = j13;
                        i10 = 8;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr4;
                        j10 = j13;
                        c10 = c11;
                        j11 = j14;
                        i10 = i14;
                    }
                    j13 = j10 >> i10;
                    i16++;
                    q0Var2 = q0Var;
                    i14 = i10;
                    c11 = c10;
                    j14 = j11;
                    iArr3 = iArr2;
                    jArr4 = jArr2;
                }
                iArr = iArr3;
                jArr = jArr4;
                if (i15 != i14) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr4;
            }
            if (i13 == length) {
                return;
            }
            i13++;
            q0Var2 = q0Var;
            iArr3 = iArr;
            jArr4 = jArr;
        }
    }

    private final void h() {
        androidx.compose.ui.semantics.a aVar;
        Function0 function0;
        q0<b0> q0VarO = o();
        Object[] objArr = q0VarO.f6157c;
        long[] jArr = q0VarO.f6155a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        androidx.compose.ui.semantics.s sVarG = ((b0) objArr[(i10 << 3) + i12]).b().G();
                        if (t.a(sVarG, f0.f35911a.z()) != null && (aVar = (androidx.compose.ui.semantics.a) t.a(sVarG, r.f36017a.a())) != null && (function0 = (Function0) aVar.a()) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        throw r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(b bVar) {
        if (bVar.u()) {
            Trace.beginSection("ContentCapture:changeChecker");
            try {
                z1.j(bVar.f31798a, false, 1, null);
                bVar.F();
                Trace.beginSection("ContentCapture:sendAppearEvents");
                bVar.E(bVar.f31798a.b().e(), bVar.f31810m);
                Unit unit = Unit.f107790a;
                Trace.endSection();
                bVar.g(bVar.o());
                bVar.O();
                bVar.f31811n = false;
            } finally {
            }
        }
    }

    private final <T> void j(List<? extends T> list, Function2<? super Integer, ? super T, Unit> function2, Function1<? super T, Boolean> function1) {
        int size = list.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            T t10 = list.get(i11);
            if (function1.invoke(t10).booleanValue()) {
                function2.invoke(Integer.valueOf(i10), t10);
                i10++;
            }
        }
    }

    private final void l(z zVar, Function2<? super Integer, ? super z, Unit> function2) {
        List<z> listB = zVar.B();
        int size = listB.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            z zVar2 = listB.get(i11);
            if (o().e(zVar2.s())) {
                function2.invoke(Integer.valueOf(i10), zVar2);
                i10++;
            }
        }
    }

    @m1
    public static /* synthetic */ void n() {
    }

    public static /* synthetic */ void q() {
    }

    private final void t() {
        androidx.compose.ui.semantics.a aVar;
        Function1 function1;
        q0<b0> q0VarO = o();
        Object[] objArr = q0VarO.f6157c;
        long[] jArr = q0VarO.f6155a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        androidx.compose.ui.semantics.s sVarG = ((b0) objArr[(i10 << 3) + i12]).b().G();
                        if (Intrinsics.g(t.a(sVarG, f0.f35911a.z()), Boolean.TRUE) && (aVar = (androidx.compose.ui.semantics.a) t.a(sVarG, r.f36017a.F())) != null && (function1 = (Function1) aVar.a()) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final void v() {
        o oVar = this.f31800c;
        if (oVar == null || Build.VERSION.SDK_INT < 29 || this.f31801d.isEmpty()) {
            return;
        }
        List<l> list = this.f31801d;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            l lVar = list.get(i10);
            int i11 = d.f31814a[lVar.j().ordinal()];
            if (i11 == 1) {
                androidx.compose.ui.platform.coreshims.e eVarH = lVar.h();
                if (eVarH != null) {
                    oVar.f(eVarH.h());
                }
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                AutofillId autofillIdA = oVar.a(lVar.g());
                if (autofillIdA != null) {
                    oVar.e(autofillIdA);
                }
            }
        }
        oVar.flush();
        this.f31801d.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        this.f31805h.n(Unit.f107790a);
    }

    public final void A() {
        this.f31804g = true;
        if (u()) {
            w();
        }
    }

    public final void B() {
        this.f31804g = true;
        Handler handlerP = p();
        if (!u() || this.f31811n || handlerP == null) {
            return;
        }
        this.f31811n = true;
        handlerP.post(this.f31812o);
    }

    public final void C() {
        this.f31803f = EnumC0226b.SHOW_TRANSLATED;
        K();
    }

    @x0(31)
    public final void D(@qd.l b bVar, @qd.l LongSparseArray<ViewTranslationResponse> longSparseArray) {
        c.f31813a.d(bVar, longSparseArray);
    }

    public final void H(@qd.m o oVar) {
        this.f31800c = oVar;
    }

    public final void I(@qd.l q0<b0> q0Var) {
        this.f31807j = q0Var;
    }

    public final void J(@qd.l Function0<? extends o> function0) {
        this.f31799b = function0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        if (kotlinx.coroutines.c1.b(r5, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0085 -> B:13:0x002d). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(@qd.l Continuation<? super Unit> continuation) {
        e eVar;
        kotlinx.coroutines.channels.r<Unit> it;
        kotlinx.coroutines.channels.r<Unit> rVar;
        Object objC;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f31818d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f31818d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        Object obj = eVar.f31816b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f31818d;
        if (i11 == 0) {
            ResultKt.n(obj);
            it = this.f31805h.iterator();
            eVar.f31815a = it;
            eVar.f31818d = 1;
            objC = it.c(eVar);
            if (objC != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = (kotlinx.coroutines.channels.r) eVar.f31815a;
            ResultKt.n(obj);
            it = rVar;
            eVar.f31815a = it;
            eVar.f31818d = 1;
            objC = it.c(eVar);
            if (objC != coroutineSingletons) {
                rVar = it;
                obj = objC;
                if (((Boolean) obj).booleanValue()) {
                    return Unit.f107790a;
                }
                rVar.next();
                if (u()) {
                    v();
                }
                Handler handlerP = p();
                if (!this.f31811n && handlerP != null) {
                    this.f31811n = true;
                    handlerP.post(this.f31812o);
                }
                long j10 = this.f31802e;
                eVar.f31815a = rVar;
                eVar.f31818d = 2;
            }
            return coroutineSingletons;
        }
        rVar = (kotlinx.coroutines.channels.r) eVar.f31815a;
        ResultKt.n(obj);
        if (((Boolean) obj).booleanValue()) {
        }
    }

    @qd.m
    public final o m() {
        return this.f31800c;
    }

    @qd.l
    public final q0<b0> o() {
        if (this.f31804g) {
            this.f31804g = false;
            this.f31807j = e0.g(this.f31798a.b(), -1, f.f31819b);
            this.f31808k = System.currentTimeMillis();
        }
        return this.f31807j;
    }

    @Override // androidx.lifecycle.p
    public void onStart(@qd.l o0 o0Var) {
        this.f31800c = this.f31799b.invoke();
        M(-1, this.f31798a.b().e());
        v();
    }

    @Override // androidx.lifecycle.p
    public void onStop(@qd.l o0 o0Var) {
        N(this.f31798a.b().e());
        v();
        this.f31800c = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@qd.l View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@qd.l View view) {
        Handler handlerP = p();
        Intrinsics.m(handlerP);
        handlerP.removeCallbacks(this.f31812o);
        this.f31800c = null;
    }

    @qd.m
    public final Handler p() {
        return androidx.compose.ui.f.f32018j ? this.f31798a.getHandler() : this.f31806i;
    }

    @qd.l
    public final Function0<o> r() {
        return this.f31799b;
    }

    @qd.l
    public final AndroidComposeView s() {
        return this.f31798a;
    }

    public final boolean u() {
        return n.f31829a.a() && this.f31800c != null;
    }

    public final void x() {
        this.f31803f = EnumC0226b.SHOW_ORIGINAL;
        h();
    }

    @x0(31)
    public final void y(@qd.l long[] jArr, @qd.l int[] iArr, @qd.l Consumer<ViewTranslationRequest> consumer) {
        c.f31813a.c(this, jArr, iArr, consumer);
    }

    public final void z() {
        this.f31803f = EnumC0226b.SHOW_ORIGINAL;
        t();
    }
}