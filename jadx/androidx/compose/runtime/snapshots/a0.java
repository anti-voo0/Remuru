package androidx.compose.runtime.snapshots;

import android.os.Trace;
import androidx.collection.s2;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.snapshots.u;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0006\u001a\u00020\u00052\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0015\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001aS\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001aI\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a1\u0010!\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0081\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b!\u0010\"\u001a@\u0010'\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e2\u0006\u0010$\u001a\u00020#2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b'\u0010(\u001a8\u0010)\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b)\u0010*\u001a\u000f\u0010+\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010,\u001a<\u0010-\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u00020\f2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b-\u0010.\u001a\u0017\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u00101\u001a/\u00104\u001a\u00020\u00132\n\u00102\u001a\u00060\u0000j\u0002`\u00012\n\u00103\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b4\u00105\u001a+\u00108\u001a\u00020\u00132\u0006\u00107\u001a\u0002062\n\u0010/\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b8\u00109\u001a7\u0010<\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u001e*\u0002062\u0006\u0010:\u001a\u00028\u00002\n\u0010;\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b<\u0010=\u001a#\u0010@\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000206*\u00028\u00002\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010A\u001a+\u0010B\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000206*\u00028\u00002\u0006\u0010?\u001a\u00020>2\u0006\u0010/\u001a\u00020\f¢\u0006\u0004\bB\u0010C\u001a\u000f\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bE\u0010F\u001a\u0019\u0010G\u001a\u0004\u0018\u0001062\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bG\u0010H\u001a\u0017\u0010I\u001a\u00020\u00132\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bI\u0010J\u001a(\u0010L\u001a\u000206*\u0002062\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00130\u0010H\u0082\b¢\u0006\u0004\bL\u0010M\u001a\u000f\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bN\u0010,\u001a\u0017\u0010O\u001a\u00020\t2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bO\u0010P\u001a-\u0010Q\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000206*\u00028\u00002\u0006\u0010?\u001a\u00020>2\u0006\u0010/\u001a\u00020\fH\u0001¢\u0006\u0004\bQ\u0010C\u001a5\u0010S\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000206*\u00028\u00002\u0006\u0010?\u001a\u00020>2\u0006\u0010/\u001a\u00020\f2\u0006\u0010R\u001a\u00028\u0000H\u0000¢\u0006\u0004\bS\u0010T\u001a-\u0010U\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000206*\u00028\u00002\u0006\u0010?\u001a\u00020>2\u0006\u0010/\u001a\u00020\fH\u0000¢\u0006\u0004\bU\u0010C\u001a-\u0010V\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000206*\u00028\u00002\u0006\u0010?\u001a\u00020>2\u0006\u0010/\u001a\u00020\fH\u0002¢\u0006\u0004\bV\u0010C\u001a%\u0010W\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u000206*\u00028\u00002\u0006\u0010?\u001a\u00020>H\u0000¢\u0006\u0004\bW\u0010A\u001a\u001f\u0010X\u001a\u00020\t2\u0006\u0010/\u001a\u00020\f2\u0006\u0010?\u001a\u00020>H\u0001¢\u0006\u0004\bX\u0010Y\u001aM\u0010\\\u001a\u00028\u0001\"\b\b\u0000\u0010\u001e*\u000206\"\u0004\b\u0001\u0010Z*\u00028\u00002\u0006\u0010?\u001a\u00020>2\u0006\u0010/\u001a\u00020\f2\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010¢\u0006\u0002\b[H\u0086\b¢\u0006\u0004\b\\\u0010]\u001aE\u0010^\u001a\u00028\u0001\"\b\b\u0000\u0010\u001e*\u000206\"\u0004\b\u0001\u0010Z*\u00028\u00002\u0006\u0010?\u001a\u00020>2\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010¢\u0006\u0002\b[H\u0086\b¢\u0006\u0004\b^\u0010_\u001aM\u0010`\u001a\u00028\u0001\"\b\b\u0000\u0010\u001e*\u000206\"\u0004\b\u0001\u0010Z*\u00028\u00002\u0006\u0010?\u001a\u00020>2\u0006\u0010R\u001a\u00028\u00002\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010¢\u0006\u0002\b[H\u0080\b¢\u0006\u0004\b`\u0010a\u001a9\u0010g\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u000206\u0018\u00010f2\n\u0010b\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010d\u001a\u00020c2\u0006\u0010e\u001a\u00020\u0003H\u0002¢\u0006\u0004\bg\u0010h\u001a\u000f\u0010i\u001a\u00020DH\u0002¢\u0006\u0004\bi\u0010F\u001a)\u0010j\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u0002062\u0006\u0010:\u001a\u00028\u00002\u0006\u0010/\u001a\u00020\fH\u0001¢\u0006\u0004\bj\u0010k\u001a!\u0010l\u001a\u00028\u0000\"\b\b\u0000\u0010\u001e*\u0002062\u0006\u0010:\u001a\u00028\u0000H\u0001¢\u0006\u0004\bl\u0010m\u001aG\u0010n\u001a\u00028\u0001\"\b\b\u0000\u0010\u001e*\u000206\"\u0004\b\u0001\u0010Z*\u00028\u00002!\u0010 \u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(:\u0012\u0004\u0012\u00028\u00010\u0010H\u0086\b¢\u0006\u0004\bn\u0010o\u001a+\u0010r\u001a\u00020\u0003*\u00020\u00032\n\u0010p\u001a\u00060\u0000j\u0002`\u00012\n\u0010q\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\br\u0010s\"/\u0010v\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\t0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010u\"\u0018\u0010x\u001a\u00060\u0000j\u0002`\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010l\"\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020\f0y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{\"(\u0010\u0083\u0001\u001a\u00060\u0011j\u0002`}8\u0000X\u0081\u0004¢\u0006\u0015\n\u0004\b~\u0010\u007f\u0012\u0005\b\u0082\u0001\u0010,\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0019\u0010\u0086\u0001\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u001c\u0010\u0088\u0001\u001a\u00060\u0000j\u0002`\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010l\"\u0018\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u001e\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020>0\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001\":\u0010\u0096\u0001\u001a#\u0012\u001e\u0012\u001c\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00110\u0093\u0001\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0092\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001\",\u0010\u0098\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u00100\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0095\u0001\"\u0016\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001\"$\u0010\u009e\u0001\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0015\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u0012\u0004\bZ\u0010,\u001a\u0005\b\u009d\u0001\u0010\u000e\"\u001a\u0010¢\u0001\u001a\u00030\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001¨\u0006£\u0001"}, d2 = {"", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/u;", "invalid", "", "q0", "(JLandroidx/compose/runtime/snapshots/u;)I", "handle", "", "k0", "(I)V", "Landroidx/compose/runtime/snapshots/m;", "L", "()Landroidx/compose/runtime/snapshots/m;", "previousSnapshot", "Lkotlin/Function1;", "", "readObserver", "", "ownsPreviousSnapshot", "H", "(Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;Z)Landroidx/compose/runtime/snapshots/m;", "parentObserver", "mergeReadObserver", "S", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)Lkotlin/jvm/functions/Function1;", "writeObserver", "V", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "T", "Lkotlin/Function0;", "block", "n0", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroidx/compose/runtime/snapshots/c;", "globalSnapshot", "Lkotlin/ParameterName;", "name", "m0", "(Landroidx/compose/runtime/snapshots/c;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "E", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "F", "()V", "o0", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/m;", "snapshot", "u0", "(Landroidx/compose/runtime/snapshots/m;)V", "currentSnapshot", "candidateSnapshot", "s0", "(JJLandroidx/compose/runtime/snapshots/u;)Z", "Landroidx/compose/runtime/snapshots/e1;", "data", "t0", "(Landroidx/compose/runtime/snapshots/e1;JLandroidx/compose/runtime/snapshots/u;)Z", "r", "id", "h0", "(Landroidx/compose/runtime/snapshots/e1;JLandroidx/compose/runtime/snapshots/u;)Landroidx/compose/runtime/snapshots/e1;", "Landroidx/compose/runtime/snapshots/c1;", "state", "i0", "(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;)Landroidx/compose/runtime/snapshots/e1;", "j0", "(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;", "", "g0", "()Ljava/lang/Void;", "r0", "(Landroidx/compose/runtime/snapshots/c1;)Landroidx/compose/runtime/snapshots/e1;", "e0", "(Landroidx/compose/runtime/snapshots/c1;)Z", "predicate", "N", "(Landroidx/compose/runtime/snapshots/e1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/e1;", "G", "f0", "(Landroidx/compose/runtime/snapshots/c1;)V", "y0", "candidate", "d0", "(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;", "Y", "Z", "X", "a0", "(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/c1;)V", "R", "Lkotlin/ExtensionFunctionType;", "w0", "(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "x0", "(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "c0", "(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/c1;Landroidx/compose/runtime/snapshots/e1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "currentSnapshotId", "Landroidx/compose/runtime/snapshots/e;", "applyingSnapshot", "invalidSnapshots", "", "b0", "(JLandroidx/compose/runtime/snapshots/e;Landroidx/compose/runtime/snapshots/u;)Ljava/util/Map;", "l0", "K", "(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/e1;", "J", "(Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;", "v0", "(Landroidx/compose/runtime/snapshots/e1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "from", "until", "D", "(Landroidx/compose/runtime/snapshots/u;JJ)Landroidx/compose/runtime/snapshots/u;", "a", "Lkotlin/jvm/functions/Function1;", "emptyLambda", "b", "INVALID_SNAPSHOT", "Landroidx/compose/runtime/internal/w0;", "c", "Landroidx/compose/runtime/internal/w0;", "threadSnapshot", "Landroidx/compose/runtime/platform/SynchronizedObject;", "d", "Ljava/lang/Object;", "O", "()Ljava/lang/Object;", "P", "lock", "e", "Landroidx/compose/runtime/snapshots/u;", "openSnapshots", "f", "nextSnapshotId", "Landroidx/compose/runtime/snapshots/r;", "g", "Landroidx/compose/runtime/snapshots/r;", "pinningTable", "Landroidx/compose/runtime/snapshots/t0;", "h", "Landroidx/compose/runtime/snapshots/t0;", "extraStateObjects", "", "Lkotlin/Function2;", "", "i", "Ljava/util/List;", "applyObservers", "j", "globalWriteObservers", "k", "Landroidx/compose/runtime/snapshots/c;", "l", "Landroidx/compose/runtime/snapshots/m;", "Q", "snapshotInitializer", "Landroidx/compose/runtime/internal/c;", "m", "Landroidx/compose/runtime/internal/c;", "pendingApplyObserverCount", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n+ 4 ComposeToolingFlags.kt\nandroidx/compose/runtime/tooling/ComposeToolingFlagsKt\n+ 5 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n+ 6 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 7 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 8 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 9 SnapshotWeakSet.kt\nandroidx/compose/runtime/snapshots/SnapshotWeakSet\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2541:1\n1941#1:2542\n1941#1:2546\n1941#1:2561\n1941#1:2588\n1941#1:2592\n1941#1:2594\n2263#1,4:2600\n2267#1,4:2605\n1941#1:2638\n1941#1:2640\n1941#1:2642\n1941#1:2645\n1941#1:2647\n1941#1:2649\n1941#1:2676\n1941#1:2678\n1941#1:2682\n33#2:2543\n33#2:2544\n33#2:2547\n33#2:2562\n33#2:2589\n33#2:2593\n33#2:2595\n33#2:2639\n33#2:2641\n33#2:2643\n33#2:2646\n33#2:2648\n33#2:2650\n33#2:2677\n33#2:2679\n33#2:2683\n26#2,4:2684\n37#3:2545\n32#3:2590\n32#3:2591\n41#3:2596\n32#3:2597\n32#3:2598\n32#3:2599\n32#3:2604\n32#3:2609\n32#3:2680\n37#3:2681\n37#3:2688\n37#3:2689\n69#4,2:2548\n72#4,2:2559\n45#5,3:2550\n49#5:2558\n35#6,5:2553\n231#7,3:2563\n200#7,7:2566\n211#7,3:2574\n214#7,9:2578\n234#7:2587\n231#7,3:2651\n200#7,7:2654\n211#7,3:2662\n214#7,9:2666\n234#7:2675\n1399#8:2573\n1270#8:2577\n1399#8:2661\n1270#8:2665\n125#9,28:2610\n1#10:2644\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n*L\n717#1:2542\n2015#1:2546\n2037#1:2561\n2065#1:2588\n2125#1:2592\n2147#1:2594\n2247#1:2600,4\n2247#1:2605,4\n2299#1:2638\n2327#1:2640\n2337#1:2642\n2405#1:2645\n2416#1:2647\n2443#1:2649\n2503#1:2676\n2514#1:2678\n2050#1:2682\n717#1:2543\n1941#1:2544\n2015#1:2547\n2037#1:2562\n2065#1:2589\n2125#1:2593\n2147#1:2595\n2299#1:2639\n2327#1:2641\n2337#1:2643\n2405#1:2646\n2416#1:2648\n2443#1:2650\n2503#1:2677\n2514#1:2679\n2050#1:2683\n1934#1:2684,4\n1992#1:2545\n2089#1:2590\n2106#1:2591\n2172#1:2596\n2187#1:2597\n2226#1:2598\n2235#1:2599\n2247#1:2604\n2267#1:2609\n2535#1:2680\n2537#1:2681\n1952#1:2688\n1976#1:2689\n2029#1:2548,2\n2029#1:2559,2\n2029#1:2550,3\n2029#1:2558\n2030#1:2553,5\n2039#1:2563,3\n2039#1:2566,7\n2039#1:2574,3\n2039#1:2578,9\n2039#1:2587\n2470#1:2651,3\n2470#1:2654,7\n2470#1:2662,3\n2470#1:2666,9\n2470#1:2675\n2039#1:2573\n2039#1:2577\n2470#1:2661\n2470#1:2665\n2274#1:2610,28\n*E\n"})
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f31169b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static u f31172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f31173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final r f31174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final t0<c1> f31175h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static List<? extends Function2<? super Set<? extends Object>, ? super m, Unit>> f31176i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static List<? extends Function1<Object, Unit>> f31177j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final c f31178k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final m f31179l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static androidx.compose.runtime.internal.c f31180m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function1<u, Unit> f31168a = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.internal.w0<m> f31170c = new androidx.compose.runtime.internal.w0<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final Object f31171d = new Object();

    static {
        u.a aVar = u.f31321e;
        aVar.getClass();
        f31172e = u.f31323g;
        long j10 = 1;
        f31173f = j10 + j10;
        f31174g = new r();
        f31175h = new t0<>();
        EmptyList emptyList = EmptyList.f107855a;
        f31176i = emptyList;
        f31177j = emptyList;
        long j11 = f31173f;
        f31173f = j10 + j11;
        aVar.getClass();
        c cVar = new c(j11, u.f31323g);
        f31172e = f31172e.x(cVar.p());
        f31178k = cVar;
        f31179l = cVar;
        f31180m = new androidx.compose.runtime.internal.c(0);
    }

    @qd.l
    public static final u D(@qd.l u uVar, long j10, long j11) {
        while (Intrinsics.u(j10, j11) < 0) {
            uVar = uVar.x(j10);
            j10 += (long) 1;
        }
        return uVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> T E(Function1<? super u, ? extends T> function1) {
        s2<c1> s2VarJ;
        T t10;
        c cVar = f31178k;
        synchronized (f31171d) {
            try {
                s2VarJ = cVar.j();
                if (s2VarJ != null) {
                    f31180m.addAndGet(1);
                }
                t10 = (T) m0(cVar, function1);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (s2VarJ != null) {
            try {
                List<? extends Function2<? super Set<? extends Object>, ? super m, Unit>> list = f31176i;
                androidx.compose.runtime.collection.g gVar = new androidx.compose.runtime.collection.g(s2VarJ);
                if (androidx.compose.runtime.tooling.h.f31399b) {
                    androidx.compose.runtime.internal.d1.f30517a.getClass();
                    Trace.beginSection("Compose:applyObservers");
                    try {
                        int size = list.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            list.get(i10).invoke(gVar, cVar);
                        }
                        Unit unit = Unit.f107790a;
                        androidx.compose.runtime.internal.d1.f30517a.getClass();
                        Trace.endSection();
                    } finally {
                        androidx.compose.runtime.internal.d1.f30517a.getClass();
                        Trace.endSection();
                    }
                } else {
                    int size2 = list.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        list.get(i11).invoke(gVar, cVar);
                    }
                }
                f31180m.addAndGet(-1);
            } finally {
                f31180m.addAndGet(-1);
            }
        }
        synchronized (f31171d) {
            try {
                G();
                if (s2VarJ != null) {
                    Object[] objArr = s2VarJ.f6033b;
                    long[] jArr = s2VarJ.f6032a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i12 = 0;
                        while (true) {
                            long j10 = jArr[i12];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i13 = 8 - ((~(i12 - length)) >>> 31);
                                for (int i14 = 0; i14 < i13; i14++) {
                                    if ((255 & j10) < 128) {
                                        f0((c1) objArr[(i12 << 3) + i14]);
                                    }
                                    j10 >>= 8;
                                }
                                if (i13 != 8) {
                                    break;
                                }
                                if (i12 == length) {
                                    break;
                                }
                                i12++;
                            }
                        }
                    }
                    Unit unit2 = Unit.f107790a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F() {
        E(f31168a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G() {
        t0<c1> t0Var = f31175h;
        int iE = t0Var.e();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= iE) {
                break;
            }
            androidx.compose.runtime.internal.g1<c1> g1Var = t0Var.f()[i10];
            c1 c1Var = g1Var != null ? g1Var.get() : null;
            if (c1Var != null && e0(c1Var)) {
                if (i11 != i10) {
                    t0Var.f()[i11] = g1Var;
                    t0Var.d()[i11] = t0Var.d()[i10];
                }
                i11++;
            }
            i10++;
        }
        for (int i12 = i11; i12 < iE; i12++) {
            t0Var.f()[i12] = null;
            t0Var.d()[i12] = 0;
        }
        if (i11 != iE) {
            t0Var.j(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m H(m mVar, Function1<Object, Unit> function1, boolean z10) {
        boolean z11 = mVar instanceof e;
        if (z11 || mVar == null) {
            return new i1(z11 ? (e) mVar : null, function1, null, false, z10);
        }
        return new j1(mVar, function1, false, z10);
    }

    static /* synthetic */ m I(m mVar, Function1 function1, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return H(mVar, function1, z10);
    }

    @qd.l
    @PublishedApi
    public static final <T extends e1> T J(@qd.l T t10) {
        T t11;
        m.a aVar = m.f31262e;
        aVar.getClass();
        m mVarL = L();
        T t12 = (T) h0(t10, mVarL.p(), mVarL.i());
        if (t12 != null) {
            return t12;
        }
        synchronized (f31171d) {
            aVar.getClass();
            m mVarL2 = L();
            t11 = (T) h0(t10, mVarL2.p(), mVarL2.i());
        }
        if (t11 != null) {
            return t11;
        }
        g0();
        throw null;
    }

    @qd.l
    @PublishedApi
    public static final <T extends e1> T K(@qd.l T t10, @qd.l m mVar) {
        T t11;
        T t12 = (T) h0(t10, mVar.p(), mVar.i());
        if (t12 != null) {
            return t12;
        }
        synchronized (f31171d) {
            t11 = (T) h0(t10, mVar.p(), mVar.i());
        }
        if (t11 != null) {
            return t11;
        }
        g0();
        throw null;
    }

    @qd.l
    public static final m L() {
        m mVarA = f31170c.a();
        return mVarA == null ? f31178k : mVarA;
    }

    private static final Unit M(u uVar) {
        return Unit.f107790a;
    }

    private static final e1 N(e1 e1Var, Function1<? super e1, Boolean> function1) {
        e1 e1Var2 = e1Var;
        while (e1Var != null) {
            if (function1.invoke(e1Var).booleanValue()) {
                return e1Var;
            }
            if (Intrinsics.u(e1Var2.h(), e1Var.h()) < 0) {
                e1Var2 = e1Var;
            }
            e1Var = e1Var.g();
        }
        return e1Var2;
    }

    @qd.l
    public static final Object O() {
        return f31171d;
    }

    @PublishedApi
    public static /* synthetic */ void P() {
    }

    @qd.l
    public static final m Q() {
        return f31179l;
    }

    @PublishedApi
    public static /* synthetic */ void R() {
    }

    @qd.m
    public static final Function1<Object, Unit> S(@qd.m final Function1<Object, Unit> function1, @qd.m final Function1<Object, Unit> function12, boolean z10) {
        if (!z10) {
            function12 = null;
        }
        return (function1 == null || function12 == null || function1 == function12) ? function1 == null ? function12 : function1 : new Function1() { // from class: androidx.compose.runtime.snapshots.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a0.U(function1, function12, obj);
            }
        };
    }

    public static /* synthetic */ Function1 T(Function1 function1, Function1 function12, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return S(function1, function12, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(Function1 function1, Function1 function12, Object obj) {
        function1.invoke(obj);
        function12.invoke(obj);
        return Unit.f107790a;
    }

    @qd.m
    public static final Function1<Object, Unit> V(@qd.m final Function1<Object, Unit> function1, @qd.m final Function1<Object, Unit> function12) {
        return (function1 == null || function12 == null || function1 == function12) ? function1 == null ? function12 : function1 : new Function1() { // from class: androidx.compose.runtime.snapshots.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a0.W(function1, function12, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(Function1 function1, Function1 function12, Object obj) {
        function1.invoke(obj);
        function12.invoke(obj);
        return Unit.f107790a;
    }

    @qd.l
    public static final <T extends e1> T X(@qd.l T t10, @qd.l c1 c1Var) {
        T t11 = (T) r0(c1Var);
        if (t11 != null) {
            t11.j(Long.MAX_VALUE);
            return t11;
        }
        T t12 = (T) t10.f(Long.MAX_VALUE);
        t12.i(c1Var.M());
        c1Var.c(t12);
        return t12;
    }

    @qd.l
    public static final <T extends e1> T Y(@qd.l T t10, @qd.l c1 c1Var, @qd.l m mVar) {
        T t11;
        synchronized (f31171d) {
            t11 = (T) Z(t10, c1Var, mVar);
        }
        return t11;
    }

    private static final <T extends e1> T Z(T t10, c1 c1Var, m mVar) {
        T t11 = (T) X(t10, c1Var);
        t11.b(t10);
        t11.j(mVar.p());
        return t11;
    }

    public static Unit a(u uVar) {
        return Unit.f107790a;
    }

    @PublishedApi
    public static final void a0(@qd.l m mVar, @qd.l c1 c1Var) {
        mVar.F(mVar.q() + 1);
        Function1<Object, Unit> function1R = mVar.r();
        if (function1R != null) {
            function1R.invoke(c1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<e1, e1> b0(long j10, e eVar, u uVar) {
        long[] jArr;
        u uVar2;
        Object[] objArr;
        int i10;
        long[] jArr2;
        u uVar3;
        Object[] objArr2;
        int i11;
        int i12;
        s2<c1> s2VarJ = eVar.j();
        if (s2VarJ != null) {
            long jP = eVar.p();
            u uVarW = eVar.i().x(jP).w(eVar.S());
            Object[] objArr3 = s2VarJ.f6033b;
            long[] jArr3 = s2VarJ.f6032a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i13 = 0;
                HashMap map = null;
                while (true) {
                    long j11 = jArr3[i13];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8;
                        int i15 = 8 - ((~(i13 - length)) >>> 31);
                        int i16 = 0;
                        while (i16 < i15) {
                            if ((255 & j11) < 128) {
                                c1 c1Var = (c1) objArr3[(i13 << 3) + i16];
                                e1 e1VarM = c1Var.M();
                                jArr2 = jArr3;
                                i11 = i13;
                                i12 = i14;
                                e1 e1VarH0 = h0(e1VarM, j10, uVar);
                                if (e1VarH0 == null) {
                                    objArr2 = objArr3;
                                } else {
                                    objArr2 = objArr3;
                                    e1 e1VarH02 = h0(e1VarM, jP, uVarW);
                                    if (e1VarH02 != null && !e1VarH0.equals(e1VarH02)) {
                                        uVar3 = uVarW;
                                        e1 e1VarH03 = h0(e1VarM, jP, eVar.i());
                                        if (e1VarH03 == null) {
                                            g0();
                                            throw null;
                                        }
                                        e1 e1VarZ = c1Var.z(e1VarH02, e1VarH0, e1VarH03);
                                        if (e1VarZ == null) {
                                            return null;
                                        }
                                        if (map == null) {
                                            map = new HashMap();
                                        }
                                        map.put(e1VarH0, e1VarZ);
                                        map = map;
                                    }
                                }
                                uVar3 = uVarW;
                            } else {
                                jArr2 = jArr3;
                                uVar3 = uVarW;
                                objArr2 = objArr3;
                                i11 = i13;
                                i12 = i14;
                            }
                            j11 >>= i12;
                            i16++;
                            i13 = i11;
                            i14 = i12;
                            jArr3 = jArr2;
                            objArr3 = objArr2;
                            uVarW = uVar3;
                        }
                        jArr = jArr3;
                        uVar2 = uVarW;
                        objArr = objArr3;
                        i10 = i13;
                        if (i15 != i14) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        uVar2 = uVarW;
                        objArr = objArr3;
                        i10 = i13;
                    }
                    int i17 = i10;
                    if (i17 == length) {
                        return map;
                    }
                    i13 = i17 + 1;
                    jArr3 = jArr;
                    objArr3 = objArr;
                    uVarW = uVar2;
                }
            }
        }
        return null;
    }

    public static final <T extends e1, R> R c0(@qd.l T t10, @qd.l c1 c1Var, @qd.l T t11, @qd.l Function1<? super T, ? extends R> function1) {
        m mVarL;
        R rInvoke;
        synchronized (f31171d) {
            m.f31262e.getClass();
            mVarL = L();
            rInvoke = function1.invoke(d0(t10, c1Var, mVarL, t11));
        }
        a0(mVarL, c1Var);
        return rInvoke;
    }

    @qd.l
    public static final <T extends e1> T d0(@qd.l T t10, @qd.l c1 c1Var, @qd.l m mVar, @qd.l T t11) {
        T t12;
        if (mVar.n()) {
            mVar.y(c1Var);
        }
        long jP = mVar.p();
        if (t11.h() == jP) {
            return t11;
        }
        synchronized (f31171d) {
            t12 = (T) X(t10, c1Var);
        }
        t12.j(jP);
        if (t11.h() != 1) {
            mVar.y(c1Var);
        }
        return t12;
    }

    private static final boolean e0(c1 c1Var) {
        e1 e1Var;
        long jF = f31174g.f(f31173f);
        e1 e1Var2 = null;
        e1 e1VarM = null;
        int i10 = 0;
        for (e1 e1VarM2 = c1Var.M(); e1VarM2 != null; e1VarM2 = e1VarM2.g()) {
            long jH = e1VarM2.h();
            if (jH != f31169b) {
                if (Intrinsics.u(jH, jF) >= 0) {
                    i10++;
                } else if (e1Var2 == null) {
                    i10++;
                    e1Var2 = e1VarM2;
                } else {
                    if (Intrinsics.u(e1VarM2.h(), e1Var2.h()) < 0) {
                        e1Var = e1Var2;
                        e1Var2 = e1VarM2;
                    } else {
                        e1Var = e1VarM2;
                    }
                    if (e1VarM == null) {
                        e1VarM = c1Var.M();
                        e1 e1Var3 = e1VarM;
                        while (true) {
                            if (e1VarM == null) {
                                e1VarM = e1Var3;
                                break;
                            }
                            if (Intrinsics.u(e1VarM.h(), jF) >= 0) {
                                break;
                            }
                            if (Intrinsics.u(e1Var3.h(), e1VarM.h()) < 0) {
                                e1Var3 = e1VarM;
                            }
                            e1VarM = e1VarM.g();
                        }
                    }
                    e1Var2.j(f31169b);
                    e1Var2.b(e1VarM);
                    e1Var2 = e1Var;
                }
            }
        }
        return i10 > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(c1 c1Var) {
        if (e0(c1Var)) {
            f31175h.a(c1Var);
        }
    }

    private static final Void g0() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends e1> T h0(T t10, long j10, u uVar) {
        T t11 = null;
        while (t10 != null) {
            if (s0(j10, t10.h(), uVar) && (t11 == null || Intrinsics.u(t11.h(), t10.h()) < 0)) {
                t11 = t10;
            }
            t10 = (T) t10.g();
        }
        if (t11 != null) {
            return t11;
        }
        return null;
    }

    @qd.l
    public static final <T extends e1> T i0(@qd.l T t10, @qd.l c1 c1Var) {
        T t11;
        m.f31262e.getClass();
        m mVarL = L();
        Function1<Object, Unit> function1L = mVarL.l();
        if (function1L != null) {
            function1L.invoke(c1Var);
        }
        T t12 = (T) h0(t10, mVarL.p(), mVarL.i());
        if (t12 != null) {
            return t12;
        }
        synchronized (f31171d) {
            m mVarL2 = L();
            e1 e1VarM = c1Var.M();
            Intrinsics.n(e1VarM, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            t11 = (T) h0(e1VarM, mVarL2.p(), mVarL2.i());
            if (t11 == null) {
                g0();
                throw null;
            }
        }
        return t11;
    }

    @qd.l
    public static final <T extends e1> T j0(@qd.l T t10, @qd.l c1 c1Var, @qd.l m mVar) {
        T t11;
        Function1<Object, Unit> function1L = mVar.l();
        if (function1L != null) {
            function1L.invoke(c1Var);
        }
        T t12 = (T) h0(t10, mVar.p(), mVar.i());
        if (t12 != null) {
            return t12;
        }
        synchronized (f31171d) {
            m.f31262e.getClass();
            m mVarL = L();
            e1 e1VarM = c1Var.M();
            Intrinsics.n(e1VarM, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            t11 = (T) h0(e1VarM, mVarL.p(), mVarL.i());
            if (t11 == null) {
                g0();
                throw null;
            }
        }
        return t11;
    }

    public static final void k0(int i10) {
        f31174g.h(i10);
    }

    private static final Void l0() {
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T m0(c cVar, Function1<? super u, ? extends T> function1) {
        long jP = cVar.p();
        T tInvoke = function1.invoke(f31172e.n(jP));
        long j10 = f31173f;
        f31173f = ((long) 1) + j10;
        f31172e = f31172e.n(jP);
        cVar.E(j10);
        cVar.D(f31172e);
        cVar.F(0);
        cVar.d0(null);
        cVar.z();
        f31172e = f31172e.x(j10);
        return tInvoke;
    }

    @PublishedApi
    public static final <T> T n0(@qd.l Function0<? extends T> function0) {
        T tInvoke;
        synchronized (f31171d) {
            tInvoke = function0.invoke();
        }
        return tInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends m> T o0(final Function1<? super u, ? extends T> function1) {
        return (T) E(new Function1() { // from class: androidx.compose.runtime.snapshots.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a0.p0(function1, (u) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m p0(Function1 function1, u uVar) {
        m mVar = (m) function1.invoke(uVar);
        synchronized (f31171d) {
            f31172e = f31172e.x(mVar.p());
            Unit unit = Unit.f107790a;
        }
        return mVar;
    }

    public static final int q0(long j10, @qd.l u uVar) {
        int iA;
        long jT = uVar.t(j10);
        synchronized (f31171d) {
            iA = f31174g.a(jT);
        }
        return iA;
    }

    private static final e1 r0(c1 c1Var) {
        long jF = f31174g.f(f31173f) - ((long) 1);
        u.f31321e.getClass();
        u uVar = u.f31323g;
        e1 e1Var = null;
        for (e1 e1VarM = c1Var.M(); e1VarM != null; e1VarM = e1VarM.g()) {
            if (e1VarM.h() != f31169b) {
                if (s0(jF, e1VarM.h(), uVar)) {
                    if (e1Var == null) {
                        e1Var = e1VarM;
                    } else if (Intrinsics.u(e1VarM.h(), e1Var.h()) >= 0) {
                        return e1Var;
                    }
                }
            }
            return e1VarM;
        }
        return null;
    }

    private static final boolean s0(long j10, long j11, u uVar) {
        return (j11 == f31169b || Intrinsics.u(j11, j10) > 0 || uVar.s(j11)) ? false : true;
    }

    public static final /* synthetic */ Void t() {
        g0();
        throw null;
    }

    private static final boolean t0(e1 e1Var, long j10, u uVar) {
        return s0(j10, e1Var.h(), uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(m mVar) {
        long jF;
        if (f31172e.s(mVar.p())) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Snapshot is not open: snapshotId=");
        sb2.append(mVar.p());
        sb2.append(", disposed=");
        sb2.append(mVar.f());
        sb2.append(", applied=");
        e eVar = mVar instanceof e ? (e) mVar : null;
        sb2.append(eVar != null ? Boolean.valueOf(eVar.Q()) : "read-only");
        sb2.append(", lowestPin=");
        synchronized (f31171d) {
            jF = f31174g.f(-1L);
        }
        sb2.append(jF);
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static final /* synthetic */ Void v() {
        l0();
        throw null;
    }

    public static final <T extends e1, R> R v0(@qd.l T t10, @qd.l Function1<? super T, ? extends R> function1) {
        return function1.invoke(J(t10));
    }

    public static final <T extends e1, R> R w0(@qd.l T t10, @qd.l c1 c1Var, @qd.l m mVar, @qd.l Function1<? super T, ? extends R> function1) {
        R rInvoke;
        synchronized (f31171d) {
            rInvoke = function1.invoke(y0(t10, c1Var, mVar));
        }
        a0(mVar, c1Var);
        return rInvoke;
    }

    public static final <T extends e1, R> R x0(@qd.l T t10, @qd.l c1 c1Var, @qd.l Function1<? super T, ? extends R> function1) {
        m mVarL;
        R rInvoke;
        synchronized (f31171d) {
            m.f31262e.getClass();
            mVarL = L();
            rInvoke = function1.invoke(y0(t10, c1Var, mVarL));
        }
        a0(mVarL, c1Var);
        return rInvoke;
    }

    @qd.l
    @PublishedApi
    public static final <T extends e1> T y0(@qd.l T t10, @qd.l c1 c1Var, @qd.l m mVar) {
        T t11;
        if (mVar.n()) {
            mVar.y(c1Var);
        }
        long jP = mVar.p();
        T t12 = (T) h0(t10, jP, mVar.i());
        if (t12 == null) {
            g0();
            throw null;
        }
        if (t12.h() == mVar.p()) {
            return t12;
        }
        synchronized (f31171d) {
            t11 = (T) h0(c1Var.M(), jP, mVar.i());
            if (t11 == null) {
                g0();
                throw null;
            }
            if (t11.h() != jP) {
                t11 = (T) Z(t11, c1Var, mVar);
            }
        }
        if (t12.h() != 1) {
            mVar.y(c1Var);
        }
        return t11;
    }
}