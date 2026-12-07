package androidx.compose.runtime;

import android.os.Trace;
import androidx.compose.runtime.external.kotlinx.collections.immutable.h;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.s0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import e0.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: LinkComposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Æ\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002ú\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0004Ð\u0001«\u0002BQ\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ8\u0010$\u001a\u00020\u00142\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\u0013\u0010#\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010!¢\u0006\u0002\b\"H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0014H\u0002¢\u0006\u0004\b*\u0010\u0016J\u000f\u0010+\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010\u0016J!\u0010.\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&2\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0014H\u0002¢\u0006\u0004\b0\u0010\u0016J\u001f\u00104\u001a\u00020\u00142\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020&H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u0010\u0016J\u000f\u00107\u001a\u00020\u0014H\u0002¢\u0006\u0004\b7\u0010\u0016J\u000f\u00109\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u001b\u0010=\u001a\u0002082\n\u0010<\u001a\u000601j\u0002`;H\u0002¢\u0006\u0004\b=\u0010>J+\u0010C\u001a\u00020\u00142\u001a\u0010B\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020A\u0012\u0006\u0012\u0004\u0018\u00010A0@0?H\u0003¢\u0006\u0004\bC\u0010DJg\u0010L\u001a\u00028\u0000\"\u0004\b\u0000\u0010E2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010F2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010F2\f\b\u0002\u0010I\u001a\u000601j\u0002`;2\u001c\b\u0002\u0010J\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0@0?2\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0002¢\u0006\u0004\bL\u0010MJ9\u0010R\u001a\u00020\u00142\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0N2\u0006\u0010O\u001a\u0002082\b\u0010P\u001a\u0004\u0018\u00010\u001f2\u0006\u0010Q\u001a\u00020&H\u0003¢\u0006\u0004\bR\u0010SJ\u001b\u0010V\u001a\u00020&2\n\u0010<\u001a\u00060Tj\u0002`UH\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u0014H\u0003¢\u0006\u0004\bX\u0010\u0016J\u000f\u0010Y\u001a\u00020\u0014H\u0002¢\u0006\u0004\bY\u0010\u0016J\u001b\u0010[\u001a\u00020\u00142\n\u0010Z\u001a\u00060Tj\u0002`UH\u0002¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00142\u0006\u0010]\u001a\u000208H\u0002¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\u0014H\u0002¢\u0006\u0004\b`\u0010\u0016J\u001b\u0010b\u001a\u00020\u00142\n\u0010a\u001a\u00060Tj\u0002`UH\u0002¢\u0006\u0004\bb\u0010\\J\u0017\u0010d\u001a\u00020\u00142\u0006\u0010c\u001a\u00020&H\u0002¢\u0006\u0004\bd\u0010)J\u001b\u0010e\u001a\u00020\u001e2\n\u0010<\u001a\u000601j\u0002`;H\u0002¢\u0006\u0004\be\u0010fJ\u001b\u0010g\u001a\u00020&2\n\u0010<\u001a\u000601j\u0002`;H\u0002¢\u0006\u0004\bg\u0010hJ\u001b\u0010i\u001a\u0002012\n\u0010<\u001a\u000601j\u0002`;H\u0002¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u0014H\u0002¢\u0006\u0004\bk\u0010\u0016J\u000f\u0010l\u001a\u00020\u0014H\u0002¢\u0006\u0004\bl\u0010\u0016J3\u0010r\u001a\u00020\u00142\u0006\u0010m\u001a\u0002012\b\u0010n\u001a\u0004\u0018\u00010\u001f2\u0006\u0010p\u001a\u00020o2\b\u0010q\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\br\u0010sJ\u0018\u0010t\u001a\u00020\u00142\u0006\u0010m\u001a\u000201H\u0082\b¢\u0006\u0004\bt\u0010uJ!\u0010w\u001a\u00020\u00142\u0006\u0010m\u001a\u0002012\b\u0010v\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\bw\u0010xJ!\u0010y\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&2\b\u0010q\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020\u0014H\u0002¢\u0006\u0004\b{\u0010\u0016J'\u0010~\u001a\b\u0012\u0004\u0012\u00020}0?2\u0006\u0010<\u001a\u0002012\b\u0010|\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b~\u0010\u007fJ)\u0010\u0083\u0001\u001a\u00020\u00142\f\u0010\u0081\u0001\u001a\u00070Tj\u0003`\u0080\u00012\u0007\u0010\u0082\u0001\u001a\u000201H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J)\u0010\u0087\u0001\u001a\u00020\u00142\f\u0010\u0085\u0001\u001a\u00070Tj\u0003`\u0080\u00012\u0007\u0010\u0086\u0001\u001a\u000201H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0084\u0001J$\u0010\u008a\u0001\u001a\u0002082\u0007\u0010\u0088\u0001\u001a\u0002082\u0007\u0010\u0089\u0001\u001a\u000208H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001d\u0010\u008d\u0001\u001a\u00020\u00142\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J \u0010\u008f\u0001\u001a\u0002012\f\u0010\u0085\u0001\u001a\u00070Tj\u0003`\u0080\u0001H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001a\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001f*\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J1\u0010\u0095\u0001\u001a\u00028\u0000\"\u0004\b\u0000\u0010E2\b\u0010\u0094\u0001\u001a\u00030\u0093\u00012\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0082\b¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001b\u0010\u0098\u0001\u001a\u00020\u00142\u0007\u0010\u0097\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J+\u0010\u009c\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u009b\u0001\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u009a\u00012\u0007\u0010\u0097\u0001\u001a\u00020\u001eH\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J9\u0010 \u0001\u001a\u00020\u00142\u0007\u0010\u009e\u0001\u001a\u0002012\u0007\u0010\u009f\u0001\u001a\u0002012\b\u0010v\u001a\u0004\u0018\u00010\u001f2\b\u0010q\u001a\u0004\u0018\u00010\u001fH\u0082\b¢\u0006\u0006\b \u0001\u0010¡\u0001J%\u0010¢\u0001\u001a\u00020\u00142\u0007\u0010\u009e\u0001\u001a\u0002012\u0007\u0010\u009f\u0001\u001a\u000201H\u0082\b¢\u0006\u0006\b¢\u0001\u0010£\u0001J9\u0010¤\u0001\u001a\u00020\u00142\u0007\u0010\u009e\u0001\u001a\u0002012\u0007\u0010\u009f\u0001\u001a\u0002012\b\u0010v\u001a\u0004\u0018\u00010\u001f2\b\u0010q\u001a\u0004\u0018\u00010\u001fH\u0082\b¢\u0006\u0006\b¤\u0001\u0010¡\u0001J%\u0010¥\u0001\u001a\u00020\u00142\u0007\u0010\u009e\u0001\u001a\u0002012\u0007\u0010\u009f\u0001\u001a\u000201H\u0082\b¢\u0006\u0006\b¥\u0001\u0010£\u0001J\u0011\u0010¦\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¦\u0001\u0010\u0016J\u0011\u0010§\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b§\u0001\u0010\u0016J\u0011\u0010¨\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¨\u0001\u0010\u0016J\u0011\u0010©\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b©\u0001\u0010\u0016J\u0011\u0010ª\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bª\u0001\u0010\u0016J\u0012\u0010«\u0001\u001a\u00020&H\u0010¢\u0006\u0006\b«\u0001\u0010¬\u0001J \u0010\u00ad\u0001\u001a\u00020\u00142\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00140!H\u0010¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001c\u0010°\u0001\u001a\u00020\u00142\b\u0010\u0097\u0001\u001a\u00030¯\u0001H\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001JJ\u0010¶\u0001\u001a\u00020\u0014\"\u0005\b\u0000\u0010²\u0001\"\u0005\b\u0001\u0010³\u00012\u0007\u0010\u008c\u0001\u001a\u00028\u00002\u001f\u0010K\u001a\u001b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00140´\u0001¢\u0006\u0003\bµ\u0001H\u0016¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u0012\u0010¸\u0001\u001a\u00020\u0004H\u0017¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u001d\u0010º\u0001\u001a\u00020&2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0006\bº\u0001\u0010»\u0001J\u001d\u0010¼\u0001\u001a\u00020&2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0006\b¼\u0001\u0010»\u0001J\u001c\u0010¾\u0001\u001a\u00020&2\b\u0010\u008c\u0001\u001a\u00030½\u0001H\u0016¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u001c\u0010²\u0001\u001a\u00020&2\b\u0010\u008c\u0001\u001a\u00030À\u0001H\u0016¢\u0006\u0006\b²\u0001\u0010Á\u0001J\u001c\u0010Ã\u0001\u001a\u00020&2\b\u0010\u008c\u0001\u001a\u00030Â\u0001H\u0016¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u001b\u0010Å\u0001\u001a\u00020&2\u0007\u0010\u008c\u0001\u001a\u00020&H\u0016¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u001a\u0010E\u001a\u00020&2\b\u0010\u008c\u0001\u001a\u00030Ç\u0001H\u0016¢\u0006\u0005\bE\u0010È\u0001J\u001a\u0010É\u0001\u001a\u00020&2\u0007\u0010\u008c\u0001\u001a\u00020TH\u0016¢\u0006\u0005\bÉ\u0001\u0010WJ\u001c\u0010Ë\u0001\u001a\u00020&2\b\u0010\u008c\u0001\u001a\u00030Ê\u0001H\u0016¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u001a\u0010³\u0001\u001a\u00020&2\u0007\u0010\u008c\u0001\u001a\u000201H\u0016¢\u0006\u0005\b³\u0001\u0010hJ\u0011\u0010Í\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bÍ\u0001\u0010\u0016JE\u0010Ð\u0001\u001a\u00020\u00142\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\u0011\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00140!¢\u0006\u0002\b\"2\n\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u0001H\u0011¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J(\u0010Ó\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010³\u00012\r\u0010m\u001a\t\u0012\u0004\u0012\u00028\u00000Ò\u0001H\u0017¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J(\u0010Ö\u0001\u001a\u00020\u0014\"\u0005\b\u0000\u0010³\u00012\r\u0010Õ\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0006\bÖ\u0001\u0010®\u0001J\u0011\u0010×\u0001\u001a\u00020\u0014H\u0010¢\u0006\u0005\b×\u0001\u0010\u0016J\u001a\u0010Ù\u0001\u001a\u00020\u00142\u0007\u0010Ø\u0001\u001a\u00020&H\u0016¢\u0006\u0005\bÙ\u0001\u0010)J\u0011\u0010Ú\u0001\u001a\u00020\u0014H\u0010¢\u0006\u0005\bÚ\u0001\u0010\u0016J\u0011\u0010Û\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bÛ\u0001\u0010\u0016J\u0011\u0010Ü\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bÜ\u0001\u0010\u0016J\u0011\u0010Ý\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bÝ\u0001\u0010\u0016J\u0011\u0010Þ\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bÞ\u0001\u0010\u0016J\u0011\u0010ß\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bß\u0001\u0010\u0016J\u0015\u0010á\u0001\u001a\u0005\u0018\u00010à\u0001H\u0016¢\u0006\u0006\bá\u0001\u0010â\u0001J\u0011\u0010ã\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bã\u0001\u0010\u0016J\u0011\u0010ä\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bä\u0001\u0010\u0016J\u0011\u0010å\u0001\u001a\u00020\u0014H\u0010¢\u0006\u0005\bå\u0001\u0010\u0016J\u0011\u0010æ\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bæ\u0001\u0010\u0016J\u001e\u0010è\u0001\u001a\u00020\u00142\u000b\u0010ç\u0001\u001a\u000601j\u0002`;H\u0016¢\u0006\u0005\bè\u0001\u0010uJ)\u0010é\u0001\u001a\u00020\u00142\u000b\u0010\u008c\u0001\u001a\u0006\u0012\u0002\b\u00030N2\b\u0010P\u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0006\bé\u0001\u0010ê\u0001J-\u0010ë\u0001\u001a\u00020\u00142\u001a\u0010B\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020A\u0012\u0006\u0012\u0004\u0018\u00010A0@0?H\u0017¢\u0006\u0005\bë\u0001\u0010DJ(\u0010î\u0001\u001a\u00020\u001f2\t\u0010ì\u0001\u001a\u0004\u0018\u00010\u001f2\t\u0010í\u0001\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0006\bî\u0001\u0010ï\u0001J\u0012\u0010ð\u0001\u001a\u000201H\u0011¢\u0006\u0006\bð\u0001\u0010ñ\u0001J\u0018\u0010ò\u0001\u001a\b\u0012\u0004\u0012\u00020}0?H\u0010¢\u0006\u0006\bò\u0001\u0010ó\u0001J2\u0010ô\u0001\u001a\u00020&2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d2\n\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u0001H\u0011¢\u0006\u0006\bô\u0001\u0010õ\u0001J!\u0010÷\u0001\u001a\u00020\u00142\r\u0010ö\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140!H\u0017¢\u0006\u0006\b÷\u0001\u0010®\u0001J\u0014\u0010ø\u0001\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0006\bø\u0001\u0010ù\u0001J$\u0010ü\u0001\u001a\u00020&2\u0007\u0010ú\u0001\u001a\u00020&2\u0007\u0010û\u0001\u001a\u000201H\u0017¢\u0006\u0006\bü\u0001\u0010ý\u0001J\u0011\u0010þ\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bþ\u0001\u0010\u0016J\u0011\u0010ÿ\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bÿ\u0001\u0010\u0016J\"\u0010\u0082\u0002\u001a\u00030\u0081\u00022\r\u0010\u0080\u0002\u001a\b\u0012\u0004\u0012\u00020\u00140!H\u0016¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J\u001c\u0010\u0086\u0002\u001a\u00020\u00142\b\u0010\u0085\u0002\u001a\u00030\u0084\u0002H\u0016¢\u0006\u0006\b\u0086\u0002\u0010\u0087\u0002J\u0011\u0010\u0088\u0002\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u0088\u0002\u0010\u0016J$\u0010\u0089\u0002\u001a\u00020\u00142\u0006\u0010m\u001a\u0002012\b\u0010\u0085\u0002\u001a\u00030\u0084\u0002H\u0016¢\u0006\u0006\b\u0089\u0002\u0010\u008a\u0002J\u0012\u0010\u008b\u0002\u001a\u000201H\u0010¢\u0006\u0006\b\u008b\u0002\u0010ñ\u0001J\u001d\u0010\u008c\u0002\u001a\u00020\u001a2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u001fH\u0010¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002J\u0011\u0010\u008e\u0002\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u008e\u0002\u0010\u0016J\u0011\u0010\u008f\u0002\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u008f\u0002\u0010\u0016J \u0010\u0091\u0002\u001a\u00020\u00142\f\u0010\u008c\u0001\u001a\u0007\u0012\u0002\b\u00030\u0090\u0002H\u0017¢\u0006\u0006\b\u0091\u0002\u0010\u0092\u0002J)\u0010\u0095\u0002\u001a\u00020\u00142\u0015\u0010\u0094\u0002\u001a\u0010\u0012\u000b\b\u0001\u0012\u0007\u0012\u0002\b\u00030\u0090\u00020\u0093\u0002H\u0017¢\u0006\u0006\b\u0095\u0002\u0010\u0096\u0002J\u0019\u0010\u0097\u0002\u001a\u00020\u00142\u0006\u0010m\u001a\u000201H\u0016¢\u0006\u0005\b\u0097\u0002\u0010uJ\u0019\u0010\u0098\u0002\u001a\u00020\u00142\u0006\u0010m\u001a\u000201H\u0016¢\u0006\u0005\b\u0098\u0002\u0010uJ\u001b\u0010\u009a\u0002\u001a\u00030\u0099\u00022\u0006\u0010m\u001a\u000201H\u0016¢\u0006\u0006\b\u009a\u0002\u0010\u009b\u0002J#\u0010\u009c\u0002\u001a\u00020\u00142\u0006\u0010m\u001a\u0002012\b\u0010v\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0005\b\u009c\u0002\u0010xJ\u0011\u0010\u009d\u0002\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u009d\u0002\u0010\u0016J\u0011\u0010\u009e\u0002\u001a\u00020\u0014H\u0010¢\u0006\u0005\b\u009e\u0002\u0010\u0016J#\u0010\u009f\u0002\u001a\u00020\u00142\u0006\u0010m\u001a\u0002012\b\u0010v\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0005\b\u009f\u0002\u0010xJ&\u0010¡\u0002\u001a\u00020&2\u0007\u0010\u0097\u0001\u001a\u00020\u001e2\t\u0010 \u0002\u001a\u0004\u0018\u00010\u001fH\u0010¢\u0006\u0006\b¡\u0002\u0010¢\u0002J&\u0010£\u0002\u001a\u00020\u00142\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dH\u0010¢\u0006\u0006\b£\u0002\u0010¤\u0002J\u001d\u0010¥\u0002\u001a\u00020\u00142\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0006\b¥\u0002\u0010\u008e\u0001J\u0011\u0010¦\u0002\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¦\u0002\u0010\u0016J\u0011\u0010§\u0002\u001a\u00020\u0014H\u0010¢\u0006\u0005\b§\u0002\u0010\u0016J\u0014\u0010¨\u0002\u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0006\b¨\u0002\u0010ù\u0001J\u0014\u0010©\u0002\u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0006\b©\u0002\u0010ù\u0001J\u001d\u0010ª\u0002\u001a\u00020\u00142\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u001fH\u0001¢\u0006\u0006\bª\u0002\u0010\u008e\u0001J\u0011\u0010«\u0002\u001a\u00020\u0014H\u0010¢\u0006\u0005\b«\u0002\u0010\u0016J\u001d\u0010¬\u0002\u001a\u00020\u00142\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0006\b¬\u0002\u0010\u008e\u0001R\"\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b×\u0001\u0010\u00ad\u0002\u001a\u0006\b®\u0002\u0010¯\u0002R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010°\u0002R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010±\u0002R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010²\u0002R\u0018\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0002\u0010´\u0002R\u0018\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0002\u0010´\u0002R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0002\u0010·\u0002R\u001e\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0082\u0002\u0010¸\u0002\u001a\u0006\b¹\u0002\u0010º\u0002R\"\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0002\u0010¼\u0002R \u0010À\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010,0½\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0002\u0010¿\u0002R\u001b\u0010Â\u0002\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Á\u0002R\u0019\u0010Ä\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0002\u0010°\u0001R\u0019\u0010Å\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010°\u0001R\u0019\u0010\u009f\u0001\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010°\u0001R\u0018\u0010É\u0002\u001a\u00030Æ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0002\u0010È\u0002R\u001c\u0010Ì\u0002\u001a\u0005\u0018\u00010Ê\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010Ë\u0002R\u001c\u0010Î\u0002\u001a\u0005\u0018\u00010Ê\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0002\u0010Ë\u0002R\u0019\u0010Ï\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010þ\u0001R\u0019\u0010Ñ\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0002\u0010þ\u0001R\u0019\u0010Ò\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0002\u0010þ\u0001R\u0018\u0010Ô\u0002\u001a\u00030Æ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0002\u0010È\u0002R\u0019\u0010Ö\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Õ\u0002R\"\u0010Ù\u0002\u001a\u000b\u0012\u0004\u0012\u000208\u0018\u00010×\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ø\u0002R\u0019\u0010Ú\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010þ\u0001R\u0018\u0010Û\u0002\u001a\u00030Æ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0002\u0010È\u0002R\u0019\u0010Ü\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0002\u0010þ\u0001R\u0019\u0010Þ\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0002\u0010°\u0001R\u001b\u0010ß\u0002\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010Õ\u0002R*\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÿ\u0001\u0010à\u0002\u001a\u0006\bá\u0002\u0010â\u0002\"\u0006\bã\u0002\u0010ä\u0002R\u001a\u0010è\u0002\u001a\u00030å\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0002\u0010ç\u0002R\u0019\u0010é\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010þ\u0001R\u0018\u0010í\u0002\u001a\u00030ê\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0002\u0010ì\u0002R\u001c\u0010ð\u0002\u001a\u0005\u0018\u00010î\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010ï\u0002R\u0019\u0010ñ\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010°\u0001R\u001a\u0010ô\u0002\u001a\u00030ò\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010ó\u0002R\u0019\u0010õ\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010°\u0001R\u0019\u0010ö\u0002\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010°\u0001R(\u0010ù\u0002\u001a\u00020&8\u0010@\u0010X\u0090\u000e¢\u0006\u0017\n\u0006\b\u0098\u0002\u0010þ\u0001\u001a\u0006\b÷\u0002\u0010¬\u0001\"\u0005\bø\u0002\u0010)R\u0018\u0010ü\u0002\u001a\u00030ú\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0002\u0010û\u0002R\u001e\u0010ý\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0½\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010¿\u0002R*\u0010ÿ\u0002\u001a\u00020&2\u0007\u0010\u008c\u0001\u001a\u00020&8\u0010@RX\u0090\u000e¢\u0006\u0010\n\u0006\bÃ\u0001\u0010þ\u0001\u001a\u0006\bþ\u0002\u0010¬\u0001R)\u0010\u0081\u0003\u001a\u00020&2\u0007\u0010\u008c\u0001\u001a\u00020&8\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0005\bE\u0010þ\u0001\u001a\u0006\b\u0080\u0003\u0010¬\u0001R;\u0010\u0085\u0003\u001a\u00070Tj\u0003`\u0082\u00032\f\u0010\u008c\u0001\u001a\u00070Tj\u0003`\u0082\u00038\u0016@RX\u0097\u000e¢\u0006\u0017\n\u0006\bª\u0001\u0010ã\u0001\u0012\u0005\b\u0084\u0003\u0010\u0016\u001a\u0006\bÇ\u0002\u0010\u0083\u0003R+\u0010\u008a\u0003\u001a\u0004\u0018\u00010\u000b8\u0010@\u0010X\u0090\u000e¢\u0006\u0018\n\u0006\b³\u0001\u0010´\u0002\u001a\u0006\b\u0086\u0003\u0010\u0087\u0003\"\u0006\b\u0088\u0003\u0010\u0089\u0003R\u001c\u0010\u008c\u0003\u001a\u0005\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010\u008b\u0003R\"\u0010\u0091\u0003\u001a\u0005\u0018\u00010\u008d\u00038PX\u0090\u0004¢\u0006\u0010\n\u0006\b²\u0001\u0010\u008e\u0003\u001a\u0006\b\u008f\u0003\u0010\u0090\u0003R)\u00103\u001a\u00020&2\u0007\u0010\u008c\u0001\u001a\u00020&8\u0016@RX\u0096\u000e¢\u0006\u0010\n\u0006\b¾\u0001\u0010þ\u0001\u001a\u0006\b\u0092\u0003\u0010¬\u0001R'\u0010\u0097\u0003\u001a\u00030\u0093\u00038\u0016X\u0097\u0004¢\u0006\u0017\n\u0006\bË\u0001\u0010\u0094\u0003\u0012\u0005\bÍ\u0002\u0010\u0016\u001a\u0006\b\u0095\u0003\u0010\u0096\u0003R\u0017\u0010\u009a\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0098\u0003\u0010\u0099\u0003R\u0017\u0010\u009c\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009b\u0003\u0010\u0099\u0003R\u0017\u0010\u009d\u0003\u001a\u00020&8PX\u0090\u0004¢\u0006\b\u001a\u0006\b³\u0002\u0010¬\u0001R\u0019\u0010\u009f\u0003\u001a\u0004\u0018\u00010\u001e8PX\u0090\u0004¢\u0006\b\u001a\u0006\bµ\u0002\u0010\u009e\u0003R\u0017\u0010 \u0003\u001a\u00020&8VX\u0096\u0004¢\u0006\b\u001a\u0006\bë\u0002\u0010¬\u0001R\u001a\u0010£\u0003\u001a\u0005\u0018\u00010¯\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¡\u0003\u0010¢\u0003R\u0019\u0010¤\u0003\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÝ\u0002\u0010ù\u0001R\u0017\u0010¥\u0003\u001a\u00020&8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÃ\u0002\u0010¬\u0001R\u0018\u0010¨\u0003\u001a\u00030î\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b¦\u0003\u0010§\u0003R\u0018\u0010«\u0003\u001a\u00030©\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bÐ\u0002\u0010ª\u0003R\u001b\u0010¬\u0003\u001a\u000601j\u0002`;8VX\u0096\u0004¢\u0006\b\u001a\u0006\b»\u0002\u0010ñ\u0001R\u0017\u0010®\u0003\u001a\u00020&8PX\u0090\u0004¢\u0006\b\u001a\u0006\b\u00ad\u0003\u0010¬\u0001¨\u0006¯\u0003"}, d2 = {"Landroidx/compose/runtime/u3;", "Landroidx/compose/runtime/e3;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/m0;", "parentContext", "", "Landroidx/compose/runtime/f7;", "abandonSet", "Landroidx/compose/runtime/composer/linkbuffer/r;", "slotTable", "Landroidx/compose/runtime/o;", "changes", "lateChanges", "Landroidx/compose/runtime/b1;", "observerHolder", "Landroidx/compose/runtime/p0;", "composition", "<init>", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/m0;Ljava/util/Set;Landroidx/compose/runtime/composer/linkbuffer/r;Landroidx/compose/runtime/o;Landroidx/compose/runtime/o;Landroidx/compose/runtime/b1;Landroidx/compose/runtime/p0;)V", "", "c1", "()V", "g1", "h1", "i1", "Landroidx/compose/runtime/tooling/a;", "l1", "()Landroidx/compose/runtime/tooling/a;", "Landroidx/compose/runtime/collection/i;", "Landroidx/compose/runtime/m6;", "", "invalidationsRequested", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "content", "m1", "(Landroidx/collection/r2;Lkotlin/jvm/functions/Function2;)V", "", "isNode", "o1", "(Z)V", "p1", "q1", "Landroidx/compose/runtime/x3;", "newPending", "s1", "(ZLandroidx/compose/runtime/x3;)V", "u1", "", "expectedNodeCount", "inserting", "v1", "(IZ)V", "r1", "x1", "Landroidx/compose/runtime/y5;", "j1", "()Landroidx/compose/runtime/y5;", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "group", "k1", "(I)Landroidx/compose/runtime/y5;", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/v4;", "references", "C1", "(Ljava/util/List;)V", "R", "Landroidx/compose/runtime/j1;", "from", "to", "address", "invalidations", "block", "N1", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/j1;ILjava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroidx/compose/runtime/c4;", "locals", "parameter", "force", "F1", "(Landroidx/compose/runtime/c4;Landroidx/compose/runtime/y5;Ljava/lang/Object;Z)V", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "J1", "(J)Z", "P1", "Q1", "source", "R1", "(J)V", "providers", "S1", "(Landroidx/compose/runtime/y5;)V", "T1", "groupBeingRemoved", "U1", "dispose", "a2", "Y1", "(I)Landroidx/compose/runtime/m6;", "Z1", "(I)Z", "M1", "(I)I", "e2", "f2", "key", "objectKey", "Le0/c;", "kind", "data", "i2", "(ILjava/lang/Object;ILjava/lang/Object;)V", "j2", "(I)V", "dataKey", "k2", "(ILjava/lang/Object;)V", "l2", "(ZLjava/lang/Object;)V", "m2", "dataOffset", "Landroidx/compose/runtime/tooling/d;", "g2", "(ILjava/lang/Integer;)Ljava/util/List;", "Landroidx/compose/runtime/VirtualGroupHandle;", "virtualGroup", "count", "p2", "(JI)V", "virtualHandle", "newCount", "u2", "parentScope", "currentProviders", "v2", "(Landroidx/compose/runtime/y5;Landroidx/compose/runtime/y5;)Landroidx/compose/runtime/y5;", "value", "w2", "(Ljava/lang/Object;)V", "y2", "(J)I", "n2", "(Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/compose/runtime/composer/linkbuffer/e0;", "reader", "B2", "(Landroidx/compose/runtime/composer/linkbuffer/e0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "scope", "t1", "(Landroidx/compose/runtime/m6;)V", "Lkotlin/Function1;", "Landroidx/compose/runtime/l0;", "w1", "(Landroidx/compose/runtime/m6;)Lkotlin/jvm/functions/Function1;", "groupKey", "rGroupIndex", "q2", "(IILjava/lang/Object;Ljava/lang/Object;)V", "r2", "(II)V", "s2", "t2", "z2", "A2", "x0", "l0", "S", "f", "()Z", "O0", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/k6;", "I", "(Landroidx/compose/runtime/k6;)V", "V", "T", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "p", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "K", "()Landroidx/compose/runtime/m0;", "M", "(Ljava/lang/Object;)Z", "t0", "", "W", "(C)Z", "", "(B)Z", "", "Q", "(S)Z", "P", "(Z)Z", "", "(F)Z", "U", "", "X", "(D)Z", "n0", "Landroidx/compose/runtime/p7;", "shouldPause", "b", "(Landroidx/collection/r2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/p7;)V", "Landroidx/compose/runtime/r0;", "f0", "(Landroidx/compose/runtime/r0;)Ljava/lang/Object;", "factory", "z0", "c", "changed", "m", "d", "i0", "y", "x", "B0", "F0", "Landroidx/compose/runtime/o7;", "c0", "()Landroidx/compose/runtime/o7;", "J", "p0", "e", "E0", "marker", "t", "k0", "(Landroidx/compose/runtime/c4;Ljava/lang/Object;)V", "o", "left", "right", "d0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "M0", "()I", "N0", "()Ljava/util/List;", "P0", "(Landroidx/collection/r2;Landroidx/compose/runtime/p7;)Z", "effect", "z", "r0", "()Ljava/lang/Object;", "parametersChanged", "flags", "r", "(ZI)Z", "Z", "E", "action", "Landroidx/compose/runtime/m;", "j", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;", "", "sourceInformation", "D", "(Ljava/lang/String;)V", "L", "G", "(ILjava/lang/String;)V", "R0", "Q0", "(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/a;", "u0", "e0", "Landroidx/compose/runtime/h6;", "y0", "(Landroidx/compose/runtime/h6;)V", "", "values", "O", "([Landroidx/compose/runtime/h6;)V", "q0", "N", "Landroidx/compose/runtime/h0;", "a0", "(I)Landroidx/compose/runtime/h0;", "B", "A", "S0", "v0", "instance", "T0", "(Landroidx/compose/runtime/m6;Ljava/lang/Object;)Z", "U0", "(Landroidx/collection/r2;)V", "h0", "v", "V0", "K1", "L1", "x2", "a", "o2", "Landroidx/compose/runtime/h;", "b0", "()Landroidx/compose/runtime/h;", "Landroidx/compose/runtime/m0;", "Ljava/util/Set;", "Landroidx/compose/runtime/composer/linkbuffer/r;", "g", "Landroidx/compose/runtime/o;", "h", "i", "Landroidx/compose/runtime/b1;", "Landroidx/compose/runtime/p0;", "y1", "()Landroidx/compose/runtime/p0;", "k", "Landroidx/collection/r2;", "Landroidx/compose/runtime/c9;", "l", "Ljava/util/ArrayList;", "pendingStack", "Landroidx/compose/runtime/x3;", "pending", "n", "nodeIndex", "groupNodeCount", "Landroidx/compose/runtime/a3;", "q", "Landroidx/compose/runtime/a3;", "parentStateStack", "Landroidx/collection/x1;", "Landroidx/collection/x1;", "nodeCountOverrides", "s", "nodeCountVirtualOverrides", "forceRecomposeScopes", "u", "forciblyRecompose", "nodeExpected", "w", "entersStack", "Landroidx/compose/runtime/y5;", "rootProvider", "Landroidx/collection/a2;", "Landroidx/collection/a2;", "providerUpdates", "providersInvalid", "providersInvalidStack", "reusing", "C", "reusingGroup", "providerCache", "Landroidx/compose/runtime/composer/linkbuffer/e0;", "A1", "()Landroidx/compose/runtime/composer/linkbuffer/e0;", "c2", "(Landroidx/compose/runtime/composer/linkbuffer/e0;)V", "Landroidx/compose/runtime/composer/linkbuffer/u;", "F", "Landroidx/compose/runtime/composer/linkbuffer/u;", "builder", "builderHasAProvider", "Landroidx/compose/runtime/composer/linkbuffer/changelist/c;", "H", "Landroidx/compose/runtime/composer/linkbuffer/changelist/c;", "changeListWriter", "Landroidx/compose/runtime/tooling/j;", "Landroidx/compose/runtime/tooling/j;", "_compositionData", "lastPlacedChildGroup", "Landroidx/compose/runtime/composer/linkbuffer/changelist/e;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/e;", "insertFixups", "childrenComposing", "compositionToken", "K0", "d2", "sourceMarkersEnabled", "androidx/compose/runtime/u3$c", "Landroidx/compose/runtime/u3$c;", "derivedStateObserver", "invalidateStack", "L0", "isComposing", "I1", "isDisposed", "Landroidx/compose/runtime/CompositeKeyHashCode;", "()J", "m0", "compositeKeyHashCode", "H0", "()Landroidx/compose/runtime/o;", "b2", "(Landroidx/compose/runtime/o;)V", "deferredChanges", "Landroidx/compose/runtime/p7;", "shouldPauseCallback", "Landroidx/compose/runtime/tooling/n;", "Landroidx/compose/runtime/tooling/n;", "I0", "()Landroidx/compose/runtime/tooling/n;", "errorContext", "Y", "Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/CoroutineContext;", "g0", "()Lkotlin/coroutines/CoroutineContext;", "applyCoroutineContext", "z1", "()Landroidx/compose/runtime/composer/linkbuffer/r;", "insertTable", "B1", "readerTable", "areChildrenComposing", "()Landroidx/compose/runtime/m6;", "currentRecomposeScope", "defaultsInvalid", "o0", "()Landroidx/compose/runtime/k6;", "recomposeScope", "recomposeScopeIdentity", "skipping", "s0", "()Landroidx/compose/runtime/tooling/j;", "compositionData", "Landroidx/compose/runtime/z0;", "()Landroidx/compose/runtime/z0;", "currentCompositionLocalMap", "currentMarker", "J0", "hasPendingChanges", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@b0
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLinkComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkComposer.kt\nandroidx/compose/runtime/LinkComposer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 5 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 6 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 7 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 8 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 9 CompositeKeyHashCode.jvmAndAndroid.kt\nandroidx/compose/runtime/CompositeKeyHashCode_jvmKt\n+ 10 BitwiseOperators.kt\nandroidx/compose/runtime/BitwiseOperatorsKt\n+ 11 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 12 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilder\n+ 13 LinkComposer.kt\nandroidx/compose/runtime/LinkComposerKt\n+ 14 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n+ 15 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 16 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 17 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n+ 18 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 19 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 20 KeyInfo.kt\nandroidx/compose/runtime/composer/linkbuffer/KeyInfo\n+ 21 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/ComposerChangeListWriter\n+ 22 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 23 SlotTableReader.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableReader\n+ 24 GroupKind.kt\nandroidx/compose/runtime/composer/GroupKind\n+ 25 CompositionLocalMap.kt\nandroidx/compose/runtime/CompositionLocalMapKt\n+ 26 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 27 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3250:1\n2795#1,11:3322\n2806#1:3335\n2798#1,9:3336\n2814#1,11:3345\n2825#1:3358\n2817#1,9:3359\n2795#1,11:3375\n2806#1:3388\n2798#1,9:3389\n2814#1,11:3471\n2825#1:3484\n2817#1,9:3485\n2814#1,11:3494\n2825#1:3507\n2817#1,9:3508\n2764#1,8:3560\n2773#1,3:3603\n2795#1,11:3655\n2806#1:3668\n2798#1,9:3669\n2814#1,11:3692\n2825#1:3705\n2817#1,9:3706\n2795#1,11:3755\n2806#1:3768\n2798#1,9:3769\n2575#1:3848\n2575#1:3849\n2804#1,2:3877\n2806#1:3881\n2804#1,2:3882\n2806#1:3886\n2804#1,2:3887\n2806#1:3891\n2804#1,2:3892\n2806#1:3896\n2823#1,2:3899\n2825#1:3903\n2823#1,2:3904\n2825#1:3908\n2823#1,2:3909\n2825#1:3913\n2823#1,2:3914\n2825#1:3918\n2764#1,8:3933\n2773#1,3:3969\n1#2:3251\n1395#3,4:3252\n1395#3,4:3256\n1395#3,4:3260\n1395#3,4:3264\n1395#3,4:3286\n1395#3,4:3305\n1395#3,4:3318\n1395#3,4:3368\n1395#3,4:3449\n1395#3,4:3454\n1395#3,4:3533\n1409#3,4:3648\n1395#3,4:3739\n1395#3,4:3743\n1409#3,4:3858\n1409#3,4:3870\n1395#3,4:3921\n1395#3,4:3925\n34#4,4:3268\n319#5:3272\n319#5:3291\n96#5,7:3311\n314#5:3518\n87#5,7:3526\n96#5,7:3546\n96#5,3:3557\n100#5,3:3606\n96#5,3:3724\n100#5,3:3735\n314#5:3747\n96#5,7:3850\n530#6,7:3273\n537#6,5:3281\n542#6:3290\n530#6,7:3292\n537#6,5:3300\n542#6:3309\n494#6,5:3519\n500#6:3525\n494#6,5:3748\n500#6:3754\n952#7:3280\n952#7:3299\n949#7:3524\n949#7:3753\n958#7:3863\n952#7:3865\n958#7:3875\n529#8:3310\n529#8:3738\n529#8:3864\n529#8:3975\n529#8:3976\n529#8:3980\n529#8:3983\n529#8:3999\n529#8:4001\n529#8:4003\n529#8:4007\n529#8:4009\n529#8:4014\n529#8:4019\n529#8:4021\n34#9:3333\n37#9:3356\n34#9:3386\n31#9:3453\n37#9:3482\n37#9:3505\n31#9:3618\n31#9:3654\n34#9:3666\n37#9:3703\n34#9:3766\n34#9:3879\n34#9:3884\n34#9:3889\n34#9:3894\n34#9:3897\n37#9:3901\n37#9:3906\n37#9:3911\n37#9:3916\n37#9:3919\n35#10:3334\n27#10:3357\n35#10:3387\n27#10:3483\n27#10:3506\n35#10:3667\n27#10:3704\n35#10:3767\n35#10:3880\n35#10:3885\n35#10:3890\n35#10:3895\n35#10:3898\n27#10:3902\n27#10:3907\n27#10:3912\n27#10:3917\n27#10:3920\n53#11:3372\n53#11:3373\n53#11:3374\n171#12,12:3398\n171#12,12:3410\n185#12,11:3779\n198#12,11:3790\n171#12,12:3801\n185#12,11:3814\n198#12,11:3825\n171#12,12:3836\n131#13:3422\n131#13:3544\n131#13:3553\n131#13:3555\n131#13:3678\n131#13:3683\n131#13:3690\n131#13:3722\n125#13:3857\n128#13:3862\n131#13:3866\n125#13:3869\n128#13:3874\n70#14:3423\n70#14:3545\n70#14:3554\n70#14:3556\n70#14:3679\n70#14:3684\n70#14:3691\n70#14:3723\n70#14:3867\n70#14:4011\n357#15,4:3424\n329#15,6:3428\n339#15,3:3435\n342#15,9:3439\n361#15:3448\n1399#16:3434\n1270#16:3438\n45#17,3:3458\n49#17:3470\n402#18,6:3461\n408#18,2:3468\n44#19:3467\n40#20:3517\n194#21,4:3537\n194#21,4:3568\n204#21,4:3572\n171#21,21:3576\n209#21,3:3597\n199#21,3:3600\n199#21,3:3610\n166#21,26:3619\n194#21,8:3727\n194#21,4:3929\n204#21,4:3941\n171#21,21:3945\n209#21,3:3966\n199#21,3:3972\n35#22,3:3541\n39#22:3609\n35#22,5:3613\n420#23,3:3645\n423#23,2:3652\n425#23,3:3680\n428#23,5:3685\n433#23,7:3715\n420#23,3:3977\n423#23,2:3981\n425#23,15:3984\n442#23:4010\n443#23,2:4012\n445#23,3:4015\n25#24:3778\n28#24:3813\n80#25:3868\n124#26:3876\n114#26:4000\n124#26:4002\n114#26:4006\n124#26:4008\n114#26:4018\n124#26:4020\n1869#27,2:4004\n*S KotlinDebug\n*F\n+ 1 LinkComposer.kt\nandroidx/compose/runtime/LinkComposer\n*L\n973#1:3322,11\n973#1:3335\n973#1:3336,9\n977#1:3345,11\n977#1:3358\n977#1:3359,9\n1161#1:3375,11\n1161#1:3388\n1161#1:3389,9\n1515#1:3471,11\n1515#1:3484\n1515#1:3485,9\n1523#1:3494,11\n1523#1:3507\n1523#1:3508,9\n1910#1:3560,8\n1910#1:3603,3\n2081#1:3655,11\n2081#1:3668\n2081#1:3669,9\n2159#1:3692,11\n2159#1:3705\n2159#1:3706,9\n2462#1:3755,11\n2462#1:3768\n2462#1:3769,9\n2594#1:3848\n2629#1:3849\n2797#1:3877,2\n2797#1:3881\n2798#1:3882,2\n2798#1:3886\n2799#1:3887,2\n2799#1:3891\n2800#1:3892,2\n2800#1:3896\n2816#1:3899,2\n2816#1:3903\n2817#1:3904,2\n2817#1:3908\n2818#1:3909,2\n2818#1:3913\n2819#1:3914,2\n2819#1:3918\n1848#1:3933,8\n1848#1:3969,3\n409#1:3252,4\n603#1:3256,4\n630#1:3260,4\n660#1:3264,4\n787#1:3286,4\n807#1:3305,4\n892#1:3318,4\n984#1:3368,4\n1291#1:3449,4\n1453#1:3454,4\n1770#1:3533,4\n2117#1:3648,4\n2421#1:3739,4\n2424#1:3743,4\n2678#1:3858,4\n2750#1:3870,4\n2828#1:3921,4\n2835#1:3925,4\n769#1:3268,4\n787#1:3272\n807#1:3291\n878#1:3311,7\n1617#1:3518\n1727#1:3526,7\n1843#1:3546,7\n1909#1:3557,3\n1909#1:3606,3\n2235#1:3724,3\n2235#1:3735,3\n2443#1:3747\n2635#1:3850,7\n787#1:3273,7\n787#1:3281,5\n787#1:3290\n807#1:3292,7\n807#1:3300,5\n807#1:3309\n1617#1:3519,5\n1617#1:3525\n2443#1:3748,5\n2443#1:3754\n787#1:3280\n807#1:3299\n1617#1:3524\n2443#1:3753\n2718#1:3863\n2719#1:3865\n2757#1:3875\n813#1:3310\n2393#1:3738\n2718#1:3864\n2280#1:3975\n2282#1:3976\n2288#1:3980\n2286#1:3983\n2308#1:3999\n2328#1:4001\n2331#1:4003\n2351#1:4007\n2353#1:4009\n2367#1:4014\n2385#1:4019\n2388#1:4021\n973#1:3333\n977#1:3356\n1161#1:3386\n1360#1:3453\n1515#1:3482\n1523#1:3505\n1991#1:3618\n2079#1:3654\n2081#1:3666\n2159#1:3703\n2462#1:3766\n2797#1:3879\n2798#1:3884\n2799#1:3889\n2800#1:3894\n2805#1:3897\n2816#1:3901\n2817#1:3906\n2818#1:3911\n2819#1:3916\n2824#1:3919\n973#1:3334\n977#1:3357\n1161#1:3387\n1515#1:3483\n1523#1:3506\n2081#1:3667\n2159#1:3704\n2462#1:3767\n2797#1:3880\n2798#1:3885\n2799#1:3890\n2800#1:3895\n2805#1:3898\n2816#1:3902\n2817#1:3907\n2818#1:3912\n2819#1:3917\n2824#1:3920\n1030#1:3372\n1032#1:3373\n1034#1:3374\n1168#1:3398,12\n1192#1:3410,12\n2473#1:3779,11\n2474#1:3790,11\n2475#1:3801,12\n2544#1:3814,11\n2545#1:3825,11\n2546#1:3836,12\n1237#1:3422\n1824#1:3544\n1892#1:3553\n1895#1:3555\n2099#1:3678\n2171#1:3683\n2158#1:3690\n2183#1:3722\n2678#1:3857\n2678#1:3862\n2719#1:3866\n2750#1:3869\n2750#1:3874\n1237#1:3423\n1824#1:3545\n1892#1:3554\n1895#1:3556\n2099#1:3679\n2171#1:3684\n2158#1:3691\n2183#1:3723\n2719#1:3867\n2358#1:4011\n1266#1:3424,4\n1266#1:3428,6\n1266#1:3435,3\n1266#1:3439,9\n1266#1:3448\n1266#1:3434\n1266#1:3438\n1455#1:3458,3\n1455#1:3470\n1474#1:3461,6\n1474#1:3468,2\n1474#1:3467\n1561#1:3517\n1821#1:3537,4\n1913#1:3568,4\n1914#1:3572,4\n1915#1:3576,21\n1914#1:3597,3\n1913#1:3600,3\n1821#1:3610,3\n2031#1:3619,26\n2237#1:3727,8\n1847#1:3929,4\n1849#1:3941,4\n1850#1:3945,21\n1849#1:3966,3\n1847#1:3972,3\n1823#1:3541,3\n1823#1:3609\n1960#1:3613,5\n2071#1:3645,3\n2071#1:3652,2\n2071#1:3680,3\n2071#1:3685,5\n2071#1:3715,7\n2284#1:3977,3\n2284#1:3981,2\n2284#1:3984,15\n2358#1:4010\n2358#1:4012,2\n2358#1:4015,3\n2468#1:3778\n2493#1:3813\n2734#1:3868\n2757#1:3876\n2328#1:4000\n2328#1:4002\n2351#1:4006\n2351#1:4008\n2385#1:4018\n2385#1:4020\n2343#1:4004,2\n*E\n"})
public final class u3 extends e3 {
    public static final int Y = 8;
    private boolean B;

