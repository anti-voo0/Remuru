package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.z5;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TrieNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\"\b\u0001\u0018\u0000 \u0011*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0003\u0088\u0001oB1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB)\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007¢\u0006\u0004\b\u000b\u0010\rJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00028\u00012\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J3\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 J+\u0010!\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00028\u0001H\u0002¢\u0006\u0004\b!\u0010\"J?\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00028\u00012\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\b%\u0010&J?\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0002¢\u0006\u0004\b)\u0010*J?\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010'\u001a\u00020\u00042\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010,J-\u0010-\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010.J5\u0010/\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u00100JQ\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00028\u00002\u0006\u00103\u001a\u00028\u00012\u0006\u00104\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b5\u00106JK\u00107\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00028\u00002\u0006\u00103\u001a\u00028\u00012\u0006\u00104\u001a\u00020\u0004H\u0002¢\u0006\u0004\b7\u00108JS\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00028\u00002\u0006\u00103\u001a\u00028\u00012\u0006\u00104\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b9\u0010:J]\u0010A\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010;\u001a\u00020\u00042\u0006\u0010<\u001a\u00028\u00002\u0006\u0010=\u001a\u00028\u00012\u0006\u0010>\u001a\u00020\u00042\u0006\u0010?\u001a\u00028\u00002\u0006\u0010@\u001a\u00028\u00012\u0006\u00104\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bA\u0010BJ-\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0002\u0010.JA\u0010C\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\bC\u0010DJ%\u0010F\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010E\u001a\u00020\u0004H\u0002¢\u0006\u0004\bF\u0010GJ9\u0010H\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010E\u001a\u00020\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\bJ\u0010KJ\u0019\u0010E\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\bE\u0010LJ-\u0010M\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0001H\u0002¢\u0006\u0004\bM\u0010NJ?\u0010O\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\bO\u0010PJ%\u0010Q\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00028\u0000H\u0002¢\u0006\u0004\bQ\u0010RJ9\u0010S\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00028\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\bS\u0010TJ-\u0010U\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0001H\u0002¢\u0006\u0004\bU\u0010VJA\u0010W\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\bW\u0010PJ?\u0010[\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010Z\u001a\u00020Y2\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b[\u0010\\J[\u0010]\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020Y2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u0004H\u0002¢\u0006\u0004\b_\u0010`J#\u0010a\u001a\u00020\u00132\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0002¢\u0006\u0004\ba\u0010bJW\u0010d\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\bd\u0010eJ_\u0010f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\bf\u0010gJ£\u0001\u0010o\u001a\u00020m2\u0081\u0001\u0010n\u001a}\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000¢\u0006\f\bi\u0012\b\bj\u0012\u0004\b\b(k\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bi\u0012\b\bj\u0012\u0004\b\b(4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bi\u0012\b\bj\u0012\u0004\b\b(l\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bi\u0012\b\bj\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bi\u0012\b\bj\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020m0h2\u0006\u0010l\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0004H\u0002¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\u0004H\u0000¢\u0006\u0004\bq\u0010`J\u0017\u0010r\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H\u0000¢\u0006\u0004\br\u0010\u0015J\u0017\u0010s\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0000¢\u0006\u0004\bs\u0010tJ\u0017\u0010u\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0000¢\u0006\u0004\bu\u0010tJ#\u0010v\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010'\u001a\u00020\u0004H\u0000¢\u0006\u0004\bv\u0010GJ%\u0010x\u001a\u00020\u00132\u0006\u0010w\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u00104\u001a\u00020\u0004¢\u0006\u0004\bx\u0010yJ'\u0010z\u001a\u0004\u0018\u00018\u00012\u0006\u0010w\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u00104\u001a\u00020\u0004¢\u0006\u0004\bz\u0010{JQ\u0010|\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u00104\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020Y2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#¢\u0006\u0004\b|\u0010}J;\u0010~\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e2\u0006\u0010w\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0006\u00104\u001a\u00020\u0004¢\u0006\u0004\b~\u0010\u007fJP\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010w\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0006\u00104\u001a\u00020\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J6\u0010\u0082\u0001\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010w\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u00104\u001a\u00020\u0004¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001JJ\u0010\u0084\u0001\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010w\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u00104\u001a\u00020\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J>\u0010\u0086\u0001\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010w\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0006\u00104\u001a\u00020\u0004¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001JP\u0010\u0001\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010w\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u00012\u0006\u00104\u001a\u00020\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#¢\u0006\u0005\b\u0001\u0010\u0081\u0001J\u0096\u0001\u0010\u0088\u0001\u001a\u00020m2\u0081\u0001\u0010n\u001a}\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000¢\u0006\f\bi\u0012\b\bj\u0012\u0004\b\b(k\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bi\u0012\b\bj\u0012\u0004\b\b(4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bi\u0012\b\bj\u0012\u0004\b\b(l\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bi\u0012\b\bj\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bi\u0012\b\bj\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020m0hH\u0000¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010]R\u0017\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010]R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R7\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00078\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0005\b\u000f\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u008f\u0001"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "K", "V", "", "", "dataMap", "nodeMap", "", "buffer", "Li0/f;", "ownedBy", "<init>", "(II[Ljava/lang/Object;Li0/f;)V", "(II[Ljava/lang/Object;)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u$b;", "d", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u$b;", "e", "positionMask", "", "u", "(I)Z", "keyIndex", "w", "(I)Ljava/lang/Object;", "a0", "key", "value", "v", "(ILjava/lang/Object;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "owner", "E", "(ILjava/lang/Object;Ljava/lang/Object;Li0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "Z", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;", "mutator", "P", "(ILjava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "nodeIndex", "newNode", "Y", "(IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "O", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;Li0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "W", "(II)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "M", "(IILi0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "newKeyHash", "newKey", "newValue", "shift", "f", "(IIILjava/lang/Object;Ljava/lang/Object;ILi0/f;)[Ljava/lang/Object;", "y", "(IIILjava/lang/Object;Ljava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "F", "(IIILjava/lang/Object;Ljava/lang/Object;ILi0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "keyHash1", "key1", "value1", "keyHash2", "key2", "value2", "x", "(ILjava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;ILi0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "L", "(IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "i", "m", "(I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "D", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "h", "(Ljava/lang/Object;)Z", "(Ljava/lang/Object;)Ljava/lang/Object;", "j", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u$b;", "z", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "k", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "B", "(Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "C", "otherNode", "Li0/b;", "intersectionCounter", "A", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;Li0/b;Li0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "I", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;IILi0/b;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "g", "()I", "o", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;)Z", "targetNode", "X", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;II)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "N", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;IILi0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "node", "hash", "", "visitor", "a", "(Lkotlin/jvm/functions/Function5;II)V", "p", "t", "q", "(I)I", "R", "Q", "keyHash", "n", "(ILjava/lang/Object;I)Z", "r", "(ILjava/lang/Object;I)Ljava/lang/Object;", "H", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;ILi0/b;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "S", "(ILjava/lang/Object;Ljava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u$b;", "G", "(ILjava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "T", "(ILjava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "J", "(ILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "U", "(ILjava/lang/Object;Ljava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "b", "(Lkotlin/jvm/functions/Function5;)V", "c", "Li0/f;", "[Ljava/lang/Object;", "s", "()[Ljava/lang/Object;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTrieNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode\n+ 2 ForEachOneBit.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/ForEachOneBitKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 4 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,899:1\n10#2,9:900\n10#2,9:913\n10#2,9:922\n58#3,4:909\n84#4:931\n1#5:932\n*S KotlinDebug\n*F\n+ 1 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode\n*L\n630#1:900,9\n648#1:913,9\n652#1:922,9\n640#1:909,4\n700#1:931\n700#1:932\n*E\n"})
public final class u<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f30303f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final i0.f f30307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private Object[] f30308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f30302e = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final u f30304g = new u(0, 0, new Object[0], null);

    /* JADX INFO: compiled from: TrieNode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u$a;", "", "<init>", "()V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "", "EMPTY", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "a", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final u a() {
            return u.f30304g;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: TrieNode.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJH\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002*\u0010\u000b\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00040\nH\u0086\b¢\u0006\u0004\b\f\u0010\rR.\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u$b;", "K", "V", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "node", "", "sizeDelta", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;I)V", "Lkotlin/Function1;", "operation", "c", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u$b;", "a", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "d", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;)V", "b", "I", "()I", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nTrieNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,899:1\n1#2:900\n*E\n"})
    public static final class b<K, V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f30309c = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private u<K, V> f30310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f30311b;

        public b(@qd.l u<K, V> uVar, int i10) {
            this.f30310a = uVar;
            this.f30311b = i10;
        }

        @qd.l
        public final u<K, V> a() {
            return this.f30310a;
        }

        public final int b() {
            return this.f30311b;
        }

        @qd.l
        public final b<K, V> c(@qd.l Function1<? super u<K, V>, u<K, V>> function1) {
            this.f30310a = function1.invoke(this.f30310a);
            return this;
        }

        public final void d(@qd.l u<K, V> uVar) {
            this.f30310a = uVar;
        }
    }

    public u(int i10, int i11, @qd.l Object[] objArr, @qd.m i0.f fVar) {
        this.f30305a = i10;
        this.f30306b = i11;
        this.f30307c = fVar;
        this.f30308d = objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final u<K, V> A(u<K, V> uVar, i0.b bVar, i0.f fVar) {
        int i10 = uVar.f30306b;
        Object[] objArr = this.f30308d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + uVar.f30308d.length);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        int length = this.f30308d.length;
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, uVar.f30308d.length), 2);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            while (true) {
                if (h(uVar.f30308d[iJ])) {
                    bVar.f(bVar.d() + 1);
                } else {
                    Object[] objArr2 = uVar.f30308d;
                    objArrCopyOf[length] = objArr2[iJ];
                    objArrCopyOf[length + 1] = objArr2[iJ + 1];
                    length += 2;
                }
                if (iJ == iL) {
                    break;
                }
                iJ += iM;
            }
        }
        if (length == this.f30308d.length) {
            return this;
        }
        if (length == uVar.f30308d.length) {
            return uVar;
        }
        if (length == objArrCopyOf.length) {
            return new u<>(0, 0, objArrCopyOf, fVar);
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
        Intrinsics.o(objArrCopyOf2, "copyOf(...)");
        return new u<>(0, 0, objArrCopyOf2, fVar);
    }

    private final u<K, V> B(K k10, f<K, V> fVar) {
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, this.f30308d.length), 2);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            while (!Intrinsics.g(k10, this.f30308d[iJ])) {
                if (iJ != iL) {
                    iJ += iM;
                }
            }
            return D(iJ, fVar);
        }
        return this;
    }

    private final u<K, V> C(K k10, V v10, f<K, V> fVar) {
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, this.f30308d.length), 2);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            while (true) {
                if (!Intrinsics.g(k10, this.f30308d[iJ]) || !Intrinsics.g(v10, a0(iJ))) {
                    if (iJ == iL) {
                        break;
                    }
                    iJ += iM;
                } else {
                    return D(iJ, fVar);
                }
            }
        }
        return this;
    }

    private final u<K, V> D(int i10, f<K, V> fVar) {
        fVar.p(fVar.c() - 1);
        fVar.n(a0(i10));
        if (this.f30308d.length == 2) {
            return null;
        }
        if (this.f30307c != fVar.j()) {
            return new u<>(0, 0, y.h(this.f30308d, i10), fVar.j());
        }
        this.f30308d = y.h(this.f30308d, i10);
        return this;
    }

    private final u<K, V> E(int i10, K k10, V v10, i0.f fVar) {
        int iQ = q(i10);
        if (this.f30307c != fVar) {
            return new u<>(i10 | this.f30305a, this.f30306b, y.g(this.f30308d, iQ, k10, v10), fVar);
        }
        this.f30308d = y.g(this.f30308d, iQ, k10, v10);
        this.f30305a = i10 | this.f30305a;
        return this;
    }

    private final u<K, V> F(int i10, int i11, int i12, K k10, V v10, int i13, i0.f fVar) {
        if (this.f30307c != fVar) {
            return new u<>(this.f30305a ^ i11, i11 | this.f30306b, f(i10, i11, i12, k10, v10, i13, fVar), fVar);
        }
        this.f30308d = f(i10, i11, i12, k10, v10, i13, fVar);
        this.f30305a ^= i11;
        this.f30306b |= i11;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final u<K, V> I(u<K, V> uVar, int i10, int i11, i0.b bVar, f<K, V> fVar) {
        if (u(i10)) {
            u<K, V> uVar2 = (u<K, V>) Q(R(i10));
            if (uVar.u(i10)) {
                return uVar2.H(uVar.Q(uVar.R(i10)), i11 + 5, bVar, fVar);
            }
            if (!uVar.t(i10)) {
                return uVar2;
            }
            int iQ = uVar.q(i10);
            Object obj = uVar.f30308d[iQ];
            V vA0 = uVar.a0(iQ);
            int iC = fVar.c();
            u<K, V> uVarG = uVar2.G(obj != null ? obj.hashCode() : 0, obj, vA0, i11 + 5, fVar);
            if (fVar.c() == iC) {
                bVar.f(bVar.d() + 1);
            }
            return uVarG;
        }
        if (!uVar.u(i10)) {
            int iQ2 = q(i10);
            Object obj2 = this.f30308d[iQ2];
            Object objA0 = a0(iQ2);
            int iQ3 = uVar.q(i10);
            Object obj3 = uVar.f30308d[iQ3];
            return x(obj2 != null ? obj2.hashCode() : 0, obj2, objA0, obj3 != null ? obj3.hashCode() : 0, obj3, uVar.a0(iQ3), i11 + 5, fVar.j());
        }
        u<K, V> uVarQ = uVar.Q(uVar.R(i10));
        if (!t(i10)) {
            return uVarQ;
        }
        int iQ4 = q(i10);
        Object obj4 = this.f30308d[iQ4];
        int i12 = i11 + 5;
        if (!uVarQ.n(obj4 != null ? obj4.hashCode() : 0, obj4, i12)) {
            return uVarQ.G(obj4 != null ? obj4.hashCode() : 0, obj4, a0(iQ4), i12, fVar);
        }
        bVar.f(bVar.d() + 1);
        return uVarQ;
    }

    private final u<K, V> L(int i10, int i11, f<K, V> fVar) {
        fVar.p(fVar.c() - 1);
        fVar.n(a0(i10));
        if (this.f30308d.length == 2) {
            return null;
        }
        if (this.f30307c != fVar.j()) {
            return new u<>(i11 ^ this.f30305a, this.f30306b, y.h(this.f30308d, i10), fVar.j());
        }
        this.f30308d = y.h(this.f30308d, i10);
        this.f30305a ^= i11;
        return this;
    }

    private final u<K, V> M(int i10, int i11, i0.f fVar) {
        Object[] objArr = this.f30308d;
        if (objArr.length == 1) {
            return null;
        }
        if (this.f30307c != fVar) {
            return new u<>(this.f30305a, i11 ^ this.f30306b, y.i(objArr, i10), fVar);
        }
        this.f30308d = y.i(objArr, i10);
        this.f30306b ^= i11;
        return this;
    }

    private final u<K, V> N(u<K, V> uVar, u<K, V> uVar2, int i10, int i11, i0.f fVar) {
        return uVar2 == null ? M(i10, i11, fVar) : (this.f30307c == fVar || uVar != uVar2) ? O(i10, uVar2, fVar) : this;
    }

    private final u<K, V> O(int i10, u<K, V> uVar, i0.f fVar) {
        Object[] objArr = this.f30308d;
        if (objArr.length == 1 && uVar.f30308d.length == 2 && uVar.f30306b == 0) {
            uVar.f30305a = this.f30306b;
            return uVar;
        }
        if (this.f30307c == fVar) {
            objArr[i10] = uVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = uVar;
        return new u<>(this.f30305a, this.f30306b, objArrCopyOf, fVar);
    }

    private final u<K, V> P(int i10, V v10, f<K, V> fVar) {
        if (this.f30307c == fVar.j()) {
            this.f30308d[i10 + 1] = v10;
            return this;
        }
        fVar.l(fVar.g() + 1);
        Object[] objArr = this.f30308d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10 + 1] = v10;
        return new u<>(this.f30305a, this.f30306b, objArrCopyOf, fVar.j());
    }

    private final u<K, V> V(int i10, int i11) {
        Object[] objArr = this.f30308d;
        if (objArr.length == 2) {
            return null;
        }
        return new u<>(i11 ^ this.f30305a, this.f30306b, y.h(objArr, i10), null);
    }

    private final u<K, V> W(int i10, int i11) {
        Object[] objArr = this.f30308d;
        if (objArr.length == 1) {
            return null;
        }
        return new u<>(this.f30305a, i11 ^ this.f30306b, y.i(objArr, i10), null);
    }

    private final u<K, V> X(u<K, V> uVar, u<K, V> uVar2, int i10, int i11) {
        return uVar2 == null ? W(i10, i11) : uVar != uVar2 ? Y(i10, i11, uVar2) : this;
    }

    private final u<K, V> Y(int i10, int i11, u<K, V> uVar) {
        Object[] objArr = uVar.f30308d;
        if (objArr.length != 2 || uVar.f30306b != 0) {
            Object[] objArr2 = this.f30308d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[i10] = uVar;
            return new u<>(this.f30305a, this.f30306b, objArrCopyOf, null);
        }
        if (this.f30308d.length == 1) {
            uVar.f30305a = this.f30306b;
            return uVar;
        }
        return new u<>(this.f30305a ^ i11, i11 ^ this.f30306b, y.k(this.f30308d, i10, q(i11), objArr[0], objArr[1]), null);
    }

    private final u<K, V> Z(int i10, V v10) {
        Object[] objArr = this.f30308d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10 + 1] = v10;
        return new u<>(this.f30305a, this.f30306b, objArrCopyOf, null);
    }

    private final void a(Function5<? super u<K, V>, ? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function5, int i10, int i11) {
        function5.v(this, Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(this.f30305a), Integer.valueOf(this.f30306b));
        int i12 = this.f30306b;
        while (i12 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i12);
            Q(R(iLowestOneBit)).a(function5, (Integer.numberOfTrailingZeros(iLowestOneBit) << i11) + i10, i11 + 5);
            i12 -= iLowestOneBit;
        }
    }

    private final V a0(int i10) {
        return (V) this.f30308d[i10 + 1];
    }

    private final b<K, V> d() {
        return new b<>(this, 1);
    }

    private final b<K, V> e() {
        return new b<>(this, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object[] f(int i10, int i11, int i12, K k10, V v10, int i13, i0.f fVar) {
        Object obj = this.f30308d[i10];
        return y.j(this.f30308d, i10, R(i11) + 1, x(obj != null ? obj.hashCode() : 0, obj, a0(i10), i12, k10, v10, i13 + 5, fVar));
    }

    private final int g() {
        if (this.f30306b == 0) {
            return this.f30308d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f30305a);
        int length = this.f30308d.length;
        for (int i10 = iBitCount * 2; i10 < length; i10++) {
            iBitCount += Q(i10).g();
        }
        return iBitCount;
    }

    private final boolean h(K k10) {
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, this.f30308d.length), 2);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            while (!Intrinsics.g(k10, this.f30308d[iJ])) {
                if (iJ != iL) {
                    iJ += iM;
                }
            }
            return true;
        }
        return false;
    }

    private final V i(K k10) {
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, this.f30308d.length), 2);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM <= 0 || iJ > iL) && (iM >= 0 || iL > iJ)) {
            return null;
        }
        while (!Intrinsics.g(k10, this.f30308d[iJ])) {
            if (iJ == iL) {
                return null;
            }
            iJ += iM;
        }
        return a0(iJ);
    }

    private final b<K, V> j(K k10, V v10) {
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, this.f30308d.length), 2);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            while (!Intrinsics.g(k10, this.f30308d[iJ])) {
                if (iJ != iL) {
                    iJ += iM;
                }
            }
            if (v10 == a0(iJ)) {
                return null;
            }
            Object[] objArr = this.f30308d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[iJ + 1] = v10;
            return new u(0, 0, objArrCopyOf, null).e();
        }
        return new u(0, 0, y.g(this.f30308d, 0, k10, v10), null).d();
    }

    private final u<K, V> k(K k10) {
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, this.f30308d.length), 2);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            while (!Intrinsics.g(k10, this.f30308d[iJ])) {
                if (iJ != iL) {
                    iJ += iM;
                }
            }
            return m(iJ);
        }
        return this;
    }

    private final u<K, V> l(K k10, V v10) {
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, this.f30308d.length), 2);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            while (true) {
                if (!Intrinsics.g(k10, this.f30308d[iJ]) || !Intrinsics.g(v10, a0(iJ))) {
                    if (iJ == iL) {
                        break;
                    }
                    iJ += iM;
                } else {
                    return m(iJ);
                }
            }
        }
        return this;
    }

    private final u<K, V> m(int i10) {
        Object[] objArr = this.f30308d;
        if (objArr.length == 2) {
            return null;
        }
        return new u<>(0, 0, y.h(objArr, i10), null);
    }

    private final boolean o(u<K, V> uVar) {
        if (this == uVar) {
            return true;
        }
        if (this.f30306b != uVar.f30306b || this.f30305a != uVar.f30305a) {
            return false;
        }
        int length = this.f30308d.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f30308d[i10] != uVar.f30308d[i10]) {
                return false;
            }
        }
        return true;
    }

    private final boolean u(int i10) {
        return (i10 & this.f30306b) != 0;
    }

    private final u<K, V> v(int i10, K k10, V v10) {
        return new u<>(i10 | this.f30305a, this.f30306b, y.g(this.f30308d, q(i10), k10, v10), null);
    }

    private final K w(int i10) {
        return (K) this.f30308d[i10];
    }

    private final u<K, V> x(int i10, K k10, V v10, int i11, K k11, V v11, int i12, i0.f fVar) {
        if (i12 > 30) {
            return new u<>(0, 0, new Object[]{k10, v10, k11, v11}, fVar);
        }
        int iF = y.f(i10, i12);
        int iF2 = y.f(i11, i12);
        if (iF != iF2) {
            return new u<>((1 << iF) | (1 << iF2), 0, iF < iF2 ? new Object[]{k10, v10, k11, v11} : new Object[]{k11, v11, k10, v10}, fVar);
        }
        return new u<>(0, 1 << iF, new Object[]{x(i10, k10, v10, i11, k11, v11, i12 + 5, fVar)}, fVar);
    }

    private final u<K, V> y(int i10, int i11, int i12, K k10, V v10, int i13) {
        return new u<>(this.f30305a ^ i11, this.f30306b | i11, f(i10, i11, i12, k10, v10, i13, null), null);
    }

    private final u<K, V> z(K k10, V v10, f<K, V> fVar) {
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, this.f30308d.length), 2);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            while (!Intrinsics.g(k10, this.f30308d[iJ])) {
                if (iJ != iL) {
                    iJ += iM;
                }
            }
            fVar.n(a0(iJ));
            if (this.f30307c == fVar.j()) {
                this.f30308d[iJ + 1] = v10;
                return this;
            }
            fVar.l(fVar.g() + 1);
            Object[] objArr = this.f30308d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            objArrCopyOf[iJ + 1] = v10;
            return new u<>(0, 0, objArrCopyOf, fVar.j());
        }
        fVar.p(fVar.c() + 1);
        return new u<>(0, 0, y.g(this.f30308d, 0, k10, v10), fVar.j());
    }

    @qd.l
    public final u<K, V> G(int i10, K k10, V v10, int i11, @qd.l f<K, V> fVar) {
        f<K, V> fVar2;
        u<K, V> uVarG;
        int iF = 1 << y.f(i10, i11);
        if (t(iF)) {
            int iQ = q(iF);
            if (Intrinsics.g(k10, this.f30308d[iQ])) {
                fVar.n(a0(iQ));
                return a0(iQ) == v10 ? this : P(iQ, v10, fVar);
            }
            fVar.p(fVar.c() + 1);
            return F(iQ, iF, i10, k10, v10, i11, fVar.j());
        }
        if (!u(iF)) {
            fVar.p(fVar.c() + 1);
            return E(iF, k10, v10, fVar.j());
        }
        int iR = R(iF);
        u<K, V> uVarQ = Q(iR);
        if (i11 == 30) {
            uVarG = uVarQ.z(k10, v10, fVar);
            fVar2 = fVar;
        } else {
            fVar2 = fVar;
            uVarG = uVarQ.G(i10, k10, v10, i11 + 5, fVar2);
        }
        return uVarQ == uVarG ? this : O(iR, uVarG, fVar2.j());
    }

    @qd.l
    public final u<K, V> H(@qd.l u<K, V> uVar, int i10, @qd.l i0.b bVar, @qd.l f<K, V> fVar) {
        if (this == uVar) {
            bVar.e(g());
            return this;
        }
        int i11 = i10;
        if (i11 > 30) {
            return A(uVar, bVar, fVar.j());
        }
        int i12 = this.f30306b | uVar.f30306b;
        int i13 = this.f30305a;
        int i14 = uVar.f30305a;
        int i15 = (i13 ^ i14) & (~i12);
        int i16 = i13 & i14;
        int i17 = i15;
        while (i16 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i16);
            if (Intrinsics.g(this.f30308d[q(iLowestOneBit)], uVar.f30308d[uVar.q(iLowestOneBit)])) {
                i17 |= iLowestOneBit;
            } else {
                i12 |= iLowestOneBit;
            }
            i16 ^= iLowestOneBit;
        }
        if ((i12 & i17) != 0) {
            z5.e("Check failed.");
        }
        u<K, V> uVar2 = (Intrinsics.g(this.f30307c, fVar.j()) && this.f30305a == i17 && this.f30306b == i12) ? this : new u<>(i17, i12, new Object[Integer.bitCount(i12) + (Integer.bitCount(i17) * 2)], null);
        int i18 = 0;
        int i19 = i12;
        int i20 = 0;
        while (i19 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i19);
            uVar2.f30308d[(r11.length - 1) - i20] = I(uVar, iLowestOneBit2, i11, bVar, fVar);
            i20++;
            i19 ^= iLowestOneBit2;
            i11 = i10;
        }
        while (i17 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i17);
            int i21 = i18 * 2;
            if (uVar.t(iLowestOneBit3)) {
                int iQ = uVar.q(iLowestOneBit3);
                Object[] objArr = uVar2.f30308d;
                objArr[i21] = uVar.f30308d[iQ];
                objArr[i21 + 1] = uVar.a0(iQ);
                if (t(iLowestOneBit3)) {
                    bVar.f(bVar.d() + 1);
                }
            } else {
                int iQ2 = q(iLowestOneBit3);
                Object[] objArr2 = uVar2.f30308d;
                objArr2[i21] = this.f30308d[iQ2];
                objArr2[i21 + 1] = a0(iQ2);
            }
            i18++;
            i17 ^= iLowestOneBit3;
        }
        return o(uVar2) ? this : uVar.o(uVar2) ? uVar : uVar2;
    }

    @qd.m
    public final u<K, V> J(int i10, K k10, int i11, @qd.l f<K, V> fVar) {
        int iF = 1 << y.f(i10, i11);
        if (t(iF)) {
            int iQ = q(iF);
            if (Intrinsics.g(k10, this.f30308d[iQ])) {
                return L(iQ, iF, fVar);
            }
        } else if (u(iF)) {
            int iR = R(iF);
            u<K, V> uVarQ = Q(iR);
            return N(uVarQ, i11 == 30 ? uVarQ.B(k10, fVar) : uVarQ.J(i10, k10, i11 + 5, fVar), iR, iF, fVar.j());
        }
        return this;
    }

    @qd.m
    public final u<K, V> K(int i10, K k10, V v10, int i11, @qd.l f<K, V> fVar) {
        int iF = 1 << y.f(i10, i11);
        if (t(iF)) {
            int iQ = q(iF);
            if (Intrinsics.g(k10, this.f30308d[iQ]) && Intrinsics.g(v10, a0(iQ))) {
                return L(iQ, iF, fVar);
            }
        } else if (u(iF)) {
            int iR = R(iF);
            u<K, V> uVarQ = Q(iR);
            return N(uVarQ, i11 == 30 ? uVarQ.C(k10, v10, fVar) : uVarQ.K(i10, k10, v10, i11 + 5, fVar), iR, iF, fVar.j());
        }
        return this;
    }

    @qd.l
    public final u<K, V> Q(int i10) {
        Object obj = this.f30308d[i10];
        Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (u) obj;
    }

    public final int R(int i10) {
        return (this.f30308d.length - 1) - Integer.bitCount((i10 - 1) & this.f30306b);
    }

    @qd.m
    public final b<K, V> S(int i10, K k10, V v10, int i11) {
        b<K, V> bVarS;
        int iF = 1 << y.f(i10, i11);
        if (t(iF)) {
            int iQ = q(iF);
            if (!Intrinsics.g(k10, this.f30308d[iQ])) {
                return y(iQ, iF, i10, k10, v10, i11).d();
            }
            if (a0(iQ) == v10) {
                return null;
            }
            return Z(iQ, v10).e();
        }
        if (!u(iF)) {
            return v(iF, k10, v10).d();
        }
        int iR = R(iF);
        u<K, V> uVarQ = Q(iR);
        if (i11 == 30) {
            bVarS = uVarQ.j(k10, v10);
            if (bVarS == null) {
                return null;
            }
        } else {
            bVarS = uVarQ.S(i10, k10, v10, i11 + 5);
            if (bVarS == null) {
                return null;
            }
        }
        bVarS.d(Y(iR, iF, bVarS.a()));
        return bVarS;
    }

    @qd.m
    public final u<K, V> T(int i10, K k10, int i11) {
        int iF = 1 << y.f(i10, i11);
        if (t(iF)) {
            int iQ = q(iF);
            if (Intrinsics.g(k10, this.f30308d[iQ])) {
                return V(iQ, iF);
            }
        } else if (u(iF)) {
            int iR = R(iF);
            u<K, V> uVarQ = Q(iR);
            return X(uVarQ, i11 == 30 ? uVarQ.k(k10) : uVarQ.T(i10, k10, i11 + 5), iR, iF);
        }
        return this;
    }

    @qd.m
    public final u<K, V> U(int i10, K k10, V v10, int i11) {
        int iF = 1 << y.f(i10, i11);
        if (t(iF)) {
            int iQ = q(iF);
            if (Intrinsics.g(k10, this.f30308d[iQ]) && Intrinsics.g(v10, a0(iQ))) {
                return V(iQ, iF);
            }
        } else if (u(iF)) {
            int iR = R(iF);
            u<K, V> uVarQ = Q(iR);
            return X(uVarQ, i11 == 30 ? uVarQ.l(k10, v10) : uVarQ.U(i10, k10, v10, i11 + 5), iR, iF);
        }
        return this;
    }

    public final void b(@qd.l Function5<? super u<K, V>, ? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function5) {
        a(function5, 0, 0);
    }

    public final boolean n(int i10, K k10, int i11) {
        int iF = 1 << y.f(i10, i11);
        if (t(iF)) {
            return Intrinsics.g(k10, this.f30308d[q(iF)]);
        }
        if (!u(iF)) {
            return false;
        }
        u<K, V> uVarQ = Q(R(iF));
        return i11 == 30 ? uVarQ.h(k10) : uVarQ.n(i10, k10, i11 + 5);
    }

    public final int p() {
        return Integer.bitCount(this.f30305a);
    }

    public final int q(int i10) {
        return Integer.bitCount((i10 - 1) & this.f30305a) * 2;
    }

    @qd.m
    public final V r(int i10, K k10, int i11) {
        int iF = 1 << y.f(i10, i11);
        if (t(iF)) {
            int iQ = q(iF);
            if (Intrinsics.g(k10, this.f30308d[iQ])) {
                return a0(iQ);
            }
            return null;
        }
        if (!u(iF)) {
            return null;
        }
        u<K, V> uVarQ = Q(R(iF));
        return i11 == 30 ? uVarQ.i(k10) : uVarQ.r(i10, k10, i11 + 5);
    }

    @qd.l
    public final Object[] s() {
        return this.f30308d;
    }

    public final boolean t(int i10) {
        return (i10 & this.f30305a) != 0;
    }

    public u(int i10, int i11, @qd.l Object[] objArr) {
        this(i10, i11, objArr, null);
    }
}