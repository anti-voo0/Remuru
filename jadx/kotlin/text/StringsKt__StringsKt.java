package kotlin.text;

import androidx.camera.camera2.internal.y4;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.OverloadResolutionByLambdaReturnType;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.collections.ArraysKt;
import kotlin.collections.CharIterator;
import kotlin.collections.CollectionsKt;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0019\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u001e\u001a+\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00072\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0006\u001a+\u0010\u000b\u001a\u00020\u0007*\u00020\u00072\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\t\u001a+\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0006\u001a+\u0010\r\u001a\u00020\u0007*\u00020\u00072\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\t\u001a\u001d\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0012\u001a\u00020\u0007*\u00020\u00072\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0011\u001a\u001d\u0010\u0015\u001a\u00020\u0007*\u00020\u00072\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0013\u001a\u001d\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0011\u001a\u001d\u0010\u0017\u001a\u00020\u0007*\u00020\u00072\n\u0010\u000f\u001a\u00020\u000e\"\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0013\u001a\u0011\u0010\u0018\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0014\u0010\u001a\u001a\u00020\u0007*\u00020\u0007H\u0087\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0011\u0010\u001c\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u0019\u001a\u0014\u0010\u001d\u001a\u00020\u0007*\u00020\u0007H\u0087\b¢\u0006\u0004\b\u001d\u0010\u001b\u001a\u0011\u0010\u001e\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u0019\u001a\u0014\u0010\u001f\u001a\u00020\u0007*\u00020\u0007H\u0087\b¢\u0006\u0004\b\u001f\u0010\u001b\u001a#\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$\u001a#\u0010%\u001a\u00020\u0007*\u00020\u00072\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&\u001a#\u0010'\u001a\u00020\u0000*\u00020\u00002\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b'\u0010$\u001a#\u0010(\u001a\u00020\u0007*\u00020\u00072\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b(\u0010&\u001a'\u0010)\u001a\u00020\u0003*\u0004\u0018\u00010\u0000H\u0087\b\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000¢\u0006\u0004\b)\u0010*\u001a\u0014\u0010+\u001a\u00020\u0003*\u00020\u0000H\u0087\b¢\u0006\u0004\b+\u0010*\u001a\u0014\u0010,\u001a\u00020\u0003*\u00020\u0000H\u0087\b¢\u0006\u0004\b,\u0010*\u001a\u0011\u0010-\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b-\u0010*\u001a\u0014\u0010.\u001a\u00020\u0003*\u00020\u0000H\u0087\b¢\u0006\u0004\b.\u0010*\u001a'\u0010/\u001a\u00020\u0003*\u0004\u0018\u00010\u0000H\u0087\b\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000¢\u0006\u0004\b/\u0010*\u001a\u0014\u00101\u001a\u000200*\u00020\u0000H\u0086\u0002¢\u0006\u0004\b1\u00102\u001a\u0016\u00103\u001a\u00020\u0007*\u0004\u0018\u00010\u0007H\u0087\b¢\u0006\u0004\b3\u0010\u001b\u001aF\u00108\u001a\u00028\u0001\"\f\b\u0000\u00104*\u00020\u0000*\u00028\u0001\"\u0004\b\u0001\u00105*\u00028\u00002\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u000106H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b8\u00109\u001aF\u0010:\u001a\u00028\u0001\"\f\b\u0000\u00104*\u00020\u0000*\u00028\u0001\"\u0004\b\u0001\u00105*\u00028\u00002\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u000106H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b:\u00109\u001a\u0019\u0010<\u001a\u00020\u0003*\u00020\u00002\u0006\u0010;\u001a\u00020 ¢\u0006\u0004\b<\u0010=\u001a\u0019\u0010@\u001a\u00020\u0007*\u00020\u00072\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010A\u001a\u0019\u0010B\u001a\u00020\u0000*\u00020\u00002\u0006\u0010?\u001a\u00020>¢\u0006\u0004\bB\u0010C\u001a$\u0010F\u001a\u00020\u0000*\u00020\u00072\u0006\u0010D\u001a\u00020 2\u0006\u0010E\u001a\u00020 H\u0087\b¢\u0006\u0004\bF\u0010G\u001a&\u0010J\u001a\u00020\u0007*\u00020\u00002\u0006\u0010H\u001a\u00020 2\b\b\u0002\u0010I\u001a\u00020 H\u0087\b¢\u0006\u0004\bJ\u0010K\u001a\u0019\u0010L\u001a\u00020\u0007*\u00020\u00002\u0006\u0010?\u001a\u00020>¢\u0006\u0004\bL\u0010M\u001a#\u0010P\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00022\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\bP\u0010Q\u001a#\u0010R\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00072\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\bR\u0010S\u001a#\u0010T\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00022\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\bT\u0010Q\u001a#\u0010U\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00072\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\bU\u0010S\u001a#\u0010V\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00022\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\bV\u0010Q\u001a#\u0010W\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00072\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\bW\u0010S\u001a#\u0010X\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00022\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\bX\u0010Q\u001a#\u0010Y\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00072\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\bY\u0010S\u001a)\u0010[\u001a\u00020\u0000*\u00020\u00002\u0006\u0010H\u001a\u00020 2\u0006\u0010I\u001a\u00020 2\u0006\u0010Z\u001a\u00020\u0000¢\u0006\u0004\b[\u0010\\\u001a,\u0010]\u001a\u00020\u0007*\u00020\u00072\u0006\u0010H\u001a\u00020 2\u0006\u0010I\u001a\u00020 2\u0006\u0010Z\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b]\u0010^\u001a!\u0010_\u001a\u00020\u0000*\u00020\u00002\u0006\u0010?\u001a\u00020>2\u0006\u0010Z\u001a\u00020\u0000¢\u0006\u0004\b_\u0010`\u001a$\u0010a\u001a\u00020\u0007*\u00020\u00072\u0006\u0010?\u001a\u00020>2\u0006\u0010Z\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\ba\u0010b\u001a!\u0010c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010H\u001a\u00020 2\u0006\u0010I\u001a\u00020 ¢\u0006\u0004\bc\u0010d\u001a$\u0010e\u001a\u00020\u0007*\u00020\u00072\u0006\u0010H\u001a\u00020 2\u0006\u0010I\u001a\u00020 H\u0087\b¢\u0006\u0004\be\u0010f\u001a\u0019\u0010g\u001a\u00020\u0000*\u00020\u00002\u0006\u0010?\u001a\u00020>¢\u0006\u0004\bg\u0010C\u001a\u001c\u0010h\u001a\u00020\u0007*\u00020\u00072\u0006\u0010?\u001a\u00020>H\u0087\b¢\u0006\u0004\bh\u0010A\u001a\u0019\u0010j\u001a\u00020\u0000*\u00020\u00002\u0006\u0010i\u001a\u00020\u0000¢\u0006\u0004\bj\u0010k\u001a\u0019\u0010l\u001a\u00020\u0007*\u00020\u00072\u0006\u0010i\u001a\u00020\u0000¢\u0006\u0004\bl\u0010m\u001a\u0019\u0010o\u001a\u00020\u0000*\u00020\u00002\u0006\u0010n\u001a\u00020\u0000¢\u0006\u0004\bo\u0010k\u001a\u0019\u0010p\u001a\u00020\u0007*\u00020\u00072\u0006\u0010n\u001a\u00020\u0000¢\u0006\u0004\bp\u0010m\u001a!\u0010q\u001a\u00020\u0000*\u00020\u00002\u0006\u0010i\u001a\u00020\u00002\u0006\u0010n\u001a\u00020\u0000¢\u0006\u0004\bq\u0010r\u001a!\u0010s\u001a\u00020\u0007*\u00020\u00072\u0006\u0010i\u001a\u00020\u00002\u0006\u0010n\u001a\u00020\u0000¢\u0006\u0004\bs\u0010t\u001a\u0019\u0010u\u001a\u00020\u0000*\u00020\u00002\u0006\u0010N\u001a\u00020\u0000¢\u0006\u0004\bu\u0010k\u001a\u0019\u0010v\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u0000¢\u0006\u0004\bv\u0010m\u001a+\u0010w\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00022\u0006\u0010Z\u001a\u00020\u00072\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\bw\u0010x\u001a+\u0010y\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020\u00072\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\by\u0010z\u001a+\u0010{\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00022\u0006\u0010Z\u001a\u00020\u00072\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\b{\u0010x\u001a+\u0010|\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020\u00072\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\b|\u0010z\u001a+\u0010}\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020\u00072\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\b}\u0010z\u001a+\u0010~\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00022\u0006\u0010Z\u001a\u00020\u00072\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\b~\u0010x\u001a+\u0010\u007f\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00022\u0006\u0010Z\u001a\u00020\u00072\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0004\b\u007f\u0010x\u001a-\u0010\u0080\u0001\u001a\u00020\u0007*\u00020\u00072\u0006\u0010N\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020\u00072\b\b\u0002\u0010O\u001a\u00020\u0007¢\u0006\u0005\b\u0080\u0001\u0010z\u001a)\u0010\u0083\u0001\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0006\u0010Z\u001a\u00020\u0007H\u0087\b¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a<\u0010\u0087\u0001\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0016\b\b\u0010\u0086\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0004\u0012\u00020\u00000\u0001H\u0087\bø\u0001\u0000¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a)\u0010\u0089\u0001\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0006\u0010Z\u001a\u00020\u0007H\u0087\b¢\u0006\u0006\b\u0089\u0001\u0010\u0084\u0001\u001a.\u0010\u008a\u0001\u001a\u00020\u0007*\u00020\u00072\u0013\u0010\u0086\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\u0087\bø\u0001\u0000¢\u0006\u0005\b\u008a\u0001\u0010\t\u001a.\u0010\u008b\u0001\u001a\u00020\u0007*\u00020\u00072\u0013\u0010\u0086\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001H\u0087\bø\u0001\u0000¢\u0006\u0005\b\u008b\u0001\u0010\t\u001a!\u0010\u008c\u0001\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0087\f¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001\u001aB\u0010\u0092\u0001\u001a\u00020\u0003*\u00020\u00002\u0007\u0010\u008e\u0001\u001a\u00020 2\u0007\u0010\u008f\u0001\u001a\u00020\u00002\u0007\u0010\u0090\u0001\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0007\u0010\u0091\u0001\u001a\u00020\u0003H\u0000¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a(\u0010\u0095\u0001\u001a\u00020\u0003*\u00020\u00002\u0007\u0010\u0094\u0001\u001a\u00020\u00022\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a(\u0010\u0097\u0001\u001a\u00020\u0003*\u00020\u00002\u0007\u0010\u0094\u0001\u001a\u00020\u00022\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u0097\u0001\u0010\u0096\u0001\u001a'\u0010\u0098\u0001\u001a\u00020\u0003*\u00020\u00002\u0006\u0010i\u001a\u00020\u00002\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a/\u0010\u009a\u0001\u001a\u00020\u0003*\u00020\u00002\u0006\u0010i\u001a\u00020\u00002\u0006\u0010H\u001a\u00020 2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a'\u0010\u009c\u0001\u001a\u00020\u0003*\u00020\u00002\u0006\u0010n\u001a\u00020\u00002\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u009c\u0001\u0010\u0099\u0001\u001a(\u0010\u009d\u0001\u001a\u00020\u0007*\u00020\u00002\u0007\u0010\u008f\u0001\u001a\u00020\u00002\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a(\u0010\u009f\u0001\u001a\u00020\u0007*\u00020\u00002\u0007\u0010\u008f\u0001\u001a\u00020\u00002\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u009f\u0001\u0010\u009e\u0001\u001a1\u0010 \u0001\u001a\u00020 *\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010H\u001a\u00020 2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b \u0001\u0010¡\u0001\u001a1\u0010¢\u0001\u001a\u00020 *\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010H\u001a\u00020 2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b¢\u0001\u0010¡\u0001\u001aC\u0010¤\u0001\u001a\u00020 *\u00020\u00002\u0007\u0010\u008f\u0001\u001a\u00020\u00002\u0006\u0010H\u001a\u00020 2\u0006\u0010I\u001a\u00020 2\u0007\u0010\u0091\u0001\u001a\u00020\u00032\t\b\u0002\u0010£\u0001\u001a\u00020\u0003H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001\u001aO\u0010©\u0001\u001a\u0011\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0007\u0018\u00010¨\u0001*\u00020\u00002\u000e\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070¦\u00012\u0006\u0010H\u001a\u00020 2\u0007\u0010\u0091\u0001\u001a\u00020\u00032\u0007\u0010£\u0001\u001a\u00020\u0003H\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001\u001aH\u0010«\u0001\u001a\u0011\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0007\u0018\u00010¨\u0001*\u00020\u00002\u000e\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070¦\u00012\b\b\u0002\u0010H\u001a\u00020 2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b«\u0001\u0010¬\u0001\u001aH\u0010\u00ad\u0001\u001a\u0011\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0007\u0018\u00010¨\u0001*\u00020\u00002\u000e\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070¦\u00012\b\b\u0002\u0010H\u001a\u00020 2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u00ad\u0001\u0010¬\u0001\u001a9\u0010®\u0001\u001a\u00020 *\u00020\u00002\u000e\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070¦\u00012\b\b\u0002\u0010H\u001a\u00020 2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b®\u0001\u0010¯\u0001\u001a9\u0010°\u0001\u001a\u00020 *\u00020\u00002\u000e\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070¦\u00012\b\b\u0002\u0010H\u001a\u00020 2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b°\u0001\u0010¯\u0001\u001a2\u0010±\u0001\u001a\u00020 *\u00020\u00002\u0007\u0010\u0094\u0001\u001a\u00020\u00022\b\b\u0002\u0010H\u001a\u00020 2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b±\u0001\u0010²\u0001\u001a2\u0010´\u0001\u001a\u00020 *\u00020\u00002\u0007\u0010³\u0001\u001a\u00020\u00072\b\b\u0002\u0010H\u001a\u00020 2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b´\u0001\u0010µ\u0001\u001a2\u0010¶\u0001\u001a\u00020 *\u00020\u00002\u0007\u0010\u0094\u0001\u001a\u00020\u00022\b\b\u0002\u0010H\u001a\u00020 2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b¶\u0001\u0010²\u0001\u001a2\u0010·\u0001\u001a\u00020 *\u00020\u00002\u0007\u0010³\u0001\u001a\u00020\u00072\b\b\u0002\u0010H\u001a\u00020 2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003¢\u0006\u0006\b·\u0001\u0010µ\u0001\u001a+\u0010¸\u0001\u001a\u00020\u0003*\u00020\u00002\u0007\u0010\u008f\u0001\u001a\u00020\u00002\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0006\b¸\u0001\u0010\u0099\u0001\u001a+\u0010¹\u0001\u001a\u00020\u0003*\u00020\u00002\u0007\u0010\u0094\u0001\u001a\u00020\u00022\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0006\b¹\u0001\u0010\u0096\u0001\u001a!\u0010º\u0001\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0087\n¢\u0006\u0006\bº\u0001\u0010\u008d\u0001\u001aF\u0010¾\u0001\u001a\t\u0012\u0004\u0012\u00020>0½\u0001*\u00020\u00002\u0007\u0010»\u0001\u001a\u00020\u000e2\b\b\u0002\u0010H\u001a\u00020 2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u00032\t\b\u0002\u0010¼\u0001\u001a\u00020 H\u0002¢\u0006\u0006\b¾\u0001\u0010¿\u0001\u001aO\u0010Á\u0001\u001a\t\u0012\u0004\u0012\u00020>0½\u0001*\u00020\u00002\u0010\u0010»\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\u00070À\u00012\b\b\u0002\u0010H\u001a\u00020 2\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u00032\t\b\u0002\u0010¼\u0001\u001a\u00020 H\u0002¢\u0006\u0006\bÁ\u0001\u0010Â\u0001\u001a\u001c\u0010Ä\u0001\u001a\u00030Ã\u00012\u0007\u0010¼\u0001\u001a\u00020 H\u0000¢\u0006\u0006\bÄ\u0001\u0010Å\u0001\u001aG\u0010Æ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070½\u0001*\u00020\u00002\u0014\u0010»\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\u00070À\u0001\"\u00020\u00072\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u00032\t\b\u0002\u0010¼\u0001\u001a\u00020 ¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001\u001aG\u0010É\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070È\u0001*\u00020\u00002\u0014\u0010»\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\u00070À\u0001\"\u00020\u00072\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u00032\t\b\u0002\u0010¼\u0001\u001a\u00020 ¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001\u001a>\u0010Ë\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070½\u0001*\u00020\u00002\u000b\u0010»\u0001\u001a\u00020\u000e\"\u00020\u00022\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u00032\t\b\u0002\u0010¼\u0001\u001a\u00020 ¢\u0006\u0006\bË\u0001\u0010Ì\u0001\u001a>\u0010Í\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070È\u0001*\u00020\u00002\u000b\u0010»\u0001\u001a\u00020\u000e\"\u00020\u00022\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u00032\t\b\u0002\u0010¼\u0001\u001a\u00020 ¢\u0006\u0006\bÍ\u0001\u0010Î\u0001\u001a7\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070È\u0001*\u00020\u00002\u0006\u0010N\u001a\u00020\u00072\u0007\u0010\u0091\u0001\u001a\u00020\u00032\u0007\u0010¼\u0001\u001a\u00020 H\u0002¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001\u001a3\u0010Ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070È\u0001*\u00020\u00002\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\t\b\u0002\u0010¼\u0001\u001a\u00020 H\u0087\b¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001\u001a3\u0010Ó\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070½\u0001*\u00020\u00002\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\t\b\u0002\u0010¼\u0001\u001a\u00020 H\u0087\b¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001\u001a\u001b\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070½\u0001*\u00020\u0000¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u001b\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070È\u0001*\u00020\u0000¢\u0006\u0006\b×\u0001\u0010Ø\u0001\u001a#\u0010Ù\u0001\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001\u001a#\u0010Û\u0001\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0006\bÛ\u0001\u0010Ú\u0001\u001a\u0016\u0010Ü\u0001\u001a\u00020\u0003*\u00020\u0007H\u0007¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0018\u0010Þ\u0001\u001a\u0004\u0018\u00010\u0003*\u00020\u0007H\u0007¢\u0006\u0006\bÞ\u0001\u0010ß\u0001\"\u0018\u0010â\u0001\u001a\u00020>*\u00020\u00008F¢\u0006\b\u001a\u0006\bà\u0001\u0010á\u0001\"\u0018\u0010å\u0001\u001a\u00020 *\u00020\u00008F¢\u0006\b\u001a\u0006\bã\u0001\u0010ä\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006æ\u0001"}, d2 = {"", "Lkotlin/Function1;", "", "", "predicate", "c6", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/CharSequence;", "", "f6", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "o6", "r6", "i6", "l6", "", "chars", "d6", "(Ljava/lang/CharSequence;[C)Ljava/lang/CharSequence;", "g6", "(Ljava/lang/String;[C)Ljava/lang/String;", "p6", "s6", "j6", "m6", "b6", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "e6", "(Ljava/lang/String;)Ljava/lang/String;", "n6", "q6", "h6", "k6", "", "length", "padChar", "l4", "(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;", "m4", "(Ljava/lang/String;IC)Ljava/lang/String;", "h4", "i4", "T3", "(Ljava/lang/CharSequence;)Z", "P3", "R3", "O3", "Q3", "S3", "Lkotlin/collections/CharIterator;", "U3", "(Ljava/lang/CharSequence;)Lkotlin/collections/CharIterator;", "g4", "C", "R", "Lkotlin/Function0;", "defaultValue", "D3", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "C3", "index", "B3", "(Ljava/lang/CharSequence;I)Z", "Lkotlin/ranges/IntRange;", "range", "H5", "(Ljava/lang/String;Lkotlin/ranges/IntRange;)Ljava/lang/String;", "D5", "(Ljava/lang/CharSequence;Lkotlin/ranges/IntRange;)Ljava/lang/CharSequence;", "start", "end", "E5", "(Ljava/lang/String;II)Ljava/lang/CharSequence;", "startIndex", "endIndex", "F5", "(Ljava/lang/CharSequence;II)Ljava/lang/String;", "G5", "(Ljava/lang/CharSequence;Lkotlin/ranges/IntRange;)Ljava/lang/String;", "delimiter", "missingDelimiterValue", "R5", "(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;", "S5", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "J5", "K5", "V5", "W5", "N5", "O5", "replacement", "d5", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence;", "f5", "(Ljava/lang/String;IILjava/lang/CharSequence;)Ljava/lang/String;", "e5", "(Ljava/lang/CharSequence;Lkotlin/ranges/IntRange;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "g5", "(Ljava/lang/String;Lkotlin/ranges/IntRange;Ljava/lang/CharSequence;)Ljava/lang/String;", "y4", "(Ljava/lang/CharSequence;II)Ljava/lang/CharSequence;", "A4", "(Ljava/lang/String;II)Ljava/lang/String;", "z4", "B4", "prefix", "w4", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "x4", "(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;", "suffix", "C4", "D4", "F4", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "H4", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "E4", "G4", "S4", "(Ljava/lang/String;CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "T4", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "K4", "L4", "P4", "O4", "W4", "X4", "Lkotlin/text/Regex;", "regex", "I4", "(Ljava/lang/CharSequence;Lkotlin/text/Regex;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/text/MatchResult;", "transform", "J4", "(Ljava/lang/CharSequence;Lkotlin/text/Regex;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "a5", "b5", "c5", "f4", "(Ljava/lang/CharSequence;Lkotlin/text/Regex;)Z", "thisOffset", "other", "otherOffset", "ignoreCase", "v4", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z", "char", "x5", "(Ljava/lang/CharSequence;CZ)Z", "q3", "z5", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "y5", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IZ)Z", "r3", "f3", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Ljava/lang/String;", "h3", "L3", "(Ljava/lang/CharSequence;[CIZ)I", "a4", "last", "G3", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", "", "strings", "Lkotlin/Pair;", "v3", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lkotlin/Pair;", "u3", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZ)Lkotlin/Pair;", "x3", "K3", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZ)I", "Z3", "E3", "(Ljava/lang/CharSequence;CIZ)I", "string", "F3", "(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I", "V3", "W3", "k3", "j3", "l3", "delimiters", "limit", "Lkotlin/sequences/Sequence;", "p4", "(Ljava/lang/CharSequence;[CIZI)Lkotlin/sequences/Sequence;", "", "q4", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)Lkotlin/sequences/Sequence;", "", "h5", "(I)V", "r5", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Lkotlin/sequences/Sequence;", "", "k5", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "q5", "(Ljava/lang/CharSequence;[CZI)Lkotlin/sequences/Sequence;", "j5", "(Ljava/lang/CharSequence;[CZI)Ljava/util/List;", "l5", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "i5", "(Ljava/lang/CharSequence;Lkotlin/text/Regex;I)Ljava/util/List;", "p5", "(Ljava/lang/CharSequence;Lkotlin/text/Regex;I)Lkotlin/sequences/Sequence;", "d4", "(Ljava/lang/CharSequence;)Lkotlin/sequences/Sequence;", "e4", "(Ljava/lang/CharSequence;)Ljava/util/List;", "o3", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z", "p3", "Z5", "(Ljava/lang/String;)Z", "a6", "(Ljava/lang/String;)Ljava/lang/Boolean;", "z3", "(Ljava/lang/CharSequence;)Lkotlin/ranges/IntRange;", "indices", "A3", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
@SourceDebugExtension({"SMAP\nStrings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1580:1\n78#1,22:1581\n112#1,5:1603\n129#1,5:1608\n78#1,22:1613\n106#1:1635\n78#1,22:1636\n112#1,5:1658\n123#1:1663\n112#1,5:1664\n129#1,5:1669\n140#1:1674\n129#1,5:1675\n78#1,22:1680\n112#1,5:1702\n129#1,5:1707\n1069#2,2:1712\n13050#3,2:1714\n13050#3,2:1716\n295#4,2:1718\n295#4,2:1720\n1563#4:1723\n1634#4,3:1724\n1563#4:1727\n1634#4,3:1728\n1#5:1722\n*S KotlinDebug\n*F\n+ 1 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n106#1:1581,22\n123#1:1603,5\n140#1:1608,5\n145#1:1613,22\n150#1:1635\n150#1:1636,22\n155#1:1658,5\n160#1:1663\n160#1:1664,5\n165#1:1669,5\n170#1:1674\n170#1:1675,5\n175#1:1680,22\n186#1:1702,5\n197#1:1707,5\n310#1:1712,2\n967#1:1714,2\n991#1:1716,2\n1030#1:1718,2\n1036#1:1720,2\n1401#1:1723\n1401#1:1724,3\n1427#1:1727\n1427#1:1728,3\n*E\n"})
public class StringsKt__StringsKt extends s {
    public static final int A3(@qd.l CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    @InlineOnly
    private static final String A4(String str, int i10, int i11) {
        Intrinsics.p(str, "<this>");
        return y4(str, i10, i11).toString();
    }

    public static /* synthetic */ boolean A5(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return x5(charSequence, c10, z10);
    }

    public static final boolean B3(@qd.l CharSequence charSequence, int i10) {
        Intrinsics.p(charSequence, "<this>");
        return i10 >= 0 && i10 <= charSequence.length() + (-2) && Character.isHighSurrogate(charSequence.charAt(i10)) && Character.isLowSurrogate(charSequence.charAt(i10 + 1));
    }

    @InlineOnly
    private static final String B4(String str, IntRange range) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(range, "range");
        return z4(str, range).toString();
    }

    public static /* synthetic */ boolean B5(CharSequence charSequence, CharSequence charSequence2, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return y5(charSequence, charSequence2, i10, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final <C extends CharSequence & R, R> R C3(C c10, Function0<? extends R> defaultValue) {
        Intrinsics.p(defaultValue, "defaultValue");
        return O3(c10) ? defaultValue.invoke() : c10;
    }

    @qd.l
    public static final CharSequence C4(@qd.l CharSequence charSequence, @qd.l CharSequence suffix) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(suffix, "suffix");
        return t3(charSequence, suffix, false, 2, null) ? charSequence.subSequence(0, charSequence.length() - suffix.length()) : charSequence.subSequence(0, charSequence.length());
    }

    public static /* synthetic */ boolean C5(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return z5(charSequence, charSequence2, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final <C extends CharSequence & R, R> R D3(C c10, Function0<? extends R> defaultValue) {
        Intrinsics.p(defaultValue, "defaultValue");
        return c10.length() == 0 ? defaultValue.invoke() : c10;
    }

    @qd.l
    public static String D4(@qd.l String str, @qd.l CharSequence suffix) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(suffix, "suffix");
        if (!t3(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @qd.l
    public static final CharSequence D5(@qd.l CharSequence charSequence, @qd.l IntRange range) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(range, "range");
        return charSequence.subSequence(range.B().intValue(), range.e().intValue() + 1);
    }

    public static final int E3(@qd.l CharSequence charSequence, char c10, int i10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? L3(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).indexOf(c10, i10);
    }

    @qd.l
    public static final CharSequence E4(@qd.l CharSequence charSequence, @qd.l CharSequence delimiter) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(delimiter, "delimiter");
        return F4(charSequence, delimiter, delimiter);
    }

    @Deprecated(message = "Use parameters named startIndex and endIndex.", replaceWith = @ReplaceWith(expression = "subSequence(startIndex = start, endIndex = end)", imports = {}))
    @InlineOnly
    private static final CharSequence E5(String str, int i10, int i11) {
        Intrinsics.p(str, "<this>");
        return str.subSequence(i10, i11);
    }

    public static int F3(@qd.l CharSequence charSequence, @qd.l String string, int i10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(string, "string");
        return (z10 || !(charSequence instanceof String)) ? H3(charSequence, string, i10, charSequence.length(), z10, false, 16, null) : ((String) charSequence).indexOf(string, i10);
    }

    @qd.l
    public static final CharSequence F4(@qd.l CharSequence charSequence, @qd.l CharSequence prefix, @qd.l CharSequence suffix) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(suffix, "suffix");
        return (charSequence.length() >= suffix.length() + prefix.length() && C5(charSequence, prefix, false, 2, null) && t3(charSequence, suffix, false, 2, null)) ? charSequence.subSequence(prefix.length(), charSequence.length() - suffix.length()) : charSequence.subSequence(0, charSequence.length());
    }

    @InlineOnly
    private static final String F5(CharSequence charSequence, int i10, int i11) {
        Intrinsics.p(charSequence, "<this>");
        return charSequence.subSequence(i10, i11).toString();
    }

    private static final int G3(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        IntProgression intProgressionK0;
        if (z11) {
            int iA3 = A3(charSequence);
            if (i10 > iA3) {
                i10 = iA3;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            intProgressionK0 = RangesKt.k0(i10, i11);
        } else {
            if (i10 < 0) {
                i10 = 0;
            }
            int length = charSequence.length();
            if (i11 > length) {
                i11 = length;
            }
            intProgressionK0 = new IntRange(i10, i11, 1);
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iJ = intProgressionK0.j();
            int iL = intProgressionK0.l();
            int iM = intProgressionK0.m();
            if ((iM <= 0 || iJ > iL) && (iM >= 0 || iL > iJ)) {
                return -1;
            }
            int i12 = iJ;
            while (true) {
                String str = (String) charSequence2;
                boolean z12 = z10;
                if (s.s2(str, 0, (String) charSequence, i12, str.length(), z12)) {
                    return i12;
                }
                if (i12 == iL) {
                    return -1;
                }
                i12 += iM;
                z10 = z12;
            }
        } else {
            boolean z13 = z10;
            int iJ2 = intProgressionK0.j();
            int iL2 = intProgressionK0.l();
            int iM2 = intProgressionK0.m();
            if ((iM2 <= 0 || iJ2 > iL2) && (iM2 >= 0 || iL2 > iJ2)) {
                return -1;
            }
            int i13 = iJ2;
            while (true) {
                boolean z14 = z13;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z13 = z14;
                if (v4(charSequence4, 0, charSequence3, i13, charSequence2.length(), z14)) {
                    return i13;
                }
                if (i13 == iL2) {
                    return -1;
                }
                i13 += iM2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    @qd.l
    public static String G4(@qd.l String str, @qd.l CharSequence delimiter) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(delimiter, "delimiter");
        return H4(str, delimiter, delimiter);
    }

    @qd.l
    public static final String G5(@qd.l CharSequence charSequence, @qd.l IntRange range) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(range, "range");
        return charSequence.subSequence(range.B().intValue(), range.e().intValue() + 1).toString();
    }

    static /* synthetic */ int H3(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        return G3(charSequence, charSequence2, i10, i11, z10, z11);
    }

    @qd.l
    public static final String H4(@qd.l String str, @qd.l CharSequence prefix, @qd.l CharSequence suffix) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(suffix, "suffix");
        if (str.length() < suffix.length() + prefix.length() || !C5(str, prefix, false, 2, null) || !t3(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length(), str.length() - suffix.length());
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @qd.l
    public static String H5(@qd.l String str, @qd.l IntRange range) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(range, "range");
        String strSubstring = str.substring(range.B().intValue(), range.e().intValue() + 1);
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ int I3(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return E3(charSequence, c10, i10, z10);
    }

    @InlineOnly
    private static final String I4(CharSequence charSequence, Regex regex, String replacement) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(regex, "regex");
        Intrinsics.p(replacement, "replacement");
        return regex.p(charSequence, replacement);
    }

    static /* synthetic */ String I5(CharSequence charSequence, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = charSequence.length();
        }
        Intrinsics.p(charSequence, "<this>");
        return charSequence.subSequence(i10, i11).toString();
    }

    public static /* synthetic */ int J3(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return F3(charSequence, str, i10, z10);
    }

    @InlineOnly
    private static final String J4(CharSequence charSequence, Regex regex, Function1<? super MatchResult, ? extends CharSequence> transform) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(regex, "regex");
        Intrinsics.p(transform, "transform");
        return regex.q(charSequence, transform);
    }

    @qd.l
    public static final String J5(@qd.l String str, char c10, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iI3 = I3(str, c10, 0, false, 6, null);
        if (iI3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iI3 + 1, str.length());
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final int K3(@qd.l CharSequence charSequence, @qd.l Collection<String> strings, int i10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(strings, "strings");
        Pair<Integer, String> pairV3 = v3(charSequence, strings, i10, z10, false);
        if (pairV3 != null) {
            return pairV3.e().intValue();
        }
        return -1;
    }

    @qd.l
    public static final String K4(@qd.l String str, char c10, @qd.l String replacement, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(replacement, "replacement");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iI3 = I3(str, c10, 0, false, 6, null);
        return iI3 == -1 ? missingDelimiterValue : d5(str, iI3 + 1, str.length(), replacement).toString();
    }

    @qd.l
    public static String K5(@qd.l String str, @qd.l String delimiter, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(delimiter, "delimiter");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iJ3 = J3(str, delimiter, 0, false, 6, null);
        if (iJ3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(delimiter.length() + iJ3, str.length());
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final int L3(@qd.l CharSequence charSequence, @qd.l char[] chars, int i10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(chars, "chars");
        if (!z10 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(ArraysKt.pt(chars), i10);
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iA3 = A3(charSequence);
        if (i10 > iA3) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i10);
            for (char c10 : chars) {
                if (c.J(c10, cCharAt, z10)) {
                    return i10;
                }
            }
            if (i10 == iA3) {
                return -1;
            }
            i10++;
        }
    }

    @qd.l
    public static final String L4(@qd.l String str, @qd.l String delimiter, @qd.l String replacement, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(delimiter, "delimiter");
        Intrinsics.p(replacement, "replacement");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iJ3 = J3(str, delimiter, 0, false, 6, null);
        return iJ3 == -1 ? missingDelimiterValue : d5(str, delimiter.length() + iJ3, str.length(), replacement).toString();
    }

    public static /* synthetic */ String L5(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return J5(str, c10, str2);
    }

    public static /* synthetic */ int M3(CharSequence charSequence, Collection collection, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return K3(charSequence, collection, i10, z10);
    }

    public static /* synthetic */ String M4(String str, char c10, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = str;
        }
        return K4(str, c10, str2, str3);
    }

    public static /* synthetic */ String M5(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return K5(str, str2, str3);
    }

    public static /* synthetic */ int N3(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return L3(charSequence, cArr, i10, z10);
    }

    public static /* synthetic */ String N4(String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str4 = str;
        }
        return L4(str, str2, str3, str4);
    }

    @qd.l
    public static String N5(@qd.l String str, char c10, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iX3 = X3(str, c10, 0, false, 6, null);
        if (iX3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iX3 + 1, str.length());
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static boolean O3(@qd.l CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!b.r(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    @qd.l
    public static final String O4(@qd.l String str, char c10, @qd.l String replacement, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(replacement, "replacement");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iX3 = X3(str, c10, 0, false, 6, null);
        return iX3 == -1 ? missingDelimiterValue : d5(str, iX3 + 1, str.length(), replacement).toString();
    }

    @qd.l
    public static String O5(@qd.l String str, @qd.l String delimiter, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(delimiter, "delimiter");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iY3 = Y3(str, delimiter, 0, false, 6, null);
        if (iY3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(delimiter.length() + iY3, str.length());
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InlineOnly
    private static final boolean P3(CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        return charSequence.length() == 0;
    }

    @qd.l
    public static final String P4(@qd.l String str, @qd.l String delimiter, @qd.l String replacement, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(delimiter, "delimiter");
        Intrinsics.p(replacement, "replacement");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iY3 = Y3(str, delimiter, 0, false, 6, null);
        return iY3 == -1 ? missingDelimiterValue : d5(str, delimiter.length() + iY3, str.length(), replacement).toString();
    }

    public static /* synthetic */ String P5(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return N5(str, c10, str2);
    }

    @InlineOnly
    private static final boolean Q3(CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        return !O3(charSequence);
    }

    public static /* synthetic */ String Q4(String str, char c10, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = str;
        }
        return O4(str, c10, str2, str3);
    }

    public static /* synthetic */ String Q5(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return O5(str, str2, str3);
    }

    @InlineOnly
    private static final boolean R3(CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        return charSequence.length() > 0;
    }

    public static /* synthetic */ String R4(String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str4 = str;
        }
        return P4(str, str2, str3, str4);
    }

    @qd.l
    public static final String R5(@qd.l String str, char c10, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iI3 = I3(str, c10, 0, false, 6, null);
        if (iI3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iI3);
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InlineOnly
    private static final boolean S3(CharSequence charSequence) {
        return charSequence == null || O3(charSequence);
    }

    @qd.l
    public static final String S4(@qd.l String str, char c10, @qd.l String replacement, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(replacement, "replacement");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iI3 = I3(str, c10, 0, false, 6, null);
        return iI3 == -1 ? missingDelimiterValue : d5(str, 0, iI3, replacement).toString();
    }

    @qd.l
    public static String S5(@qd.l String str, @qd.l String delimiter, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(delimiter, "delimiter");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iJ3 = J3(str, delimiter, 0, false, 6, null);
        if (iJ3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iJ3);
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InlineOnly
    private static final boolean T3(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    @qd.l
    public static final String T4(@qd.l String str, @qd.l String delimiter, @qd.l String replacement, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(delimiter, "delimiter");
        Intrinsics.p(replacement, "replacement");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iJ3 = J3(str, delimiter, 0, false, 6, null);
        return iJ3 == -1 ? missingDelimiterValue : d5(str, 0, iJ3, replacement).toString();
    }

    public static /* synthetic */ String T5(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return R5(str, c10, str2);
    }

    @qd.l
    public static final CharIterator U3(@qd.l final CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        return new CharIterator() { // from class: kotlin.text.StringsKt__StringsKt$iterator$1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f108779a;

            @Override // kotlin.collections.CharIterator
            public char b() {
                CharSequence charSequence2 = charSequence;
                int i10 = this.f108779a;
                this.f108779a = i10 + 1;
                return charSequence2.charAt(i10);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f108779a < charSequence.length();
            }
        };
    }

    public static /* synthetic */ String U4(String str, char c10, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = str;
        }
        return S4(str, c10, str2, str3);
    }

    public static /* synthetic */ String U5(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return S5(str, str2, str3);
    }

    public static final int V3(@qd.l CharSequence charSequence, char c10, int i10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? a4(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).lastIndexOf(c10, i10);
    }

    public static /* synthetic */ String V4(String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str4 = str;
        }
        return T4(str, str2, str3, str4);
    }

    @qd.l
    public static String V5(@qd.l String str, char c10, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iX3 = X3(str, c10, 0, false, 6, null);
        if (iX3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iX3);
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final int W3(@qd.l CharSequence charSequence, @qd.l String string, int i10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(string, "string");
        return (z10 || !(charSequence instanceof String)) ? G3(charSequence, string, i10, 0, z10, true) : ((String) charSequence).lastIndexOf(string, i10);
    }

    @qd.l
    public static final String W4(@qd.l String str, char c10, @qd.l String replacement, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(replacement, "replacement");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iX3 = X3(str, c10, 0, false, 6, null);
        return iX3 == -1 ? missingDelimiterValue : d5(str, 0, iX3, replacement).toString();
    }

    @qd.l
    public static final String W5(@qd.l String str, @qd.l String delimiter, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(delimiter, "delimiter");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iY3 = Y3(str, delimiter, 0, false, 6, null);
        if (iY3 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iY3);
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ int X3(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = A3(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return V3(charSequence, c10, i10, z10);
    }

    @qd.l
    public static final String X4(@qd.l String str, @qd.l String delimiter, @qd.l String replacement, @qd.l String missingDelimiterValue) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(delimiter, "delimiter");
        Intrinsics.p(replacement, "replacement");
        Intrinsics.p(missingDelimiterValue, "missingDelimiterValue");
        int iY3 = Y3(str, delimiter, 0, false, 6, null);
        return iY3 == -1 ? missingDelimiterValue : d5(str, 0, iY3, replacement).toString();
    }

    public static /* synthetic */ String X5(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return V5(str, c10, str2);
    }

    public static /* synthetic */ int Y3(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = A3(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return W3(charSequence, str, i10, z10);
    }

    public static /* synthetic */ String Y4(String str, char c10, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = str;
        }
        return W4(str, c10, str2, str3);
    }

    public static /* synthetic */ String Y5(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return W5(str, str2, str3);
    }

    public static final int Z3(@qd.l CharSequence charSequence, @qd.l Collection<String> strings, int i10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(strings, "strings");
        Pair<Integer, String> pairV3 = v3(charSequence, strings, i10, z10, true);
        if (pairV3 != null) {
            return pairV3.e().intValue();
        }
        return -1;
    }

    public static /* synthetic */ String Z4(String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str4 = str;
        }
        return X4(str, str2, str3, str4);
    }

    @SinceKotlin(version = "1.5")
    public static final boolean Z5(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        if (str.equals("true")) {
            return true;
        }
        if (str.equals("false")) {
            return false;
        }
        throw new IllegalArgumentException("The string doesn't represent a boolean value: ".concat(str));
    }

    public static final int a4(@qd.l CharSequence charSequence, @qd.l char[] chars, int i10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(chars, "chars");
        if (!z10 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(ArraysKt.pt(chars), i10);
        }
        int iA3 = A3(charSequence);
        if (i10 > iA3) {
            i10 = iA3;
        }
        while (-1 < i10) {
            char cCharAt = charSequence.charAt(i10);
            for (char c10 : chars) {
                if (c.J(c10, cCharAt, z10)) {
                    return i10;
                }
            }
            i10--;
        }
        return -1;
    }

    @InlineOnly
    private static final String a5(CharSequence charSequence, Regex regex, String replacement) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(regex, "regex");
        Intrinsics.p(replacement, "replacement");
        return regex.r(charSequence, replacement);
    }

    @qd.m
    @SinceKotlin(version = "1.5")
    public static final Boolean a6(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        if (str.equals("true")) {
            return Boolean.TRUE;
        }
        if (str.equals("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static /* synthetic */ int b4(CharSequence charSequence, Collection collection, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = A3(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return Z3(charSequence, collection, i10, z10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @JvmName(name = "replaceFirstCharWithChar")
    @OverloadResolutionByLambdaReturnType
    private static final String b5(String str, Function1<? super Character, Character> transform) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(transform, "transform");
        if (str.length() <= 0) {
            return str;
        }
        char cCharValue = transform.invoke(Character.valueOf(str.charAt(0))).charValue();
        String strSubstring = str.substring(1);
        Intrinsics.o(strSubstring, "substring(...)");
        return cCharValue + strSubstring;
    }

    @qd.l
    public static CharSequence b6(@qd.l CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zR = b.r(charSequence.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zR) {
                    break;
                }
                length--;
            } else if (zR) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    public static /* synthetic */ int c4(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = A3(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return a4(charSequence, cArr, i10, z10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    @JvmName(name = "replaceFirstCharWithCharSequence")
    @OverloadResolutionByLambdaReturnType
    private static final String c5(String str, Function1<? super Character, ? extends CharSequence> transform) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(transform, "transform");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) transform.invoke(Character.valueOf(str.charAt(0))));
        String strSubstring = str.substring(1);
        Intrinsics.o(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    @qd.l
    public static final CharSequence c6(@qd.l CharSequence charSequence, @qd.l Function1<? super Character, Boolean> predicate) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(predicate, "predicate");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zBooleanValue = ((Boolean) y.a(charSequence, !z10 ? i10 : length, predicate)).booleanValue();
            if (z10) {
                if (!zBooleanValue) {
                    break;
                }
                length--;
            } else if (zBooleanValue) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    @qd.l
    public static final Sequence<String> d4(@qd.l final CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        return new Sequence<String>() { // from class: kotlin.text.StringsKt__StringsKt$lineSequence$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            public Iterator<String> iterator() {
                return new e(charSequence);
            }
        };
    }

    @qd.l
    public static CharSequence d5(@qd.l CharSequence charSequence, int i10, int i11, @qd.l CharSequence replacement) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(replacement, "replacement");
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(androidx.compose.runtime.collection.e.a("End index (", i11, ") is less than start index (", i10, ")."));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence, 0, i10);
        sb2.append(replacement);
        sb2.append(charSequence, i11, charSequence.length());
        return sb2;
    }

    @qd.l
    public static final CharSequence d6(@qd.l CharSequence charSequence, @qd.l char... chars) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(chars, "chars");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zW8 = ArraysKt.w8(chars, charSequence.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zW8) {
                    break;
                }
                length--;
            } else if (zW8) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    @qd.l
    public static List<String> e4(@qd.l CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        return SequencesKt.I3(d4(charSequence));
    }

    @qd.l
    public static final CharSequence e5(@qd.l CharSequence charSequence, @qd.l IntRange range, @qd.l CharSequence replacement) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(range, "range");
        Intrinsics.p(replacement, "replacement");
        return d5(charSequence, range.B().intValue(), kotlin.collections.p.a(range, 1), replacement);
    }

    @InlineOnly
    private static final String e6(String str) {
        Intrinsics.p(str, "<this>");
        return b6(str).toString();
    }

    @qd.l
    public static final String f3(@qd.l CharSequence charSequence, @qd.l CharSequence other, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(other, "other");
        int iMin = Math.min(charSequence.length(), other.length());
        int i10 = 0;
        while (i10 < iMin && c.J(charSequence.charAt(i10), other.charAt(i10), z10)) {
            i10++;
        }
        int i11 = i10 - 1;
        if (B3(charSequence, i11) || B3(other, i11)) {
            i10--;
        }
        return charSequence.subSequence(0, i10).toString();
    }

    @InlineOnly
    private static final boolean f4(CharSequence charSequence, Regex regex) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(regex, "regex");
        return regex.m(charSequence);
    }

    @InlineOnly
    private static final String f5(String str, int i10, int i11, CharSequence replacement) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(replacement, "replacement");
        return d5(str, i10, i11, replacement).toString();
    }

    @qd.l
    public static final String f6(@qd.l String str, @qd.l Function1<? super Character, Boolean> predicate) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(predicate, "predicate");
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zBooleanValue = predicate.invoke(Character.valueOf(str.charAt(!z10 ? i10 : length))).booleanValue();
            if (z10) {
                if (!zBooleanValue) {
                    break;
                }
                length--;
            } else if (zBooleanValue) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return str.subSequence(i10, length + 1).toString();
    }

    public static /* synthetic */ String g3(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return f3(charSequence, charSequence2, z10);
    }

    @InlineOnly
    private static final String g4(String str) {
        return str == null ? "" : str;
    }

    @InlineOnly
    private static final String g5(String str, IntRange range, CharSequence replacement) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(range, "range");
        Intrinsics.p(replacement, "replacement");
        return e5(str, range, replacement).toString();
    }

    @qd.l
    public static final String g6(@qd.l String str, @qd.l char... chars) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(chars, "chars");
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zW8 = ArraysKt.w8(chars, str.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zW8) {
                    break;
                }
                length--;
            } else if (zW8) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return str.subSequence(i10, length + 1).toString();
    }

    @qd.l
    public static final String h3(@qd.l CharSequence charSequence, @qd.l CharSequence other, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(other, "other");
        int length = charSequence.length();
        int iMin = Math.min(length, other.length());
        int i10 = 0;
        while (i10 < iMin && c.J(charSequence.charAt((length - i10) - 1), other.charAt((r1 - i10) - 1), z10)) {
            i10++;
        }
        if (B3(charSequence, (length - i10) - 1) || B3(other, (r1 - i10) - 1)) {
            i10--;
        }
        return charSequence.subSequence(length - i10, length).toString();
    }

    @qd.l
    public static final CharSequence h4(@qd.l CharSequence charSequence, int i10, char c10) {
        Intrinsics.p(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(y4.a("Desired length ", i10, " is less than zero."));
        }
        if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(charSequence);
        int length = i10 - charSequence.length();
        int i11 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c10);
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        return sb2;
    }

    public static final void h5(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Limit must be non-negative, but was ", i10).toString());
        }
    }

    @qd.l
    public static CharSequence h6(@qd.l CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i10 = length - 1;
            if (!b.r(charSequence.charAt(length))) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i10 < 0) {
                return "";
            }
            length = i10;
        }
    }

    public static /* synthetic */ String i3(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return h3(charSequence, charSequence2, z10);
    }

    @qd.l
    public static final String i4(@qd.l String str, int i10, char c10) {
        Intrinsics.p(str, "<this>");
        return h4(str, i10, c10).toString();
    }

    @InlineOnly
    private static final List<String> i5(CharSequence charSequence, Regex regex, int i10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(regex, "regex");
        return regex.s(charSequence, i10);
    }

    @qd.l
    public static final CharSequence i6(@qd.l CharSequence charSequence, @qd.l Function1<? super Character, Boolean> predicate) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(predicate, "predicate");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i10 = length - 1;
            if (!((Boolean) y.a(charSequence, length, predicate)).booleanValue()) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i10 < 0) {
                return "";
            }
            length = i10;
        }
    }

    public static final boolean j3(@qd.l CharSequence charSequence, char c10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        return I3(charSequence, c10, 0, z10, 2, null) >= 0;
    }

    public static /* synthetic */ CharSequence j4(CharSequence charSequence, int i10, char c10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c10 = StringUtil.SPACE;
        }
        return h4(charSequence, i10, c10);
    }

    @qd.l
    public static final List<String> j5(@qd.l CharSequence charSequence, @qd.l char[] delimiters, boolean z10, int i10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return l5(charSequence, String.valueOf(delimiters[0]), z10, i10);
        }
        Iterable iterableL0 = SequencesKt.l0(r4(charSequence, delimiters, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(iterableL0, 10));
        Iterator it = ((SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1) iterableL0).iterator();
        while (it.hasNext()) {
            arrayList.add(G5(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    @qd.l
    public static final CharSequence j6(@qd.l CharSequence charSequence, @qd.l char... chars) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(chars, "chars");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i10 = length - 1;
            if (!ArraysKt.w8(chars, charSequence.charAt(length))) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i10 < 0) {
                return "";
            }
            length = i10;
        }
    }

    public static boolean k3(@qd.l CharSequence charSequence, @qd.l CharSequence other, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(other, "other");
        return other instanceof String ? J3(charSequence, (String) other, 0, z10, 2, null) >= 0 : H3(charSequence, other, 0, charSequence.length(), z10, false, 16, null) >= 0;
    }

    public static /* synthetic */ String k4(String str, int i10, char c10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c10 = StringUtil.SPACE;
        }
        return i4(str, i10, c10);
    }

    @qd.l
    public static final List<String> k5(@qd.l CharSequence charSequence, @qd.l String[] delimiters, boolean z10, int i10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return l5(charSequence, str, z10, i10);
            }
        }
        Iterable iterableL0 = SequencesKt.l0(s4(charSequence, delimiters, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(iterableL0, 10));
        Iterator it = ((SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1) iterableL0).iterator();
        while (it.hasNext()) {
            arrayList.add(G5(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    @InlineOnly
    private static final String k6(String str) {
        Intrinsics.p(str, "<this>");
        return h6(str).toString();
    }

    @InlineOnly
    private static final boolean l3(CharSequence charSequence, Regex regex) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(regex, "regex");
        return regex.c(charSequence);
    }

    @qd.l
    public static final CharSequence l4(@qd.l CharSequence charSequence, int i10, char c10) {
        Intrinsics.p(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(y4.a("Desired length ", i10, " is less than zero."));
        }
        if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i10);
        int length = i10 - charSequence.length();
        int i11 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c10);
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        sb2.append(charSequence);
        return sb2;
    }

    private static final List<String> l5(CharSequence charSequence, String str, boolean z10, int i10) {
        h5(i10);
        int length = 0;
        int iF3 = F3(charSequence, str, 0, z10);
        if (iF3 == -1 || i10 == 1) {
            return CollectionsKt.l(charSequence.toString());
        }
        boolean z11 = i10 > 0;
        int i11 = 10;
        if (z11 && i10 <= 10) {
            i11 = i10;
        }
        ArrayList arrayList = new ArrayList(i11);
        do {
            arrayList.add(charSequence.subSequence(length, iF3).toString());
            length = str.length() + iF3;
            if (z11 && arrayList.size() == i10 - 1) {
                break;
            }
            iF3 = F3(charSequence, str, length, z10);
        } while (iF3 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    @qd.l
    public static final String l6(@qd.l String str, @qd.l Function1<? super Character, Boolean> predicate) {
        CharSequence charSequenceSubSequence;
        Intrinsics.p(str, "<this>");
        Intrinsics.p(predicate, "predicate");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (!predicate.invoke(Character.valueOf(str.charAt(length))).booleanValue()) {
                    charSequenceSubSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i10 < 0) {
                    break;
                }
                length = i10;
            }
            charSequenceSubSequence = "";
        } else {
            charSequenceSubSequence = "";
        }
        return charSequenceSubSequence.toString();
    }

    public static /* synthetic */ boolean m3(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return j3(charSequence, c10, z10);
    }

    @qd.l
    public static String m4(@qd.l String str, int i10, char c10) {
        Intrinsics.p(str, "<this>");
        return l4(str, i10, c10).toString();
    }

    static /* synthetic */ List m5(CharSequence charSequence, Regex regex, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(regex, "regex");
        return regex.s(charSequence, i10);
    }

    @qd.l
    public static String m6(@qd.l String str, @qd.l char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics.p(str, "<this>");
        Intrinsics.p(chars, "chars");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (!ArraysKt.w8(chars, str.charAt(length))) {
                    charSequenceSubSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i10 < 0) {
                    break;
                }
                length = i10;
            }
            charSequenceSubSequence = "";
        } else {
            charSequenceSubSequence = "";
        }
        return charSequenceSubSequence.toString();
    }

    public static /* synthetic */ boolean n3(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return k3(charSequence, charSequence2, z10);
    }

    public static /* synthetic */ CharSequence n4(CharSequence charSequence, int i10, char c10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c10 = StringUtil.SPACE;
        }
        return l4(charSequence, i10, c10);
    }

    public static /* synthetic */ List n5(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return j5(charSequence, cArr, z10, i10);
    }

    @qd.l
    public static final CharSequence n6(@qd.l CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!b.r(charSequence.charAt(i10))) {
                return charSequence.subSequence(i10, charSequence.length());
            }
        }
        return "";
    }

    public static final boolean o3(@qd.m CharSequence charSequence, @qd.m CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return s.c2((String) charSequence, (String) charSequence2, true);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!c.J(charSequence.charAt(i10), charSequence2.charAt(i10), true)) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ String o4(String str, int i10, char c10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c10 = StringUtil.SPACE;
        }
        return m4(str, i10, c10);
    }

    public static /* synthetic */ List o5(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return k5(charSequence, strArr, z10, i10);
    }

    @qd.l
    public static final CharSequence o6(@qd.l CharSequence charSequence, @qd.l Function1<? super Character, Boolean> function1) {
        int iA = x.a(charSequence, "<this>", function1, "predicate");
        for (int i10 = 0; i10 < iA; i10++) {
            if (!((Boolean) y.a(charSequence, i10, function1)).booleanValue()) {
                return charSequence.subSequence(i10, charSequence.length());
            }
        }
        return "";
    }

    public static final boolean p3(@qd.m CharSequence charSequence, @qd.m CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return Intrinsics.g(charSequence, charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (charSequence.charAt(i10) != charSequence2.charAt(i10)) {
                return false;
            }
        }
        return true;
    }

    private static final Sequence<IntRange> p4(CharSequence charSequence, final char[] cArr, int i10, final boolean z10, int i11) {
        h5(i11);
        return new DelimitedRangesSequence(charSequence, i10, i11, new Function2() { // from class: kotlin.text.u
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return StringsKt__StringsKt.t4(cArr, z10, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final Sequence<String> p5(CharSequence charSequence, Regex regex, int i10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(regex, "regex");
        return regex.u(charSequence, i10);
    }

    @qd.l
    public static final CharSequence p6(@qd.l CharSequence charSequence, @qd.l char... chars) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(chars, "chars");
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!ArraysKt.w8(chars, charSequence.charAt(i10))) {
                return charSequence.subSequence(i10, charSequence.length());
            }
        }
        return "";
    }

    public static final boolean q3(@qd.l CharSequence charSequence, char c10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        return charSequence.length() > 0 && c.J(charSequence.charAt(A3(charSequence)), c10, z10);
    }

    private static final Sequence<IntRange> q4(CharSequence charSequence, String[] strArr, int i10, final boolean z10, int i11) {
        h5(i11);
        final List listT = ArraysKt.t(strArr);
        return new DelimitedRangesSequence(charSequence, i10, i11, new Function2() { // from class: kotlin.text.v
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return StringsKt__StringsKt.u4(listT, z10, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    @qd.l
    public static final Sequence<String> q5(@qd.l final CharSequence charSequence, @qd.l char[] delimiters, boolean z10, int i10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(delimiters, "delimiters");
        return SequencesKt.N1(r4(charSequence, delimiters, 0, z10, i10, 2, null), new Function1() { // from class: kotlin.text.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StringsKt__StringsKt.w5(charSequence, (IntRange) obj);
            }
        });
    }

    @InlineOnly
    private static final String q6(String str) {
        Intrinsics.p(str, "<this>");
        return n6(str).toString();
    }

    public static final boolean r3(@qd.l CharSequence charSequence, @qd.l CharSequence suffix, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(suffix, "suffix");
        return (!z10 && (charSequence instanceof String) && (suffix instanceof String)) ? s.b2((String) charSequence, (String) suffix, false, 2, null) : v4(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z10);
    }

    static /* synthetic */ Sequence r4(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return p4(charSequence, cArr, i10, z10, i11);
    }

    @qd.l
    public static final Sequence<String> r5(@qd.l final CharSequence charSequence, @qd.l String[] delimiters, boolean z10, int i10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(delimiters, "delimiters");
        return SequencesKt.N1(s4(charSequence, delimiters, 0, z10, i10, 2, null), new Function1() { // from class: kotlin.text.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StringsKt__StringsKt.v5(charSequence, (IntRange) obj);
            }
        });
    }

    @qd.l
    public static final String r6(@qd.l String str, @qd.l Function1<? super Character, Boolean> predicate) {
        CharSequence charSequenceSubSequence;
        Intrinsics.p(str, "<this>");
        Intrinsics.p(predicate, "predicate");
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                charSequenceSubSequence = "";
                break;
            }
            if (!predicate.invoke(Character.valueOf(str.charAt(i10))).booleanValue()) {
                charSequenceSubSequence = str.subSequence(i10, str.length());
                break;
            }
            i10++;
        }
        return charSequenceSubSequence.toString();
    }

    public static /* synthetic */ boolean s3(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return q3(charSequence, c10, z10);
    }

    static /* synthetic */ Sequence s4(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return q4(charSequence, strArr, i10, z10, i11);
    }

    static /* synthetic */ Sequence s5(CharSequence charSequence, Regex regex, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(regex, "regex");
        return regex.u(charSequence, i10);
    }

    @qd.l
    public static String s6(@qd.l String str, @qd.l char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics.p(str, "<this>");
        Intrinsics.p(chars, "chars");
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                charSequenceSubSequence = "";
                break;
            }
            if (!ArraysKt.w8(chars, str.charAt(i10))) {
                charSequenceSubSequence = str.subSequence(i10, str.length());
                break;
            }
            i10++;
        }
        return charSequenceSubSequence.toString();
    }

    public static /* synthetic */ boolean t3(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return r3(charSequence, charSequence2, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair t4(char[] cArr, boolean z10, CharSequence DelimitedRangesSequence, int i10) {
        Intrinsics.p(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        int iL3 = L3(DelimitedRangesSequence, cArr, i10, z10);
        if (iL3 < 0) {
            return null;
        }
        return new Pair(Integer.valueOf(iL3), 1);
    }

    public static /* synthetic */ Sequence t5(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return q5(charSequence, cArr, z10, i10);
    }

    @qd.m
    public static final Pair<Integer, String> u3(@qd.l CharSequence charSequence, @qd.l Collection<String> strings, int i10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(strings, "strings");
        return v3(charSequence, strings, i10, z10, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair u4(List list, boolean z10, CharSequence DelimitedRangesSequence, int i10) {
        Intrinsics.p(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        Pair<Integer, String> pairV3 = v3(DelimitedRangesSequence, list, i10, z10, false);
        if (pairV3 != null) {
            return new Pair(pairV3.e(), Integer.valueOf(pairV3.f().length()));
        }
        return null;
    }

    public static /* synthetic */ Sequence u5(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return r5(charSequence, strArr, z10, i10);
    }

    private static final Pair<Integer, String> v3(CharSequence charSequence, Collection<String> collection, int i10, boolean z10, boolean z11) {
        IntProgression intProgressionK0;
        Object next;
        boolean z12;
        Object next2;
        if (!z10 && collection.size() == 1) {
            String str = (String) CollectionsKt.k5(collection);
            int iJ3 = !z11 ? J3(charSequence, str, i10, false, 4, null) : Y3(charSequence, str, i10, false, 4, null);
            if (iJ3 < 0) {
                return null;
            }
            return new Pair<>(Integer.valueOf(iJ3), str);
        }
        if (z11) {
            int iA3 = A3(charSequence);
            if (i10 <= iA3) {
                iA3 = i10;
            }
            intProgressionK0 = RangesKt.k0(iA3, 0);
        } else {
            intProgressionK0 = new IntRange(i10 >= 0 ? i10 : 0, charSequence.length(), 1);
        }
        if (charSequence instanceof String) {
            int iJ = intProgressionK0.j();
            int iL = intProgressionK0.l();
            int iM = intProgressionK0.m();
            if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
                int i11 = iJ;
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z12 = z10;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z12 = z10;
                        if (s.s2(str2, 0, (String) charSequence, i11, str2.length(), z12)) {
                            break;
                        }
                        z10 = z12;
                    }
                    String str3 = (String) next2;
                    if (str3 == null) {
                        if (i11 == iL) {
                            break;
                        }
                        i11 += iM;
                        z10 = z12;
                    } else {
                        return new Pair<>(Integer.valueOf(i11), str3);
                    }
                }
            }
        } else {
            boolean z13 = z10;
            int iJ2 = intProgressionK0.j();
            int iL2 = intProgressionK0.l();
            int iM2 = intProgressionK0.m();
            if ((iM2 > 0 && iJ2 <= iL2) || (iM2 < 0 && iL2 <= iJ2)) {
                int i12 = iJ2;
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        boolean z14 = z13;
                        z13 = z14;
                        if (v4(str4, 0, charSequence, i12, str4.length(), z14)) {
                            break;
                        }
                    }
                    String str5 = (String) next;
                    if (str5 == null) {
                        if (i12 == iL2) {
                            break;
                        }
                        i12 += iM2;
                    } else {
                        return new Pair<>(Integer.valueOf(i12), str5);
                    }
                }
            }
        }
        return null;
    }

    public static final boolean v4(@qd.l CharSequence charSequence, int i10, @qd.l CharSequence other, int i11, int i12, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(other, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > other.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!c.J(charSequence.charAt(i10 + i13), other.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String v5(CharSequence charSequence, IntRange it) {
        Intrinsics.p(it, "it");
        return G5(charSequence, it);
    }

    public static /* synthetic */ Pair w3(CharSequence charSequence, Collection collection, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return u3(charSequence, collection, i10, z10);
    }

    @qd.l
    public static final CharSequence w4(@qd.l CharSequence charSequence, @qd.l CharSequence prefix) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(prefix, "prefix");
        return C5(charSequence, prefix, false, 2, null) ? charSequence.subSequence(prefix.length(), charSequence.length()) : charSequence.subSequence(0, charSequence.length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String w5(CharSequence charSequence, IntRange it) {
        Intrinsics.p(it, "it");
        return G5(charSequence, it);
    }

    @qd.m
    public static final Pair<Integer, String> x3(@qd.l CharSequence charSequence, @qd.l Collection<String> strings, int i10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(strings, "strings");
        return v3(charSequence, strings, i10, z10, true);
    }

    @qd.l
    public static String x4(@qd.l String str, @qd.l CharSequence prefix) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(prefix, "prefix");
        if (!C5(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean x5(@qd.l CharSequence charSequence, char c10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        return charSequence.length() > 0 && c.J(charSequence.charAt(0), c10, z10);
    }

    public static /* synthetic */ Pair y3(CharSequence charSequence, Collection collection, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = A3(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return x3(charSequence, collection, i10, z10);
    }

    @qd.l
    public static final CharSequence y4(@qd.l CharSequence charSequence, int i10, int i11) {
        Intrinsics.p(charSequence, "<this>");
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(androidx.compose.runtime.collection.e.a("End index (", i11, ") is less than start index (", i10, ")."));
        }
        if (i11 == i10) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(charSequence.length() - (i11 - i10));
        sb2.append(charSequence, 0, i10);
        sb2.append(charSequence, i11, charSequence.length());
        return sb2;
    }

    public static final boolean y5(@qd.l CharSequence charSequence, @qd.l CharSequence prefix, int i10, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(prefix, "prefix");
        return (!z10 && (charSequence instanceof String) && (prefix instanceof String)) ? s.I2((String) charSequence, (String) prefix, i10, false, 4, null) : v4(charSequence, i10, prefix, 0, prefix.length(), z10);
    }

    @qd.l
    public static final IntRange z3(@qd.l CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        return new IntRange(0, charSequence.length() - 1, 1);
    }

    @qd.l
    public static final CharSequence z4(@qd.l CharSequence charSequence, @qd.l IntRange range) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(range, "range");
        return y4(charSequence, range.B().intValue(), kotlin.collections.p.a(range, 1));
    }

    public static final boolean z5(@qd.l CharSequence charSequence, @qd.l CharSequence prefix, boolean z10) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(prefix, "prefix");
        return (!z10 && (charSequence instanceof String) && (prefix instanceof String)) ? s.J2((String) charSequence, (String) prefix, false, 2, null) : v4(charSequence, 0, prefix, 0, prefix.length(), z10);
    }
}