    @qd.m
    private y5 D;

    @qd.l
    private androidx.compose.runtime.composer.linkbuffer.e0 E;

    @qd.l
    private androidx.compose.runtime.composer.linkbuffer.u F;
    private boolean G;

    @qd.l
    private final androidx.compose.runtime.composer.linkbuffer.changelist.c H;

    @qd.m
    private androidx.compose.runtime.tooling.j I;
    private int J;

    @qd.l
    private androidx.compose.runtime.composer.linkbuffer.changelist.e K;
    private int L;
    private int M;
    private boolean N;

    @qd.l
    private final c O;

    @qd.l
    private final ArrayList<m6> P;
    private boolean Q;
    private boolean R;
    private long S;

    @qd.m
    private o T;

    @qd.m
    private p7 U;

    @qd.m
    private final androidx.compose.runtime.tooling.n V;
    private boolean W;

    @qd.l
    private final CoroutineContext X;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final h<?> f31427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final m0 f31428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Set<f7> f31429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.composer.linkbuffer.r f31430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private o f31431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private o f31432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final b1 f31433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final p0 f31434j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private x3 f31437m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f31438n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f31439o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f31440p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private androidx.collection.x1 f31442r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private androidx.collection.x1 f31443s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f31444t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f31445u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f31446v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private androidx.collection.a2<y5> f31449y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f31450z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, Object> f31435k = androidx.compose.runtime.collection.i.h(null, 1, null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final ArrayList<x3> f31436l = c9.d(null, 1, null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final a3 f31441q = new a3();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final a3 f31447w = new a3();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private y5 f31448x = androidx.compose.runtime.internal.t0.b();

    @qd.l
    private final a3 A = new a3();
    private int C = -1;

    /* JADX INFO: compiled from: LinkComposer.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/u3$a;", "Landroidx/compose/runtime/f7;", "Landroidx/compose/runtime/u3$b;", "Landroidx/compose/runtime/u3;", "ref", "<init>", "(Landroidx/compose/runtime/u3$b;)V", "", "j", "()V", "q", "w", "a", "Landroidx/compose/runtime/u3$b;", "()Landroidx/compose/runtime/u3$b;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class a implements f7 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f31451b = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final b f31452a;

        public a(@qd.l b bVar) {
            this.f31452a = bVar;
        }

        @qd.l
        public final b a() {
            return this.f31452a;
        }

        @Override // androidx.compose.runtime.f7
        public void j() {
        }

        @Override // androidx.compose.runtime.f7
        public void q() {
            this.f31452a.C();
        }

        @Override // androidx.compose.runtime.f7
        public void w() {
            this.f31452a.C();
        }
    }

    /* JADX INFO: compiled from: LinkComposer.kt */
    @Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B-\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ*\u0010 \u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\f0\u001d¢\u0006\u0002\b\u001eH\u0011¢\u0006\u0004\b \u0010!J8\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190$2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"2\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\f0\u001d¢\u0006\u0002\b\u001eH\u0011¢\u0006\u0004\b%\u0010&J3\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00190$2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00190$H\u0010¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b*\u0010\u0017J\u0017\u0010+\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0010¢\u0006\u0004\b+\u0010\u001cJ\u000f\u0010-\u001a\u00020,H\u0010¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020,¢\u0006\u0004\b/\u00100J\u001d\u00104\u001a\u00020\f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020201H\u0010¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\fH\u0010¢\u0006\u0004\b6\u0010\u000eJ\u000f\u00107\u001a\u00020\fH\u0010¢\u0006\u0004\b7\u0010\u000eJ\u0017\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u000208H\u0010¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\f2\u0006\u00109\u001a\u000208H\u0010¢\u0006\u0004\b<\u0010;J\u0019\u0010>\u001a\u0004\u0018\u00010=2\u0006\u00109\u001a\u000208H\u0010¢\u0006\u0004\b>\u0010?J+\u0010C\u001a\u00020\f2\u0006\u00109\u001a\u0002082\u0006\u0010@\u001a\u00020=2\n\u0010B\u001a\u0006\u0012\u0002\b\u00030AH\u0010¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\bE\u0010\u0017J\u001d\u0010H\u001a\u00020G2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\f0\u001dH\u0016¢\u0006\u0004\bH\u0010IR\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b%\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010\u0006\u001a\u00020\u00058\u0010X\u0090\u0004¢\u0006\f\n\u0004\b<\u0010M\u001a\u0004\bN\u0010OR\u001a\u0010\u0007\u001a\u00020\u00058\u0010X\u0090\u0004¢\u0006\f\n\u0004\b7\u0010M\u001a\u0004\bP\u0010OR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR0\u0010Y\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020201\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u00105R\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020Z018\u0006¢\u0006\f\n\u0004\bP\u0010U\u001a\u0004\b[\u0010WR+\u0010a\u001a\u00020,2\u0006\u0010]\u001a\u00020,8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bK\u0010^\u001a\u0004\b_\u0010.\"\u0004\b`\u00100R\u0014\u0010b\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010OR\u0014\u0010d\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bc\u0010OR\u0014\u0010h\u001a\u00020e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010gR\u0014\u0010\u0015\u001a\u00020i8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bj\u0010k¨\u0006l"}, d2 = {"Landroidx/compose/runtime/u3$b;", "Landroidx/compose/runtime/m0;", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "compositeKeyHashCode", "", "collectingParameterInformation", "collectingSourceInformation", "Landroidx/compose/runtime/b1;", "observerHolder", "<init>", "(Landroidx/compose/runtime/u3;JZZLandroidx/compose/runtime/b1;)V", "", "C", "()V", "Landroidx/compose/runtime/h0;", "composer", "u", "(Landroidx/compose/runtime/h0;)V", "A", "Landroidx/compose/runtime/j1;", "composition", "v", "(Landroidx/compose/runtime/j1;)V", "B", "Landroidx/compose/runtime/m6;", "scope", "w", "(Landroidx/compose/runtime/m6;)V", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "content", "a", "(Landroidx/compose/runtime/j1;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/runtime/p7;", "shouldPause", "Landroidx/collection/j3;", "b", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Lkotlin/jvm/functions/Function2;)Landroidx/collection/j3;", "invalidScopes", "s", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Landroidx/collection/j3;)Landroidx/collection/j3;", "o", "p", "Landroidx/compose/runtime/y5;", "j", "()Landroidx/compose/runtime/y5;", "I", "(Landroidx/compose/runtime/y5;)V", "", "Landroidx/compose/runtime/tooling/j;", "table", "t", "(Ljava/util/Set;)V", "z", "d", "Landroidx/compose/runtime/v4;", "reference", "n", "(Landroidx/compose/runtime/v4;)V", "c", "Landroidx/compose/runtime/u4;", "r", "(Landroidx/compose/runtime/v4;)Landroidx/compose/runtime/u4;", "data", "Landroidx/compose/runtime/h;", "applier", "q", "(Landroidx/compose/runtime/v4;Landroidx/compose/runtime/u4;Landroidx/compose/runtime/h;)V", "x", "action", "Landroidx/compose/runtime/m;", "y", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;", "J", "h", "()J", "Z", "f", "()Z", "g", "e", "Landroidx/compose/runtime/b1;", "l", "()Landroidx/compose/runtime/b1;", "Ljava/util/Set;", "F", "()Ljava/util/Set;", "H", "inspectionTables", "Landroidx/compose/runtime/u3;", "D", "composers", "<set-?>", "Landroidx/compose/runtime/e5;", "E", "G", "compositionLocalScope", "collectingCallByInformation", "m", "stackTraceEnabled", "Lkotlin/coroutines/CoroutineContext;", "k", "()Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", "Landroidx/compose/runtime/l0;", "i", "()Landroidx/compose/runtime/l0;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLinkComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkComposer.kt\nandroidx/compose/runtime/LinkComposer$CompositionContextImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3250:1\n1869#2,2:3251\n85#3:3253\n117#3,2:3254\n1#4:3256\n*S KotlinDebug\n*F\n+ 1 LinkComposer.kt\nandroidx/compose/runtime/LinkComposer$CompositionContextImpl\n*L\n2871#1:3251,2\n2934#1:3253\n2934#1:3254,2\n*E\n"})
    public final class b extends m0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f31453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f31454c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f31455d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private final b1 f31456e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private Set<Set<androidx.compose.runtime.tooling.j>> f31457f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private final Set<u3> f31458g = new LinkedHashSet();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private final e5 f31459h = new ParcelableSnapshotMutableState(androidx.compose.runtime.internal.t0.b(), x8.b());

        public b(long j10, boolean z10, boolean z11, @qd.m b1 b1Var) {
            this.f31453b = j10;
            this.f31454c = z10;
            this.f31455d = z11;
            this.f31456e = b1Var;
        }

        private final y5 E() {
            return (y5) this.f31459h.getValue();
        }

        private final void G(y5 y5Var) {
            this.f31459h.setValue(y5Var);
        }

        @Override // androidx.compose.runtime.m0
        public void A(@qd.l h0 h0Var) {
            Set<Set<androidx.compose.runtime.tooling.j>> set = this.f31457f;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(v3.k(h0Var).s0());
                }
            }
            TypeIntrinsics.a(this.f31458g).remove(h0Var);
        }

        @Override // androidx.compose.runtime.m0
        public void B(@qd.l j1 j1Var) {
            u3.this.f31428d.B(j1Var);
        }

        public final void C() {
            if (this.f31458g.isEmpty()) {
                return;
            }
            Set<Set<androidx.compose.runtime.tooling.j>> set = this.f31457f;
            if (set != null) {
                for (u3 u3Var : this.f31458g) {
                    Iterator<Set<androidx.compose.runtime.tooling.j>> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().remove(u3Var.s0());
                    }
                }
            }
            this.f31458g.clear();
        }

        @qd.l
        public final Set<u3> D() {
            return this.f31458g;
        }

        @qd.m
        public final Set<Set<androidx.compose.runtime.tooling.j>> F() {
            return this.f31457f;
        }

        public final void H(@qd.m Set<Set<androidx.compose.runtime.tooling.j>> set) {
            this.f31457f = set;
        }

        public final void I(@qd.l y5 y5Var) {
            G(y5Var);
        }

        @Override // androidx.compose.runtime.m0
        @r(scheme = "[0[0]]")
        public void a(@qd.l j1 j1Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2) {
            u3.this.f31428d.a(j1Var, function2);
        }

        @Override // androidx.compose.runtime.m0
        @r(scheme = "[0[0]]")
        @qd.l
        public androidx.collection.j3<m6> b(@qd.l j1 j1Var, @qd.l p7 p7Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2) {
            return u3.this.f31428d.b(j1Var, p7Var, function2);
        }

        @Override // androidx.compose.runtime.m0
        public void c(@qd.l v4 v4Var) {
            u3.this.f31428d.c(v4Var);
        }

        @Override // androidx.compose.runtime.m0
        public void d() {
            u3.this.L--;
        }

        @Override // androidx.compose.runtime.m0
        public boolean e() {
            return u3.this.f31428d.e();
        }

        @Override // androidx.compose.runtime.m0
        public boolean f() {
            return this.f31454c;
        }

        @Override // androidx.compose.runtime.m0
        public boolean g() {
            return this.f31455d;
        }

        @Override // androidx.compose.runtime.m0
        public long h() {
            return this.f31453b;
        }

        @Override // androidx.compose.runtime.m0
        @qd.l
        public l0 i() {
            return u3.this.y1();
        }

        @Override // androidx.compose.runtime.m0
        @qd.l
        public y5 j() {
            return E();
        }

        @Override // androidx.compose.runtime.m0
        @qd.l
        public CoroutineContext k() {
            return u3.this.f31428d.k();
        }

        @Override // androidx.compose.runtime.m0
        @qd.m
        public b1 l() {
            return this.f31456e;
        }

        @Override // androidx.compose.runtime.m0
        public boolean m() {
            return u3.this.f31428d.m();
        }

        @Override // androidx.compose.runtime.m0
        public void n(@qd.l v4 v4Var) {
            u3.this.f31428d.n(v4Var);
        }

        @Override // androidx.compose.runtime.m0
        public void o(@qd.l j1 j1Var) {
            u3.this.f31428d.o(u3.this.y1());
            u3.this.f31428d.o(j1Var);
        }

        @Override // androidx.compose.runtime.m0
        public void p(@qd.l m6 m6Var) {
            u3.this.f31428d.p(m6Var);
        }

        @Override // androidx.compose.runtime.m0
        public void q(@qd.l v4 v4Var, @qd.l u4 u4Var, @qd.l h<?> hVar) {
            u3.this.f31428d.q(v4Var, u4Var, hVar);
        }

        @Override // androidx.compose.runtime.m0
        @qd.m
        public u4 r(@qd.l v4 v4Var) {
            return u3.this.f31428d.r(v4Var);
        }

        @Override // androidx.compose.runtime.m0
        @qd.l
        public androidx.collection.j3<m6> s(@qd.l j1 j1Var, @qd.l p7 p7Var, @qd.l androidx.collection.j3<m6> j3Var) {
            return u3.this.f31428d.s(j1Var, p7Var, j3Var);
        }

        @Override // androidx.compose.runtime.m0
        public void t(@qd.l Set<androidx.compose.runtime.tooling.j> set) {
            Set hashSet = this.f31457f;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.f31457f = hashSet;
            }
            hashSet.add(set);
        }

        @Override // androidx.compose.runtime.m0
        public void u(@qd.l h0 h0Var) {
            this.f31458g.add(v3.k(h0Var));
        }

        @Override // androidx.compose.runtime.m0
        public void v(@qd.l j1 j1Var) {
            u3.this.f31428d.v(j1Var);
        }

        @Override // androidx.compose.runtime.m0
        public void w(@qd.l m6 m6Var) {
            u3.this.f31428d.w(m6Var);
        }

        @Override // androidx.compose.runtime.m0
        public void x(@qd.l j1 j1Var) {
            u3.this.f31428d.x(j1Var);
        }

        @Override // androidx.compose.runtime.m0
        @qd.l
        public m y(@qd.l Function0<Unit> function0) {
            return u3.this.f31428d.y(function0);
        }

        @Override // androidx.compose.runtime.m0
        public void z() {
            u3.this.L++;
        }
    }

    /* JADX INFO: compiled from: LinkComposer.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/runtime/u3$c", "Landroidx/compose/runtime/o1;", "Landroidx/compose/runtime/n1;", "derivedState", "", "b", "(Landroidx/compose/runtime/n1;)V", "a", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements o1 {
        c() {
        }

        @Override // androidx.compose.runtime.o1
        public void a(n1<?> n1Var) {
            u3.this.L--;
        }

        @Override // androidx.compose.runtime.o1
        public void b(n1<?> n1Var) {
            u3.this.L++;
        }
    }

    public u3(@qd.l h<?> hVar, @qd.l m0 m0Var, @qd.l Set<f7> set, @qd.l androidx.compose.runtime.composer.linkbuffer.r rVar, @qd.l o oVar, @qd.l o oVar2, @qd.l b1 b1Var, @qd.l p0 p0Var) {
        this.f31427c = hVar;
        this.f31428d = m0Var;
        this.f31429e = set;
        this.f31430f = rVar;
        this.f31431g = oVar;
        this.f31432h = oVar2;
        this.f31433i = b1Var;
        this.f31434j = p0Var;
        androidx.compose.runtime.composer.linkbuffer.e0 e0VarQ0 = rVar.Q0();
        e0VarQ0.f();
        this.E = e0VarQ0;
        androidx.compose.runtime.composer.linkbuffer.u uVar = new androidx.compose.runtime.composer.linkbuffer.u(rVar.q0(), false, false);
        uVar.g();
        this.F = uVar;
        this.H = new androidx.compose.runtime.composer.linkbuffer.changelist.c(this, androidx.compose.runtime.composer.linkbuffer.changelist.b.a(this.f31431g));
        this.J = -1;
        this.K = new androidx.compose.runtime.composer.linkbuffer.changelist.e();
        this.N = m0Var.g() || m0Var.e();
        this.O = new c();
        this.P = c9.d(null, 1, null);
        this.V = new androidx.compose.runtime.tooling.n(this);
        CoroutineContext coroutineContextK = m0Var.k();
        CoroutineContext coroutineContextI0 = I0();
        this.X = coroutineContextK.P(coroutineContextI0 == null ? EmptyCoroutineContext.f108033a : coroutineContextI0);
    }

    private final void A2() {
        if (this.f31446v) {
            j0.d("A call to createNode(), emitNode() or useNode() expected");
        }
    }

    private final <R> R B2(androidx.compose.runtime.composer.linkbuffer.e0 e0Var, Function0<? extends R> function0) {
        androidx.compose.runtime.composer.linkbuffer.e0 e0Var2 = this.E;
        androidx.collection.x1 x1Var = this.f31442r;
        androidx.collection.a2<y5> a2Var = this.f31449y;
        this.f31442r = null;
        this.f31449y = null;
        try {
            this.E = e0Var;
            return function0.invoke();
        } finally {
            this.E = e0Var2;
            this.f31442r = x1Var;
            this.f31449y = a2Var;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(16:(43:40|(1:42)|46|156|47|144|48|164|49|50|154|51|52|140|53|54|170|55|56|172|57|58|152|59|60|138|61|62|174|63|160|64|(1:66)(1:67)|68|150|69|146|70|142|71|133|72|177)(1:45)|174|63|160|64|(0)(0)|68|150|69|146|70|142|71|133|72|177)|170|55|56|172|57|58|152|59|60|138|61|62) */
    /* JADX WARN: Can't wrap try/catch for region: R(33:24|25|(1:31)(1:29)|(1:37)(1:35)|38|(16:(43:40|(1:42)|46|156|47|144|48|164|49|50|154|51|52|140|53|54|170|55|56|172|57|58|152|59|60|138|61|62|174|63|160|64|(1:66)(1:67)|68|150|69|146|70|142|71|133|72|177)(1:45)|174|63|160|64|(0)(0)|68|150|69|146|70|142|71|133|72|177)|44|46|156|47|144|48|164|49|50|154|51|52|140|53|54|170|55|56|172|57|58|152|59|60|138|61|62) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:(13:(16:(43:40|(1:42)|46|156|47|144|48|164|49|50|154|51|52|140|53|54|170|55|56|172|57|58|152|59|60|138|61|62|174|63|160|64|(1:66)(1:67)|68|150|69|146|70|142|71|133|72|177)(1:45)|174|63|160|64|(0)(0)|68|150|69|146|70|142|71|133|72|177)|170|55|56|172|57|58|152|59|60|138|61|62)|154|51|52|140|53|54) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0286, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0245, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0246, code lost:
    
        r2 = r2;
        r3 = r3;
        r10 = r2;
        r11 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0252, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0253, code lost:
    
        r2 = r2;
        r10 = r2;
        r11 = r5;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x025e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x025f, code lost:
    
        r3 = r3;
        r10 = r2;
        r11 = r5;
        r2 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ed  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r1v2 */
    @c3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void C1(List<Pair<v4, v4>> list) throws Throwable {
        androidx.compose.runtime.composer.linkbuffer.changelist.c cVar;
        androidx.compose.runtime.composer.linkbuffer.changelist.a aVar;
        androidx.compose.runtime.composer.linkbuffer.changelist.c cVar2;
        androidx.compose.runtime.composer.linkbuffer.changelist.a aVar2;
        androidx.compose.runtime.composer.linkbuffer.r rVar;
        int i10;
        androidx.compose.runtime.composer.linkbuffer.e0 e0VarQ0;
        androidx.compose.runtime.composer.linkbuffer.e0 e0Var;
        androidx.compose.runtime.composer.linkbuffer.e0 e0Var2;
        androidx.collection.x1 x1Var;
        androidx.collection.a2<y5> a2Var;
        androidx.compose.runtime.composer.linkbuffer.changelist.c cVar3;
        androidx.compose.runtime.composer.linkbuffer.changelist.a aVarP;
        androidx.compose.runtime.composer.linkbuffer.changelist.c cVar4;
        androidx.compose.runtime.composer.linkbuffer.changelist.c cVar5;
        int i11;
        boolean zQ;
        androidx.compose.runtime.composer.linkbuffer.changelist.c cVar6;
        int i12;
        long jA;
        androidx.compose.runtime.composer.linkbuffer.changelist.d dVar;
        u7 u7VarB;
        u7 u7VarB2;
        androidx.compose.runtime.composer.linkbuffer.e0 e0Var3;
        u3 u3Var = this;
        List<Pair<v4, v4>> list2 = list;
        androidx.compose.runtime.composer.linkbuffer.changelist.c cVar7 = u3Var.H;
        androidx.compose.runtime.composer.linkbuffer.changelist.a aVarA = androidx.compose.runtime.composer.linkbuffer.changelist.b.a(u3Var.f31432h);
        androidx.compose.runtime.composer.linkbuffer.changelist.a aVarP2 = cVar7.p();
        try {
            cVar7.W(aVarA);
            u3Var.H.R();
            int size = list2.size();
            boolean z10 = 0;
            int i13 = 0;
            final u3 u3Var2 = u3Var;
            while (i13 < size) {
                try {
                    Pair<v4, v4> pair = list2.get(i13);
                    final v4 v4VarA = pair.a();
                    v4 v4VarB = pair.b();
                    int iB = androidx.compose.runtime.composer.linkbuffer.l.c(v4VarA.a()).b();
                    long j10 = ((long) z10) << 32;
                    UInt.h(iB);
                    final long j11 = (((long) iB) & 4294967295L) | j10;
                    androidx.compose.runtime.internal.m0 m0Var = new androidx.compose.runtime.internal.m0(z10, 1, null);
                    u3Var2.H.g(m0Var, j11);
                    if (v4VarB == null) {
                        androidx.compose.runtime.composer.linkbuffer.r rVarH = androidx.compose.runtime.composer.linkbuffer.d0.h(v4VarA.h());
                        if (rVarH.equals(u3Var2.F.r())) {
                            u3Var2.a2(z10);
                        }
                        final androidx.compose.runtime.composer.linkbuffer.e0 e0VarQ02 = rVarH.Q0();
                        try {
                            e0VarQ02.j0(j11);
                            final androidx.compose.runtime.composer.linkbuffer.changelist.a aVar3 = new androidx.compose.runtime.composer.linkbuffer.changelist.a();
                            Function0 function0 = new Function0() { // from class: androidx.compose.runtime.o3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return u3.D1(this.f30956a, aVar3, e0VarQ02, j11, v4VarA);
                                }
                            };
                            e0Var3 = e0VarQ02;
                            u3Var2 = this;
                            try {
                                O1(u3Var2, null, null, 0, null, function0, 15, null);
                                u3Var2.H.v(aVar3, m0Var);
                                Unit unit = Unit.f107790a;
                                e0Var3.f();
                                cVar2 = cVar7;
                                aVar2 = aVarP2;
                                i12 = size;
                                i11 = i13;
                            } catch (Throwable th) {
                                th = th;
                                e0Var3.f();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            e0Var3 = e0VarQ02;
                        }
                    } else {
                        u4 u4VarR = u3Var2.f31428d.r(v4VarB);
                        androidx.compose.runtime.composer.linkbuffer.r rVarH2 = (u4VarR == null || (u7VarB2 = u4VarR.b()) == null) ? androidx.compose.runtime.composer.linkbuffer.d0.h(v4VarB.h()) : androidx.compose.runtime.composer.linkbuffer.d0.h(u7VarB2);
                        int iB2 = (u4VarR == null || (u7VarB = u4VarR.b()) == null) ? androidx.compose.runtime.composer.linkbuffer.l.c(v4VarB.a()).b() : androidx.compose.runtime.composer.linkbuffer.d0.h(u7VarB).x0();
                        List listP = v3.p(rVarH2, iB2);
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (listP.isEmpty()) {
                                                                        rVar = rVarH2;
                                                                    } else {
                                                                        u3Var2.H.d(listP, m0Var);
                                                                        rVar = rVarH2;
                                                                        if (Intrinsics.g(v4VarA.h(), u3Var2.f31430f)) {
                                                                            i10 = size;
                                                                            u3Var2.p2(j10 | (((long) androidx.compose.runtime.composer.linkbuffer.l.c(v4VarA.a()).b()) & 4294967295L), u3Var2.y2(j10 | (((long) androidx.compose.runtime.composer.linkbuffer.l.c(v4VarA.a()).b()) & 4294967295L)) + ((ArrayList) listP).size());
                                                                        }
                                                                        u3Var2.H.e(u4VarR, u3Var2.f31428d, v4VarB, v4VarA);
                                                                        e0VarQ0 = rVar.Q0();
                                                                        e0Var2 = u3Var2.E;
                                                                        x1Var = u3Var2.f31442r;
                                                                        a2Var = u3Var2.f31449y;
                                                                        u3Var2.f31442r = null;
                                                                        u3Var2.f31449y = null;
                                                                        u3Var2.E = e0VarQ0;
                                                                        e0VarQ0.i0(iB2);
                                                                        androidx.compose.runtime.composer.linkbuffer.changelist.a aVar4 = new androidx.compose.runtime.composer.linkbuffer.changelist.a();
                                                                        cVar3 = u3Var2.H;
                                                                        aVarP = cVar3.p();
                                                                        cVar3.W(aVar4);
                                                                        e0Var = e0VarQ0;
                                                                        cVar5 = u3Var2.H;
                                                                        i11 = i13;
                                                                        zQ = cVar5.q();
                                                                        cVar5.X(false);
                                                                        int i14 = i10;
                                                                        cVar6 = u3Var2.H;
                                                                        i12 = i14;
                                                                        androidx.compose.runtime.composer.linkbuffer.changelist.c.b(cVar6, u3Var2.E.Q());
                                                                        androidx.compose.runtime.composer.linkbuffer.changelist.d dVar2 = androidx.compose.runtime.composer.linkbuffer.changelist.d.RelativeAddressing;
                                                                        androidx.compose.runtime.composer.linkbuffer.changelist.d dVarO = cVar6.o();
                                                                        jA = androidx.compose.runtime.composer.linkbuffer.changelist.c.a(cVar6);
                                                                        cVar6.V(dVar2);
                                                                        v4VarB.j();
                                                                        j1 j1VarB = v4VarB.b();
                                                                        j1 j1VarB2 = v4VarA.b();
                                                                        int iO = u3Var2.E.o();
                                                                        List<Pair<m6, Object>> listD = v4VarB.d();
                                                                        Function0 function02 = new Function0() { // from class: androidx.compose.runtime.p3
                                                                            @Override // kotlin.jvm.functions.Function0
                                                                            public final Object invoke() {
                                                                                return u3.E1(this.f30997a, v4VarA);
                                                                            }
                                                                        };
                                                                        androidx.compose.runtime.composer.linkbuffer.changelist.a aVar5 = aVarP2;
                                                                        cVar4 = cVar3;
                                                                        aVar2 = aVar5;
                                                                        cVar2 = cVar7;
                                                                        dVar = dVarO;
                                                                        u3Var2.N1(j1VarB, j1VarB2, iO, listD, function02);
                                                                        cVar6.V(dVar);
                                                                        androidx.compose.runtime.composer.linkbuffer.changelist.c.b(cVar6, dVar != dVar2 ? jA : -1L);
                                                                        cVar5.X(zQ);
                                                                        cVar4.W(aVarP);
                                                                        u3Var2.H.v(aVar4, m0Var);
                                                                        Unit unit2 = Unit.f107790a;
                                                                        u3Var2.E = e0Var2;
                                                                        u3Var2.f31442r = x1Var;
                                                                        u3Var2.f31449y = a2Var;
                                                                        e0Var.f();
                                                                        u3Var2.H.h(u4VarR);
                                                                    }
                                                                    e0Var.f();
                                                                    u3Var2.H.h(u4VarR);
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    aVar = aVar2;
                                                                    cVar = cVar2;
                                                                    cVar.W(aVar);
                                                                    throw th;
                                                                }
                                                                u3Var2.E = e0Var2;
                                                                u3Var2.f31442r = x1Var;
                                                                u3Var2.f31449y = a2Var;
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                e0Var.f();
                                                                throw th;
                                                            }
                                                            cVar4.W(aVarP);
                                                            u3Var2.H.v(aVar4, m0Var);
                                                            Unit unit22 = Unit.f107790a;
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            a2Var = a2Var;
                                                            x1Var = x1Var;
                                                            u3Var2.E = e0Var2;
                                                            u3Var2.f31442r = x1Var;
                                                            u3Var2.f31449y = a2Var;
                                                            throw th;
                                                        }
                                                        cVar5.X(zQ);
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        a2Var = a2Var;
                                                        x1Var = x1Var;
                                                        try {
                                                            cVar4.W(aVarP);
                                                            throw th;
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            u3Var2.E = e0Var2;
                                                            u3Var2.f31442r = x1Var;
                                                            u3Var2.f31449y = a2Var;
                                                            throw th;
                                                        }
                                                    }
                                                    cVar6.V(dVar);
                                                    androidx.compose.runtime.composer.linkbuffer.changelist.c.b(cVar6, dVar != dVar2 ? jA : -1L);
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    a2Var = a2Var;
                                                    x1Var = x1Var;
                                                    try {
                                                        cVar5.X(zQ);
                                                        throw th;
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        cVar4.W(aVarP);
                                                        throw th;
                                                    }
                                                }
                                                u3Var2.N1(j1VarB, j1VarB2, iO, listD, function02);
                                            } catch (Throwable th10) {
                                                th = th10;
                                                a2Var = a2Var;
                                                x1Var = x1Var;
                                                try {
                                                    cVar6.V(dVar);
                                                    androidx.compose.runtime.composer.linkbuffer.changelist.c.b(cVar6, dVar == androidx.compose.runtime.composer.linkbuffer.changelist.d.RelativeAddressing ? jA : -1L);
                                                    throw th;
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    cVar5.X(zQ);
                                                    throw th;
                                                }
                                            }
                                            androidx.compose.runtime.composer.linkbuffer.changelist.c.b(cVar6, u3Var2.E.Q());
                                            androidx.compose.runtime.composer.linkbuffer.changelist.d dVar22 = androidx.compose.runtime.composer.linkbuffer.changelist.d.RelativeAddressing;
                                            androidx.compose.runtime.composer.linkbuffer.changelist.d dVarO2 = cVar6.o();
                                            jA = androidx.compose.runtime.composer.linkbuffer.changelist.c.a(cVar6);
                                            cVar6.V(dVar22);
                                            v4VarB.j();
                                            j1 j1VarB3 = v4VarB.b();
                                            j1 j1VarB22 = v4VarA.b();
                                            int iO2 = u3Var2.E.o();
                                            List<Pair<m6, Object>> listD2 = v4VarB.d();
                                            Function0 function022 = new Function0() { // from class: androidx.compose.runtime.p3
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return u3.E1(this.f30997a, v4VarA);
                                                }
                                            };
                                            androidx.compose.runtime.composer.linkbuffer.changelist.a aVar52 = aVarP2;
                                            cVar4 = cVar3;
                                            aVar2 = aVar52;
                                            cVar2 = cVar7;
                                            dVar = dVarO2;
                                        } catch (Throwable th12) {
                                            th = th12;
                                            x1Var = x1Var;
                                            a2Var = a2Var;
                                            cVar4 = cVar3;
                                            cVar5.X(zQ);
                                            throw th;
                                        }
                                        cVar5 = u3Var2.H;
                                        i11 = i13;
                                        zQ = cVar5.q();
                                        cVar5.X(false);
                                        int i142 = i10;
                                        cVar6 = u3Var2.H;
                                        i12 = i142;
                                    } catch (Throwable th13) {
                                        th = th13;
                                        cVar4 = cVar3;
                                        cVar4.W(aVarP);
                                        throw th;
                                    }
                                    cVar3.W(aVar4);
                                    e0Var = e0VarQ0;
                                } catch (Throwable th14) {
                                    th = th14;
                                    e0Var = e0VarQ0;
                                }
                                u3Var2.E = e0VarQ0;
                                e0VarQ0.i0(iB2);
                                androidx.compose.runtime.composer.linkbuffer.changelist.a aVar42 = new androidx.compose.runtime.composer.linkbuffer.changelist.a();
                                cVar3 = u3Var2.H;
                                aVarP = cVar3.p();
                            } catch (Throwable th15) {
                                th = th15;
                                e0Var = e0VarQ0;
                            }
                            e0Var2 = u3Var2.E;
                            x1Var = u3Var2.f31442r;
                            a2Var = u3Var2.f31449y;
                            u3Var2.f31442r = null;
                            u3Var2.f31449y = null;
                        } catch (Throwable th16) {
                            th = th16;
                            e0Var = e0VarQ0;
                        }
                        i10 = size;
                        u3Var2.H.e(u4VarR, u3Var2.f31428d, v4VarB, v4VarA);
                        e0VarQ0 = rVar.Q0();
                    }
                    i13 = i11 + 1;
                    list2 = list;
                    aVarP2 = aVar2;
                    size = i12;
                    cVar7 = cVar2;
                    z10 = 0;
                    u3Var2 = u3Var2;
                } catch (Throwable th17) {
                    th = th17;
                    cVar2 = cVar7;
                    aVar2 = aVarP2;
                }
            }
            androidx.compose.runtime.composer.linkbuffer.changelist.c cVar8 = cVar7;
            androidx.compose.runtime.composer.linkbuffer.changelist.a aVar6 = aVarP2;
            u3Var2.a2(z10);
            u3Var2.H.j();
            cVar8.W(aVar6);
        } catch (Throwable th18) {
            th = th18;
            cVar = cVar7;
            aVar = aVarP2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D1(u3 u3Var, androidx.compose.runtime.composer.linkbuffer.changelist.a aVar, androidx.compose.runtime.composer.linkbuffer.e0 e0Var, long j10, v4 v4Var) {
        long j11;
        androidx.compose.runtime.composer.linkbuffer.changelist.c cVar = u3Var.H;
        androidx.compose.runtime.composer.linkbuffer.changelist.a aVarP = cVar.p();
        try {
            cVar.W(aVar);
            androidx.compose.runtime.composer.linkbuffer.e0 e0Var2 = u3Var.E;
            androidx.collection.x1 x1Var = u3Var.f31442r;
            androidx.collection.a2<y5> a2Var = u3Var.f31449y;
            u3Var.f31442r = null;
            u3Var.f31449y = null;
            try {
                u3Var.E = e0Var;
                androidx.compose.runtime.composer.linkbuffer.changelist.c cVar2 = u3Var.H;
                boolean zQ = cVar2.q();
                try {
                    cVar2.X(false);
                    androidx.compose.runtime.composer.linkbuffer.changelist.c cVar3 = u3Var.H;
                    androidx.compose.runtime.composer.linkbuffer.changelist.c.b(cVar3, j10);
                    androidx.compose.runtime.composer.linkbuffer.changelist.d dVar = androidx.compose.runtime.composer.linkbuffer.changelist.d.RelativeAddressing;
                    androidx.compose.runtime.composer.linkbuffer.changelist.d dVarO = cVar3.o();
                    long jA = androidx.compose.runtime.composer.linkbuffer.changelist.c.a(cVar3);
                    cVar3.V(dVar);
                    try {
                        j11 = jA;
                    } catch (Throwable th) {
                        th = th;
                        j11 = jA;
                    }
                    try {
                        u3Var.F1(v4Var.c(), v4Var.e(), v4Var.g(), true);
                        cVar3.V(dVarO);
                        androidx.compose.runtime.composer.linkbuffer.changelist.c.b(cVar3, dVarO == dVar ? j11 : -1L);
                        cVar2.X(zQ);
                        return Unit.f107790a;
                    } catch (Throwable th2) {
                        th = th2;
                        cVar3.V(dVarO);
                        androidx.compose.runtime.composer.linkbuffer.changelist.c.b(cVar3, dVarO == androidx.compose.runtime.composer.linkbuffer.changelist.d.RelativeAddressing ? j11 : -1L);
                        throw th;
                    }
                } catch (Throwable th3) {
                    cVar2.X(zQ);
                    throw th3;
                }
            } finally {
                u3Var.E = e0Var2;
                u3Var.f31442r = x1Var;
                u3Var.f31449y = a2Var;
            }
        } finally {
            cVar.W(aVarP);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E1(u3 u3Var, v4 v4Var) {
        u3Var.F1(v4Var.c(), v4Var.e(), v4Var.g(), true);
        return Unit.f107790a;
    }

    /* JADX WARN: Finally extract failed */
    @c3
    private final void F1(final c4<Object> c4Var, y5 y5Var, final Object obj, boolean z10) {
        v0(126665345, c4Var);
        w2(obj);
        long j10 = this.S;
        try {
            this.S = 126665345;
            if (this.W) {
                this.F.b(268435456);
            }
            boolean z11 = (this.W || Intrinsics.g(this.E.p(), y5Var)) ? false : true;
            if (z11) {
                S1(y5Var);
            }
            Object objJ = j0.j();
            e0.c.f96522b.getClass();
            i2(202, objJ, e0.c.f96523c, y5Var);
            this.D = null;
            if (!this.W || z10) {
                boolean z12 = this.f31450z;
                this.f31450z = z11;
                this.H.T(this.E.Q(), true);
                androidx.compose.runtime.composer.linkbuffer.changelist.c cVar = this.H;
                androidx.compose.runtime.composer.linkbuffer.changelist.c.b(cVar, -1L);
                androidx.compose.runtime.composer.linkbuffer.changelist.d dVar = androidx.compose.runtime.composer.linkbuffer.changelist.d.AnchorAddressing;
                androidx.compose.runtime.composer.linkbuffer.changelist.d dVarO = cVar.o();
                long jA = androidx.compose.runtime.composer.linkbuffer.changelist.c.a(cVar);
                cVar.V(dVar);
                try {
                    androidx.compose.runtime.internal.j0.a(this, new androidx.compose.runtime.internal.z(-1241221479, true, new Function2() { // from class: androidx.compose.runtime.r3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return u3.G1(c4Var, obj, (h0) obj2, ((Integer) obj3).intValue());
                        }
                    }));
                    cVar.V(dVarO);
                    androidx.compose.runtime.composer.linkbuffer.changelist.c.b(cVar, dVarO == androidx.compose.runtime.composer.linkbuffer.changelist.d.RelativeAddressing ? jA : -1L);
                    this.f31450z = z12;
                } catch (Throwable th) {
                    cVar.V(dVarO);
                    androidx.compose.runtime.composer.linkbuffer.changelist.c.b(cVar, dVarO == androidx.compose.runtime.composer.linkbuffer.changelist.d.RelativeAddressing ? jA : -1L);
                    throw th;
                }
            } else {
                this.G = true;
                androidx.compose.runtime.composer.linkbuffer.u uVar = this.F;
                this.f31428d.n(new v4(c4Var, obj, this.f31434j, this.F.r(), this.F.r().q0().e(uVar.B(uVar.m())), EmptyList.f107855a, j1(), null));
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 81116, key = -1241221479, startOffset = 81086)
    @q
    public static final Unit G1(c4 c4Var, Object obj, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1241221479, i10, -1, "androidx.compose.runtime.LinkComposer.invokeMovableContentLambda.<anonymous>.<anonymous> (LinkComposer.kt:2031)");
            }
            c4Var.a().r(obj, h0Var, 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    private static final androidx.compose.runtime.tooling.a H1(u3 u3Var) {
        return u3Var.l1();
    }

    private final boolean J1(long j10) {
        long jQ = this.E.Q();
        return jQ == -1 || v3.t(this.E.L(), j10, jQ) == jQ;
    }

    private final int M1(int i10) {
        int iE0 = this.E.e0(i10);
        int[] iArrP = this.E.L().q0().p();
        int i11 = 0;
        for (int iX0 = iE0 < 0 ? this.E.L().x0() : this.E.j(iE0); iX0 >= 0 && iX0 != i10; iX0 = iArrP[iX0 + 1]) {
            if (!this.E.R(iX0)) {
                i11++;
            }
        }
        return i11;
    }

    private final <R> R N1(j1 j1Var, j1 j1Var2, int i10, List<? extends Pair<m6, ? extends Object>> list, Function0<? extends R> function0) {
        R rInvoke;
        boolean z10 = this.Q;
        int i11 = this.f31438n;
        try {
            this.Q = true;
            this.f31438n = 0;
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Pair<m6, ? extends Object> pair = list.get(i12);
                m6 m6VarA = pair.a();
                Object objB = pair.b();
                if (objB != null) {
                    T0(m6VarA, objB);
                } else {
                    T0(m6VarA, null);
                }
            }
            if (j1Var == null || (rInvoke = (R) j1Var.y0(j1Var2, i10, function0)) == null) {
                rInvoke = function0.invoke();
            }
            this.Q = z10;
            this.f31438n = i11;
            return rInvoke;
        } catch (Throwable th) {
            this.Q = z10;
            this.f31438n = i11;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static Object O1(u3 u3Var, j1 j1Var, j1 j1Var2, int i10, List list, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j1Var = null;
        }
        if ((i11 & 2) != 0) {
            j1Var2 = null;
        }
        if ((i11 & 4) != 0) {
            i10 = -1;
        }
        if ((i11 & 8) != 0) {
            list = EmptyList.f107855a;
        }
        return u3Var.N1(j1Var, j1Var2, i10, list, function0);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x025e  */
    @c3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void P1() {
        int i10;
        long j10;
        long j11;
        char c10;
        int i11;
        int iJ;
        int i12;
        int i13;
        int i14;
        long j12;
        int iY2;
        int iY22;
        int i15;
        int iHashCode;
        long j13;
        long jRotateLeft;
        long j14;
        int i16;
        boolean z10 = this.Q;
        int i17 = 1;
        this.Q = true;
        androidx.compose.runtime.composer.linkbuffer.e0 e0Var = this.E;
        int iC = e0Var.C();
        int i18 = this.f31438n;
        long j15 = this.S;
        int i19 = this.f31439o;
        int i20 = this.f31440p;
        int iJ2 = e0Var.j(iC);
        int i21 = 0;
        loop0: while (true) {
            int i22 = i17;
            int i23 = -1;
            if (iJ2 == -1) {
                i10 = i18;
                j10 = j15;
                j11 = 4294967295L;
                c10 = StringUtil.SPACE;
                break;
            }
            if (e0Var.f0(iJ2)) {
                e0Var.i0(iJ2);
                j11 = 4294967295L;
                m6 m6VarY1 = Y1(iJ2);
                if (m6VarY1.B(this.f31435k.p(m6VarY1))) {
                    this.D = null;
                    M1(iJ2);
                    m6VarY1.f(this);
                    this.D = null;
                    i21 = i22;
                    i11 = i21;
                    iJ = e0Var.j(iJ2);
                    c10 = StringUtil.SPACE;
                    if (i11 == 0 || iJ == -1) {
                        i10 = i18;
                        j10 = j15;
                        i12 = i21;
                        i13 = i11;
                    } else {
                        boolean zS = e0Var.S(iJ2);
                        if (zS) {
                            if (e0Var.P(iJ2) instanceof c4) {
                                i12 = i21;
                                this.S = 126665345;
                                i10 = i18;
                                j10 = j15;
                                i13 = i11;
                            } else {
                                i12 = i21;
                                int iN = e0Var.N(iJ2);
                                int i24 = this.f31440p;
                                Object objP = e0Var.P(iJ2);
                                Object objM = e0Var.M(iJ2);
                                if (objP != null) {
                                    i10 = i18;
                                    j10 = j15;
                                    i13 = i11;
                                    if (objP instanceof Enum) {
                                        iHashCode = ((Enum) objP).ordinal();
                                        j13 = this.S;
                                        i15 = 3;
                                    } else {
                                        i15 = 3;
                                        iHashCode = objP.hashCode();
                                        j13 = this.S;
                                    }
                                    jRotateLeft = Long.rotateLeft(Long.rotateLeft(j13, i15) ^ ((long) iHashCode), i15);
                                    j14 = 0;
                                } else if (objM == null || iN != 207 || objM.equals(h0.f30440a.a())) {
                                    i10 = i18;
                                    j10 = j15;
                                    i13 = i11;
                                    jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) iN), 3);
                                    j14 = i24;
                                } else {
                                    int iHashCode2 = objM.hashCode();
                                    i13 = i11;
                                    i10 = i18;
                                    j10 = j15;
                                    this.S = ((long) i24) ^ Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) iHashCode2), 3);
                                }
                                this.S = jRotateLeft ^ j14;
                            }
                            this.f31441q.l(this.f31438n);
                            this.f31441q.l(this.f31440p);
                            if (e0Var.X(iJ2)) {
                                this.H.A(e0Var.b0(iJ2));
                                i16 = 0;
                                this.f31438n = 0;
                            } else {
                                i16 = 0;
                            }
                            this.f31440p = i16;
                        } else {
                            i10 = i18;
                            j10 = j15;
                            i12 = i21;
                            i13 = i11;
                            int i25 = this.f31438n;
                            if (e0Var.X(iJ2)) {
                                iY22 = i22;
                            } else {
                                UInt.h(iJ2);
                                iY22 = y2((((long) 0) << 32) | (((long) iJ2) & j11));
                            }
                            this.f31438n = i25 + iY22;
                            if (!e0Var.R(iJ2)) {
                                this.f31440p++;
                            }
                        }
                        if (zS) {
                            iJ2 = iJ;
                            i17 = i22;
                            i21 = i12;
                            i18 = i10;
                            j15 = j10;
                        } else {
                            i23 = -1;
                        }
                    }
                    if (iJ == i23 && i13 == 0) {
                        int i26 = this.f31438n;
                        if (e0Var.X(iJ2)) {
                            UInt.h(iJ2);
                            iY2 = y2((((long) 0) << 32) | (((long) iJ2) & j11));
                        } else {
                            iY2 = i22;
                        }
                        this.f31438n = i26 + iY2;
                        if (!e0Var.R(iJ2)) {
                            this.f31440p++;
                        }
                    }
                    int i27 = iJ2;
                    iJ2 = e0Var.a0(iJ2);
                    int iE0 = i27;
                    while (iJ2 == -1) {
                        iE0 = e0Var.e0(iE0);
                        if (iE0 == -1 || iE0 == iC) {
                            break loop0;
                        }
                        if (e0Var.X(iE0)) {
                            this.H.D();
                        }
                        this.f31440p = this.f31441q.j();
                        int iJ3 = this.f31441q.j();
                        long j16 = 0;
                        UInt.h(iE0);
                        this.f31438n = iJ3 + y2((j16 << 32) | (((long) iE0) & j11));
                        int iN2 = e0Var.N(iE0);
                        int i28 = this.f31440p;
                        Object objP2 = e0Var.P(iE0);
                        Object objM2 = e0Var.M(iE0);
                        if (objP2 != null) {
                            i14 = 3;
                            iN2 = objP2 instanceof Enum ? ((Enum) objP2).ordinal() : objP2.hashCode();
                            j12 = j16 ^ this.S;
                        } else if (objM2 == null || iN2 != 207 || objM2.equals(h0.f30440a.a())) {
                            i14 = 3;
                            j12 = this.S ^ ((long) i28);
                        } else {
                            this.S = Long.rotateRight(((long) objM2.hashCode()) ^ Long.rotateRight(this.S ^ ((long) i28), 3), 3);
                            if (e0Var.R(iE0)) {
                                this.f31440p++;
                            }
                            iJ2 = e0Var.a0(iE0);
                        }
                        this.S = Long.rotateRight(((long) iN2) ^ Long.rotateRight(j12, i14), i14);
                        if (e0Var.R(iE0)) {
                        }
                        iJ2 = e0Var.a0(iE0);
                    }
                    i17 = i22;
                    i21 = i12;
                    i18 = i10;
                    j15 = j10;
                } else {
                    this.P.add(m6VarY1);
                    androidx.compose.runtime.tooling.s sVarA = this.f31433i.a();
                    if (sVarA != null) {
                        try {
                            sVarA.a(m6VarY1);
                            m6VarY1.F();
                        } finally {
                            sVarA.c(m6VarY1);
                        }
                    } else {
                        m6VarY1.F();
                    }
                    c9.m(this.P);
                }
            } else {
                j11 = 4294967295L;
            }
            i11 = 0;
            iJ = e0Var.j(iJ2);
            c10 = StringUtil.SPACE;
            if (i11 == 0) {
            }
            i10 = i18;
            j10 = j15;
            i12 = i21;
            i13 = i11;
            if (iJ == i23) {
                int i262 = this.f31438n;
                if (e0Var.X(iJ2)) {
                }
                this.f31438n = i262 + iY2;
                if (!e0Var.R(iJ2)) {
                }
            }
            int i272 = iJ2;
            iJ2 = e0Var.a0(iJ2);
            int iE02 = i272;
            while (iJ2 == -1) {
            }
            i17 = i22;
            i21 = i12;
            i18 = i10;
            j15 = j10;
        }
        i21 = i12;
        e0Var.k0(iC);
        if (i21 != 0) {
            e0Var.r0();
            UInt.h(iC);
            int iY23 = y2((((long) 0) << c10) | (((long) iC) & j11));
            this.f31438n = i10 + iY23;
            this.f31439o = i19 + iY23;
            this.f31440p = i20;
        } else {
            f2();
        }
        this.S = j10;
        this.Q = z10;
    }

    private final void Q1() {
        U1(this.E.Q());
        this.H.O();
    }

    private final void R1(long j10) {
        if (this.K.i()) {
            this.H.x(this.F.r(), j10);
        } else {
            this.H.y(this.F.r(), j10, this.K);
            this.K = new androidx.compose.runtime.composer.linkbuffer.changelist.e();
        }
    }

    private final void S1(y5 y5Var) {
        androidx.collection.a2<y5> a2Var = this.f31449y;
        if (a2Var == null) {
            a2Var = new androidx.collection.a2<>(0, 1, null);
            this.f31449y = a2Var;
        }
        a2Var.j0(this.E.o(), y5Var);
    }

    private final void T1() {
        if (this.f31430f.j0(536870912)) {
            this.f31434j.h0();
            androidx.compose.runtime.composer.linkbuffer.changelist.a aVar = new androidx.compose.runtime.composer.linkbuffer.changelist.a();
            this.T = aVar;
            androidx.compose.runtime.composer.linkbuffer.e0 e0VarQ0 = this.f31430f.Q0();
            try {
                this.E = e0VarQ0;
                androidx.compose.runtime.composer.linkbuffer.changelist.c cVar = this.H;
                androidx.compose.runtime.composer.linkbuffer.changelist.a aVarP = cVar.p();
                try {
                    cVar.W(aVar);
                    U1(e0VarQ0.l0());
                    cVar.W(aVarP);
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    cVar.W(aVarP);
                    throw th;
                }
            } finally {
                e0VarQ0.f();
            }
        }
    }

    private final void U1(long j10) {
        int i10 = (int) j10;
        boolean z10 = (this.E.k(i10) & 8388608) == 8388608;
        if (z10) {
            this.H.k();
            this.H.A(this.E.b0(i10));
        }
        X1(this, j10, z10, 0);
        this.H.k();
        if (z10) {
            this.H.D();
        }
    }

    private static final v4 V1(u3 u3Var, int i10, List<v4> list) {
        Object objP = u3Var.E.P(i10);
        Intrinsics.n(objP, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        c4 c4Var = (c4) objP;
        Object objM = u3Var.E.m(i10, 0);
        List<Pair<m6, Object>> listR = v3.r(u3Var.E, i10, u3Var.f31435k);
        return new v4(c4Var, objM, u3Var.f31434j, u3Var.E.L(), u3Var.E.L().q0().e(i10), listR, u3Var.k1(i10), list);
    }

    private static final v4 W1(u3 u3Var, int i10) {
        boolean z10;
        int iK = u3Var.E.k(i10);
        List listB = null;
        if ((iK & 268435456) != 268435456) {
            return null;
        }
        if ((iK & 536870912) == 536870912) {
            List listJ = CollectionsKt.j();
            androidx.compose.runtime.composer.linkbuffer.e0 e0Var = u3Var.E;
            int iJ = e0Var.j(i10);
            loop0: while (iJ != -1) {
                if ((u3Var.E.k(iJ) & 268435456) == 268435456) {
                    v4 v4VarW1 = W1(u3Var, iJ);
                    if (v4VarW1 != null) {
                        ((ListBuilder) listJ).add(v4VarW1);
                    }
                    z10 = true;
                } else {
                    z10 = false;
                }
                int iJ2 = e0Var.j(iJ);
                if (z10 || iJ2 == -1 || (u3Var.E.k(iJ) & 536870912) != 536870912) {
                    int iE0 = iJ;
                    iJ = e0Var.a0(iJ);
                    while (iJ == -1) {
                        iE0 = e0Var.e0(iE0);
                        if (iE0 == -1 || iE0 == i10) {
                            break loop0;
                        }
                        iJ = e0Var.a0(iE0);
                    }
                } else {
                    iJ = iJ2;
                }
            }
            listB = CollectionsKt.b(listJ);
        }
        return V1(u3Var, i10, listB);
    }

    public static androidx.compose.runtime.tooling.a X0(u3 u3Var) {
        return u3Var.l1();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[PHI: r0
      0x0047: PHI (r0v5 int) = (r0v2 int), (r0v4 int), (r0v9 int) binds: [B:64:0x011b, B:34:0x009e, B:13:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final int X1(u3 u3Var, long j10, boolean z10, int i10) {
        int iK;
        int i11 = (int) j10;
        int i12 = 0;
        if (i11 < 0) {
            return 0;
        }
        int iK2 = u3Var.E.k(i11);
        if ((iK2 & 268435456) == 268435456) {
            v4 v4VarW1 = W1(u3Var, i11);
            if (v4VarW1 != null) {
                u3Var.f31428d.c(v4VarW1);
                u3Var.H.L(u3Var.f31434j, u3Var.f31428d, v4VarW1);
            }
            if (z10) {
                u3Var.H.l(i10, i11);
            } else {
                iK = u3Var.E.k(i11);
                i12 = (iK & 8388608) == 8388608 ? 1 : iK & 8388607;
            }
        } else if ((iK2 & 1073741824) == 1073741824) {
            Object objM = u3Var.E.m(i11, 0);
            g7 g7Var = objM instanceof g7 ? (g7) objM : null;
            f7 f7VarA = g7Var != null ? g7Var.a() : null;
            a aVar = f7VarA instanceof a ? (a) f7VarA : null;
            if (aVar != null) {
                for (u3 u3Var2 : aVar.a().D()) {
                    u3Var2.T1();
                    u3Var.f31428d.x(u3Var2.f31434j);
                }
            }
            iK = u3Var.E.k(i11);
            if ((iK & 8388608) == 8388608) {
            }
        } else if ((iK2 & 536870912) == 536870912 || (iK2 & Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            androidx.compose.runtime.composer.linkbuffer.e0 e0Var = u3Var.E;
            int iJ = e0Var.j(i11);
            int i13 = -1;
            UInt.h(iJ);
            long jA0 = (((long) (-1)) << 32) | (((long) iJ) & 4294967295L);
            int iX1 = 0;
            while (true) {
                int i14 = (int) jA0;
                if (i14 == i13) {
                    break;
                }
                int i15 = (u3Var.E.k(i14) & 8388608) == 8388608 ? 1 : i12;
                if (i15 != 0) {
                    u3Var.H.k();
                    u3Var.H.A(u3Var.E.b0(i14));
                }
                iX1 += X1(u3Var, jA0, i15 != 0 || z10, i15 != 0 ? 0 : i10 + iX1);
                if (i15 != 0) {
                    u3Var.H.k();
                    u3Var.H.D();
                }
                jA0 = (((long) i14) << 32) | (((long) e0Var.a0(i14)) & 4294967295L);
                i12 = 0;
                i13 = -1;
            }
            i12 = iX1;
        } else {
            iK = u3Var.E.k(i11);
            if ((iK & 8388608) == 8388608) {
            }
        }
        if ((iK2 & 8388608) == 8388608) {
            return 1;
        }
        return i12;
    }

    private final m6 Y1(int i10) {
        Object objM = this.E.m(i10, 0);
        if (Intrinsics.g(objM, h0.f30440a.a())) {
            j0.d("Cannot obtain RecomposeScope. Group does not have a corresponding slot.");
        }
        if (!(objM instanceof m6)) {
            j0.d("Expected a RecomposeScope in the first non-utility slot, found " + objM + org.apache.commons.io.j.f116242a);
        }
        return (m6) objM;
    }

    private final boolean Z1(int i10) {
        return this.E.S(i10);
    }

    private final void a2(boolean z10) {
        if (!this.F.w()) {
            androidx.compose.runtime.composer.linkbuffer.r rVarD = this.F.d();
            if (z10) {
                rVarD.B();
            }
        }
        androidx.compose.runtime.composer.linkbuffer.u uVar = new androidx.compose.runtime.composer.linkbuffer.u(this.f31430f.q0(), false, false);
        uVar.g();
        this.F = uVar;
    }

    public static androidx.compose.runtime.tooling.a b1(u3 u3Var) {
        return u3Var.l1();
    }

    private final void c1() {
        h1();
        this.f31436l.clear();
        this.f31441q.f29555b = 0;
        this.f31447w.f29555b = 0;
        this.A.f29555b = 0;
        this.f31449y = null;
        this.K.c();
        this.S = 0;
        this.L = 0;
        this.f31446v = false;
        this.W = false;
        this.B = false;
        this.Q = false;
        this.f31445u = false;
        this.C = -1;
        if (!this.E.T()) {
            this.E.f();
        }
        a2(false);
    }

    private final void e2() {
        this.f31439o = this.E.q0() + this.f31439o;
    }

    private final void f2() {
        this.f31439o = this.E.F();
        this.E.r0();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void g1() {
        m6 m6Var;
        boolean z10;
        if (this.W) {
            m6 m6Var2 = new m6(this.f31434j);
            this.P.add(m6Var2);
            x2(m6Var2);
            t1(m6Var2);
            return;
        }
        int iC = this.E.C();
        m6 m6VarV = v3.v(this.E, iC);
        Object objL0 = m6VarV != null ? this.f31435k.l0(m6VarV) : null;
        boolean zF0 = this.E.f0(iC);
        if (zF0) {
            this.E.g0(67108864);
        }
        Object objZ = this.E.Z();
        if (Intrinsics.g(objZ, h0.f30440a.a())) {
            m6Var = new m6(this.f31434j);
            x2(m6Var);
        } else {
            Intrinsics.n(objZ, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            m6Var = (m6) objZ;
        }
        if (zF0 || objL0 != null) {
            z10 = true;
        } else {
            boolean zN = m6Var.n();
            if (zN) {
                m6Var.L(false);
            }
            if (!zN) {
                z10 = false;
            }
        }
        m6Var.O(z10);
        this.P.add(m6Var);
        t1(m6Var);
        if (m6Var.q()) {
            m6Var.N(false);
            m6Var.R(true);
            this.H.a0(m6Var);
            if (this.B || !m6Var.v()) {
                return;
            }
            this.B = true;
            this.C = this.E.C();
            m6Var.Q(true);
        }
    }

    private final List<androidx.compose.runtime.tooling.d> g2(int i10, Integer num) {
        if (!this.N) {
            return EmptyList.f107855a;
        }
        androidx.compose.runtime.composer.linkbuffer.e0 e0VarQ0 = this.f31430f.Q0();
        try {
            return androidx.compose.runtime.composer.linkbuffer.f0.b(e0VarQ0, i10, num);
        } finally {
            e0VarQ0.f();
        }
    }

    private final void h1() {
        this.f31437m = null;
        this.f31438n = 0;
        this.f31439o = 0;
        this.S = 0L;
        this.f31446v = false;
        this.P.clear();
        i1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h2(Object obj, Object obj2) {
        if (obj2 == obj) {
            return true;
        }
        g7 g7Var = obj2 instanceof g7 ? (g7) obj2 : null;
        return (g7Var != null ? g7Var.a() : null) == obj;
    }

    private final void i1() {
        this.f31442r = null;
        this.f31443s = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void i2(int i10, Object obj, int i11, Object obj2) {
        long jRotateLeft;
        long j10;
        int i12;
        A2();
        int i13 = this.f31440p;
        if (obj != null) {
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) (obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode())), 3);
            j10 = 0;
        } else {
            if (obj2 != null && i10 == 207 && !obj2.equals(h0.f30440a.a())) {
                this.S = Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) obj2.hashCode()), 3) ^ ((long) i13);
                if (obj == null) {
                    this.f31440p++;
                }
                c.a aVar = e0.c.f96522b;
                aVar.getClass();
                boolean z10 = i11 == e0.c.f96523c;
                x3 x3Var = null;
                if (!this.W) {
                    this.E.d();
                    androidx.compose.runtime.composer.linkbuffer.u uVar = this.F;
                    if (z10) {
                        h0.a aVar2 = h0.f30440a;
                        Object objA = aVar2.a();
                        androidx.compose.runtime.composer.linkbuffer.u.a(uVar, i10, objA == aVar2.a() ? 8388608 : 25165824, objA, null, aVar2.a());
                    } else if (obj2 != null) {
                        Object objA2 = obj == null ? h0.f30440a.a() : obj;
                        androidx.compose.runtime.composer.linkbuffer.u.a(uVar, i10, objA2 == h0.f30440a.a() ? 33554432 : 50331648, objA2, obj2, null);
                    } else {
                        Object objA3 = obj == null ? h0.f30440a.a() : obj;
                        androidx.compose.runtime.composer.linkbuffer.u.a(uVar, i10, objA3 == h0.f30440a.a() ? 0 : 16777216, objA3, null, null);
                    }
                    x3 x3Var2 = this.f31437m;
                    if (x3Var2 != null) {
                        androidx.compose.runtime.composer.linkbuffer.j jVar = new androidx.compose.runtime.composer.linkbuffer.j(i10, -1, v3.A(uVar.n()), -1, 0);
                        x3Var2.k(jVar, this.f31438n - x3Var2.e());
                        x3Var2.j(jVar);
                    }
                    s1(z10, null);
                    return;
                }
                aVar.getClass();
                boolean z11 = i11 == e0.c.f96524d && this.B;
                if (this.f31437m == null) {
                    int iQ = this.E.q();
                    if (!z11 && iQ == i10 && Intrinsics.g(obj, this.E.s())) {
                        l2(z10, obj2);
                        i12 = -1;
                    } else {
                        i12 = -1;
                        this.f31437m = new x3(this.E.i(), this.f31438n);
                    }
                } else {
                    i12 = -1;
                }
                x3 x3Var3 = this.f31437m;
                if (x3Var3 != null) {
                    androidx.compose.runtime.composer.linkbuffer.j jVarD = x3Var3.d(i10, obj);
                    if (z11 || jVarD == null) {
                        this.E.d();
                        this.W = true;
                        this.D = null;
                        r1();
                        androidx.compose.runtime.composer.linkbuffer.u uVar2 = this.F;
                        if (z10) {
                            h0.a aVar3 = h0.f30440a;
                            Object objA4 = aVar3.a();
                            androidx.compose.runtime.composer.linkbuffer.u.a(uVar2, i10, objA4 == aVar3.a() ? 8388608 : 25165824, objA4, null, aVar3.a());
                        } else if (obj2 != null) {
                            Object objA5 = obj == null ? h0.f30440a.a() : obj;
                            androidx.compose.runtime.composer.linkbuffer.u.a(uVar2, i10, objA5 == h0.f30440a.a() ? 33554432 : 50331648, objA5, obj2, null);
                        } else {
                            Object objA6 = obj == null ? h0.f30440a.a() : obj;
                            androidx.compose.runtime.composer.linkbuffer.u.a(uVar2, i10, objA6 == h0.f30440a.a() ? 0 : 16777216, objA6, null, null);
                        }
                        androidx.compose.runtime.composer.linkbuffer.j jVar2 = new androidx.compose.runtime.composer.linkbuffer.j(i10, Integer.valueOf(i12), v3.A(uVar2.n()), -1, 0);
                        x3Var3.k(jVar2, this.f31438n - x3Var3.e());
                        x3Var3.j(jVar2);
                        x3Var = new x3(new ArrayList(), z10 ? 0 : this.f31438n);
                    } else {
                        x3Var3.j(jVarD);
                        long jB = jVarD.b();
                        this.f31438n = x3Var3.i(jVarD) + x3Var3.e();
                        int iO = x3Var3.o(jVarD);
                        int iA = iO - x3Var3.a();
                        x3Var3.m(iO, x3Var3.a());
                        if (iA > 0) {
                            this.E.j0(x3Var3.g());
                            this.H.B(iA);
                        }
                        x3Var3.h(jVarD.c());
                        this.E.j0(jB);
                        l2(z10, obj2);
                    }
                }
                s1(z10, x3Var);
                return;
            }
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) i10), 3);
            j10 = i13;
        }
        this.S = jRotateLeft ^ j10;
        if (obj == null) {
        }
        c.a aVar4 = e0.c.f96522b;
        aVar4.getClass();
        if (i11 == e0.c.f96523c) {
        }
        x3 x3Var4 = null;
        if (!this.W) {
        }
    }

    private final y5 j1() {
        y5 y5Var = this.D;
        return y5Var != null ? y5Var : k1(this.E.C());
    }

    private final void j2(int i10) {
        e0.c.f96522b.getClass();
        i2(i10, null, e0.c.f96523c, null);
    }

    private final y5 k1(int i10) {
        y5 y5Var;
        if (this.W && this.G) {
            int iM = this.F.m();
            while (iM >= 0) {
                if (this.F.t(iM) == 202 && Intrinsics.g(this.F.u(iM), j0.j())) {
                    Object objS = this.F.s(iM);
                    Intrinsics.n(objS, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    y5 y5Var2 = (y5) objS;
                    this.D = y5Var2;
                    return y5Var2;
                }
                iM = this.F.B(iM);
            }
        }
        if (!this.E.U()) {
            while (i10 >= 0) {
                if (this.E.N(i10) == 202 && Intrinsics.g(this.E.P(i10), j0.j())) {
                    androidx.collection.a2<y5> a2Var = this.f31449y;
                    if (a2Var == null || (y5Var = (y5) a2Var.n(i10)) == null) {
                        Object objM = this.E.M(i10);
                        Intrinsics.n(objM, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        y5Var = (y5) objM;
                    }
                    this.D = y5Var;
                    return y5Var;
                }
                i10 = this.E.e0(i10);
            }
        }
        y5 y5Var3 = this.f31448x;
        this.D = y5Var3;
        return y5Var3;
    }

    private final void k2(int i10, Object obj) {
        e0.c.f96522b.getClass();
        i2(i10, obj, e0.c.f96523c, null);
    }

    private final androidx.compose.runtime.tooling.a l1() {
        if (!this.N) {
            return null;
        }
        List listJ = CollectionsKt.j();
        ListBuilder listBuilder = (ListBuilder) listJ;
        listBuilder.addAll(androidx.compose.runtime.composer.linkbuffer.v.a(this.F));
        listBuilder.addAll(androidx.compose.runtime.composer.linkbuffer.f0.a(this.E));
        listBuilder.addAll(N0());
        return new androidx.compose.runtime.tooling.a(CollectionsKt.b(listJ), this.N);
    }

    private final void l2(boolean z10, Object obj) {
        if (z10) {
            this.E.t0();
            return;
        }
        if (obj != null && this.E.p() != obj) {
            this.H.b0(obj);
        }
        this.E.s0();
    }

    @c3
    public static /* synthetic */ void m0() {
    }

    @c3
    private final void m1(androidx.collection.r2<Object, Object> r2Var, Function2<? super h0, ? super Integer, Unit> function2) {
        if (this.Q) {
            j0.d("Reentrant composition is not supported");
        }
        androidx.compose.runtime.tooling.s sVarA = this.f31433i.a();
        androidx.compose.runtime.internal.d1 d1Var = androidx.compose.runtime.internal.d1.f30517a;
        d1Var.getClass();
        Trace.beginSection("Compose:recompose");
        try {
            this.M = Long.hashCode(androidx.compose.runtime.snapshots.a0.L().p());
            this.f31449y = null;
            U0(r2Var);
            this.f31438n = 0;
            this.Q = true;
            if (sVarA != null) {
                sVarA.e(this.f31434j);
            }
            try {
                m2();
                Object objK1 = K1();
                if (objK1 != function2 && function2 != null) {
                    x2(function2);
                }
                c cVar = this.O;
                androidx.compose.runtime.collection.d<o1> dVarB = u8.b();
                try {
                    dVarB.add(cVar);
                    if (function2 != null) {
                        k2(200, j0.n());
                        androidx.compose.runtime.internal.j0.a(this, function2);
                        o1(false);
                    } else if ((!this.f31445u && !this.f31450z) || objK1 == null || objK1.equals(h0.f30440a.a())) {
                        Z();
                    } else {
                        k2(200, j0.n());
                        TypeIntrinsics.q(objK1, 2);
                        androidx.compose.runtime.internal.j0.a(this, (Function2) objK1);
                        o1(false);
                    }
                    dVarB.g0(dVarB.J() - 1);
                    q1();
                    if (sVarA != null) {
                        sVarA.g(this.f31434j);
                    }
                    this.Q = false;
                    a2(false);
                    Unit unit = Unit.f107790a;
                    d1Var.getClass();
                    Trace.endSection();
                } catch (Throwable th) {
                    dVarB.g0(dVarB.J() - 1);
                    throw th;
                }
            } finally {
            }
        } catch (Throwable th2) {
            androidx.compose.runtime.internal.d1.f30517a.getClass();
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void m2() {
        this.f31440p = 0;
        this.E = this.f31430f.Q0();
        e0.c.f96522b.getClass();
        i2(100, null, e0.c.f96523c, null);
        this.f31428d.z();
        y5 y5VarJ = this.f31428d.j();
        this.A.l(this.f31450z ? 1 : 0);
        this.f31450z = M(y5VarJ);
        this.D = null;
        if (!this.f31444t) {
            this.f31444t = this.f31428d.f();
        }
        if (!this.N) {
            this.N = this.f31428d.g();
        }
        if (this.N) {
            r0<Object> r0VarC = androidx.compose.runtime.tooling.p.c();
            Intrinsics.n(r0VarC, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
            y5VarJ = y5VarJ.K0(r0VarC, new f9(I0()));
        }
        this.f31448x = y5VarJ;
        Set set = (Set) a1.c(y5VarJ, androidx.compose.runtime.tooling.y.c());
        if (set != null) {
            set.add(s0());
            this.f31428d.t(set);
        }
        i2(Long.hashCode(this.f31428d.h()), null, e0.c.f96523c, null);
    }

    private static final androidx.compose.runtime.tooling.a n1(u3 u3Var) {
        return u3Var.l1();
    }

    private final Object n2(Object obj) {
        return obj instanceof g7 ? ((g7) obj).a() : obj;
    }

    private final void o1(boolean z10) {
        long jRotateRight;
        long j10;
        List<androidx.compose.runtime.composer.linkbuffer.j> list;
        List<androidx.compose.runtime.composer.linkbuffer.j> list2;
        List<androidx.compose.runtime.composer.linkbuffer.j> list3;
        long jRotateRight2;
        long j11;
        int iH = this.f31441q.h() - 1;
        if (this.W) {
            int iM = this.F.m();
            int iT = this.F.t(iM);
            Object objU = this.F.u(iM);
            Object objS = this.F.s(iM);
            if (objU != null) {
                int iOrdinal = objU instanceof Enum ? ((Enum) objU).ordinal() : objU.hashCode();
                jRotateRight2 = Long.rotateRight(this.S ^ ((long) 0), 3);
                j11 = iOrdinal;
            } else if (objS == null || iT != 207 || objS.equals(h0.f30440a.a())) {
                jRotateRight2 = Long.rotateRight(this.S ^ ((long) iH), 3);
                j11 = iT;
            } else {
                this.S = Long.rotateRight(((long) objS.hashCode()) ^ Long.rotateRight(this.S ^ ((long) iH), 3), 3);
            }
            this.S = Long.rotateRight(jRotateRight2 ^ j11, 3);
        } else {
            int iC = this.E.C();
            int iN = this.E.N(iC);
            Object objP = this.E.P(iC);
            Object objM = this.E.M(iC);
            if (objP != null) {
                int iOrdinal2 = objP instanceof Enum ? ((Enum) objP).ordinal() : objP.hashCode();
                jRotateRight = Long.rotateRight(this.S ^ ((long) 0), 3);
                j10 = iOrdinal2;
            } else if (objM == null || iN != 207 || objM.equals(h0.f30440a.a())) {
                jRotateRight = Long.rotateRight(this.S ^ ((long) iH), 3);
                j10 = iN;
            } else {
                this.S = Long.rotateRight(((long) objM.hashCode()) ^ Long.rotateRight(this.S ^ ((long) iH), 3), 3);
            }
            this.S = Long.rotateRight(jRotateRight ^ j10, 3);
        }
        int i10 = this.f31439o;
        x3 x3Var = this.f31437m;
        if (x3Var != null && !x3Var.b().isEmpty()) {
            List<androidx.compose.runtime.composer.linkbuffer.j> listB = x3Var.b();
            List<androidx.compose.runtime.composer.linkbuffer.j> listF = x3Var.f();
            Set setP = androidx.compose.runtime.snapshots.d.p(listF);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size = listF.size();
            int size2 = listB.size();
            int i11 = 0;
            int i12 = 0;
            int iQ = 0;
            while (i11 < size2) {
                androidx.compose.runtime.composer.linkbuffer.j jVar = listB.get(i11);
                if (((HashSet) setP).contains(jVar)) {
                    list = listB;
                    if (!linkedHashSet.contains(jVar)) {
                        if (i12 < size) {
                            androidx.compose.runtime.composer.linkbuffer.j jVar2 = listF.get(i12);
                            if (jVar2 != jVar) {
                                int i13 = x3Var.i(jVar2);
                                linkedHashSet.add(jVar2);
                                if (i13 != iQ) {
                                    int iQ2 = x3Var.q(jVar2);
                                    list2 = list;
                                    list3 = listF;
                                    this.H.C(i13 + x3Var.e(), iQ + x3Var.e(), iQ2);
                                    x3Var.l(i13, iQ, iQ2);
                                } else {
                                    list2 = list;
                                    list3 = listF;
                                }
                            } else {
                                list2 = list;
                                list3 = listF;
                                i11++;
                            }
                            i12++;
                            iQ += x3Var.q(jVar2);
                            listB = list2;
                            listF = list3;
                        }
                    }
                    listB = list;
                } else {
                    this.H.P(x3Var.i(jVar) + x3Var.e(), jVar.f());
                    list = listB;
                    x3Var.p((int) jVar.b(), 0);
                    this.E.j0(jVar.b());
                    Q1();
                    this.E.q0();
                }
                i11++;
                listB = list;
            }
            this.H.k();
            if (!listB.isEmpty()) {
                this.E.r0();
            }
        }
        boolean z11 = this.W;
        if (!z11) {
            int i14 = this.f31438n;
            int iG = this.E.G();
            androidx.compose.runtime.composer.linkbuffer.r rVarL = this.E.L();
            int iO = this.E.o();
            int[] iArrP = rVarL.q0().p();
            while (true) {
                int i15 = iO;
                int i16 = iG;
                iG = i15;
                if (iG < 0) {
                    break;
                }
                U1(androidx.compose.runtime.composer.linkbuffer.h.d(this.E.C(), i16, iG));
                this.H.P(i14, this.E.c0(iG));
                this.H.k();
                iO = iArrP[iG + 1];
            }
            this.H.Q(this.E.o(), this.E.H());
        }
        if (z11) {
            if (z10) {
                this.K.f();
                i10 = 1;
            }
            this.J = this.F.m();
            this.E.g();
            this.F.j();
            if (!this.E.w()) {
                long jZ = this.F.z();
                R1(jZ);
                this.W = false;
                if (!this.E.L().isEmpty()) {
                    long jA = v3.A(jZ);
                    p2(jA, 0);
                    u2(jA, i10);
                }
            }
        } else {
            if (z10) {
                this.H.D();
            }
            long jD = this.E.D();
            if (i10 != y2(jD)) {
                u2(jD, i10);
            }
            int i17 = z10 ? 1 : i10;
            this.J = (int) jD;
            this.E.h();
            this.H.k();
            i10 = i17;
        }
        v1(i10, z11);
    }

    private final void p1() {
        o1(false);
    }

    private final void p2(long j10, int i10) {
        if (y2(j10) != i10) {
            if (v3.w(j10)) {
                androidx.collection.x1 x1Var = this.f31443s;
                if (x1Var == null) {
                    x1Var = new androidx.collection.x1(0, 1, null);
                    this.f31443s = x1Var;
                }
                x1Var.k0((int) j10, i10);
                return;
            }
            androidx.collection.x1 x1Var2 = this.f31442r;
            if (x1Var2 == null) {
                x1Var2 = new androidx.collection.x1(0, 1, null);
                this.f31442r = x1Var2;
            }
            x1Var2.k0((int) j10, i10);
        }
    }

    private final void q1() {
        o1(false);
        this.f31428d.d();
        o1(false);
        x1();
        this.E.f();
        this.f31445u = false;
        this.f31450z = this.A.j() != 0;
    }

    private final void q2(int i10, int i11, Object obj, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                this.S = ((long) 0) ^ Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) ((Enum) obj).ordinal()), 3);
                return;
            } else {
                this.S = ((long) 0) ^ Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) obj.hashCode()), 3);
                return;
            }
        }
        if (obj2 == null || i10 != 207 || obj2.equals(h0.f30440a.a())) {
            this.S = ((long) i11) ^ Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) i10), 3);
        } else {
            this.S = ((long) i11) ^ Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) obj2.hashCode()), 3);
        }
    }

    private final void r1() {
        if (this.F.w()) {
            androidx.compose.runtime.composer.linkbuffer.u uVar = new androidx.compose.runtime.composer.linkbuffer.u(this.f31430f.q0(), this.f31430f.w0(), this.f31430f.v0());
            this.F = uVar;
            uVar.f();
            this.G = false;
            this.D = null;
        }
    }

    private final void r2(int i10, int i11) {
        this.S = ((long) i11) ^ Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) i10), 3);
    }

    @c3
    public static /* synthetic */ void s() {
    }

    private final void s1(boolean z10, x3 x3Var) {
        this.f31436l.add(this.f31437m);
        this.f31437m = x3Var;
        this.f31441q.l(this.f31439o);
        this.f31441q.l(this.f31440p);
        this.f31441q.l(this.f31438n);
        if (z10) {
            this.f31438n = 0;
        }
        this.f31439o = 0;
        this.f31440p = 0;
        this.J = -1;
    }

    private final void s2(int i10, int i11, Object obj, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                this.S = Long.rotateRight(Long.rotateRight(this.S ^ ((long) 0), 3) ^ ((long) ((Enum) obj).ordinal()), 3);
                return;
            } else {
                this.S = Long.rotateRight(Long.rotateRight(this.S ^ ((long) 0), 3) ^ ((long) obj.hashCode()), 3);
                return;
            }
        }
        if (obj2 == null || i10 != 207 || obj2.equals(h0.f30440a.a())) {
            this.S = Long.rotateRight(Long.rotateRight(this.S ^ ((long) i11), 3) ^ ((long) i10), 3);
        } else {
            this.S = Long.rotateRight(Long.rotateRight(this.S ^ ((long) i11), 3) ^ ((long) obj2.hashCode()), 3);
        }
    }

    private final void t1(m6 m6Var) {
        m6Var.V(this.M);
        androidx.compose.runtime.tooling.s sVarA = this.f31433i.a();
        if (sVarA != null) {
            sVarA.a(m6Var);
        }
    }

    private final void t2(int i10, int i11) {
        this.S = Long.rotateRight(Long.rotateRight(this.S ^ ((long) i11), 3) ^ ((long) i10), 3);
    }

    private final void u1() {
        androidx.compose.runtime.composer.linkbuffer.w wVarP0 = this.f31430f.P0();
        try {
            androidx.compose.runtime.composer.linkbuffer.changelist.b.a(this.f31431g).g(i9.f30490a, wVarP0, e0.f.f96527a, I0());
            Unit unit = Unit.f107790a;
        } finally {
            wVarP0.e();
        }
    }

    private final void u2(long j10, int i10) {
        int iY2 = y2(j10);
        if (iY2 == i10) {
            return;
        }
        int i11 = i10 - iY2;
        int size = this.f31436l.size() - 1;
        while (true) {
            int i12 = (int) j10;
            if (i12 == -1) {
                return;
            }
            int iY22 = y2(j10) + i11;
            p2(j10, iY22);
            int i13 = size;
            while (true) {
                if (-1 < i13) {
                    x3 x3Var = this.f31436l.get(i13);
                    if (x3Var != null && x3Var.p(i12, iY22)) {
                        size = i13 - 1;
                        break;
                    }
                    i13--;
                } else {
                    break;
                }
            }
            if (v3.w(j10)) {
                j10 = this.E.D();
            } else {
                int[] iArrP = this.E.L().q0().p();
                if ((iArrP[i12 + 4] & 8388608) == 8388608) {
                    return;
                }
                int i14 = iArrP[i12 + 2];
                UInt.h(i14);
                j10 = (((long) i14) & 4294967295L) | (((long) 0) << 32);
            }
        }
    }

    private final void v1(int i10, boolean z10) {
        x3 x3Var = (x3) c9.m(this.f31436l);
        if (x3Var != null && !z10) {
            x3Var.n(x3Var.a() + 1);
        }
        this.f31437m = x3Var;
        this.f31438n = this.f31441q.j() + i10;
        this.f31440p = this.f31441q.j();
        this.f31439o = this.f31441q.j() + i10;
    }

    private final y5 v2(y5 y5Var, y5 y5Var2) {
        h.a<r0<Object>, r9<Object>> aVarBuilder = y5Var.builder();
        ((androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.f) aVarBuilder).putAll(y5Var2);
        androidx.compose.runtime.internal.s0 s0VarBuild = ((s0.a) aVarBuilder).build();
        k2(204, j0.u());
        w2(s0VarBuild);
        w2(y5Var2);
        o1(false);
        return s0VarBuild;
    }

    private final Function1<l0, Unit> w1(m6 m6Var) {
        androidx.compose.runtime.tooling.s sVarA = this.f31433i.a();
        if (sVarA != null) {
            sVarA.c(m6Var);
        }
        return m6Var.g(this.M);
    }

    private final void w2(Object obj) {
        K1();
        x2(obj);
    }

    private final void x1() {
        this.H.n();
        if (!this.f31436l.isEmpty()) {
            j0.d("Start/end imbalance");
        }
        h1();
    }

    private final int y2(long j10) {
        int iR;
        if (!v3.w(j10)) {
            int i10 = (int) j10;
            androidx.collection.x1 x1Var = this.f31442r;
            return (x1Var == null || (iR = x1Var.r(i10, -1)) < 0) ? this.E.L().q0().p()[i10 + 4] & 8388607 : iR;
        }
        androidx.collection.x1 x1Var2 = this.f31443s;
        if (x1Var2 != null) {
            return x1Var2.r((int) j10, 0);
        }
        return 0;
    }

    private final void z2() {
        if (!this.f31446v) {
            j0.d("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f31446v = false;
    }

    @Override // androidx.compose.runtime.h0
    public void A() {
        e0.c.f96522b.getClass();
        i2(125, null, e0.c.f96525e, null);
        this.f31446v = true;
    }

    @qd.l
    public final androidx.compose.runtime.composer.linkbuffer.e0 A1() {
        return this.E;
    }

    @Override // androidx.compose.runtime.h0
    public void B(int i10, @qd.m Object obj) {
        if (!this.W && this.E.q() == i10 && !Intrinsics.g(this.E.p(), obj) && this.C < 0) {
            this.C = this.E.o();
            this.B = true;
        }
        e0.c.f96522b.getClass();
        i2(i10, null, e0.c.f96523c, obj);
    }

    @Override // androidx.compose.runtime.h0
    @c3
    public void B0() {
        o1(false);
        o1(false);
        this.f31450z = this.A.j() != 0;
        this.D = null;
    }

    @qd.l
    public final androidx.compose.runtime.composer.linkbuffer.r B1() {
        return this.E.L();
    }

    @Override // androidx.compose.runtime.h0
    @qd.m
    public Object C() {
        m6 m6VarH = h();
        if (m6VarH != null) {
            return m6VarH.i();
        }
        return null;
    }

    @Override // androidx.compose.runtime.h0
    public void D(@qd.l String str) {
        if (this.W && this.N) {
            this.F.C(str);
        }
    }

    @Override // androidx.compose.runtime.h0
    @c3
    public void E() {
        if (!(this.f31439o == 0)) {
            j0.d("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.W) {
            return;
        }
        m6 m6VarH = h();
        if (m6VarH != null) {
            m6VarH.G();
        }
        if (this.E.o() >= 0) {
            if (this.E.S(this.E.C())) {
                P1();
                return;
            }
        }
        f2();
    }

    @Override // androidx.compose.runtime.h0
    public void E0() {
        o1(false);
    }

    @Override // androidx.compose.runtime.h0
    public void F0() {
        o1(false);
    }

    @Override // androidx.compose.runtime.h0
    public void G(int i10, @qd.l String str) {
        if (this.W && this.N) {
            this.F.E(i10, str);
        }
    }

    @Override // androidx.compose.runtime.h0
    public boolean H() {
        m6 m6VarH;
        return !n() || this.f31450z || ((m6VarH = h()) != null && m6VarH.l());
    }

    @Override // androidx.compose.runtime.e3
    @qd.m
    public o H0() {
        return this.T;
    }

    @Override // androidx.compose.runtime.h0
    public void I(@qd.l k6 k6Var) {
        m6 m6Var = k6Var instanceof m6 ? (m6) k6Var : null;
        if (m6Var != null) {
            m6Var.U(true);
        }
    }

    @Override // androidx.compose.runtime.e3
    @qd.m
    public androidx.compose.runtime.tooling.n I0() {
        if (this.N) {
            return this.V;
        }
        return null;
    }

    public final boolean I1() {
        return this.R;
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void J() {
        o1(false);
    }

    @Override // androidx.compose.runtime.e3
    public boolean J0() {
        return this.f31431g.f();
    }

    @Override // androidx.compose.runtime.h0
    @c3
    @qd.l
    public m0 K() {
        k2(206, j0.A());
        if (this.W) {
            this.F.b(1073741824);
        }
        Object objK1 = K1();
        m7 l7Var = objK1 instanceof m7 ? (m7) objK1 : null;
        if (l7Var == null) {
            l7Var = new l7(new a(new b(this.S, this.f31444t, this.N, this.f31434j.M())), androidx.compose.runtime.composer.linkbuffer.l.e());
            x2(l7Var);
        }
        f7 f7VarA = l7Var.a();
        Intrinsics.n(f7VarA, "null cannot be cast to non-null type androidx.compose.runtime.LinkComposer.CompositionContextHolder");
        a aVar = (a) f7VarA;
        aVar.a().I(j1());
        o1(false);
        return aVar.a();
    }

    @Override // androidx.compose.runtime.e3
    public boolean K0() {
        return this.N;
    }

    @qd.m
    public final Object K1() {
        if (this.W) {
            A2();
            return h0.f30440a.a();
        }
        Object objZ = this.E.Z();
        return (!this.B || (objZ instanceof m7)) ? objZ : h0.f30440a.a();
    }

    @Override // androidx.compose.runtime.h0
    public void L() {
        if (this.W && this.N) {
            this.F.D();
        }
    }

    @Override // androidx.compose.runtime.e3
    public boolean L0() {
        return this.Q;
    }

    @qd.m
    public final Object L1() {
        if (this.W) {
            A2();
            return h0.f30440a.a();
        }
        Object objZ = this.E.Z();
        if (this.B && !(objZ instanceof m7)) {
            return h0.f30440a.a();
        }
        if (objZ instanceof g7) {
            this.H.d0(v3.l((g7) objZ), this.E.L().q0().e(this.J));
        }
        return objZ;
    }

    @Override // androidx.compose.runtime.h0
    public boolean M(@qd.m Object obj) {
        if (Intrinsics.g(K1(), obj)) {
            return false;
        }
        x2(obj);
        return true;
    }

    @Override // androidx.compose.runtime.e3
    @qd.p
    public int M0() {
        if (this.W) {
            androidx.compose.runtime.composer.linkbuffer.u uVar = this.F;
            return uVar.t(uVar.m());
        }
        androidx.compose.runtime.composer.linkbuffer.e0 e0Var = this.E;
        return e0Var.N(e0Var.C());
    }

    @Override // androidx.compose.runtime.h0
    public void N(int i10) {
        if (this.f31437m != null) {
            e0.c.f96522b.getClass();
            i2(i10, null, e0.c.f96523c, null);
            return;
        }
        A2();
        this.S = Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) i10), 3) ^ ((long) this.f31440p);
        this.f31440p++;
        androidx.compose.runtime.composer.linkbuffer.e0 e0Var = this.E;
        if (this.W) {
            e0Var.d();
            androidx.compose.runtime.composer.linkbuffer.u uVar = this.F;
            h0.a aVar = h0.f30440a;
            Object objA = aVar.a();
            androidx.compose.runtime.composer.linkbuffer.u.a(uVar, i10, objA == aVar.a() ? 0 : 16777216, objA, null, null);
            s1(false, null);
            return;
        }
        if (e0Var.q() == i10 && !e0Var.v()) {
            e0Var.s0();
            s1(false, null);
            return;
        }
        if (!e0Var.V()) {
            int i11 = this.f31438n;
            Q1();
            this.H.P(i11, e0Var.q0());
        }
        e0Var.d();
        this.W = true;
        this.D = null;
        r1();
        androidx.compose.runtime.composer.linkbuffer.u uVar2 = this.F;
        h0.a aVar2 = h0.f30440a;
        Object objA2 = aVar2.a();
        androidx.compose.runtime.composer.linkbuffer.u.a(uVar2, i10, objA2 == aVar2.a() ? 0 : 16777216, objA2, null, null);
        s1(false, null);
    }

    @Override // androidx.compose.runtime.e3
    @qd.l
    public List<androidx.compose.runtime.tooling.d> N0() {
        l0 l0VarI = this.f31428d.i();
        p0 p0Var = l0VarI != null ? (p0) l0VarI : null;
        if (p0Var == null) {
            return EmptyList.f107855a;
        }
        Integer numS = v3.s(androidx.compose.runtime.composer.linkbuffer.d0.h(p0Var.Q()), this.f31428d);
        if (numS == null) {
            return EmptyList.f107855a;
        }
        androidx.compose.runtime.composer.linkbuffer.e0 e0VarQ0 = androidx.compose.runtime.composer.linkbuffer.d0.h(p0Var.Q()).Q0();
        try {
            List listB = androidx.compose.runtime.composer.linkbuffer.f0.b(e0VarQ0, numS.intValue(), 0);
            e0VarQ0.f();
            return CollectionsKt.I4(listB, p0Var.I().N0());
        } catch (Throwable th) {
            e0VarQ0.f();
            throw th;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.runtime.h0
    @c3
    public void O(@qd.l h6<?>[] h6VarArr) {
        y5 y5VarV2;
        y5 y5VarJ1 = j1();
        k2(201, j0.r());
        boolean z10 = true;
        boolean z11 = false;
        if (this.W) {
            y5VarV2 = v2(y5VarJ1, a1.e(h6VarArr, y5VarJ1, null, 4, null));
            this.G = true;
        } else {
            Object objL = this.E.l(0);
            Intrinsics.n(objL, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            y5 y5Var = (y5) objL;
            Object objL2 = this.E.l(1);
            Intrinsics.n(objL2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            y5 y5Var2 = (y5) objL2;
            y5 y5VarD = a1.d(h6VarArr, y5VarJ1, y5Var2);
            if (n() && !this.B && y5Var2.equals(y5VarD)) {
                e2();
                y5VarV2 = y5Var;
            } else {
                y5VarV2 = v2(y5VarJ1, y5VarD);
                if (!this.B && Intrinsics.g(y5VarV2, y5Var)) {
                    z10 = false;
                }
                z11 = z10;
            }
        }
        if (z11 && !this.W) {
            S1(y5VarV2);
        }
        this.A.l(this.f31450z ? 1 : 0);
        this.f31450z = z11;
        this.D = y5VarV2;
        Object objJ = j0.j();
        e0.c.f96522b.getClass();
        i2(202, objJ, e0.c.f96523c, y5VarV2);
    }

    @Override // androidx.compose.runtime.e3
    public void O0(@qd.l Function0<Unit> function0) {
        if (this.Q) {
            j0.d("Preparing a composition while composing is not supported");
        }
        this.Q = true;
        try {
            function0.invoke();
        } finally {
            this.Q = false;
        }
    }

    @Override // androidx.compose.runtime.h0
    public boolean P(boolean z10) {
        Object objK1 = K1();
        if ((objK1 instanceof Boolean) && z10 == ((Boolean) objK1).booleanValue()) {
            return false;
        }
        x2(Boolean.valueOf(z10));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    @Override // androidx.compose.runtime.e3
    @c3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean P0(@qd.l androidx.collection.r2<Object, Object> r2Var, @qd.m p7 p7Var) {
        if (!this.f31431g.e()) {
            j0.d("Expected applyChanges() to have been called");
        }
        if (r2Var.f6004e <= 0 && !this.f31435k.y()) {
            if (this.f31430f.x0() >= 0) {
                if (!this.E.S(this.f31430f.x0())) {
                    if (!this.f31445u) {
                        return false;
                    }
                }
            }
        }
        this.U = p7Var;
        try {
            this.H.Z();
            m1(r2Var, null);
            this.U = null;
            if (androidx.compose.runtime.composer.linkbuffer.changelist.b.a(this.f31431g).i()) {
                return true;
            }
            if (!this.f31431g.f()) {
                return false;
            }
            u1();
            return false;
        } catch (Throwable th) {
            this.U = null;
            throw th;
        }
    }

    @Override // androidx.compose.runtime.h0
    public boolean Q(short s10) {
        Object objK1 = K1();
        if ((objK1 instanceof Short) && s10 == ((Number) objK1).shortValue()) {
            return false;
        }
        x2(Short.valueOf(s10));
        return true;
    }

    @Override // androidx.compose.runtime.e3
    @qd.l
    public androidx.compose.runtime.tooling.a Q0(@qd.m final Object obj) {
        if (!this.N) {
            return new androidx.compose.runtime.tooling.a(EmptyList.f107855a, false);
        }
        androidx.compose.runtime.tooling.a0 a0VarM = androidx.compose.runtime.composer.linkbuffer.d0.m(this.f31430f, new Function1() { // from class: androidx.compose.runtime.q3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(u3.h2(obj, obj2));
            }
        });
        return new androidx.compose.runtime.tooling.a(a0VarM != null ? CollectionsKt.I4(g2(a0VarM.a(), a0VarM.b()), N0()) : EmptyList.f107855a, this.N);
    }

    @Override // androidx.compose.runtime.h0
    public boolean R(float f10) {
        Object objK1 = K1();
        if ((objK1 instanceof Float) && Intrinsics.b(f10, (Float) objK1)) {
            return false;
        }
        x2(Float.valueOf(f10));
        return true;
    }

    @Override // androidx.compose.runtime.e3
    public int R0() {
        return this.f31436l.size() + this.P.size() + this.f31447w.f29555b + this.A.f29555b + this.f31441q.f29555b;
    }

    @Override // androidx.compose.runtime.h0
    public void S() {
        this.B = this.C >= 0;
    }

    @Override // androidx.compose.runtime.e3
    public void S0() {
        this.C = this.f31430f.x0();
        this.B = true;
    }

    @Override // androidx.compose.runtime.h0
    public boolean T(int i10) {
        Object objK1 = K1();
        if ((objK1 instanceof Integer) && objK1 != null && i10 == ((Number) objK1).intValue()) {
            return false;
        }
        x2(Integer.valueOf(i10));
        return true;
    }

    @Override // androidx.compose.runtime.e3
    public boolean T0(@qd.l m6 m6Var, @qd.m Object obj) {
        int iB;
        g gVarI = m6Var.i();
        if (gVarI != null && (iB = androidx.compose.runtime.composer.linkbuffer.l.c(gVarI).b()) >= 0 && this.Q) {
            UInt.h(iB);
            if (J1((((long) 0) << 32) | (((long) iB) & 4294967295L))) {
                this.E.b(iB, 67108864);
                if (obj != null) {
                    n7 n7Var = n7.f30950a;
                    if (!obj.equals(n7Var)) {
                        if (obj instanceof androidx.collection.j3) {
                            androidx.compose.runtime.collection.i.b(this.f31435k, m6Var, (androidx.collection.j3) obj);
                            return true;
                        }
                        if (Intrinsics.g(this.f31435k.p(m6Var), n7Var)) {
                            return true;
                        }
                        androidx.compose.runtime.collection.i.a(this.f31435k, m6Var, obj);
                        return true;
                    }
                }
                this.f31435k.q0(m6Var, n7.f30950a);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.runtime.h0
    public boolean U(long j10) {
        Object objK1 = K1();
        if ((objK1 instanceof Long) && objK1 != null && j10 == ((Number) objK1).longValue()) {
            return false;
        }
        x2(Long.valueOf(j10));
        return true;
    }

    @Override // androidx.compose.runtime.e3
    public void U0(@qd.l androidx.collection.r2<Object, Object> r2Var) {
        Object[] objArr = r2Var.f6001b;
        Object[] objArr2 = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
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
                        int i13 = (i10 << 3) + i12;
                        Object obj = objArr[i13];
                        Object obj2 = objArr2[i13];
                        Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                        g gVarI = ((m6) obj).i();
                        androidx.compose.runtime.composer.linkbuffer.k kVarC = gVarI != null ? androidx.compose.runtime.composer.linkbuffer.l.c(gVarI) : null;
                        if (kVarC != null && kVarC.a()) {
                            int iB = kVarC.b();
                            this.E.b(iB, 67108864);
                            n7 n7Var = n7.f30950a;
                            if (Intrinsics.g(obj2, n7Var)) {
                                this.f31435k.q0(obj, n7Var);
                            } else if (obj2 instanceof androidx.collection.s2) {
                                Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<kotlin.Any>");
                                androidx.compose.runtime.collection.i.b(this.f31435k, obj, (androidx.collection.j3) obj2);
                            } else {
                                androidx.compose.runtime.collection.i.a(this.f31435k, obj, obj2);
                            }
                            this.E.b(iB, 67108864);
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

    @Override // androidx.compose.runtime.h0
    public boolean V(byte b10) {
        Object objK1 = K1();
        if ((objK1 instanceof Byte) && b10 == ((Number) objK1).byteValue()) {
            return false;
        }
        x2(Byte.valueOf(b10));
        return true;
    }

    @Override // androidx.compose.runtime.e3
    public void V0() {
        if (this.Q) {
            return;
        }
        this.F.r().U();
    }

    @Override // androidx.compose.runtime.h0
    public boolean W(char c10) {
        Object objK1 = K1();
        if ((objK1 instanceof Character) && c10 == ((Character) objK1).charValue()) {
            return false;
        }
        x2(Character.valueOf(c10));
        return true;
    }

    @Override // androidx.compose.runtime.h0
    public boolean X(double d10) {
        Object objK1 = K1();
        if ((objK1 instanceof Double) && Intrinsics.a(d10, (Double) objK1)) {
            return false;
        }
        x2(Double.valueOf(d10));
        return true;
    }

    @Override // androidx.compose.runtime.h0
    public boolean Y() {
        return this.W;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c5  */
    @Override // androidx.compose.runtime.h0
    @c3
    @b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Z() {
        long jRotateLeft;
        long j10;
        if (!this.E.S(this.E.o())) {
            e2();
            return;
        }
        androidx.compose.runtime.composer.linkbuffer.e0 e0Var = this.E;
        int iQ = e0Var.q();
        Object objS = e0Var.s();
        Object objP = e0Var.p();
        int i10 = this.f31440p;
        if (objS != null) {
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) (objS instanceof Enum ? ((Enum) objS).ordinal() : objS.hashCode())), 3);
            j10 = 0;
        } else {
            if (objP != null && iQ == 207 && !objP.equals(h0.f30440a.a())) {
                this.S = Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) objP.hashCode()), 3) ^ ((long) i10);
                l2(e0Var.W(), null);
                P1();
                e0Var.h();
                if (objS == null) {
                    if (objS instanceof Enum) {
                        this.S = Long.rotateRight(Long.rotateRight(this.S ^ ((long) 0), 3) ^ ((long) ((Enum) objS).ordinal()), 3);
                        return;
                    } else {
                        this.S = Long.rotateRight(Long.rotateRight(this.S ^ ((long) 0), 3) ^ ((long) objS.hashCode()), 3);
                        return;
                    }
                }
                if (objP == null || iQ != 207 || objP.equals(h0.f30440a.a())) {
                    this.S = Long.rotateRight(((long) iQ) ^ Long.rotateRight(this.S ^ ((long) i10), 3), 3);
                    return;
                } else {
                    this.S = Long.rotateRight(Long.rotateRight(this.S ^ ((long) i10), 3) ^ ((long) objP.hashCode()), 3);
                    return;
                }
            }
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.S, 3) ^ ((long) iQ), 3);
            j10 = i10;
        }
        this.S = jRotateLeft ^ j10;
        l2(e0Var.W(), null);
        P1();
        e0Var.h();
        if (objS == null) {
        }
    }

    @Override // androidx.compose.runtime.e3
    public void a() {
        this.f31449y = null;
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    public h0 a0(int i10) {
        N(i10);
        g1();
        return this;
    }

    @Override // androidx.compose.runtime.e3
    @c3
    public void b(@qd.l androidx.collection.r2<Object, Object> r2Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2, @qd.m p7 p7Var) {
        if (!this.f31431g.e()) {
            j0.d("Expected applyChanges() to have been called");
        }
        this.U = p7Var;
        try {
            m1(r2Var, function2);
        } finally {
            this.U = null;
        }
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    public h<?> b0() {
        return this.f31427c;
    }

    public void b2(@qd.m o oVar) {
        this.T = oVar;
    }

    @Override // androidx.compose.runtime.e3
    public void c() {
        this.P.clear();
        this.f31435k.K();
        this.f31431g.c();
        this.f31449y = null;
    }

    @Override // androidx.compose.runtime.h0
    @qd.m
    public o7 c0() {
        m6 m6Var = null;
        m6 m6Var2 = c9.j(this.P) ? (m6) c9.m(this.P) : null;
        if (m6Var2 != null) {
            m6Var2.O(false);
            Function1<l0, Unit> function1W1 = w1(m6Var2);
            if (function1W1 != null) {
                this.H.i(function1W1, this.f31434j);
            }
            if (m6Var2.u()) {
                m6Var2.R(false);
                this.H.m(m6Var2);
                m6Var2.S(false);
                if (m6Var2.t() && this.C == this.E.C()) {
                    m6Var2.Q(false);
                    this.C = -1;
                    this.B = false;
                }
            }
        }
        if (m6Var2 != null && !m6Var2.w() && (m6Var2.x() || this.f31444t)) {
            if (m6Var2.i() == null) {
                m6Var2.H(this.W ? this.F.l() : this.E.A());
            }
            m6Var2.J(false);
            m6Var = m6Var2;
        }
        o1(false);
        return m6Var;
    }

    public final void c2(@qd.l androidx.compose.runtime.composer.linkbuffer.e0 e0Var) {
        this.E = e0Var;
    }

    @Override // androidx.compose.runtime.e3
    public void d() {
        this.f31430f.B();
        this.f31428d.A(this);
        c();
        this.f31427c.clear();
        this.R = true;
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    public Object d0(@qd.m Object obj, @qd.m Object obj2) {
        Object objU = v3.u(this.W ? null : this.E.s(), obj, obj2);
        return objU == null ? new h3(obj, obj2) : objU;
    }

    public void d2(boolean z10) {
        this.N = z10;
    }

    @Override // androidx.compose.runtime.e3
    public void e() {
        int i10 = this.C;
        if (!(!this.Q && (i10 < 0 ? 100 : this.E.N(i10)) == 100)) {
            z5.d("Cannot disable reuse from root if it was caused by other groups");
        }
        this.C = -1;
        this.B = false;
    }

    @Override // androidx.compose.runtime.h0
    public void e0() {
        e0.c.f96522b.getClass();
        i2(125, null, e0.c.f96524d, null);
        this.f31446v = true;
    }

    @Override // androidx.compose.runtime.e3
    public boolean f() {
        if (this.f31444t) {
            return false;
        }
        this.f31444t = true;
        this.f31445u = true;
        return true;
    }

    @Override // androidx.compose.runtime.h0
    @c3
    public <T> T f0(@qd.l r0<T> r0Var) {
        return (T) a1.c(j1(), r0Var);
    }

    @Override // androidx.compose.runtime.e3
    public boolean g() {
        return this.L > 0;
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    public CoroutineContext g0() {
        return this.X;
    }

    @Override // androidx.compose.runtime.e3
    @qd.m
    public m6 h() {
        ArrayList<m6> arrayList = this.P;
        if (this.L == 0 && c9.j(arrayList)) {
            return (m6) l2.a(arrayList, 1);
        }
        return null;
    }

    @Override // androidx.compose.runtime.h0
    public void h0(@qd.m Object obj) {
        o2(obj);
    }

    @Override // androidx.compose.runtime.h0
    public j1 i() {
        return this.f31434j;
    }

    @Override // androidx.compose.runtime.h0
    public void i0() {
        o1(false);
        m6 m6VarH = h();
        if (m6VarH == null || !m6VarH.x()) {
            return;
        }
        m6VarH.I(true);
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    public m j(@qd.l Function0<Unit> function0) {
        return this.f31428d.y(function0);
    }

    @Override // androidx.compose.runtime.h0
    public int k() {
        return this.W ? -this.F.m() : this.E.C();
    }

    @Override // androidx.compose.runtime.h0
    @c3
    public void k0(@qd.l c4<?> c4Var, @qd.m Object obj) {
        Intrinsics.n(c4Var, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        F1(c4Var, j1(), obj, false);
    }

    @Override // androidx.compose.runtime.h0
    public void l0() {
        this.N = false;
    }

    @Override // androidx.compose.runtime.h0
    public void m(boolean z10) {
        if (!(this.f31439o == 0)) {
            j0.d("No nodes can be emitted before calling deactivateToEndGroup");
        }
        if (this.W) {
            return;
        }
        if (!z10) {
            f2();
        } else {
            this.H.f();
            this.E.r0();
        }
    }

    @Override // androidx.compose.runtime.h0
    public boolean n() {
        m6 m6VarH;
        return (this.W || this.B || this.f31450z || (m6VarH = h()) == null || m6VarH.r() || this.f31445u) ? false : true;
    }

    @Override // androidx.compose.runtime.h0
    public void n0() {
        this.f31444t = true;
        this.N = true;
        this.f31430f.w();
        this.F.i();
    }

    @Override // androidx.compose.runtime.h0
    @c3
    public void o(@qd.l List<Pair<v4, v4>> list) {
        try {
            C1(list);
            h1();
        } catch (Throwable th) {
            c1();
            throw th;
        }
    }

    @Override // androidx.compose.runtime.h0
    @qd.m
    public k6 o0() {
        return h();
    }

    public final void o2(@qd.m Object obj) {
        boolean z10 = obj instanceof f7;
        Object obj2 = obj;
        if (z10) {
            y3 y3Var = new y3((f7) obj, this.E.L().q0().e(this.J));
            if (this.W) {
                this.H.M(y3Var);
            }
            this.f31429e.add(obj);
            obj2 = y3Var;
        }
        x2(obj2);
    }

    @Override // androidx.compose.runtime.h0
    public <V, T> void p(V v10, @qd.l Function2<? super T, ? super V, Unit> function2) {
        if (this.W) {
            this.K.k(v10, function2);
        } else {
            this.H.c0(v10, function2);
        }
    }

    @Override // androidx.compose.runtime.h0
    public void p0() {
        if (this.B && this.E.C() == this.C) {
            this.C = -1;
            this.B = false;
        }
        o1(false);
    }

    @Override // androidx.compose.runtime.h0
    public long q() {
        return this.S;
    }

    @Override // androidx.compose.runtime.h0
    public void q0(int i10) {
        e0.c.f96522b.getClass();
        i2(i10, null, e0.c.f96523c, null);
    }

    @Override // androidx.compose.runtime.h0
    @c3
    public boolean r(boolean z10, int i10) {
        m6 m6VarH;
        if ((i10 & 1) != 0 || (!this.W && !this.B)) {
            return z10 || !n();
        }
        p7 p7Var = this.U;
        if (p7Var == null || (m6VarH = h()) == null || !p7Var.a() || m6VarH.u()) {
            return true;
        }
        m6VarH.U(true);
        m6VarH.S(this.B);
        m6VarH.N(true);
        this.H.N(m6VarH);
        this.f31428d.w(m6VarH);
        return false;
    }

    @Override // androidx.compose.runtime.h0
    @qd.m
    public Object r0() {
        return n2(L1());
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    public androidx.compose.runtime.tooling.j s0() {
        androidx.compose.runtime.tooling.j jVar = this.I;
        if (jVar != null) {
            return jVar;
        }
        w3 w3Var = new w3(this.f31434j);
        this.I = w3Var;
        return w3Var;
    }

    @Override // androidx.compose.runtime.h0
    public void t(int i10) {
        if (i10 < 0) {
            int i11 = -i10;
            androidx.compose.runtime.composer.linkbuffer.u uVar = this.F;
            androidx.collection.b2 b2Var = new androidx.collection.b2(0, 1, null);
            int[] iArrP = this.E.L().q0().p();
            int i12 = i11;
            while (i12 > 0) {
                b2Var.G(i12);
                i12 = iArrP[i12 + 2];
            }
            if (!(i12 != 0)) {
                t3.a("Traversing parent of group not in the slot table: ", i11);
            }
            while (!b2Var.d(uVar.m())) {
                o1(uVar.y());
            }
            return;
        }
        if (this.W) {
            androidx.compose.runtime.composer.linkbuffer.u uVar2 = this.F;
            while (this.W) {
                o1(uVar2.y());
            }
        }
        androidx.collection.b2 b2Var2 = new androidx.collection.b2(0, 1, null);
        int[] iArrP2 = this.E.L().q0().p();
        int i13 = i10;
        while (i13 > 0) {
            b2Var2.G(i13);
            i13 = iArrP2[i13 + 2];
        }
        if (!(i13 != 0)) {
            t3.a("Traversing parent of group not in the slot table: ", i10);
        }
        androidx.compose.runtime.composer.linkbuffer.e0 e0Var = this.E;
        for (int iC = e0Var.C(); !b2Var2.d(iC); iC = e0Var.C()) {
            o1((e0Var.k(iC) & 8388608) == 8388608);
        }
    }

    @Override // androidx.compose.runtime.h0
    public boolean t0(@qd.m Object obj) {
        if (K1() == obj) {
            return false;
        }
        x2(obj);
        return true;
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    public z0 u() {
        return j1();
    }

    @Override // androidx.compose.runtime.h0
    public void u0() {
        e0.c.f96522b.getClass();
        i2(-127, null, e0.c.f96523c, null);
    }

    @Override // androidx.compose.runtime.h0
    public void v() {
        z2();
        if (this.W) {
            j0.d("useNode() called while inserting");
        }
        Object objE = this.E.E();
        this.H.A(objE);
        if (this.B && (objE instanceof c0)) {
            this.H.f0(objE);
        }
    }

    @Override // androidx.compose.runtime.h0
    public void v0(int i10, @qd.m Object obj) {
        e0.c.f96522b.getClass();
        i2(i10, obj, e0.c.f96523c, null);
    }

    @Override // androidx.compose.runtime.h0
    @c3
    public void x() {
        o1(false);
        o1(false);
        this.f31450z = this.A.j() != 0;
        this.D = null;
    }

    @Override // androidx.compose.runtime.h0
    public void x0() {
        this.B = false;
    }

    @PublishedApi
    public final void x2(@qd.m Object obj) {
        if (this.W) {
            this.F.c(obj);
        } else if (this.E.u()) {
            this.H.e0(this.E.B() - 1, obj);
        } else {
            this.H.c(obj);
        }
    }

    @Override // androidx.compose.runtime.h0
    public void y() {
        o1(true);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.runtime.h0
    @c3
    public void y0(@qd.l h6<?> h6Var) {
        r9 r9Var;
        y5 y5VarJ1 = j1();
        k2(201, j0.r());
        Object objR0 = r0();
        if (Intrinsics.g(objR0, h0.f30440a.a())) {
            r9Var = null;
        } else {
            Intrinsics.n(objR0, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            r9Var = (r9) objR0;
        }
        r0<Object> r0VarB = h6Var.b();
        Intrinsics.n(r0VarB, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        r9<Object> r9VarD = r0VarB.d(h6Var, r9Var);
        boolean zEquals = r9VarD.equals(r9Var);
        if (!zEquals) {
            o2(r9VarD);
        }
        boolean z10 = true;
        boolean z11 = false;
        if (this.W) {
            if (h6Var.a() || !a1.a(y5VarJ1, r0VarB)) {
                y5VarJ1 = y5VarJ1.K0(r0VarB, r9VarD);
            }
            this.G = true;
        } else {
            androidx.compose.runtime.composer.linkbuffer.e0 e0Var = this.E;
            Object objM = e0Var.M(e0Var.o());
            Intrinsics.n(objM, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            y5 y5Var = (y5) objM;
            if (!(n() && zEquals) && (h6Var.a() || !a1.a(y5VarJ1, r0VarB))) {
                y5VarJ1 = y5VarJ1.K0(r0VarB, r9VarD);
            } else if ((zEquals && !this.f31450z) || !this.f31450z) {
                y5VarJ1 = y5Var;
            }
            if (!this.B && y5Var == y5VarJ1) {
                z10 = false;
            }
            z11 = z10;
        }
        if (z11 && !this.W) {
            S1(y5VarJ1);
        }
        this.A.l(this.f31450z ? 1 : 0);
        this.f31450z = z11;
        this.D = y5VarJ1;
        Object objJ = j0.j();
        e0.c.f96522b.getClass();
        i2(202, objJ, e0.c.f96523c, y5VarJ1);
    }

    @qd.l
    public p0 y1() {
        return this.f31434j;
    }

    @Override // androidx.compose.runtime.h0
    @c3
    public void z(@qd.l Function0<Unit> function0) {
        this.H.Y(function0);
    }

    @Override // androidx.compose.runtime.h0
    public <T> void z0(@qd.l Function0<? extends T> function0) {
        z2();
        if (!this.W) {
            j0.d("createNode() can only be called when inserting");
        }
        int iF = this.f31441q.f();
        this.f31439o++;
        long jN = this.F.n();
        if (!this.H.z()) {
            this.K.d(function0, iF, this.F.n());
        } else {
            this.K.e(function0, iF, this.F.r().q0().e((int) jN));
        }
    }

    @qd.l
    public final androidx.compose.runtime.composer.linkbuffer.r z1() {
        return this.F.r();
    }
}