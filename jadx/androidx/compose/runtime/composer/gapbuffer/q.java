package androidx.compose.runtime.composer.gapbuffer;

import androidx.camera.camera2.internal.i1;
import androidx.collection.a2;
import androidx.collection.b2;
import androidx.collection.l0;
import androidx.collection.n2;
import androidx.collection.t0;
import androidx.collection.y1;
import androidx.compose.runtime.a3;
import androidx.compose.runtime.g7;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.p2;
import androidx.compose.runtime.z5;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0010 \n\u0002\bC\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0001\u0018\u0000 ¸\u00022\u00020\u0001:\u0002é\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010\u001dJ\u000f\u0010(\u001a\u00020\u0015H\u0002¢\u0006\u0004\b(\u0010 J\u000f\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010*J'\u0010-\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u0010\"J\u001f\u00100\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0015H\u0002¢\u0006\u0004\b2\u0010 J\u0017\u00104\u001a\u00020\u00152\u0006\u00103\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u0010\"J\u001f\u00105\u001a\u00020\u00152\u0006\u00103\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b5\u00101J\u001f\u00108\u001a\u00020\u00122\u0006\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\tH\u0002¢\u0006\u0004\b8\u00109J'\u0010:\u001a\u00020\u00152\u0006\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b:\u0010.J!\u0010;\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010?\u001a\u00020\u00152\u0006\u0010=\u001a\u00020\t2\u0006\u0010>\u001a\u00020\tH\u0002¢\u0006\u0004\b?\u00101JG\u0010E\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\t2\u0006\u00103\u001a\u00020\t2&\u0010D\u001a\"\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\r\u0018\u00010Aj\u0010\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\r\u0018\u0001`CH\u0002¢\u0006\u0004\bE\u0010FJ'\u0010I\u001a\u00020\u00152\u0006\u0010G\u001a\u00020\t2\u0006\u0010H\u001a\u00020\t2\u0006\u00103\u001a\u00020\tH\u0002¢\u0006\u0004\bI\u0010.J\u001f\u0010L\u001a\u00020\u0015*\u00060Jj\u0002`K2\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\t2\u0006\u0010P\u001a\u00020\tH\u0002¢\u0006\u0004\bQ\u0010OJ\u001b\u0010S\u001a\u00020\t*\u00020R2\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\bU\u0010OJ\u001b\u0010W\u001a\u00020\t*\u00020R2\u0006\u0010V\u001a\u00020\tH\u0002¢\u0006\u0004\bW\u0010TJ\u001b\u0010X\u001a\u00020\t*\u00020R2\u0006\u0010V\u001a\u00020\tH\u0002¢\u0006\u0004\bX\u0010TJ#\u0010Y\u001a\u00020\u0015*\u00020R2\u0006\u0010V\u001a\u00020\t2\u0006\u0010P\u001a\u00020\tH\u0002¢\u0006\u0004\bY\u0010ZJ\u001b\u0010[\u001a\u00020\t*\u00020R2\u0006\u0010V\u001a\u00020\tH\u0002¢\u0006\u0004\b[\u0010TJ\u001b\u0010\\\u001a\u00020\t*\u00020R2\u0006\u0010V\u001a\u00020\tH\u0002¢\u0006\u0004\b\\\u0010TJ\u0019\u0010^\u001a\b\u0012\u0004\u0012\u00020\t0]*\u00020RH\u0002¢\u0006\u0004\b^\u0010_J\u0015\u0010`\u001a\b\u0012\u0004\u0012\u00020\t0]H\u0002¢\u0006\u0004\b`\u0010aJ/\u0010d\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010@\u001a\u00020\t2\u0006\u0010b\u001a\u00020\t2\u0006\u0010c\u001a\u00020\tH\u0002¢\u0006\u0004\bd\u0010eJ'\u0010g\u001a\u00020\t2\u0006\u0010f\u001a\u00020\t2\u0006\u0010b\u001a\u00020\t2\u0006\u0010c\u001a\u00020\tH\u0002¢\u0006\u0004\bg\u0010hJ\u001f\u0010i\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010@\u001a\u00020\tH\u0002¢\u0006\u0004\bi\u0010\u001aJ\u0017\u0010j\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\bj\u0010OJ\u0015\u0010k\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\bk\u0010\u001dJ\u0015\u0010l\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\bl\u0010OJ\u0015\u0010m\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\bm\u0010OJ\u0017\u0010n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\bn\u0010oJ\u0015\u0010p\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\bp\u0010\u001dJ\u0015\u0010q\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\bq\u0010\u001dJ\u0015\u0010r\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\br\u0010OJ\u0017\u0010s\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\bs\u0010oJ\u0015\u0010t\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\bt\u0010\u001dJ\u0015\u0010u\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\bu\u0010\u001dJ\u001d\u0010v\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t¢\u0006\u0004\bv\u00109J\u0017\u0010w\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\bw\u0010oJ\u0017\u0010x\u001a\u0004\u0018\u00010\u00012\u0006\u0010f\u001a\u00020B¢\u0006\u0004\bx\u0010yJ\u0015\u0010z\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\bz\u0010OJ\u0015\u0010{\u001a\u00020\t2\u0006\u0010f\u001a\u00020B¢\u0006\u0004\b{\u0010|J\u0015\u0010~\u001a\u00020\u00152\u0006\u0010}\u001a\u00020\u0012¢\u0006\u0004\b~\u0010\u007fJ\u000f\u0010\u0080\u0001\u001a\u00020\u0015¢\u0006\u0005\b\u0080\u0001\u0010 J\u001b\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b\u0081\u0001\u0010\bJ\"\u0010\u0082\u0001\u001a\u00020\u00152\u0006\u0010f\u001a\u00020B2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0018\u0010\u0085\u0001\u001a\u00020\u00152\u0007\u0010\u0084\u0001\u001a\u00020\t¢\u0006\u0005\b\u0085\u0001\u0010\"J\u001a\u0010\u0086\u0001\u001a\u00020\u00152\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001a\u0010\u0088\u0001\u001a\u00020\u00152\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0087\u0001J\u000f\u0010\u0089\u0001\u001a\u00020\u0015¢\u0006\u0005\b\u0089\u0001\u0010 J\u0018\u0010\u008a\u0001\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J \u0010\u008c\u0001\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u000b¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u000f\u0010\u008e\u0001\u001a\u00020\u0015¢\u0006\u0005\b\u008e\u0001\u0010 J\u001a\u0010\u008f\u0001\u001a\u00020\u00152\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0087\u0001J\"\u0010\u0090\u0001\u001a\u00020\u00152\u0006\u0010f\u001a\u00020B2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0090\u0001\u0010\u0083\u0001J\u001a\u0010\u0091\u0001\u001a\u00020\u00152\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0087\u0001J\u001a\u0010\u0092\u0001\u001a\u00020\u00152\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0087\u0001J'\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0018\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0086\b¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001f\u0010\u0095\u0001\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0005\b\u0095\u0001\u0010\u001aJ,\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001a\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00012\u0007\u0010\u0098\u0001\u001a\u00020\t¢\u0006\u0005\b\u0099\u0001\u0010oJ\u0012\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\"\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010f\u001a\u00020B2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J#\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00012\u0007\u0010\u009e\u0001\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0006\b\u009f\u0001\u0010 \u0001JC\u0010£\u0001\u001a\u00020\u00152\u0007\u0010\u009e\u0001\u001a\u00020\t2\u0007\u0010\u0084\u0001\u001a\u00020\t2\u001c\u0010¢\u0001\u001a\u0017\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00150¡\u0001H\u0086\b¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001a\u0010¥\u0001\u001a\u00020\t2\u0007\u0010\u009e\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b¥\u0001\u0010OJ\u001a\u0010¦\u0001\u001a\u00020\t2\u0007\u0010\u009e\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b¦\u0001\u0010OJ\u001a\u0010§\u0001\u001a\u00020\t2\u0007\u0010\u009e\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b§\u0001\u0010OJ\u0017\u0010¨\u0001\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t¢\u0006\u0005\b¨\u0001\u0010OJ\u0018\u0010ª\u0001\u001a\u00020\u00152\u0007\u0010©\u0001\u001a\u00020\t¢\u0006\u0005\bª\u0001\u0010\"J\u0018\u0010«\u0001\u001a\u00020\u00152\u0006\u0010f\u001a\u00020B¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u000f\u0010\u00ad\u0001\u001a\u00020\u0015¢\u0006\u0005\b\u00ad\u0001\u0010 J\u000f\u0010®\u0001\u001a\u00020\u0015¢\u0006\u0005\b®\u0001\u0010 J\u000f\u0010¯\u0001\u001a\u00020\u0015¢\u0006\u0005\b¯\u0001\u0010 J\u000f\u0010°\u0001\u001a\u00020\u0015¢\u0006\u0005\b°\u0001\u0010 J\u0017\u0010±\u0001\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0005\b±\u0001\u0010\"J\"\u0010³\u0001\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t2\t\u0010²\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b³\u0001\u0010<J!\u0010´\u0001\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b´\u0001\u0010<J-\u0010¶\u0001\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\t\u0010µ\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b¶\u0001\u0010·\u0001J,\u0010¸\u0001\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b¸\u0001\u0010·\u0001J!\u0010¹\u0001\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b¹\u0001\u0010<J\u000f\u0010º\u0001\u001a\u00020\t¢\u0006\u0005\bº\u0001\u0010*J\u0017\u0010»\u0001\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0005\b»\u0001\u0010\"J\u0018\u0010¼\u0001\u001a\u00020\u00152\u0006\u0010f\u001a\u00020B¢\u0006\u0006\b¼\u0001\u0010¬\u0001J\u000f\u0010½\u0001\u001a\u00020\t¢\u0006\u0005\b½\u0001\u0010*J\u0010\u0010¾\u0001\u001a\u00020\u0012¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u0019\u0010Á\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010À\u0001¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\\\u0010Æ\u0001\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\t2?\u0010¢\u0001\u001a:\u0012\u0015\u0012\u00130\t¢\u0006\u000e\bÃ\u0001\u0012\t\bÄ\u0001\u0012\u0004\b\b(\u0018\u0012\u0018\u0012\u0016\u0018\u00010\u0001¢\u0006\u000f\bÃ\u0001\u0012\n\bÄ\u0001\u0012\u0005\b\b(Å\u0001\u0012\u0004\u0012\u00020\u00150¡\u0001H\u0086\b¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001Jk\u0010Ì\u0001\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\t2&\u0010Ê\u0001\u001a!\u0012\u0016\u0012\u00140\t¢\u0006\u000f\bÃ\u0001\u0012\n\bÄ\u0001\u0012\u0005\b\b(É\u0001\u0012\u0004\u0012\u00020\u00150È\u00012&\u0010Ë\u0001\u001a!\u0012\u0016\u0012\u00140\t¢\u0006\u000f\bÃ\u0001\u0012\n\bÄ\u0001\u0012\u0005\b\b(É\u0001\u0012\u0004\u0012\u00020\u00150È\u0001H\u0086\b¢\u0006\u0006\bÌ\u0001\u0010Í\u0001JY\u0010Î\u0001\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\t2?\u0010¢\u0001\u001a:\u0012\u0015\u0012\u00130\t¢\u0006\u000e\bÃ\u0001\u0012\t\bÄ\u0001\u0012\u0004\b\b(\u0018\u0012\u0018\u0012\u0016\u0018\u00010\u0001¢\u0006\u000f\bÃ\u0001\u0012\n\bÄ\u0001\u0012\u0005\b\b(Å\u0001\u0012\u0004\u0012\u00020\u00150¡\u0001¢\u0006\u0006\bÎ\u0001\u0010Ç\u0001J\u0018\u0010Ð\u0001\u001a\u00020\u00152\u0007\u0010Ï\u0001\u001a\u00020\t¢\u0006\u0005\bÐ\u0001\u0010\"J!\u0010Ò\u0001\u001a\u00020\u00122\u0007\u0010Ñ\u0001\u001a\u00020B2\u0006\u0010f\u001a\u00020B¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J0\u0010Õ\u0001\u001a\b\u0012\u0004\u0012\u00020B0]2\u0006\u0010f\u001a\u00020B2\u0007\u0010Ï\u0001\u001a\u00020\t2\u0007\u0010Ô\u0001\u001a\u00020\u0000¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J1\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020B0]2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\t2\t\b\u0002\u0010×\u0001\u001a\u00020\u0012¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u000f\u0010Ú\u0001\u001a\u00020\u0015¢\u0006\u0005\bÚ\u0001\u0010 J/\u0010Û\u0001\u001a\b\u0012\u0004\u0012\u00020B0]2\u0007\u0010Ï\u0001\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J\u001a\u0010Ý\u0001\u001a\u00020B2\b\b\u0002\u0010\u0018\u001a\u00020\t¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u0019\u0010ß\u0001\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\t¢\u0006\u0005\bß\u0001\u0010\"J\u0017\u0010à\u0001\u001a\u00020\t2\u0006\u0010f\u001a\u00020B¢\u0006\u0005\bà\u0001\u0010|J\u0012\u0010á\u0001\u001a\u00020\u000bH\u0016¢\u0006\u0006\bá\u0001\u0010â\u0001J\u001c\u0010ã\u0001\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001b\u001a\u00020\tH\u0000¢\u0006\u0006\bã\u0001\u0010ä\u0001J\u001c\u0010å\u0001\u001a\u0004\u0018\u00010B2\u0006\u0010\u001b\u001a\u00020\tH\u0000¢\u0006\u0006\bå\u0001\u0010Þ\u0001J\u0010\u0010æ\u0001\u001a\u00020\u000b¢\u0006\u0006\bæ\u0001\u0010â\u0001J\u0011\u0010ç\u0001\u001a\u00020\u0015H\u0000¢\u0006\u0005\bç\u0001\u0010 J\u0011\u0010è\u0001\u001a\u00020\u0015H\u0000¢\u0006\u0005\bè\u0001\u0010 R\u001e\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001R\u0019\u0010ï\u0001\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001R\"\u0010ó\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R+\u0010ø\u0001\u001a\u0014\u0012\u0004\u0012\u00020B0ô\u0001j\t\u0012\u0004\u0012\u00020B`õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R8\u0010D\u001a\"\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\r\u0018\u00010Aj\u0010\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\r\u0018\u0001`C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R#\u0010ÿ\u0001\u001a\f\u0012\u0005\u0012\u00030ü\u0001\u0018\u00010û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0019\u0010\u0081\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010®\u0001R\u0019\u0010\u0083\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010®\u0001R\u0019\u0010\u0085\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010®\u0001R\u0019\u0010\u0087\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010®\u0001R\u0019\u0010\u0089\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010®\u0001R\u0019\u0010\u008b\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010®\u0001R\u0019\u0010\u008d\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010®\u0001R\u0019\u0010\u008f\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010®\u0001R\u0019\u0010\u0091\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010®\u0001R\u0018\u0010\u0095\u0002\u001a\u00030\u0092\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0002\u0010\u0094\u0002R\u0018\u0010\u0097\u0002\u001a\u00030\u0092\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0094\u0002R\u0018\u0010\u0099\u0002\u001a\u00030\u0092\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0094\u0002R+\u0010\u009c\u0002\u001a\u0014\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u009a\u0002\u0018\u00010û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0002\u0010þ\u0001R(\u0010\u009f\u0002\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b\u009d\u0002\u0010®\u0001\u001a\u0005\b\u009e\u0002\u0010*R(\u0010¢\u0002\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b \u0002\u0010®\u0001\u001a\u0005\b¡\u0002\u0010*R'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b£\u0002\u0010®\u0001\u001a\u0005\b¤\u0002\u0010*R)\u0010§\u0002\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¥\u0002\u0010¼\u0001\u001a\u0006\b¦\u0002\u0010¿\u0001R\u001b\u0010ª\u0002\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0002\u0010©\u0002R\u0016\u0010¬\u0002\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b«\u0002\u0010*R\u0015\u0010c\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0002\u0010*R\u0014\u0010¯\u0002\u001a\u00020\u00128F¢\u0006\b\u001a\u0006\b®\u0002\u0010¿\u0001R\u0013\u0010±\u0002\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b°\u0002\u0010*R\u0013\u0010\u0013\u001a\u00020\u00128F¢\u0006\b\u001a\u0006\b²\u0002\u0010¿\u0001R\u0014\u0010´\u0002\u001a\u00020\u00128F¢\u0006\b\u001a\u0006\b³\u0002\u0010¿\u0001R\u0014\u0010¶\u0002\u001a\u00020\u00128F¢\u0006\b\u001a\u0006\bµ\u0002\u0010¿\u0001R\u0015\u00103\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b·\u0002\u0010*¨\u0006¹\u0002"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/q;", "", "Landroidx/compose/runtime/composer/gapbuffer/n;", "table", "<init>", "(Landroidx/compose/runtime/composer/gapbuffer/n;)V", "value", "e1", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "parent", "", "sourceInformation", "Landroidx/compose/runtime/composer/gapbuffer/g;", "x0", "(ILjava/lang/String;)Landroidx/compose/runtime/composer/gapbuffer/g;", "key", "objectKey", "", "isNode", "aux", "", "K1", "(ILjava/lang/Object;ZLjava/lang/Object;)V", "index", "K", "(II)I", "group", "P", "(I)Z", "O", "f1", "()V", "U1", "(I)V", "Landroidx/compose/runtime/composer/gapbuffer/j;", "set", "V1", "(ILandroidx/collection/y1;)V", "J", "p1", "o1", "()I", "endGroup", "firstChild", "a0", "(III)V", "R0", "T0", "(II)V", "M", "size", "E0", "F0", "start", "len", "l1", "(II)Z", "m1", "Z1", "(ILjava/lang/Object;)V", "previousGapStart", "newGapStart", "S1", "gapStart", "Ljava/util/HashMap;", "Landroidx/compose/runtime/composer/gapbuffer/e;", "Lkotlin/collections/HashMap;", "sourceInformationMap", "j1", "(IILjava/util/HashMap;)Z", "originalLocation", "newLocation", "N0", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "p0", "(Ljava/lang/StringBuilder;I)V", "r0", "(I)I", "dataIndex", "T", "", "b1", "([II)I", "R", "address", "S", "z1", "W1", "([III)V", "Y0", "G", "", "V", "([I)Ljava/util/List;", "K0", "()Ljava/util/List;", "gapLen", "capacity", "U", "(IIII)I", "anchor", "Q", "(III)I", "d1", "c1", "I0", "X0", "s0", "t0", "(I)Ljava/lang/Object;", "J0", "y0", "u0", "q0", "C0", "A0", "B0", "V0", "W0", "(Landroidx/compose/runtime/composer/gapbuffer/e;)Ljava/lang/Object;", "Z0", "a1", "(Landroidx/compose/runtime/composer/gapbuffer/e;)I", "normalClose", "N", "(Z)V", "n1", "R1", "F", "(Landroidx/compose/runtime/composer/gapbuffer/e;Ljava/lang/Object;)V", "count", "P1", "T1", "(Ljava/lang/Object;)V", "D0", "b2", "g1", "(Ljava/lang/String;)V", "i1", "(ILjava/lang/String;)V", "h1", "Y1", "X1", "a2", "t1", "s1", "(ILjava/lang/Object;)Ljava/lang/Object;", "A1", "r1", "(IILjava/lang/Object;)Ljava/lang/Object;", "slotIndex", "L", "u1", "()Ljava/lang/Object;", "y1", "(Landroidx/compose/runtime/composer/gapbuffer/e;I)Ljava/lang/Object;", "groupIndex", "x1", "(II)Ljava/lang/Object;", "Lkotlin/Function2;", "block", "d0", "(IILkotlin/jvm/functions/Function2;)V", "D1", "C1", "B1", "v0", "amount", "B", "q1", "(Landroidx/compose/runtime/composer/gapbuffer/e;)V", "w1", "I", "X", "H1", "I1", "dataKey", "J1", "L1", "node", "M1", "(ILjava/lang/Object;Ljava/lang/Object;)V", "G1", "F1", "W", "Y", "Z", "v1", "k1", "()Z", "", "w0", "()Ljava/util/Iterator;", "Lkotlin/ParameterName;", "name", "data", "b0", "(ILkotlin/jvm/functions/Function2;)V", "Lkotlin/Function1;", "child", "enter", "exit", "O1", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "c0", "offset", "Q0", "groupAnchor", "z0", "(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/e;)Z", "writer", "U0", "(Landroidx/compose/runtime/composer/gapbuffer/e;ILandroidx/compose/runtime/composer/gapbuffer/q;)Ljava/util/List;", "removeSourceGroup", "O0", "(Landroidx/compose/runtime/composer/gapbuffer/n;IZ)Ljava/util/List;", "H", "S0", "(ILandroidx/compose/runtime/composer/gapbuffer/n;I)Ljava/util/List;", "C", "(I)Landroidx/compose/runtime/composer/gapbuffer/e;", "L0", "E", "toString", "()Ljava/lang/String;", "E1", "(I)Landroidx/compose/runtime/composer/gapbuffer/g;", "Q1", "N1", "c2", "d2", "a", "Landroidx/compose/runtime/composer/gapbuffer/n;", "o0", "()Landroidx/compose/runtime/composer/gapbuffer/n;", "b", "[I", "groups", "", "c", "[Ljava/lang/Object;", "slots", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "anchors", "e", "Ljava/util/HashMap;", "Landroidx/collection/a2;", "Landroidx/collection/b2;", "f", "Landroidx/collection/a2;", "calledByMap", "g", "groupGapStart", "h", "groupGapLen", "i", "currentSlot", "j", "currentSlotEnd", "k", "slotsGapStart", "l", "slotsGapLen", "m", "slotsGapOwner", "n", "insertCount", "o", "nodeCount", "Landroidx/compose/runtime/a3;", "p", "Landroidx/compose/runtime/a3;", "startStack", "q", "endStack", "r", "nodeCountStack", "Landroidx/collection/n2;", "s", "deferredSlotWrites", "t", "i0", "currentGroup", "u", "j0", "currentGroupEnd", "v", "l0", "w", "f0", "closed", "x", "Landroidx/collection/y1;", "pendingRecalculateMarks", "k0", "currentGroupSlotIndex", "e0", "G0", "isGroupEnd", "n0", "slotsSize", "H0", "h0", "collectingSourceInformation", "g0", "collectingCalledInformation", "m0", "y", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotWriter\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 3 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 7 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 8 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 9 ObjectList.kt\nandroidx/collection/ObjectList\n+ 10 IntList.kt\nandroidx/collection/IntListKt\n+ 11 IntList.kt\nandroidx/collection/IntList\n+ 12 ArrayUtils.android.kt\nandroidx/compose/runtime/collection/ArrayUtils_androidKt\n+ 13 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n+ 14 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4244:1\n2198#1,6:4362\n2204#1,5:4369\n2209#1,10:4375\n3944#2:4245\n3944#2:4246\n4010#2:4247\n4004#2:4248\n3950#2:4249\n3950#2:4250\n3959#2:4251\n3944#2:4252\n3959#2:4275\n3959#2:4284\n4010#2:4333\n3944#2:4334\n4010#2:4345\n4010#2:4346\n3944#2:4347\n3944#2:4356\n4010#2:4357\n3950#2:4385\n3944#2:4424\n4010#2:4425\n4100#2,6:4457\n3967#2:4463\n3976#2:4464\n3976#2:4465\n3986#2:4466\n3976#2:4467\n3986#2:4468\n4027#2,2:4469\n4024#2:4476\n4027#2,2:4477\n4055#2:4483\n4058#2,2:4488\n4055#2:4490\n4058#2,2:4495\n4058#2,2:4497\n3944#2:4503\n4024#2:4513\n4004#2:4514\n4010#2:4515\n4055#2:4516\n4024#2:4517\n3944#2:4518\n4055#2:4519\n4024#2:4532\n4024#2:4537\n4024#2:4546\n4055#2:4547\n4058#2,2:4548\n3941#2:4550\n4001#2:4551\n84#3:4253\n53#3:4324\n1395#4,4:4254\n1395#4,4:4261\n1416#4:4265\n1395#4,4:4266\n1416#4:4270\n1395#4,4:4271\n1395#4,4:4276\n1395#4,4:4280\n1395#4,4:4285\n1395#4,4:4300\n1395#4,4:4304\n1395#4,4:4308\n1395#4,4:4316\n1395#4,4:4325\n1395#4,4:4329\n1395#4,4:4341\n1395#4,4:4348\n1395#4,4:4352\n1395#4,4:4358\n1395#4,4:4386\n1395#4,4:4390\n1395#4,4:4394\n1395#4,4:4400\n1416#4:4404\n1395#4,4:4405\n1416#4:4409\n1395#4,4:4410\n1416#4:4414\n1395#4,4:4415\n1416#4:4419\n1395#4,4:4420\n1416#4:4426\n1395#4,4:4427\n1416#4:4431\n1395#4,4:4432\n1416#4:4444\n1395#4,4:4445\n1416#4:4471\n1395#4,4:4472\n1395#4,4:4484\n1395#4,4:4491\n1395#4,4:4504\n1#5:4258\n1#5:4260\n1#5:4440\n1#5:4453\n679#6:4259\n49#7,4:4289\n49#7,4:4312\n49#7,4:4320\n49#7,4:4520\n49#7,4:4524\n49#7,4:4528\n49#7,4:4533\n49#7,4:4538\n49#7,4:4542\n384#8,7:4293\n287#9,6:4335\n905#10:4368\n65#11:4374\n27#12,2:4398\n27#12,2:4479\n27#12,2:4481\n27#12,2:4499\n27#12,2:4501\n207#13,4:4436\n212#13,3:4441\n207#13,4:4449\n212#13,3:4454\n35#14,5:4508\n97#14,2:4552\n35#14,5:4554\n99#14:4559\n246#14,2:4560\n79#14,5:4562\n248#14:4567\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotWriter\n*L\n2226#1:4362,6\n2226#1:4369,5\n2226#1:4375,10\n1465#1:4245\n1476#1:4246\n1479#1:4247\n1482#1:4248\n1487#1:4249\n1494#1:4250\n1503#1:4251\n1534#1:4252\n1655#1:4275\n1671#1:4284\n2011#1:4333\n2029#1:4334\n2051#1:4345\n2086#1:4346\n2089#1:4347\n2138#1:4356\n2138#1:4357\n2291#1:4385\n2656#1:4424\n2658#1:4425\n2770#1:4457,6\n2776#1:4463\n2778#1:4464\n2786#1:4465\n2789#1:4466\n2812#1:4467\n2824#1:4468\n2862#1:4469,2\n2907#1:4476\n2911#1:4477,2\n2957#1:4483\n2961#1:4488,2\n2969#1:4490\n2973#1:4495,2\n3051#1:4497,2\n3167#1:4503\n3307#1:4513\n3309#1:4514\n3311#1:4515\n3313#1:4516\n3315#1:4517\n3316#1:4518\n3348#1:4519\n3373#1:4532\n3379#1:4537\n3408#1:4546\n3414#1:4547\n3421#1:4548,2\n3430#1:4550\n3430#1:4551\n1562#1:4253\n1899#1:4324\n1587#1:4254,4\n1621#1:4261,4\n1639#1:4265\n1639#1:4266,4\n1644#1:4270\n1644#1:4271,4\n1655#1:4276,4\n1668#1:4280,4\n1671#1:4285,4\n1751#1:4300,4\n1765#1:4304,4\n1858#1:4308,4\n1863#1:4316,4\n1899#1:4325,4\n1908#1:4329,4\n2048#1:4341,4\n2110#1:4348,4\n2115#1:4352,4\n2143#1:4358,4\n2302#1:4386,4\n2303#1:4390,4\n2314#1:4394,4\n2404#1:4400,4\n2629#1:4404\n2629#1:4405,4\n2630#1:4409\n2630#1:4410,4\n2631#1:4414\n2631#1:4415,4\n2634#1:4419\n2634#1:4420,4\n2663#1:4426\n2663#1:4427,4\n2679#1:4431\n2679#1:4432,4\n2749#1:4444\n2749#1:4445,4\n2905#1:4471\n2905#1:4472,4\n2958#1:4484,4\n2970#1:4491,4\n3167#1:4504,4\n1606#1:4260\n2715#1:4440\n2757#1:4453\n1606#1:4259\n1681#1:4289,4\n1859#1:4312,4\n1897#1:4320,4\n3350#1:4520,4\n3354#1:4524,4\n3358#1:4528,4\n3374#1:4533,4\n3382#1:4538,4\n3386#1:4542,4\n1721#1:4293,7\n2034#1:4335,6\n2242#1:4368\n2257#1:4374\n2371#1:4398,2\n2931#1:4479,2\n2939#1:4481,2\n3085#1:4499,2\n3091#1:4501,2\n2715#1:4436,4\n2715#1:4441,3\n2757#1:4449,4\n2757#1:4454,3\n3263#1:4508,5\n3440#1:4552,2\n3440#1:4554,5\n3440#1:4559\n3444#1:4560,2\n3444#1:4562,5\n3444#1:4567\n*E\n"})
public final class q {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    public static final a f29825y = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f29826z = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f29827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private int[] f29828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private Object[] f29829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private ArrayList<e> f29830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private HashMap<e, g> f29831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private a2<b2> f29832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f29833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f29834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f29835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f29836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f29837k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f29838l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f29839m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f29840n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f29841o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private a2<n2<Object>> f29845s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f29846t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f29847u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f29849w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private y1 f29850x;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final a3 f29842p = new a3();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final a3 f29843q = new a3();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final a3 f29844r = new a3();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f29848v = -1;

    /* JADX INFO: compiled from: SlotTable.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/q$a;", "", "<init>", "()V", "Landroidx/compose/runtime/composer/gapbuffer/q;", "fromWriter", "", "fromIndex", "toWriter", "", "updateFromCursor", "updateToCursor", "removeSourceGroup", "", "Landroidx/compose/runtime/composer/gapbuffer/e;", "b", "(Landroidx/compose/runtime/composer/gapbuffer/q;ILandroidx/compose/runtime/composer/gapbuffer/q;ZZZ)Ljava/util/List;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotWriter$Companion\n+ 2 ArrayUtils.android.kt\nandroidx/compose/runtime/collection/ArrayUtils_androidKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,4244:1\n27#2,2:4245\n4027#3,2:4247\n4024#3:4250\n4027#3,2:4251\n4058#3,2:4253\n3944#3:4264\n4010#3:4265\n1#4:4249\n35#5,5:4255\n1395#6,4:4260\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotWriter$Companion\n*L\n2461#1:4245,2\n2471#1:4247,2\n2481#1:4250\n2482#1:4251,2\n2501#1:4253,2\n2604#1:4264\n2604#1:4265\n2540#1:4255,5\n2600#1:4260,4\n*E\n"})
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<e> b(q qVar, int i10, q qVar2, boolean z10, boolean z11, boolean z12) {
            boolean zL1;
            List<e> list;
            int iU0 = qVar.u0(i10);
            int i11 = i10 + iU0;
            int iR = qVar.R(i10);
            int iR2 = qVar.R(i11);
            int i12 = iR2 - iR;
            boolean zO = qVar.O(i10);
            qVar2.E0(iU0);
            qVar2.F0(i12, qVar2.i0());
            if (qVar.f29833g < i11) {
                qVar.R0(i11);
            }
            if (qVar.f29837k < iR2) {
                qVar.T0(iR2, i11);
            }
            int[] iArr = qVar2.f29828b;
            int iI0 = qVar2.i0();
            int i13 = iI0 * 5;
            ArraysKt.z0(qVar.f29828b, iArr, i13, i10 * 5, i11 * 5);
            Object[] objArr = qVar2.f29829c;
            int i14 = qVar2.f29835i;
            System.arraycopy(qVar.f29829c, iR, objArr, i14, i12);
            int iL0 = qVar2.l0();
            iArr[i13 + 2] = iL0;
            int i15 = iI0 - i10;
            int i16 = iI0 + iU0;
            int iS = i14 - qVar2.S(iArr, iI0);
            int i17 = qVar2.f29839m;
            int i18 = qVar2.f29838l;
            int length = objArr.length;
            int i19 = i17;
            int i20 = iI0;
            while (true) {
                zL1 = false;
                if (i20 >= i16) {
                    break;
                }
                if (i20 != iI0) {
                    int i21 = (i20 * 5) + 2;
                    iArr[i21] = iArr[i21] + i15;
                }
                int[] iArr2 = iArr;
                int i22 = iI0;
                iArr2[(i20 * 5) + 4] = qVar2.U(qVar2.S(iArr, i20) + iS, i19 >= i20 ? qVar2.f29837k : 0, i18, length);
                if (i20 == i19) {
                    i19++;
                }
                i20++;
                iI0 = i22;
                iArr = iArr2;
            }
            int[] iArr3 = iArr;
            qVar2.f29839m = i19;
            int iB0 = p.b0(qVar.f29830d, i10, qVar.m0());
            int iB02 = p.b0(qVar.f29830d, i11, qVar.m0());
            if (iB0 < iB02) {
                ArrayList arrayList = qVar.f29830d;
                ArrayList arrayList2 = new ArrayList(iB02 - iB0);
                for (int i23 = iB0; i23 < iB02; i23++) {
                    e eVar = (e) arrayList.get(i23);
                    eVar.c(eVar.b() + i15);
                    arrayList2.add(eVar);
                }
                qVar2.f29830d.addAll(p.b0(qVar2.f29830d, qVar2.i0(), qVar2.m0()), arrayList2);
                arrayList.subList(iB0, iB02).clear();
                list = arrayList2;
            } else {
                list = EmptyList.f107855a;
            }
            List<e> list2 = list;
            if (!list2.isEmpty()) {
                HashMap map = qVar.f29831e;
                HashMap map2 = qVar2.f29831e;
                if (map != null && map2 != null) {
                    int size = list2.size();
                    for (int i24 = 0; i24 < size; i24++) {
                        e eVar2 = list.get(i24);
                        g gVar = (g) map.get(eVar2);
                        if (gVar != null) {
                            map.remove(eVar2);
                            map2.put(eVar2, gVar);
                        }
                    }
                }
            }
            int iL02 = qVar2.l0();
            g gVarE1 = qVar2.E1(iL0);
            if (gVarE1 != null) {
                int iQ = iL02 + 1;
                int iI02 = qVar2.i0();
                int i25 = -1;
                while (iQ < iI02) {
                    i25 = iQ;
                    iQ = p.Q(qVar2.f29828b, iQ) + iQ;
                }
                gVarE1.g(qVar2, i25, iI02);
            }
            int iZ0 = qVar.Z0(i10);
            if (z12) {
                if (z10) {
                    boolean z13 = iZ0 >= 0;
                    if (z13) {
                        qVar.H1();
                        qVar.B(iZ0 - qVar.i0());
                        qVar.H1();
                    }
                    qVar.B(i10 - qVar.i0());
                    boolean zK1 = qVar.k1();
                    if (z13) {
                        qVar.w1();
                        qVar.W();
                        qVar.w1();
                        qVar.W();
                    }
                    zL1 = zK1;
                } else {
                    zL1 = qVar.l1(i10, iU0);
                    qVar.m1(iR, i12, i10 - 1);
                }
            }
            if (zL1) {
                j0.d("Unexpectedly removed anchors");
            }
            int i26 = qVar2.f29841o;
            int i27 = iArr3[i13 + 1];
            qVar2.f29841o = i26 + ((1073741824 & i27) == 0 ? i27 & 67108863 : 1);
            if (z11) {
                qVar2.f29846t = i16;
                qVar2.f29835i = i14 + i12;
            }
            if (zO) {
                qVar2.U1(iL0);
            }
            return list;
        }

        static /* synthetic */ List c(a aVar, q qVar, int i10, q qVar2, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
            if ((i11 & 32) != 0) {
                z12 = true;
            }
            return aVar.b(qVar, i10, qVar2, z10, z11, z12);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SlotTable.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010(\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"androidx/compose/runtime/composer/gapbuffer/q$b", "", "", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "a", "I", "()I", "b", "(I)V", "current", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Iterator<Object>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f29851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f29852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q f29853c;

        b(int i10, int i11, q qVar) {
            this.f29852b = i11;
            this.f29853c = qVar;
            this.f29851a = i10;
        }

        public final int a() {
            return this.f29851a;
        }

        public final void b(int i10) {
            this.f29851a = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f29851a < this.f29852b;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                return null;
            }
            Object[] objArr = this.f29853c.f29829c;
            q qVar = this.f29853c;
            int i10 = this.f29851a;
            this.f29851a = i10 + 1;
            return objArr[qVar.T(i10)];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public q(@qd.l n nVar) {
        this.f29827a = nVar;
        this.f29828b = nVar.s0();
        this.f29829c = nVar.v0();
        this.f29830d = nVar.q0();
        this.f29831e = nVar.w0();
        this.f29832f = nVar.r0();
        this.f29833g = nVar.u0();
        this.f29834h = (this.f29828b.length / 5) - nVar.u0();
        this.f29837k = nVar.q();
        this.f29838l = this.f29829c.length - nVar.q();
        this.f29839m = nVar.u0();
        this.f29847u = nVar.u0();
    }

    public static /* synthetic */ e D(q qVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = qVar.f29846t;
        }
        return qVar.C(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E0(int i10) {
        if (i10 > 0) {
            int i11 = this.f29846t;
            R0(i11);
            int i12 = this.f29833g;
            int i13 = this.f29834h;
            int[] iArr = this.f29828b;
            int length = iArr.length / 5;
            int i14 = length - i13;
            if (i13 < i10) {
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                int[] iArr2 = new int[iMax * 5];
                int i15 = iMax - i14;
                ArraysKt.z0(iArr, iArr2, 0, 0, i12 * 5);
                ArraysKt.z0(iArr, iArr2, (i12 + i15) * 5, (i13 + i12) * 5, length * 5);
                this.f29828b = iArr2;
                i13 = i15;
            }
            int i16 = this.f29847u;
            if (i16 >= i12) {
                this.f29847u = i16 + i10;
            }
            int i17 = i12 + i10;
            this.f29833g = i17;
            this.f29834h = i13 - i10;
            int iU = U(i14 > 0 ? R(i11 + i10) : 0, this.f29839m >= i12 ? this.f29837k : 0, this.f29838l, this.f29829c.length);
            for (int i18 = i12; i18 < i17; i18++) {
                this.f29828b[(i18 * 5) + 4] = iU;
            }
            int i19 = this.f29839m;
            if (i19 >= i12) {
                this.f29839m = i19 + i10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F0(int i10, int i11) {
        if (i10 > 0) {
            T0(this.f29835i, i11);
            int i12 = this.f29837k;
            int i13 = this.f29838l;
            if (i13 < i10) {
                Object[] objArr = this.f29829c;
                int length = objArr.length;
                int i14 = length - i13;
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i15 = 0; i15 < iMax; i15++) {
                    objArr2[i15] = null;
                }
                int i16 = iMax - i14;
                int i17 = i13 + i12;
                System.arraycopy(objArr, 0, objArr2, 0, i12);
                System.arraycopy(objArr, i17, objArr2, i12 + i16, length - i17);
                this.f29829c = objArr2;
                i13 = i16;
            }
            int i18 = this.f29836j;
            if (i18 >= i12) {
                this.f29836j = i18 + i10;
            }
            this.f29837k = i12 + i10;
            this.f29838l = i13 - i10;
        }
    }

    private final int G(int[] iArr, int i10) {
        return Integer.bitCount(iArr[(i10 * 5) + 1] >> 29) + S(iArr, i10);
    }

    private final boolean J(int i10) {
        int iU0 = i10 + 1;
        int iU02 = u0(i10) + i10;
        while (iU0 < iU02) {
            if ((this.f29828b[(r0(iU0) * 5) + 1] & 201326592) != 0) {
                return true;
            }
            iU0 += u0(iU0);
        }
        return false;
    }

    private final int K(int i10, int i11) {
        int iU0 = u0(i10) + i10;
        int iQ = i10 + 1;
        int i12 = 0;
        while (iQ < iU0 && i12 < i11) {
            int iR0 = r0(iQ);
            iQ += p.Q(this.f29828b, iR0);
            if (iQ < iU0 && (this.f29828b[(iR0 * 5) + 1] & 536870912) == 0) {
                i12++;
            }
        }
        return iQ;
    }

    private final List<Integer> K0() {
        List listA0 = p.a0(this.f29828b, 0, 1, null);
        ArrayList arrayList = (ArrayList) listA0;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = listA0.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = arrayList.get(i10);
            ((Number) obj).intValue();
            int i11 = this.f29833g;
            if (i10 < i11 || i10 >= i11 + this.f29834h) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    private final void K1(int i10, Object obj, boolean z10, Object obj2) {
        int iQ;
        g gVarE1;
        int i11 = this.f29848v;
        Object[] objArr = this.f29840n > 0;
        this.f29844r.l(this.f29841o);
        if (objArr == true) {
            int i12 = this.f29846t;
            int iS = S(this.f29828b, r0(i12));
            E0(1);
            this.f29835i = iS;
            this.f29836j = iS;
            int iR0 = r0(i12);
            h0.a aVar = h0.f30440a;
            ?? r12 = obj != aVar.a() ? 1 : 0;
            ?? r13 = (z10 || obj2 == aVar.a()) ? 0 : 1;
            int iU = U(iS, this.f29837k, this.f29838l, this.f29829c.length);
            if (iU >= 0 && this.f29839m < i12) {
                iU = -(((this.f29829c.length - this.f29838l) - iU) + 1);
            }
            p.W(this.f29828b, iR0, i10, z10, r12, r13, this.f29848v, iU);
            int i13 = (z10 ? 1 : 0) + r12 + r13;
            if (i13 > 0) {
                F0(i13, i12);
                Object[] objArr2 = this.f29829c;
                int i14 = this.f29835i;
                if (z10) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                if (r12 != 0) {
                    objArr2[i14] = obj;
                    i14++;
                }
                if (r13 != 0) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                this.f29835i = i14;
            }
            this.f29841o = 0;
            iQ = i12 + 1;
            this.f29848v = i12;
            this.f29846t = iQ;
            if (i11 >= 0 && (gVarE1 = E1(i11)) != null) {
                gVarE1.n(this, i12);
            }
        } else {
            this.f29842p.l(i11);
            p1();
            int i15 = this.f29846t;
            int iR02 = r0(i15);
            if (!Intrinsics.g(obj2, h0.f30440a.a())) {
                if (z10) {
                    Y1(obj2);
                } else {
                    T1(obj2);
                }
            }
            this.f29835i = z1(this.f29828b, iR02);
            this.f29836j = S(this.f29828b, r0(this.f29846t + 1));
            int[] iArr = this.f29828b;
            this.f29841o = iArr[(iR02 * 5) + 1] & 67108863;
            this.f29848v = i15;
            this.f29846t = i15 + 1;
            iQ = i15 + p.Q(iArr, iR02);
        }
        this.f29847u = iQ;
    }

    private final void M() {
        int i10 = this.f29837k;
        ArraysKt.M1(this.f29829c, null, i10, this.f29838l + i10);
    }

    public static /* synthetic */ void M0(q qVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = qVar.f29848v;
        }
        qVar.L0(i10);
    }

    private final void N0(int i10, int i11, int i12) {
        e eVar;
        int iE;
        int i13 = i12 + i10;
        int iM0 = m0();
        int iB0 = p.b0(this.f29830d, i10, iM0);
        ArrayList arrayList = new ArrayList();
        if (iB0 >= 0) {
            while (iB0 < this.f29830d.size() && (iE = E((eVar = this.f29830d.get(iB0)))) >= i10 && iE < i13) {
                arrayList.add(eVar);
                this.f29830d.remove(iB0);
            }
        }
        int i14 = i11 - i10;
        int size = arrayList.size();
        for (int i15 = 0; i15 < size; i15++) {
            e eVar2 = (e) arrayList.get(i15);
            int iE2 = E(eVar2) + i14;
            if (iE2 >= this.f29833g) {
                eVar2.c(-(iM0 - iE2));
            } else {
                eVar2.c(iE2);
            }
            this.f29830d.add(p.b0(this.f29830d, iE2, iM0), eVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean O(int i10) {
        return i10 >= 0 && (this.f29828b[(r0(i10) * 5) + 1] & 201326592) != 0;
    }

    private final boolean P(int i10) {
        return i10 >= 0 && (this.f29828b[(r0(i10) * 5) + 1] & 67108864) != 0;
    }

    public static /* synthetic */ List P0(q qVar, n nVar, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        return qVar.O0(nVar, i10, z10);
    }

    private final int Q(int i10, int i11, int i12) {
        return i10 < 0 ? (i12 - i11) + i10 + 1 : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int R(int i10) {
        return S(this.f29828b, r0(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R0(int i10) {
        int i11 = this.f29834h;
        int i12 = this.f29833g;
        if (i12 != i10) {
            if (!this.f29830d.isEmpty()) {
                S1(i12, i10);
            }
            if (i11 > 0) {
                int[] iArr = this.f29828b;
                int i13 = i10 * 5;
                int i14 = i11 * 5;
                int i15 = i12 * 5;
                if (i10 < i12) {
                    ArraysKt.z0(iArr, iArr, i14 + i13, i13, i15);
                } else {
                    ArraysKt.z0(iArr, iArr, i15, i15 + i14, i13 + i14);
                }
            }
            if (i10 < i12) {
                i12 = i10 + i11;
            }
            int iE0 = e0();
            if (!(i12 < iE0)) {
                j0.d("Check failed");
            }
            while (i12 < iE0) {
                int i16 = (i12 * 5) + 2;
                int i17 = this.f29828b[i16];
                int iD1 = d1(c1(i17), i10);
                if (iD1 != i17) {
                    this.f29828b[i16] = iD1;
                }
                i12++;
                if (i12 == i10) {
                    i12 += i11;
                }
            }
        }
        this.f29833g = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int S(int[] iArr, int i10) {
        return i10 >= e0() ? this.f29829c.length - this.f29838l : Q(iArr[(i10 * 5) + 4], this.f29838l, this.f29829c.length);
    }

    private final void S1(int i10, int i11) {
        e eVar;
        int iB;
        e eVar2;
        int iB2;
        int i12;
        int iE0 = e0() - this.f29834h;
        if (i10 >= i11) {
            for (int iB0 = p.b0(this.f29830d, i11, iE0); iB0 < this.f29830d.size() && (iB = (eVar = this.f29830d.get(iB0)).b()) >= 0; iB0++) {
                eVar.c(-(iE0 - iB));
            }
            return;
        }
        for (int iB02 = p.b0(this.f29830d, i10, iE0); iB02 < this.f29830d.size() && (iB2 = (eVar2 = this.f29830d.get(iB02)).b()) < 0 && (i12 = iB2 + iE0) < i11; iB02++) {
            eVar2.c(i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int T(int i10) {
        return (this.f29838l * (i10 < this.f29837k ? 0 : 1)) + i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T0(int i10, int i11) {
        int i12 = this.f29838l;
        int i13 = this.f29837k;
        int i14 = this.f29839m;
        if (i13 != i10) {
            Object[] objArr = this.f29829c;
            if (i10 < i13) {
                System.arraycopy(objArr, i10, objArr, i10 + i12, i13 - i10);
            } else {
                int i15 = i13 + i12;
                System.arraycopy(objArr, i15, objArr, i13, (i10 + i12) - i15);
            }
        }
        int iMin = Math.min(i11 + 1, m0());
        if (i14 != iMin) {
            int length = this.f29829c.length - i12;
            if (iMin < i14) {
                int iR0 = r0(iMin);
                int iR02 = r0(i14);
                int i16 = this.f29833g;
                while (iR0 < iR02) {
                    int i17 = (iR0 * 5) + 4;
                    int i18 = this.f29828b[i17];
                    if (!(i18 >= 0)) {
                        j0.d("Unexpected anchor value, expected a positive anchor");
                    }
                    this.f29828b[i17] = -((length - i18) + 1);
                    iR0++;
                    if (iR0 == i16) {
                        iR0 += this.f29834h;
                    }
                }
            } else {
                int iR03 = r0(i14);
                int iR04 = r0(iMin);
                while (iR03 < iR04) {
                    int i19 = (iR03 * 5) + 4;
                    int i20 = this.f29828b[i19];
                    if (!(i20 < 0)) {
                        j0.d("Unexpected anchor value, expected a negative anchor");
                    }
                    this.f29828b[i19] = i20 + length + 1;
                    iR03++;
                    if (iR03 == this.f29833g) {
                        iR03 += this.f29834h;
                    }
                }
            }
            this.f29839m = iMin;
        }
        this.f29837k = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int U(int i10, int i11, int i12, int i13) {
        return i10 > i11 ? -(((i13 - i12) - i10) + 1) : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U1(int i10) {
        if (i10 >= 0) {
            y1 y1VarD = this.f29850x;
            if (y1VarD == null) {
                y1VarD = j.d(null, 1, null);
                this.f29850x = y1VarD;
            }
            j.a(y1VarD, i10);
        }
    }

    private final List<Integer> V(int[] iArr) {
        List listH = p.H(this.f29828b, 0, 1, null);
        List listI4 = CollectionsKt.I4(CollectionsKt.r5(listH, RangesKt.W1(0, this.f29833g)), CollectionsKt.r5(listH, RangesKt.W1(this.f29833g + this.f29834h, iArr.length / 5)));
        ArrayList arrayList = (ArrayList) listI4;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = listI4.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add(Integer.valueOf(Q(((Number) arrayList.get(i10)).intValue(), this.f29838l, this.f29829c.length)));
        }
        return arrayList2;
    }

    private final void V1(int i10, y1 y1Var) {
        int iR0 = r0(i10);
        boolean zJ = J(i10);
        int[] iArr = this.f29828b;
        if (((iArr[(iR0 * 5) + 1] & 67108864) != 0) != zJ) {
            p.q0(iArr, iR0, zJ);
            int iB1 = b1(this.f29828b, i10);
            if (iB1 >= 0) {
                j.a(y1Var, iB1);
            }
        }
    }

    private final void W1(int[] iArr, int i10, int i11) {
        iArr[(i10 * 5) + 4] = U(i11, this.f29837k, this.f29838l, this.f29829c.length);
    }

    private final int Y0(int[] iArr, int i10) {
        return S(iArr, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void Z1(int i10, Object obj) {
        boolean z10;
        int iR0 = r0(i10);
        int[] iArr = this.f29828b;
        if (iR0 < iArr.length) {
            z10 = (iArr[(iR0 * 5) + 1] & 1073741824) != 0;
        }
        if (!z10) {
            j0.d("Updating the node of a group at " + i10 + " that was not created with as a node group");
        }
        this.f29829c[T(S(this.f29828b, iR0))] = obj;
    }

    private final void a0(int i10, int i11, int i12) {
        int iD1 = d1(i10, this.f29833g);
        while (i12 < i11) {
            this.f29828b[(r0(i12) * 5) + 2] = iD1;
            int iQ = p.Q(this.f29828b, r0(i12)) + i12;
            a0(i12, iQ, i12 + 1);
            i12 = iQ;
        }
    }

    private final int b1(int[] iArr, int i10) {
        return c1(iArr[(r0(i10) * 5) + 2]);
    }

    private final int c1(int i10) {
        return i10 > -2 ? i10 : (m0() + i10) - (-2);
    }

    private final int d1(int i10, int i11) {
        return i10 < i11 ? i10 : -((m0() - i10) + 2);
    }

    private final int e0() {
        return this.f29828b.length / 5;
    }

    private final Object e1(Object obj) {
        Object objU1 = u1();
        t1(obj);
        return objU1;
    }

    private final void f1() {
        y1 y1Var = this.f29850x;
        if (y1Var != null) {
            while (y1Var.f6066b != 0) {
                V1(j.k(y1Var), y1Var);
            }
        }
    }

    private final boolean j1(int i10, int i11, HashMap<e, g> map) {
        int i12 = i11 + i10;
        int iB0 = p.b0(this.f29830d, i12, e0() - this.f29834h);
        if (iB0 >= this.f29830d.size()) {
            iB0--;
        }
        int i13 = iB0 + 1;
        int i14 = 0;
        while (iB0 >= 0) {
            e eVar = this.f29830d.get(iB0);
            int iE = E(eVar);
            if (iE < i10) {
                break;
            }
            if (iE < i12) {
                eVar.c(Integer.MIN_VALUE);
                if (map != null) {
                    map.remove(eVar);
                }
                if (i14 == 0) {
                    i14 = iB0 + 1;
                }
                i13 = iB0;
            }
            iB0--;
        }
        boolean z10 = i13 < i14;
        if (z10) {
            this.f29830d.subList(i13, i14).clear();
        }
        return z10;
    }

    private final int k0() {
        return v0(this.f29848v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l1(int i10, int i11) {
        if (i11 > 0) {
            ArrayList<e> arrayList = this.f29830d;
            R0(i10);
            zJ1 = arrayList.isEmpty() ? false : j1(i10, i11, this.f29831e);
            this.f29833g = i10;
            this.f29834h += i11;
            int i12 = this.f29839m;
            if (i12 > i10) {
                this.f29839m = Math.max(i10, i12 - i11);
            }
            int i13 = this.f29847u;
            if (i13 >= this.f29833g) {
                this.f29847u = i13 - i11;
            }
            int i14 = this.f29848v;
            if (P(i14)) {
                U1(i14);
            }
        }
        return zJ1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m1(int i10, int i11, int i12) {
        if (i11 > 0) {
            int i13 = this.f29838l;
            int i14 = i10 + i11;
            T0(i14, i12);
            this.f29837k = i10;
            this.f29838l = i13 + i11;
            ArraysKt.M1(this.f29829c, null, i10, i14);
            int i15 = this.f29836j;
            if (i15 >= i10) {
                this.f29836j = i15 - i11;
            }
        }
    }

    private final int o1() {
        int iE0 = (e0() - this.f29834h) - this.f29843q.j();
        this.f29847u = iE0;
        return iE0;
    }

    private final void p0(StringBuilder sb2, int i10) {
        int iR0 = r0(i10);
        sb2.append("Group(");
        if (i10 < 10) {
            sb2.append(StringUtil.SPACE);
        }
        if (i10 < 100) {
            sb2.append(StringUtil.SPACE);
        }
        if (i10 < 1000) {
            sb2.append(StringUtil.SPACE);
        }
        sb2.append(i10);
        if (iR0 != i10) {
            sb2.append("(");
            sb2.append(iR0);
            sb2.append(")");
        }
        sb2.append(MqttTopicFilter.MULTI_LEVEL_WILDCARD);
        sb2.append(p.Q(this.f29828b, iR0));
        sb2.append('^');
        int i11 = iR0 * 5;
        int i12 = i11 + 2;
        sb2.append(c1(this.f29828b[i12]));
        sb2.append(": key=");
        sb2.append(this.f29828b[i11]);
        sb2.append(", nodes=");
        int i13 = i11 + 1;
        sb2.append(this.f29828b[i13] & 67108863);
        sb2.append(", dataAnchor=");
        sb2.append(this.f29828b[i11 + 4]);
        sb2.append(", parentAnchor=");
        sb2.append(this.f29828b[i12]);
        int[] iArr = this.f29828b;
        if ((iArr[i13] & 1073741824) != 0) {
            sb2.append(", node=".concat(p.n0(String.valueOf(this.f29829c[T(S(iArr, iR0))]), 10)));
        }
        int iZ1 = z1(this.f29828b, iR0);
        int iS = S(this.f29828b, r0(i10 + 1));
        if (iS > iZ1) {
            sb2.append(", [");
            for (int i14 = iZ1; i14 < iS; i14++) {
                if (i14 != iZ1) {
                    sb2.append(", ");
                }
                sb2.append(p.n0(String.valueOf(this.f29829c[T(i14)]), 10));
            }
            sb2.append(']');
        }
        sb2.append(")");
    }

    private final void p1() {
        this.f29843q.l((e0() - this.f29834h) - this.f29847u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int r0(int i10) {
        return (this.f29834h * (i10 < this.f29833g ? 0 : 1)) + i10;
    }

    private final g x0(int i10, String str) {
        HashMap<e, g> map = this.f29831e;
        if (map == null) {
            return null;
        }
        e eVarC = C(i10);
        g gVar = map.get(eVarC);
        if (gVar == null) {
            gVar = new g(0, str, 0);
            if (str == null) {
                int iQ = i10 + 1;
                int i11 = this.f29846t;
                while (iQ < i11) {
                    gVar.n(this, iQ);
                    iQ += p.Q(this.f29828b, iQ);
                }
            }
            map.put(eVarC, gVar);
        }
        return gVar;
    }

    private final int z1(int[] iArr, int i10) {
        return i10 >= e0() ? this.f29829c.length - this.f29838l : Q(p.m0(iArr, i10), this.f29838l, this.f29829c.length);
    }

    public final boolean A0(int i10) {
        return B0(i10, this.f29846t);
    }

    public final int A1(int i10, int i11) {
        int iZ1 = z1(this.f29828b, r0(i10));
        int i12 = iZ1 + i11;
        if (!(i12 >= iZ1 && i12 < S(this.f29828b, r0(i10 + 1)))) {
            j0.d("Write to an invalid slot index " + i11 + " for group " + i10);
        }
        return i12;
    }

    public final void B(int i10) {
        boolean z10 = false;
        if (!(i10 >= 0)) {
            j0.d("Cannot seek backwards");
        }
        if (!(this.f29840n <= 0)) {
            z5.e("Cannot call seek() while inserting");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.f29846t + i10;
        if (i11 >= this.f29848v && i11 <= this.f29847u) {
            z10 = true;
        }
        if (!z10) {
            j0.d("Cannot seek outside the current group (" + this.f29848v + org.objectweb.asm.signature.b.f117578c + this.f29847u + ')');
        }
        this.f29846t = i11;
        int iS = S(this.f29828b, r0(i11));
        this.f29835i = iS;
        this.f29836j = iS;
    }

    public final boolean B0(int i10, int i11) {
        int iC;
        int iE0;
        if (i11 == this.f29848v) {
            iE0 = this.f29847u;
        } else if (i11 <= this.f29842p.i(0) && (iC = this.f29842p.c(i11)) >= 0) {
            iE0 = (e0() - this.f29834h) - this.f29843q.f29554a[iC];
        } else {
            int iU0 = u0(i11);
            iE0 = iU0 + i11;
        }
        return i10 > i11 && i10 < iE0;
    }

    public final int B1(int i10) {
        return S(this.f29828b, r0(u0(i10) + i10));
    }

    @qd.l
    public final e C(int i10) {
        ArrayList<e> arrayList = this.f29830d;
        int iK0 = p.k0(arrayList, i10, m0());
        if (iK0 >= 0) {
            return arrayList.get(iK0);
        }
        if (i10 > this.f29833g) {
            i10 = -(m0() - i10);
        }
        e eVar = new e(i10);
        arrayList.add(-(iK0 + 1), eVar);
        return eVar;
    }

    public final boolean C0(int i10) {
        int i11 = this.f29848v;
        if (i10 <= i11 || i10 >= this.f29847u) {
            return i11 == 0 && i10 == 0;
        }
        return true;
    }

    public final int C1(int i10) {
        return S(this.f29828b, r0(i10 + 1));
    }

    public final void D0(@qd.m Object obj) {
        if (!(this.f29840n >= 0)) {
            j0.d("Cannot insert auxiliary data when not inserting");
        }
        int i10 = this.f29848v;
        int iR0 = r0(i10);
        if ((this.f29828b[(iR0 * 5) + 1] & 268435456) != 0) {
            j0.d("Group already has auxiliary data");
        }
        F0(1, i10);
        int iG = G(this.f29828b, iR0);
        int iT = T(iG);
        int i11 = this.f29835i;
        if (i11 > iG) {
            int i12 = i11 - iG;
            if (!(i12 < 3)) {
                z5.e("Moving more than two slot not supported");
            }
            if (i12 > 1) {
                Object[] objArr = this.f29829c;
                objArr[iT + 2] = objArr[iT + 1];
            }
            Object[] objArr2 = this.f29829c;
            objArr2[iT + 1] = objArr2[iT];
        }
        p.y(this.f29828b, iR0);
        this.f29829c[iT] = obj;
        this.f29835i++;
    }

    public final int D1(int i10) {
        return z1(this.f29828b, r0(i10));
    }

    public final int E(@qd.l e eVar) {
        int iB = eVar.b();
        return iB < 0 ? m0() + iB : iB;
    }

    @qd.m
    public final g E1(int i10) {
        e eVarQ1;
        HashMap<e, g> map = this.f29831e;
        if (map == null || (eVarQ1 = Q1(i10)) == null) {
            return null;
        }
        return map.get(eVarQ1);
    }

    public final void F(@qd.l e eVar, @qd.m Object obj) {
        if (!(this.f29840n == 0)) {
            j0.d("Can only append a slot if not current inserting");
        }
        int i10 = this.f29835i;
        int i11 = this.f29836j;
        int iE = E(eVar);
        int iS = S(this.f29828b, r0(iE + 1));
        this.f29835i = iS;
        this.f29836j = iS;
        F0(1, iE);
        if (i10 >= iS) {
            i10++;
            i11++;
        }
        this.f29829c[iS] = obj;
        this.f29835i = i10;
        this.f29836j = i11;
    }

    public final void F1(int i10, @qd.m Object obj) {
        K1(i10, h0.f30440a.a(), false, obj);
    }

    public final boolean G0() {
        return this.f29846t == this.f29847u;
    }

    public final void G1(int i10, @qd.m Object obj, @qd.m Object obj2) {
        K1(i10, obj, false, obj2);
    }

    public final void H() {
        p.s0(this.f29828b, this.f29846t, -3);
    }

    public final boolean H0() {
        int i10 = this.f29846t;
        return i10 < this.f29847u && (this.f29828b[(r0(i10) * 5) + 1] & 1073741824) != 0;
    }

    public final void H1() {
        if (!(this.f29840n == 0)) {
            j0.d("Key must be supplied when inserting");
        }
        h0.a aVar = h0.f30440a;
        K1(0, aVar.a(), false, aVar.a());
    }

    public final void I() {
        int i10 = this.f29840n;
        this.f29840n = i10 + 1;
        if (i10 == 0) {
            p1();
        }
    }

    public final boolean I0(int i10) {
        return (this.f29828b[(r0(i10) * 5) + 1] & 1073741824) != 0;
    }

    public final void I1(int i10) {
        h0.a aVar = h0.f30440a;
        K1(i10, aVar.a(), false, aVar.a());
    }

    public final boolean J0(int i10) {
        return r0(i10) * 5 < this.f29828b.length;
    }

    public final void J1(int i10, @qd.m Object obj) {
        K1(i10, obj, false, h0.f30440a.a());
    }

    @qd.m
    public final Object L(int i10) {
        int iT = T(i10);
        Object[] objArr = this.f29829c;
        Object obj = objArr[iT];
        objArr[iT] = h0.f30440a.a();
        return obj;
    }

    public final void L0(int i10) {
        int iR0 = r0(i10);
        int[] iArr = this.f29828b;
        int i11 = (iR0 * 5) + 1;
        if ((iArr[i11] & 134217728) != 0) {
            return;
        }
        p.u0(iArr, iR0, true);
        int[] iArr2 = this.f29828b;
        if ((iArr2[i11] & 67108864) != 0) {
            return;
        }
        U1(b1(iArr2, i10));
    }

    public final void L1(int i10, @qd.m Object obj) {
        K1(i10, obj, true, h0.f30440a.a());
    }

    public final void M1(int i10, @qd.m Object obj, @qd.m Object obj2) {
        K1(i10, obj, true, obj2);
    }

    public final void N(boolean z10) {
        this.f29849w = true;
        if (z10 && this.f29842p.f29555b == 0) {
            R0(m0());
            T0(this.f29829c.length - this.f29838l, this.f29833g);
            M();
            f1();
        }
        this.f29827a.e0(this, this.f29828b, this.f29833g, this.f29829c, this.f29837k, this.f29830d, this.f29831e, this.f29832f);
    }

    @qd.l
    public final String N1() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(toString());
        sb2.append('\n');
        sb2.append("  parent:    " + this.f29848v);
        sb2.append('\n');
        sb2.append("  current:   " + this.f29846t);
        sb2.append('\n');
        sb2.append("  group gap: " + this.f29833g + org.objectweb.asm.signature.b.f117578c + (this.f29833g + this.f29834h) + '(' + this.f29834h + ')');
        sb2.append('\n');
        sb2.append("  slots gap: " + this.f29837k + org.objectweb.asm.signature.b.f117578c + (this.f29837k + this.f29838l) + '(' + this.f29838l + ')');
        sb2.append('\n');
        StringBuilder sb3 = new StringBuilder("  gap owner: ");
        sb3.append(this.f29839m);
        sb2.append(sb3.toString());
        sb2.append('\n');
        int iM0 = m0();
        for (int i10 = 0; i10 < iM0; i10++) {
            p0(sb2, i10);
            sb2.append('\n');
        }
        return sb2.toString();
    }

    @qd.l
    public final List<e> O0(@qd.l n nVar, int i10, boolean z10) {
        if (!(this.f29840n > 0)) {
            j0.d("Check failed");
        }
        if (i10 != 0 || this.f29846t != 0 || this.f29827a.u0() != 0 || p.Q(nVar.s0(), i10) != nVar.u0()) {
            q qVarE0 = nVar.E0();
            try {
                List<e> listB = f29825y.b(qVarE0, i10, this, true, true, z10);
                qVarE0.N(true);
                return listB;
            } catch (Throwable th) {
                qVarE0.N(false);
                throw th;
            }
        }
        int[] iArr = this.f29828b;
        Object[] objArr = this.f29829c;
        ArrayList<e> arrayList = this.f29830d;
        HashMap<e, g> map = this.f29831e;
        a2<b2> a2Var = this.f29832f;
        int[] iArrS0 = nVar.s0();
        int iU0 = nVar.u0();
        Object[] objArrV0 = nVar.v0();
        int iQ = nVar.q();
        HashMap<e, g> mapW0 = nVar.w0();
        a2<b2> a2VarR0 = nVar.r0();
        this.f29828b = iArrS0;
        this.f29829c = objArrV0;
        this.f29830d = nVar.q0();
        this.f29833g = iU0;
        this.f29834h = (iArrS0.length / 5) - iU0;
        this.f29837k = iQ;
        this.f29838l = objArrV0.length - iQ;
        this.f29839m = iU0;
        this.f29831e = mapW0;
        this.f29832f = a2VarR0;
        nVar.N0(iArr, 0, objArr, 0, arrayList, map, a2Var);
        return this.f29830d;
    }

    public final void O1(int i10, @qd.l Function1<? super Integer, Unit> function1, @qd.l Function1<? super Integer, Unit> function12) {
        int iB1 = b1(this.f29828b, i10);
        int iM0 = m0();
        int iU0 = u0(i10) + i10;
        int i11 = i10;
        while (i11 < iU0) {
            int iA = l0.a(i11, function1, i11, 1);
            int iB12 = iA < iM0 ? b1(this.f29828b, iA) : -1;
            if (iB12 != i11) {
                while (true) {
                    function12.invoke(Integer.valueOf(i11));
                    if (i11 == i10 || iB1 == iB12) {
                        break;
                    }
                    i11 = iB1;
                    iB1 = b1(this.f29828b, iB1);
                }
            }
            i11 = iA;
            iB1 = iB12;
        }
    }

    public final void P1(int i10) {
        if (!(i10 > 0)) {
            j0.d("Check failed");
        }
        int i11 = this.f29848v;
        int iZ1 = z1(this.f29828b, r0(i11));
        int iS = S(this.f29828b, r0(i11 + 1)) - i10;
        if (!(iS >= iZ1)) {
            j0.d("Check failed");
        }
        m1(iS, i10, i11);
        int i12 = this.f29835i;
        if (i12 >= iZ1) {
            this.f29835i = i12 - i10;
        }
    }

    public final void Q0(int i10) {
        boolean z10 = true;
        if (!(this.f29840n == 0)) {
            j0.d("Cannot move a group while inserting");
        }
        if (!(i10 >= 0)) {
            j0.d("Parameter offset is out of bounds");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.f29846t;
        int i12 = this.f29848v;
        int i13 = this.f29847u;
        int iQ = i11;
        for (int i14 = i10; i14 > 0; i14--) {
            iQ += p.Q(this.f29828b, r0(iQ));
            if (!(iQ <= i13)) {
                j0.d("Parameter offset is out of bounds");
            }
        }
        int iQ2 = p.Q(this.f29828b, r0(iQ));
        int iS = S(this.f29828b, r0(this.f29846t));
        int iS2 = S(this.f29828b, r0(iQ));
        int i15 = iQ + iQ2;
        int iS3 = S(this.f29828b, r0(i15));
        int i16 = iS3 - iS2;
        F0(i16, Math.max(this.f29846t - 1, 0));
        E0(iQ2);
        int[] iArr = this.f29828b;
        int iR0 = r0(i15) * 5;
        ArraysKt.z0(iArr, iArr, r0(i11) * 5, iR0, (iQ2 * 5) + iR0);
        if (i16 > 0) {
            Object[] objArr = this.f29829c;
            int iT = T(iS2 + i16);
            System.arraycopy(objArr, iT, objArr, iS, T(iS3 + i16) - iT);
        }
        int i17 = iS2 + i16;
        int i18 = i17 - iS;
        int i19 = this.f29837k;
        int i20 = this.f29838l;
        int length = this.f29829c.length;
        int i21 = this.f29839m;
        int i22 = i11 + iQ2;
        int i23 = i11;
        while (i23 < i22) {
            boolean z11 = z10;
            int iR02 = r0(i23);
            int i24 = i23;
            int i25 = i18;
            W1(iArr, iR02, U(S(iArr, iR02) - i18, i21 < iR02 ? 0 : i19, i20, length));
            i23 = i24 + 1;
            z10 = z11;
            i18 = i25;
        }
        N0(i15, i11, iQ2);
        if (l1(i15, iQ2)) {
            j0.d("Unexpectedly removed anchors");
        }
        a0(i12, this.f29847u, i11);
        if (i16 > 0) {
            m1(i17, i16, i15 - 1);
        }
    }

    @qd.m
    public final e Q1(int i10) {
        if (i10 < 0 || i10 >= m0()) {
            return null;
        }
        return p.L(this.f29830d, i10, m0());
    }

    @qd.m
    public final Object R1(@qd.m Object obj) {
        if (this.f29840n <= 0 || this.f29835i == this.f29837k) {
            return e1(obj);
        }
        a2<n2<Object>> a2Var = this.f29845s;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i10 = 1;
        int i11 = 0;
        if (a2Var == null) {
            a2Var = new a2<>(i11, i10, defaultConstructorMarker);
        }
        this.f29845s = a2Var;
        int i12 = this.f29848v;
        n2<Object> n2VarN = a2Var.n(i12);
        if (n2VarN == null) {
            n2VarN = new n2<>(0, 1, null);
            a2Var.j0(i12, n2VarN);
        }
        n2VarN.a0(obj);
        return h0.f30440a.a();
    }

    @qd.l
    public final List<e> S0(int i10, @qd.l n nVar, int i11) {
        if (!(this.f29840n <= 0 && u0(this.f29846t + i10) == 1)) {
            j0.d("Check failed");
        }
        int i12 = this.f29846t;
        int i13 = this.f29835i;
        int i14 = this.f29836j;
        B(i10);
        H1();
        I();
        q qVarE0 = nVar.E0();
        try {
            List<e> listC = a.c(f29825y, qVarE0, i11, this, false, true, false, 32, null);
            qVarE0.N(true);
            X();
            W();
            this.f29846t = i12;
            this.f29835i = i13;
            this.f29836j = i14;
            return listC;
        } catch (Throwable th) {
            qVarE0.N(false);
            throw th;
        }
    }

    public final void T1(@qd.m Object obj) {
        int iR0 = r0(this.f29846t);
        if (!((this.f29828b[(iR0 * 5) + 1] & 268435456) != 0)) {
            j0.d("Updating the data of a group that was not created with a data slot");
        }
        this.f29829c[T(G(this.f29828b, iR0))] = obj;
    }

    @qd.l
    public final List<e> U0(@qd.l e eVar, int i10, @qd.l q qVar) {
        if (!(qVar.f29840n > 0)) {
            j0.d("Check failed");
        }
        if (!(this.f29840n == 0)) {
            j0.d("Check failed");
        }
        if (!eVar.a()) {
            j0.d("Check failed");
        }
        int iE = E(eVar) + i10;
        int i11 = this.f29846t;
        if (!(i11 <= iE && iE < this.f29847u)) {
            j0.d("Check failed");
        }
        int iB1 = b1(this.f29828b, iE);
        int iU0 = u0(iE);
        int iX0 = I0(iE) ? 1 : X0(iE);
        List<e> listC = a.c(f29825y, this, iE, qVar, false, false, false, 32, null);
        U1(iB1);
        boolean z10 = iX0 > 0;
        while (iB1 >= i11) {
            int iR0 = r0(iB1);
            int[] iArr = this.f29828b;
            p.t0(iArr, iR0, p.Q(iArr, iR0) - iU0);
            if (z10) {
                int[] iArr2 = this.f29828b;
                int i12 = iArr2[(iR0 * 5) + 1];
                if ((1073741824 & i12) != 0) {
                    z10 = false;
                } else {
                    p.v0(iArr2, iR0, (i12 & 67108863) - iX0);
                }
            }
            iB1 = b1(this.f29828b, iB1);
        }
        if (z10) {
            if (!(this.f29841o >= iX0)) {
                j0.d("Check failed");
            }
            this.f29841o -= iX0;
        }
        return listC;
    }

    @qd.m
    public final Object V0(int i10) {
        int iR0 = r0(i10);
        int[] iArr = this.f29828b;
        if ((iArr[(iR0 * 5) + 1] & 1073741824) != 0) {
            return this.f29829c[T(S(iArr, iR0))];
        }
        return null;
    }

    public final int W() {
        n2<Object> n2VarN;
        boolean z10 = this.f29840n > 0;
        int i10 = this.f29846t;
        int i11 = this.f29847u;
        int i12 = this.f29848v;
        int iR0 = r0(i12);
        int i13 = this.f29841o;
        int i14 = i10 - i12;
        int i15 = (iR0 * 5) + 1;
        boolean z11 = (this.f29828b[i15] & 1073741824) != 0;
        if (z10) {
            a2<n2<Object>> a2Var = this.f29845s;
            if (a2Var != null && (n2VarN = a2Var.n(i12)) != null) {
                Object[] objArr = n2VarN.f6297a;
                int i16 = n2VarN.f6298b;
                for (int i17 = 0; i17 < i16; i17++) {
                    e1(objArr[i17]);
                }
                a2Var.e0(i12);
            }
            p.t0(this.f29828b, iR0, i14);
            p.v0(this.f29828b, iR0, i13);
            this.f29841o = this.f29844r.j() + (z11 ? 1 : i13);
            int iB1 = b1(this.f29828b, i12);
            this.f29848v = iB1;
            int iM0 = iB1 < 0 ? m0() : r0(iB1 + 1);
            int iS = iM0 >= 0 ? S(this.f29828b, iM0) : 0;
            this.f29835i = iS;
            this.f29836j = iS;
            return i13;
        }
        if (!(i10 == i11)) {
            j0.d("Expected to be at the end of a group");
        }
        int iQ = p.Q(this.f29828b, iR0);
        int[] iArr = this.f29828b;
        int i18 = iArr[i15] & 67108863;
        p.t0(iArr, iR0, i14);
        p.v0(this.f29828b, iR0, i13);
        int iJ = this.f29842p.j();
        o1();
        this.f29848v = iJ;
        int iB12 = b1(this.f29828b, i12);
        int iJ2 = this.f29844r.j();
        this.f29841o = iJ2;
        if (iB12 == iJ) {
            this.f29841o = iJ2 + (z11 ? 0 : i13 - i18);
            return i13;
        }
        int i19 = i14 - iQ;
        int i20 = z11 ? 0 : i13 - i18;
        if (i19 != 0 || i20 != 0) {
            while (iB12 != 0 && iB12 != iJ && (i20 != 0 || i19 != 0)) {
                int iR02 = r0(iB12);
                if (i19 != 0) {
                    p.t0(this.f29828b, iR02, p.Q(this.f29828b, iR02) + i19);
                }
                if (i20 != 0) {
                    int[] iArr2 = this.f29828b;
                    p.v0(iArr2, iR02, (iArr2[(iR02 * 5) + 1] & 67108863) + i20);
                }
                int[] iArr3 = this.f29828b;
                if ((iArr3[(iR02 * 5) + 1] & 1073741824) != 0) {
                    i20 = 0;
                }
                iB12 = b1(iArr3, iB12);
            }
        }
        this.f29841o += i20;
        return i13;
    }

    @qd.m
    public final Object W0(@qd.l e eVar) {
        eVar.getClass();
        return V0(E(eVar));
    }

    public final void X() {
        if (!(this.f29840n > 0)) {
            z5.e("Unbalanced begin/end insert");
        }
        int i10 = this.f29840n - 1;
        this.f29840n = i10;
        if (i10 == 0) {
            if (!(this.f29844r.f29555b == this.f29842p.f29555b)) {
                j0.d("startGroup/endGroup mismatch while inserting");
            }
            o1();
        }
    }

    public final int X0(int i10) {
        return this.f29828b[(r0(i10) * 5) + 1] & 67108863;
    }

    public final void X1(@qd.l e eVar, @qd.m Object obj) {
        eVar.getClass();
        Z1(E(eVar), obj);
    }

    public final void Y(int i10) {
        boolean z10 = false;
        if (!(this.f29840n <= 0)) {
            j0.d("Cannot call ensureStarted() while inserting");
        }
        int i11 = this.f29848v;
        if (i11 != i10) {
            if (i10 >= i11 && i10 < this.f29847u) {
                z10 = true;
            }
            if (!z10) {
                j0.d("Started group at " + i10 + " must be a subgroup of the group at " + i11);
            }
            int i12 = this.f29846t;
            int i13 = this.f29835i;
            int i14 = this.f29836j;
            this.f29846t = i10;
            H1();
            this.f29846t = i12;
            this.f29835i = i13;
            this.f29836j = i14;
        }
    }

    public final void Y1(@qd.m Object obj) {
        Z1(this.f29846t, obj);
    }

    public final void Z(@qd.l e eVar) {
        eVar.getClass();
        Y(E(eVar));
    }

    public final int Z0(int i10) {
        return b1(this.f29828b, i10);
    }

    public final int a1(@qd.l e eVar) {
        if (eVar.a()) {
            return b1(this.f29828b, E(eVar));
        }
        return -1;
    }

    public final void a2(@qd.m Object obj) {
        Z1(this.f29848v, obj);
    }

    public final void b0(int i10, @qd.l Function2<? super Integer, Object, Unit> function2) {
        int[] iArr = this.f29828b;
        int i11 = this.f29846t;
        int iS = S(iArr, r0(u0(i11) + i11));
        for (int iS2 = S(this.f29828b, r0(i10)); iS2 < iS; iS2++) {
            function2.invoke(Integer.valueOf(iS2), this.f29829c[T(iS2)]);
        }
    }

    public final void b2() {
        this.f29831e = this.f29827a.w0();
        this.f29832f = this.f29827a.r0();
    }

    public final void c0(int i10, @qd.l Function2<? super Integer, Object, Unit> function2) {
        int i11;
        int i12;
        int iC;
        Function2<? super Integer, Object, Unit> function22 = function2;
        int iB1 = b1(this.f29828b, i10);
        int iM0 = m0();
        int iU0 = u0(i10) + i10;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i13 = i10;
        b2 b2VarK = null;
        y1 y1Var = null;
        while (i13 < iU0) {
            int iR = R(i13);
            int i14 = i13 + 1;
            int iR2 = R(i14);
            while (true) {
                i11 = 0;
                if (iR >= iR2) {
                    break;
                }
                Object obj = this.f29829c[T(iR)];
                if (!(obj instanceof g7) || (iC = p2.r((g7) obj).c()) < 0) {
                    function22.invoke(Integer.valueOf(iR), obj);
                } else {
                    int iK = K(i13, iC);
                    if (b2VarK == null) {
                        b2VarK = t0.k();
                    }
                    if (y1Var == null) {
                        y1Var = new y1(0, 1, defaultConstructorMarker);
                    }
                    b2VarK.G(iK);
                    y1Var.b0(iK);
                    y1Var.b0(iR);
                }
                iR++;
            }
            int iB12 = i14 < iM0 ? b1(this.f29828b, i14) : -1;
            if (iB12 != i13) {
                while (true) {
                    if (y1Var == null || b2VarK == null || !b2VarK.X(i13)) {
                        i12 = iM0;
                    } else {
                        int i15 = y1Var.f6066b;
                        int i16 = i15 / 2;
                        int i17 = i11;
                        int i18 = i17;
                        while (i18 < i16) {
                            int i19 = i18 * 2;
                            int i20 = iM0;
                            int iW = y1Var.w(i19);
                            if (iW == i13) {
                                int iW2 = y1Var.w(i19 + 1);
                                function22.invoke(Integer.valueOf(iW2), this.f29829c[T(iW2)]);
                            } else if (i19 != i17) {
                                int i21 = i17 + 1;
                                y1Var.w0(i17, iW);
                                i17 += 2;
                                y1Var.w0(i21, y1Var.w(i19 + 1));
                            } else {
                                i17 += 2;
                            }
                            i18++;
                            function22 = function2;
                            iM0 = i20;
                        }
                        i12 = iM0;
                        if (i17 != i15) {
                            y1Var.t0(i17, i15);
                        }
                    }
                    if (i13 == i10 || iB1 == iB12) {
                        break;
                    }
                    i13 = iB1;
                    iM0 = i12;
                    i11 = 0;
                    iB1 = b1(this.f29828b, iB1);
                    function22 = function2;
                }
            } else {
                i12 = iM0;
            }
            function22 = function2;
            iB1 = iB12;
            i13 = i14;
            iM0 = i12;
            defaultConstructorMarker = null;
        }
    }

    public final void c2() {
        int i10 = this.f29839m;
        int length = this.f29829c.length - this.f29838l;
        int iM0 = m0();
        int i11 = 0;
        int i12 = 0;
        boolean z10 = false;
        while (i11 < iM0) {
            int iR0 = r0(i11);
            int[] iArr = this.f29828b;
            int i13 = iArr[(iR0 * 5) + 4];
            int iS = S(iArr, iR0);
            if (!(iS >= i12)) {
                StringBuilder sbA = i1.a("Data index out of order at ", i11, ", previous = ", i12, ", current = ");
                sbA.append(iS);
                z5.e(sbA.toString());
            }
            if (!(iS <= length)) {
                z5.e("Data index, " + iS + ", out of bound at " + i11);
            }
            if (i13 < 0 && !z10) {
                if (!(i10 == i11)) {
                    z5.e("Expected the slot gap owner to be " + i10 + " found gap at " + i11);
                }
                z10 = true;
            }
            i11++;
            i12 = iS;
        }
    }

    public final void d0(int i10, int i11, @qd.l Function2<? super Integer, Object, Unit> function2) {
        int iD1 = D1(i10);
        int iC1 = C1(i10);
        for (int iMax = Math.max(iD1, iC1 - i11); iMax < iC1; iMax++) {
            function2.invoke(Integer.valueOf(iMax), this.f29829c[T(iMax)]);
        }
    }

    public final void d2() {
        int i10 = this.f29833g;
        int i11 = this.f29834h;
        int iE0 = e0();
        int i12 = 0;
        while (true) {
            if (i12 >= i10) {
                break;
            }
            if (!(this.f29828b[(i12 * 5) + 2] > -2)) {
                z5.e("Expected a start relative anchor at " + i12);
            }
            i12++;
        }
        for (int i13 = i11 + i10; i13 < iE0; i13++) {
            int i14 = this.f29828b[(i13 * 5) + 2];
            if (c1(i14) < i10) {
                if (!(i14 > -2)) {
                    z5.e("Expected a start relative anchor at " + i13);
                }
            } else if (!(i14 <= -2)) {
                z5.e("Expected an end relative anchor at " + i13);
            }
        }
    }

    public final boolean f0() {
        return this.f29849w;
    }

    public final boolean g0() {
        return this.f29832f != null;
    }

    public final void g1(@qd.l String str) {
        if (this.f29840n > 0) {
            x0(this.f29848v, str);
        }
    }

    public final boolean h0() {
        return this.f29831e != null;
    }

    public final void h1() {
        g gVarX0;
        if (this.f29840n <= 0 || (gVarX0 = x0(this.f29848v, null)) == null) {
            return;
        }
        gVarX0.i(v0(this.f29848v));
    }

    public final int i0() {
        return this.f29846t;
    }

    public final void i1(int i10, @qd.l String str) {
        if (this.f29840n > 0) {
            a2<b2> a2Var = this.f29832f;
            if (a2Var != null) {
                p.x(a2Var, i10, s0(this.f29848v));
            }
            g gVarX0 = x0(this.f29848v, null);
            if (gVarX0 != null) {
                gVarX0.s(i10, str, v0(this.f29848v));
            }
        }
    }

    public final int j0() {
        return this.f29847u;
    }

    public final boolean k1() {
        e eVarQ1;
        if (!(this.f29840n == 0)) {
            j0.d("Cannot remove group while inserting");
        }
        int i10 = this.f29846t;
        int i11 = this.f29835i;
        int iS = S(this.f29828b, r0(i10));
        int iV1 = v1();
        g gVarE1 = E1(this.f29848v);
        if (gVarE1 != null && (eVarQ1 = Q1(i10)) != null) {
            gVarE1.l(eVarQ1);
        }
        y1 y1Var = this.f29850x;
        if (y1Var != null) {
            while (y1Var.f6066b != 0 && y1Var.m() >= i10) {
                j.k(y1Var);
            }
        }
        boolean zL1 = l1(i10, this.f29846t - i10);
        m1(iS, this.f29835i - iS, i10 - 1);
        this.f29846t = i10;
        this.f29835i = i11;
        this.f29841o -= iV1;
        return zL1;
    }

    public final int l0() {
        return this.f29848v;
    }

    public final int m0() {
        return e0() - this.f29834h;
    }

    public final int n0() {
        return this.f29829c.length - this.f29838l;
    }

    public final void n1() {
        if (!(this.f29840n == 0)) {
            j0.d("Cannot reset when inserting");
        }
        f1();
        this.f29846t = 0;
        this.f29847u = e0() - this.f29834h;
        this.f29835i = 0;
        this.f29836j = 0;
        this.f29841o = 0;
    }

    @qd.l
    public final n o0() {
        return this.f29827a;
    }

    @qd.m
    public final Object q0(int i10) {
        int iR0 = r0(i10);
        int[] iArr = this.f29828b;
        return (iArr[(iR0 * 5) + 1] & 268435456) != 0 ? this.f29829c[G(iArr, iR0)] : h0.f30440a.a();
    }

    public final void q1(@qd.l e eVar) {
        eVar.getClass();
        B(E(eVar) - this.f29846t);
    }

    @qd.m
    public final Object r1(int i10, int i11, @qd.m Object obj) {
        int iT = T(A1(i10, i11));
        Object[] objArr = this.f29829c;
        Object obj2 = objArr[iT];
        objArr[iT] = obj;
        return obj2;
    }

    public final int s0(int i10) {
        return this.f29828b[r0(i10) * 5];
    }

    @qd.m
    public final Object s1(int i10, @qd.m Object obj) {
        return r1(this.f29846t, i10, obj);
    }

    @qd.m
    public final Object t0(int i10) {
        int iR0 = r0(i10);
        int[] iArr = this.f29828b;
        if ((iArr[(iR0 * 5) + 1] & 536870912) != 0) {
            return this.f29829c[p.g0(iArr, iR0)];
        }
        return null;
    }

    public final void t1(@qd.m Object obj) {
        if (!(this.f29835i <= this.f29836j)) {
            j0.d("Writing to an invalid slot");
        }
        this.f29829c[T(this.f29835i - 1)] = obj;
    }

    @qd.l
    public String toString() {
        return "SlotWriter(current = " + this.f29846t + " end=" + this.f29847u + " size = " + m0() + " gap=" + this.f29833g + org.objectweb.asm.signature.b.f117578c + (this.f29833g + this.f29834h) + ')';
    }

    public final int u0(int i10) {
        return p.Q(this.f29828b, r0(i10));
    }

    @qd.m
    public final Object u1() {
        if (this.f29840n > 0) {
            F0(1, this.f29848v);
        }
        Object[] objArr = this.f29829c;
        int i10 = this.f29835i;
        this.f29835i = i10 + 1;
        return objArr[T(i10)];
    }

    public final int v0(int i10) {
        n2<Object> n2VarN;
        int iD1 = this.f29835i - D1(i10);
        a2<n2<Object>> a2Var = this.f29845s;
        return iD1 + ((a2Var == null || (n2VarN = a2Var.n(i10)) == null) ? 0 : n2VarN.f6298b);
    }

    public final int v1() {
        int iR0 = r0(this.f29846t);
        int iQ = p.Q(this.f29828b, iR0) + this.f29846t;
        this.f29846t = iQ;
        this.f29835i = S(this.f29828b, r0(iQ));
        int i10 = this.f29828b[(iR0 * 5) + 1];
        if ((1073741824 & i10) != 0) {
            return 1;
        }
        return i10 & 67108863;
    }

    @qd.l
    public final Iterator<Object> w0() {
        int iS = S(this.f29828b, r0(this.f29846t));
        int[] iArr = this.f29828b;
        int i10 = this.f29846t;
        return new b(iS, S(iArr, r0(u0(i10) + i10)), this);
    }

    public final void w1() {
        int i10 = this.f29847u;
        this.f29846t = i10;
        this.f29835i = S(this.f29828b, r0(i10));
    }

    @qd.m
    public final Object x1(int i10, int i11) {
        int iZ1 = z1(this.f29828b, r0(i10));
        int iS = S(this.f29828b, r0(i10 + 1));
        int i12 = i11 + iZ1;
        if (iZ1 > i12 || i12 >= iS) {
            return h0.f30440a.a();
        }
        return this.f29829c[T(i12)];
    }

    public final boolean y0(int i10) {
        return (this.f29828b[(r0(i10) * 5) + 1] & 536870912) != 0;
    }

    @qd.m
    public final Object y1(@qd.l e eVar, int i10) {
        return x1(E(eVar), i10);
    }

    public final boolean z0(@qd.l e eVar, @qd.l e eVar2) {
        int iE = E(eVar);
        int iQ = p.Q(this.f29828b, iE) + iE;
        int iB = eVar2.b();
        return iE <= iB && iB < iQ;
    }
}