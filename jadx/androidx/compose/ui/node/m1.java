package androidx.compose.ui.node;

import androidx.collection.k3;
import androidx.collection.y2;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.a4;
import androidx.compose.ui.graphics.e5;
import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.v3;
import androidx.compose.ui.graphics.w3;
import androidx.compose.ui.graphics.w4;
import androidx.compose.ui.input.pointer.t0;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NodeCoordinator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000°\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0013\b!\u0018\u0000 à\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004á\u0002â\u0002B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\t2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\u00182\b\b\u0002\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&J=\u00100\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\tH\u0002¢\u0006\u0004\b0\u00101JM\u00104\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u00105JE\u00106\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u00107JE\u00108\u001a\u00020\u0018*\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0014H\u0002¢\u0006\u0004\b8\u00107J%\u00109\u001a\u00020\t*\u0004\u0018\u00010\u000b2\u0006\u0010*\u001a\u00020)2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b9\u0010:J\u0013\u0010;\u001a\u00020\u0000*\u00020\u0003H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00002\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010B\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00002\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bB\u0010AJ'\u0010E\u001a\u00020)2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010C\u001a\u00020)2\u0006\u0010D\u001a\u00020\tH\u0002¢\u0006\u0004\bE\u0010FJ'\u0010J\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00002\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\tH\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u00020\u00182\u0006\u0010L\u001a\u00020G2\u0006\u0010I\u001a\u00020\tH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bO\u0010PJ4\u0010T\u001a\u00020\u00182\u0006\u0010R\u001a\u00020Q2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00180\u0016H\u0086\b¢\u0006\u0004\bT\u0010UJ:\u0010W\u001a\u00020\u0018\"\u0006\b\u0000\u0010V\u0018\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00180\u0016H\u0086\b¢\u0006\u0004\bW\u0010XJ\u001b\u0010Y\u001a\u0004\u0018\u00010\u000b2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\t¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0018H\u0010¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u0018H&¢\u0006\u0004\b_\u0010^J\u001f\u0010b\u001a\u00020\u00182\u0006\u0010`\u001a\u00020Q2\u0006\u0010a\u001a\u00020QH\u0014¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\u0018H\u0000¢\u0006\u0004\bd\u0010^J(\u0010i\u001a\u00020h2\u0006\u0010f\u001a\u00020e2\u000e\b\u0004\u0010S\u001a\b\u0012\u0004\u0012\u00020h0gH\u0084\b¢\u0006\u0004\bi\u0010jJ\r\u0010k\u001a\u00020\u0018¢\u0006\u0004\bk\u0010^J\r\u0010l\u001a\u00020\u0018¢\u0006\u0004\bl\u0010^J:\u0010m\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u0019H\u0014¢\u0006\u0004\bm\u0010nJ'\u0010p\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u001bH\u0014¢\u0006\u0004\bp\u0010qJ\r\u0010r\u001a\u00020\u0018¢\u0006\u0004\br\u0010^JB\u0010s\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\b\u0010o\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bs\u0010\u001eJ\u001f\u0010t\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bt\u0010#J!\u0010u\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\bu\u0010#J\r\u0010v\u001a\u00020\u0018¢\u0006\u0004\bv\u0010^J2\u0010x\u001a\u00020\u00182\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\b\b\u0002\u0010w\u001a\u00020\t¢\u0006\u0004\bx\u0010yJ5\u0010z\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\t¢\u0006\u0004\bz\u0010{J7\u0010|\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b|\u0010{J\r\u0010~\u001a\u00020}¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0081\u0001\u001a\u00020)2\u0007\u0010\u0080\u0001\u001a\u00020)H\u0016¢\u0006\u0005\b\u0081\u0001\u0010PJ\u001a\u0010\u0083\u0001\u001a\u00020)2\u0007\u0010\u0082\u0001\u001a\u00020)H\u0016¢\u0006\u0005\b\u0083\u0001\u0010PJ\u001a\u0010\u0085\u0001\u001a\u00020)2\u0007\u0010\u0084\u0001\u001a\u00020)H\u0016¢\u0006\u0005\b\u0085\u0001\u0010PJ\u001a\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0082\u0001\u001a\u00020)H\u0016¢\u0006\u0005\b\u0086\u0001\u0010PJ$\u0010\u0089\u0001\u001a\u00020)2\u0007\u0010\u0087\u0001\u001a\u00020\u00032\u0007\u0010\u0088\u0001\u001a\u00020)H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J,\u0010\u008b\u0001\u001a\u00020)2\u0007\u0010\u0087\u0001\u001a\u00020\u00032\u0007\u0010\u0088\u0001\u001a\u00020)2\u0006\u0010D\u001a\u00020\tH\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J#\u0010\u008d\u0001\u001a\u00020\u00182\u0007\u0010\u0087\u0001\u001a\u00020\u00032\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001a\u0010\u008f\u0001\u001a\u00020\u00182\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J#\u0010\u0091\u0001\u001a\u00020}2\u0007\u0010\u0087\u0001\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001a\u0010\u0093\u0001\u001a\u00020)2\u0007\u0010\u0082\u0001\u001a\u00020)H\u0016¢\u0006\u0005\b\u0093\u0001\u0010PJ/\u0010\u0094\u0001\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00180\u0016H\u0084\b¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J$\u0010\u0096\u0001\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)2\b\b\u0002\u0010D\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J$\u0010\u0098\u0001\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020)2\b\b\u0002\u0010D\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0097\u0001J$\u0010\u009b\u0001\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0004¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u000f\u0010\u009d\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u009d\u0001\u0010^J\u000f\u0010\u009e\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u009e\u0001\u0010^J-\u0010 \u0001\u001a\u00020\u00182\u0006\u0010L\u001a\u00020G2\u0006\u0010I\u001a\u00020\t2\t\b\u0002\u0010\u009f\u0001\u001a\u00020\tH\u0000¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001a\u0010¢\u0001\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0004¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u001a\u0010¤\u0001\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H\u0004¢\u0006\u0006\b¤\u0001\u0010£\u0001J\u0011\u0010¥\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0005\b¥\u0001\u0010^J\u0011\u0010¦\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0005\b¦\u0001\u0010^J\u001b\u0010¨\u0001\u001a\u00020\u00002\u0007\u0010§\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u000f\u0010ª\u0001\u001a\u00020\t¢\u0006\u0005\bª\u0001\u0010\\J\u001c\u0010\u00ad\u0001\u001a\u00030«\u00012\b\u0010¬\u0001\u001a\u00030«\u0001H\u0004¢\u0006\u0005\b\u00ad\u0001\u0010PJ%\u0010¯\u0001\u001a\u00020)2\u0007\u0010®\u0001\u001a\u00020G2\b\u0010¬\u0001\u001a\u00030«\u0001H\u0004¢\u0006\u0006\b¯\u0001\u0010°\u0001J$\u0010±\u0001\u001a\u00020\u00142\u0006\u0010*\u001a\u00020)2\b\u0010¬\u0001\u001a\u00030«\u0001H\u0004¢\u0006\u0006\b±\u0001\u0010²\u0001R\u001e\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001R'\u0010»\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0005\b¹\u0001\u0010\\\"\u0005\bº\u0001\u0010&R'\u0010¿\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b¼\u0001\u0010¸\u0001\u001a\u0005\b½\u0001\u0010\\\"\u0005\b¾\u0001\u0010&R+\u0010Æ\u0001\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R+\u0010Ê\u0001\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÇ\u0001\u0010Á\u0001\u001a\u0006\bÈ\u0001\u0010Ã\u0001\"\u0006\bÉ\u0001\u0010Å\u0001R\u0019\u0010Ì\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010¸\u0001R\u0019\u0010Î\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010¸\u0001RO\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00192\u001a\u0010Ï\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\u0002\b\u00198\u0004@BX\u0084\u000e¢\u0006\u0010\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001R\u001a\u0010×\u0001\u001a\u00030Ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u001a\u0010Û\u0001\u001a\u00030Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u0019\u0010Þ\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u001c\u0010â\u0001\u001a\u0005\u0018\u00010ß\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R#\u0010ç\u0001\u001a\f\u0012\u0005\u0012\u00030ä\u0001\u0018\u00010ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R1\u0010\u0013\u001a\u00020\u00122\u0007\u0010Ï\u0001\u001a\u00020\u00128\u0016@TX\u0096\u000e¢\u0006\u0018\n\u0006\bÝ\u0001\u0010è\u0001\u001a\u0006\bé\u0001\u0010ê\u0001\"\u0006\bë\u0001\u0010ì\u0001R1\u0010\u0015\u001a\u00020\u00142\u0007\u0010Ï\u0001\u001a\u00020\u00148\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010Ý\u0001\u001a\u0006\bí\u0001\u0010î\u0001\"\u0006\bï\u0001\u0010ð\u0001R\u001b\u0010ó\u0001\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u001c\u0010÷\u0001\u001a\u0005\u0018\u00010ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R*\u0010ÿ\u0001\u001a\u00030ø\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bù\u0001\u0010ú\u0001\u001a\u0006\bû\u0001\u0010ü\u0001\"\u0006\bý\u0001\u0010þ\u0001R'\u0010\u0083\u0002\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u0080\u0002\u0010¸\u0001\u001a\u0005\b\u0081\u0002\u0010\\\"\u0005\b\u0082\u0002\u0010&R'\u0010\u0087\u0002\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u0084\u0002\u0010¸\u0001\u001a\u0005\b\u0085\u0002\u0010\\\"\u0005\b\u0086\u0002\u0010&R\u001b\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0089\u0002R\u001b\u0010\u008d\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R0\u0010\u0090\u0002\u001a\u0019\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u008e\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010\u008f\u0002R\u001d\u0010\u0093\u0002\u001a\b\u0012\u0004\u0012\u00020\u00180g8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u0092\u0002R)\u0010\u0096\u0002\u001a\u00020\t2\u0007\u0010Ï\u0001\u001a\u00020\t8\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0006\b\u0094\u0002\u0010¸\u0001\u001a\u0005\b\u0095\u0002\u0010\\R/\u0010o\u001a\u0005\u0018\u00010\u0097\u00022\n\u0010Ï\u0001\u001a\u0005\u0018\u00010\u0097\u00028\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0098\u0002\u0010\u0099\u0002\u001a\u0006\b\u009a\u0002\u0010\u009b\u0002R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u0089\u0002R\u0018\u0010 \u0002\u001a\u00030\u009d\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009e\u0002\u0010\u009f\u0002R,\u0010£\u0002\u001a\u0017\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00180\u008e\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b¡\u0002\u0010¢\u0002R\u0017\u0010¦\u0002\u001a\u00020\u000b8&X¦\u0004¢\u0006\b\u001a\u0006\b¤\u0002\u0010¥\u0002R\u0018\u0010©\u0002\u001a\u00030Ø\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b§\u0002\u0010¨\u0002R\u0017\u0010«\u0002\u001a\u00020\u00148VX\u0096\u0004¢\u0006\b\u001a\u0006\bª\u0002\u0010î\u0001R\u0017\u0010\u00ad\u0002\u001a\u00020\u00148VX\u0096\u0004¢\u0006\b\u001a\u0006\b¬\u0002\u0010î\u0001R\u0019\u0010°\u0002\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b®\u0002\u0010¯\u0002R\u0017\u0010²\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0088\u0002\u0010±\u0002R\u0016\u0010´\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b³\u0002\u0010\\R\u0015\u0010·\u0002\u001a\u00030µ\u00028F¢\u0006\b\u001a\u0006\b¶\u0002\u0010ê\u0001R\u0018\u0010»\u0002\u001a\u00030¸\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b¹\u0002\u0010º\u0002R\u0019\u0010½\u0002\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¼\u0002\u0010¯\u0002R\u0016\u0010¿\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¾\u0002\u0010\\R\u0016\u0010À\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÐ\u0001\u0010\\R,\u0010Å\u0002\u001a\u00030ß\u00012\b\u0010Ï\u0001\u001a\u00030ß\u00018P@PX\u0090\u000e¢\u0006\u0010\u001a\u0006\bÁ\u0002\u0010Â\u0002\"\u0006\bÃ\u0002\u0010Ä\u0002R0\u0010Ë\u0002\u001a\u0005\u0018\u00010Æ\u00022\n\u0010Ï\u0001\u001a\u0005\u0018\u00010Æ\u00028&@dX¦\u000e¢\u0006\u0010\u001a\u0006\bÇ\u0002\u0010È\u0002\"\u0006\bÉ\u0002\u0010Ê\u0002R\u001f\u0010Ï\u0002\u001a\n\u0012\u0005\u0012\u00030ä\u00010Ì\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÍ\u0002\u0010Î\u0002R\u001a\u0010Ó\u0002\u001a\u0005\u0018\u00010Ð\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÑ\u0002\u0010Ò\u0002R\u0016\u0010Õ\u0002\u001a\u0004\u0018\u00010\u00038F¢\u0006\b\u001a\u0006\bÔ\u0002\u0010±\u0002R\u0016\u0010×\u0002\u001a\u0004\u0018\u00010\u00038F¢\u0006\b\u001a\u0006\bÖ\u0002\u0010±\u0002R\u0017\u0010Ú\u0002\u001a\u00020G8DX\u0084\u0004¢\u0006\b\u001a\u0006\bØ\u0002\u0010Ù\u0002R\u0017\u0010Ü\u0002\u001a\u00020e8@X\u0080\u0004¢\u0006\b\u001a\u0006\bÛ\u0002\u0010ê\u0001R\u0016\u0010Þ\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÝ\u0002\u0010\\R\u0015\u0010¬\u0001\u001a\u00030«\u00018F¢\u0006\b\u001a\u0006\bß\u0002\u0010ê\u0001¨\u0006ã\u0002"}, d2 = {"Landroidx/compose/ui/node/m1;", "Landroidx/compose/ui/node/u0;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/layout/j0;", "Landroidx/compose/ui/node/a2;", "Landroidx/compose/ui/node/l0;", "layoutNode", "<init>", "(Landroidx/compose/ui/node/l0;)V", "", "includeTail", "Landroidx/compose/ui/g0$d;", "K6", "(Z)Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/o1;", "type", "F6", "(I)Z", "Landroidx/compose/ui/unit/r;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/j3;", "", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Landroidx/compose/ui/graphics/layer/c;", "explicitLayer", "q8", "(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/c;)V", "Landroidx/compose/ui/graphics/z1;", "canvas", "graphicsLayer", "b5", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V", "invokeOnLayoutChange", "S9", "(Z)V", "Landroidx/compose/ui/node/m1$f;", "hitTestSource", "Lo0/g;", "pointerPosition", "Landroidx/compose/ui/node/w;", "hitTestResult", "Landroidx/compose/ui/input/pointer/t0;", "pointerType", "isInLayer", "P6", "(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V", "distanceFromEdge", "isHitInMinimumTouchTargetBetter", "c8", "(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZFZ)V", "X6", "(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZF)V", "m9", "h7", "(Landroidx/compose/ui/g0$d;JI)Z", "q9", "(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/node/m1;", "ancestor", "Landroidx/compose/ui/graphics/v3;", "matrix", "G9", "(Landroidx/compose/ui/node/m1;[F)V", "x9", "offset", "includeMotionFrameOfReference", "F4", "(Landroidx/compose/ui/node/m1;JZ)J", "Lo0/e;", "rect", "clipBounds", "E4", "(Landroidx/compose/ui/node/m1;Lo0/e;Z)V", "bounds", "l5", "(Lo0/e;Z)V", "n7", "(J)J", "", "mask", "block", "W9", "(IZLkotlin/jvm/functions/Function1;)V", "T", "X9", "(ILkotlin/jvm/functions/Function1;)V", "I6", "(I)Landroidx/compose/ui/g0$d;", "m7", "()Z", "C3", "()V", "c5", "width", "height", "J7", "(II)V", "p7", "Landroidx/compose/ui/unit/c;", "constraints", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/t2;", "n8", "(JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/layout/t2;", "Q7", "Y7", "C1", "(JFLkotlin/jvm/functions/Function1;)V", "layer", "B1", "(JFLandroidx/compose/ui/graphics/layer/c;)V", "y8", "t8", "N4", "j8", "U7", "forceUpdateLayerParameters", "J9", "(Lkotlin/jvm/functions/Function1;Z)V", "c7", "(Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V", "e7", "Lo0/j;", "u9", "()Lo0/j;", "relativeToScreen", "o", "relativeToLocal", "G", "relativeToWindow", "C0", "b0", "sourceCoordinates", "relativeToSource", "w0", "(Landroidx/compose/ui/layout/j0;J)J", "S", "(Landroidx/compose/ui/layout/j0;JZ)J", "E0", "(Landroidx/compose/ui/layout/j0;[F)V", "Q0", "([F)V", "c0", "(Landroidx/compose/ui/layout/j0;Z)Lo0/j;", "j0", "ca", "(Landroidx/compose/ui/graphics/z1;Lkotlin/jvm/functions/Function1;)V", "s9", "(JZ)J", "h5", "Landroidx/compose/ui/graphics/a4;", "paint", "Z4", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/a4;)V", "u7", "X7", "clipToMinimumTouchTargetSize", "v8", "(Lo0/e;ZZ)V", "da", "(J)Z", "k7", "f7", "t7", "other", "g5", "(Landroidx/compose/ui/node/m1;)Landroidx/compose/ui/node/m1;", "j9", "Lo0/n;", "minimumTouchTargetSize", "J4", "childRect", "G4", "(Lo0/e;J)J", "L4", "(JJ)F", "s", "Landroidx/compose/ui/node/l0;", "C5", "()Landroidx/compose/ui/node/l0;", "t", "Z", "s5", "G8", "forcePlaceWithLookaheadOffset", "u", "q5", "B8", "forceMeasureWithLookaheadConstraints", "v", "Landroidx/compose/ui/node/m1;", "v6", "()Landroidx/compose/ui/node/m1;", "d9", "(Landroidx/compose/ui/node/m1;)V", "wrapped", "w", "y6", "e9", "wrappedBy", "x", "released", "y", "isClipping", "value", "z", "Lkotlin/jvm/functions/Function1;", "Y5", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/unit/e;", "A", "Landroidx/compose/ui/unit/e;", "layerDensity", "Landroidx/compose/ui/unit/x;", "B", "Landroidx/compose/ui/unit/x;", "layerLayoutDirection", "C", "F", "lastLayerAlpha", "Landroidx/compose/ui/layout/g1;", "D", "Landroidx/compose/ui/layout/g1;", "_measureResult", "Landroidx/collection/m2;", "Landroidx/compose/ui/layout/a;", "E", "Landroidx/collection/m2;", "oldAlignmentLines", "J", "L2", "()J", "a9", "(J)V", "A6", "()F", "i9", "(F)V", "H", "Lo0/e;", "_rectCache", "Landroidx/compose/ui/node/e0;", "I", "Landroidx/compose/ui/node/e0;", "layerPositionalProperties", "Landroidx/compose/ui/graphics/j5;", "L", "Landroidx/compose/ui/graphics/j5;", "Q5", "()Landroidx/compose/ui/graphics/j5;", "L8", "(Landroidx/compose/ui/graphics/j5;)V", "lastShape", "M", "v5", "H8", "lastClip", "Q", "u6", "c9", "wasLayerBlockInvoked", "X", "Landroidx/compose/ui/graphics/layer/c;", "drawBlockParentLayer", "Y", "Landroidx/compose/ui/graphics/z1;", "drawBlockCanvas", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "_drawBlock", "p0", "Lkotlin/jvm/functions/Function0;", "invalidateParentLayer", "p1", "H5", "lastLayerDrawingWasSkipped", "Landroidx/compose/ui/node/y1;", "Q1", "Landroidx/compose/ui/node/y1;", "W5", "()Landroidx/compose/ui/node/y1;", "p2", "Landroidx/compose/ui/node/b2;", "n6", "()Landroidx/compose/ui/node/b2;", "snapshotObserver", "m5", "()Lkotlin/jvm/functions/Function2;", "drawBlock", "q6", "()Landroidx/compose/ui/g0$d;", "tail", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "layoutDirection", "a", "density", "s0", "fontScale", "A2", "()Landroidx/compose/ui/node/u0;", "parent", "()Landroidx/compose/ui/layout/j0;", "coordinates", "P", "introducesMotionFrameOfReference", "Landroidx/compose/ui/unit/v;", "b", "size", "Landroidx/compose/ui/node/b;", "l2", "()Landroidx/compose/ui/node/b;", "alignmentLinesOwner", "q2", "child", "y2", "hasMeasureResult", "isAttached", "z2", "()Landroidx/compose/ui/layout/g1;", "U8", "(Landroidx/compose/ui/layout/g1;)V", "measureResult", "Landroidx/compose/ui/node/v0;", "g6", "()Landroidx/compose/ui/node/v0;", "T8", "(Landroidx/compose/ui/node/v0;)V", "lookaheadDelegate", "", "a1", "()Ljava/util/Set;", "providedAlignmentLines", "", "i", "()Ljava/lang/Object;", "parentData", "h0", "parentLayoutCoordinates", "x0", "parentCoordinates", "k6", "()Lo0/e;", "rectCache", "I5", "lastMeasurementConstraints", "E3", "isValidOwnerScope", "j6", "w2", "f", "e", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n+ 2 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 3 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 4 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 10 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 13 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 14 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n+ 15 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 16 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n+ 17 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 18 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 19 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 20 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 21 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 22 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 23 MutableRect.kt\nandroidx/compose/ui/geometry/MutableRect\n*L\n1#1,1770:1\n114#1,5:1771\n119#1,4:1826\n114#1,9:1830\n125#1:1846\n114#1,5:1847\n119#1,8:1902\n125#1:1992\n114#1,5:1993\n119#1,8:2048\n125#1:2059\n114#1,5:2060\n119#1,8:2115\n125#1:2129\n114#1,5:2130\n119#1,8:2185\n573#2:1776\n586#2,12:1777\n602#2,2:1790\n604#2,8:1795\n612#2,9:1806\n621#2,8:1818\n573#2:1852\n586#2,12:1853\n602#2,2:1866\n604#2,8:1871\n612#2,9:1882\n621#2,8:1894\n573#2:1917\n586#2,6:1918\n592#2,3:1925\n589#2,9:1928\n602#2,2:1938\n604#2,8:1943\n612#2,9:1954\n621#2,8:1966\n573#2:1998\n586#2,12:1999\n602#2,2:2012\n604#2,8:2017\n612#2,9:2028\n621#2,8:2040\n573#2:2065\n586#2,12:2066\n602#2,2:2079\n604#2,8:2084\n612#2,9:2095\n621#2,8:2107\n573#2:2135\n586#2,12:2136\n602#2,2:2149\n604#2,8:2154\n612#2,9:2165\n621#2,8:2177\n573#2:2248\n586#2,6:2249\n592#2,3:2267\n589#2,9:2270\n602#2,2:2280\n604#2,8:2285\n612#2,9:2296\n621#2,8:2308\n233#2:2407\n234#2,8:2412\n246#2:2422\n220#2:2423\n221#2,6:2428\n573#2:2434\n586#2,12:2435\n602#2,2:2448\n604#2,8:2453\n612#2,9:2464\n621#2,8:2476\n228#2,3:2484\n247#3:1789\n247#3:1865\n247#3:1915\n247#3:1937\n247#3:2011\n247#3:2078\n247#3:2148\n247#3:2279\n247#3:2447\n240#4,3:1792\n243#4,3:1815\n240#4,3:1868\n243#4,3:1891\n240#4,3:1940\n243#4,3:1963\n240#4,3:2014\n243#4,3:2037\n240#4,3:2081\n243#4,3:2104\n240#4,3:2151\n243#4,3:2174\n240#4,3:2282\n243#4,3:2305\n240#4,3:2450\n243#4,3:2473\n1107#5:1803\n1085#5,2:1804\n1107#5:1879\n1085#5,2:1880\n1107#5:1951\n1085#5,2:1952\n1107#5:2025\n1085#5,2:2026\n1107#5:2092\n1085#5,2:2093\n1107#5:2162\n1085#5,2:2163\n1107#5:2293\n1085#5,2:2294\n1107#5:2461\n1085#5,2:2462\n216#6,2:1839\n30#7:1841\n30#7:1843\n80#8:1842\n80#8:1844\n60#8:2256\n60#8:2259\n70#8:2262\n70#8:2265\n60#8:2317\n70#8:2320\n60#8:2323\n70#8:2326\n60#8:2344\n70#8:2347\n85#8:2357\n90#8:2359\n85#8:2365\n90#8:2367\n60#8:2370\n70#8:2374\n85#8:2377\n90#8:2380\n60#8:2382\n70#8:2385\n70#8:2388\n85#8:2391\n90#8:2393\n85#8:2395\n90#8:2397\n60#8:2401\n70#8:2404\n60#8:2488\n70#8:2491\n53#8,3:2494\n60#8:2498\n70#8:2501\n53#8,3:2504\n85#8:2508\n90#8:2510\n60#8:2513\n70#8:2517\n53#8,3:2521\n60#8:2525\n70#8:2528\n60#8:2532\n70#8:2536\n60#8:2538\n70#8:2541\n87#9:1845\n103#9:1910\n103#9:1914\n103#9:1916\n107#9:1985\n107#9:1991\n155#9:2057\n155#9:2058\n87#9:2127\n163#9:2128\n83#9:2210\n83#9:2228\n83#9:2231\n83#9:2232\n83#9:2242\n83#9:2245\n83#9:2246\n95#9:2247\n83#9:2406\n95#9:2420\n95#9:2421\n683#10,3:1911\n686#10,3:1974\n1#11:1924\n57#12,4:1977\n57#12,4:1981\n103#12,4:2123\n103#12,4:2193\n78#12,5:2197\n57#12,4:2204\n57#12,4:2328\n57#12,4:2332\n57#12,4:2336\n57#12,4:2348\n57#12,4:2352\n57#12,4:2360\n57#12,4:2408\n57#12,4:2424\n614#13,5:1986\n620#13:2056\n138#14,2:2202\n139#15:2208\n139#15:2209\n92#16,9:2211\n113#16,8:2220\n121#16,2:2229\n100#16:2233\n113#16,8:2234\n121#16,2:2243\n65#17:2255\n65#17:2258\n69#17:2261\n69#17:2264\n150#17:2340\n150#17:2341\n65#17:2343\n69#17:2346\n71#17:2368\n65#17:2369\n73#17:2372\n69#17:2373\n65#17:2400\n69#17:2403\n65#17:2487\n69#17:2490\n65#17:2537\n69#17:2540\n23#18:2257\n23#18:2260\n23#18:2263\n23#18:2266\n23#18:2318\n23#18:2321\n23#18:2324\n23#18:2327\n23#18:2345\n23#18:2371\n23#18:2383\n23#18:2386\n23#18:2389\n23#18:2402\n23#18:2405\n23#18:2489\n23#18:2492\n23#18:2499\n23#18:2502\n23#18:2514\n23#18:2526\n23#18:2529\n23#18:2533\n23#18:2539\n57#19:2316\n61#19:2319\n57#19:2322\n61#19:2325\n57#19:2381\n61#19:2384\n61#19:2387\n57#19:2497\n61#19:2500\n63#19:2511\n57#19:2512\n65#19:2515\n61#19:2516\n57#19:2524\n61#19:2527\n63#19:2530\n57#19:2531\n65#19:2534\n61#19:2535\n273#20:2342\n266#20,2:2398\n30#20:2493\n30#20:2520\n54#21:2356\n59#21:2358\n54#21:2364\n59#21:2366\n61#21:2375\n54#21:2376\n63#21:2378\n59#21:2379\n54#21:2390\n59#21:2392\n54#21:2394\n59#21:2396\n54#21:2507\n59#21:2509\n33#22:2503\n37#23:2518\n41#23:2519\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n*L\n125#1:1771,5\n125#1:1826,4\n133#1:1830,9\n253#1:1846\n253#1:1847,5\n253#1:1902,8\n352#1:1992\n352#1:1993,5\n352#1:2048,8\n359#1:2059\n359#1:2060,5\n359#1:2115,8\n497#1:2129\n497#1:2130,5\n497#1:2185,8\n125#1:1776\n125#1:1777,12\n125#1:1790,2\n125#1:1795,8\n125#1:1806,9\n125#1:1818,8\n253#1:1852\n253#1:1853,12\n253#1:1866,2\n253#1:1871,8\n253#1:1882,9\n253#1:1894,8\n276#1:1917\n276#1:1918,6\n276#1:1925,3\n276#1:1928,9\n276#1:1938,2\n276#1:1943,8\n276#1:1954,9\n276#1:1966,8\n352#1:1998\n352#1:1999,12\n352#1:2012,2\n352#1:2017,8\n352#1:2028,9\n352#1:2040,8\n359#1:2065\n359#1:2066,12\n359#1:2079,2\n359#1:2084,8\n359#1:2095,9\n359#1:2107,8\n497#1:2135\n497#1:2136,12\n497#1:2149,2\n497#1:2154,8\n497#1:2165,9\n497#1:2177,8\n946#1:2248\n946#1:2249,6\n946#1:2267,3\n946#1:2270,9\n946#1:2280,2\n946#1:2285,8\n946#1:2296,9\n946#1:2308,8\n1408#1:2407\n1408#1:2412,8\n1444#1:2422\n1444#1:2423\n1444#1:2428,6\n1444#1:2434\n1444#1:2435,12\n1444#1:2448,2\n1444#1:2453,8\n1444#1:2464,9\n1444#1:2476,8\n1444#1:2484,3\n125#1:1789\n253#1:1865\n275#1:1915\n276#1:1937\n352#1:2011\n359#1:2078\n497#1:2148\n946#1:2279\n1444#1:2447\n125#1:1792,3\n125#1:1815,3\n253#1:1868,3\n253#1:1891,3\n276#1:1940,3\n276#1:1963,3\n352#1:2014,3\n352#1:2037,3\n359#1:2081,3\n359#1:2104,3\n497#1:2151,3\n497#1:2174,3\n946#1:2282,3\n946#1:2305,3\n1444#1:2450,3\n1444#1:2473,3\n125#1:1803\n125#1:1804,2\n253#1:1879\n253#1:1880,2\n276#1:1951\n276#1:1952,2\n352#1:2025\n352#1:2026,2\n359#1:2092\n359#1:2093,2\n497#1:2162\n497#1:2163,2\n946#1:2293\n946#1:2294,2\n1444#1:2461\n1444#1:2462,2\n205#1:1839,2\n242#1:1841\n249#1:1843\n242#1:1842\n249#1:1844\n949#1:2256\n950#1:2259\n951#1:2262\n952#1:2265\n984#1:2317\n985#1:2320\n986#1:2323\n987#1:2326\n1100#1:2344\n1100#1:2347\n1146#1:2357\n1147#1:2359\n1260#1:2365\n1261#1:2367\n1312#1:2370\n1312#1:2374\n1313#1:2377\n1313#1:2380\n1315#1:2382\n1318#1:2385\n1319#1:2388\n1323#1:2391\n1323#1:2393\n1358#1:2395\n1358#1:2397\n1379#1:2401\n1380#1:2404\n1453#1:2488\n1455#1:2491\n1458#1:2494,3\n1467#1:2498\n1468#1:2501\n1469#1:2504,3\n1486#1:2508\n1488#1:2510\n1492#1:2513\n1492#1:2517\n1507#1:2521,3\n1520#1:2525\n1521#1:2528\n1527#1:2532\n1527#1:2536\n1531#1:2538\n1531#1:2541\n253#1:1845\n268#1:1910\n275#1:1914\n276#1:1916\n350#1:1985\n352#1:1991\n358#1:2057\n359#1:2058\n483#1:2127\n497#1:2128\n748#1:2210\n752#1:2228\n790#1:2231\n850#1:2232\n862#1:2242\n892#1:2245\n917#1:2246\n946#1:2247\n1408#1:2406\n1438#1:2420\n1444#1:2421\n274#1:1911,3\n274#1:1974,3\n293#1:1977,4\n316#1:1981,4\n392#1:2123,4\n540#1:2193,4\n593#1:2197,5\n641#1:2204,4\n1006#1:2328,4\n1014#1:2332,4\n1021#1:2336,4\n1135#1:2348,4\n1136#1:2352,4\n1191#1:2360,4\n1408#1:2408,4\n1444#1:2424,4\n351#1:1986,5\n351#1:2056\n600#1:2202,2\n694#1:2208\n719#1:2209\n751#1:2211,9\n751#1:2220,8\n751#1:2229,2\n861#1:2233\n861#1:2234,8\n861#1:2243,2\n949#1:2255\n950#1:2258\n951#1:2261\n952#1:2264\n1057#1:2340\n1055#1:2341\n1100#1:2343\n1100#1:2346\n1312#1:2368\n1312#1:2369\n1312#1:2372\n1312#1:2373\n1379#1:2400\n1380#1:2403\n1453#1:2487\n1455#1:2490\n1531#1:2537\n1531#1:2540\n949#1:2257\n950#1:2260\n951#1:2263\n952#1:2266\n984#1:2318\n985#1:2321\n986#1:2324\n987#1:2327\n1100#1:2345\n1312#1:2371\n1315#1:2383\n1318#1:2386\n1319#1:2389\n1379#1:2402\n1380#1:2405\n1453#1:2489\n1455#1:2492\n1467#1:2499\n1468#1:2502\n1492#1:2514\n1520#1:2526\n1521#1:2529\n1527#1:2533\n1531#1:2539\n984#1:2316\n985#1:2319\n986#1:2322\n987#1:2325\n1315#1:2381\n1318#1:2384\n1319#1:2387\n1467#1:2497\n1468#1:2500\n1492#1:2511\n1492#1:2512\n1492#1:2515\n1492#1:2516\n1520#1:2524\n1521#1:2527\n1527#1:2530\n1527#1:2531\n1527#1:2534\n1527#1:2535\n1099#1:2342\n1367#1:2398,2\n1458#1:2493\n1507#1:2520\n1146#1:2356\n1147#1:2358\n1260#1:2364\n1261#1:2366\n1313#1:2375\n1313#1:2376\n1313#1:2378\n1313#1:2379\n1323#1:2390\n1323#1:2392\n1358#1:2394\n1358#1:2396\n1486#1:2507\n1488#1:2509\n1469#1:2503\n1493#1:2518\n1500#1:2519\n*E\n"})
public abstract class m1 extends u0 implements androidx.compose.ui.layout.e1, androidx.compose.ui.layout.j0, a2 {

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final int f34687x2 = 0;

    @qd.l
    private androidx.compose.ui.unit.e A = C5().a();

    @qd.l
    private androidx.compose.ui.unit.x B = C5().getLayoutDirection();
    private float C = 0.8f;

    @qd.m
    private androidx.compose.ui.layout.g1 D;

    @qd.m
    private androidx.collection.m2<androidx.compose.ui.layout.a> E;
    private long F;
    private float G;

    @qd.m
    private o0.e H;

    @qd.m
    private e0 I;

    @qd.l
    private j5 L;
    private boolean M;
    private boolean Q;

    @qd.m
    private y1 Q1;

    @qd.m
    private androidx.compose.ui.graphics.layer.c X;

    @qd.m
    private androidx.compose.ui.graphics.z1 Y;

    @qd.m
    private Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f34690p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f34691p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.layer.c f34692p2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final l0 f34693s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f34694t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f34695u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private m1 f34696v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private m1 f34697w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f34698x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f34699y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.m
    private Function1<? super j3, Unit> f34700z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    @qd.l
    public static final String f34689z2 = "Asking for measurement result of unmeasured layout modifier";

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @qd.l
    public static final String f34688y2 = "LayoutCoordinate operations are only valid when isAttached is true";

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    @qd.l
    public static final e f34686w2 = new e();

    @qd.l
    private static final Function1<m1, Unit> A2 = d.f34702b;

    @qd.l
    private static final Function1<m1, Unit> B2 = c.f34701b;

    @qd.l
    private static final e5 C2 = new e5();

    @qd.l
    private static final e0 D2 = new e0();

    @qd.l
    private static final float[] E2 = v3.c(null, 1, null);

    @qd.l
    private static final f F2 = new a();

    @qd.l
    private static final f G2 = new b();

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000G\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"androidx/compose/ui/node/m1$a", "Landroidx/compose/ui/node/m1$f;", "Landroidx/compose/ui/node/o1;", "Landroidx/compose/ui/node/f2;", "a", "()I", "Landroidx/compose/ui/g0$d;", "node", "", "b", "(Landroidx/compose/ui/g0$d;)Z", "Landroidx/compose/ui/node/l0;", "parentLayoutNode", "e", "(Landroidx/compose/ui/node/l0;)Z", "layoutNode", "Lo0/g;", "pointerPosition", "Landroidx/compose/ui/node/w;", "hitTestResult", "Landroidx/compose/ui/input/pointer/t0;", "pointerType", "isInLayer", "", "d", "(Landroidx/compose/ui/node/l0;JLandroidx/compose/ui/node/w;IZ)V", "child", "c", "(Landroidx/compose/ui/node/w;Landroidx/compose/ui/node/l0;)Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$PointerInputSource$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,1770:1\n95#2:1771\n95#2:1772\n573#3:1773\n586#3,12:1774\n602#3,2:1787\n604#3,8:1792\n612#3,9:1803\n621#3,8:1815\n247#4:1786\n240#5,3:1789\n243#5,3:1812\n1107#6:1800\n1085#6,2:1801\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$PointerInputSource$1\n*L\n1616#1:1771\n1619#1:1772\n1619#1:1773\n1619#1:1774,12\n1619#1:1787,2\n1619#1:1792,8\n1619#1:1803,9\n1619#1:1815,8\n1619#1:1786\n1619#1:1789,3\n1619#1:1812,3\n1619#1:1800\n1619#1:1801,2\n*E\n"})
    public static final class a implements f {
        a() {
        }

        @Override // androidx.compose.ui.node.m1.f
        public int a() {
            return 16;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v7 */
        @Override // androidx.compose.ui.node.m1.f
        public boolean b(g0.d dVar) {
            androidx.compose.runtime.collection.d dVar2 = null;
            while (dVar != 0) {
                if (dVar instanceof f2) {
                    if (((f2) dVar).L1()) {
                        return true;
                    }
                } else if ((dVar.Eb() & 16) != 0 && (dVar instanceof m)) {
                    g0.d dVarJc = ((m) dVar).jc();
                    int i10 = 0;
                    dVar = dVar;
                    while (dVarJc != null) {
                        if ((dVarJc.Eb() & 16) != 0) {
                            i10++;
                            if (i10 == 1) {
                                dVar = dVarJc;
                            } else {
                                if (dVar2 == null) {
                                    dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                }
                                if (dVar != 0) {
                                    dVar2.add(dVar);
                                    dVar = 0;
                                }
                                dVar2.add(dVarJc);
                            }
                        }
                        dVarJc = dVarJc.zb();
                        dVar = dVar;
                    }
                    if (i10 == 1) {
                    }
                }
                dVar = androidx.compose.ui.node.k.s(dVar2);
            }
            return false;
        }

        @Override // androidx.compose.ui.node.m1.f
        public boolean c(w wVar, l0 l0Var) {
            if (!l0Var.H0().j9()) {
                return false;
            }
            wVar.b();
            return true;
        }

        @Override // androidx.compose.ui.node.m1.f
        public void d(l0 l0Var, long j10, w wVar, int i10, boolean z10) {
            l0Var.U0(j10, wVar, i10, z10);
        }

        @Override // androidx.compose.ui.node.m1.f
        public boolean e(l0 l0Var) {
            return true;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000G\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\nJ\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"androidx/compose/ui/node/m1$b", "Landroidx/compose/ui/node/m1$f;", "Landroidx/compose/ui/node/o1;", "Landroidx/compose/ui/node/k2;", "a", "()I", "Landroidx/compose/ui/g0$d;", "node", "", "b", "(Landroidx/compose/ui/g0$d;)Z", "Landroidx/compose/ui/node/l0;", "parentLayoutNode", "e", "(Landroidx/compose/ui/node/l0;)Z", "layoutNode", "Lo0/g;", "pointerPosition", "Landroidx/compose/ui/node/w;", "hitTestResult", "Landroidx/compose/ui/input/pointer/t0;", "pointerType", "isInLayer", "", "d", "(Landroidx/compose/ui/node/l0;JLandroidx/compose/ui/node/w;IZ)V", "f", "child", "c", "(Landroidx/compose/ui/node/w;Landroidx/compose/ui/node/l0;)Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$SemanticsSource$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1770:1\n91#2:1771\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$SemanticsSource$1\n*L\n1650#1:1771\n*E\n"})
    public static final class b implements f {
        b() {
        }

        @Override // androidx.compose.ui.node.m1.f
        public int a() {
            return 8;
        }

        @Override // androidx.compose.ui.node.m1.f
        public boolean b(g0.d dVar) {
            return false;
        }

        @Override // androidx.compose.ui.node.m1.f
        public boolean c(w wVar, l0 l0Var) {
            return false;
        }

        @Override // androidx.compose.ui.node.m1.f
        public void d(l0 l0Var, long j10, w wVar, int i10, boolean z10) {
            l0Var.W0(j10, wVar, i10, z10);
        }

        @Override // androidx.compose.ui.node.m1.f
        public boolean e(l0 l0Var) {
            androidx.compose.ui.semantics.s sVarX0 = l0Var.x0();
            boolean z10 = false;
            if (sVarX0 != null && sVarX0.s()) {
                z10 = true;
            }
            return !z10;
        }

        @Override // androidx.compose.ui.node.m1.f
        public boolean f(g0.d dVar) {
            if (androidx.compose.ui.l.f34036m) {
                return androidx.compose.ui.semantics.e0.o(androidx.compose.ui.semantics.a0.a(androidx.compose.ui.node.k.z(dVar), false));
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/m1;", "coordinator", "", "d", "(Landroidx/compose/ui/node/m1;)V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<m1, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f34701b = new c(1);

        c() {
            super(1);
        }

        public final void d(m1 m1Var) {
            y1 y1VarW5 = m1Var.W5();
            if (y1VarW5 != null) {
                y1VarW5.invalidate();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(m1 m1Var) {
            d(m1Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/m1;", "coordinator", "", "d", "(Landroidx/compose/ui/node/m1;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$onCommitAffectingLayerParams$1\n+ 2 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNodeKt\n*L\n1#1,1770:1\n1591#2,5:1771\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$onCommitAffectingLayerParams$1\n*L\n1597#1:1771,5\n*E\n"})
    static final class d extends Lambda implements Function1<m1, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f34702b = new d(1);

        d() {
            super(1);
        }

        public final void d(m1 m1Var) throws Throwable {
            l0 l0VarC5 = m1Var.C5();
            try {
                if (m1Var.E3()) {
                    m1.T9(m1Var, false, 1, null);
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                l0VarC5.d2(th);
                throw null;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(m1 m1Var) throws Throwable {
            d(m1Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/node/m1$e;", "", "<init>", "()V", "Landroidx/compose/ui/node/m1$f;", "PointerInputSource", "Landroidx/compose/ui/node/m1$f;", "a", "()Landroidx/compose/ui/node/m1$f;", "SemanticsSource", "b", "", "ExpectAttachedLayoutCoordinates", "Ljava/lang/String;", "UnmeasuredError", "Lkotlin/Function1;", "Landroidx/compose/ui/node/m1;", "", "onCommitAffectingLayerParams", "Lkotlin/jvm/functions/Function1;", "onCommitAffectingLayer", "Landroidx/compose/ui/graphics/e5;", "graphicsLayerScope", "Landroidx/compose/ui/graphics/e5;", "Landroidx/compose/ui/node/e0;", "tmpLayerPositionalProperties", "Landroidx/compose/ui/node/e0;", "Landroidx/compose/ui/graphics/v3;", "tmpMatrix", "[F", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e {
        private e() {
        }

        @qd.l
        public final f a() {
            return m1.F2;
        }

        @qd.l
        public final f b() {
            return m1.G2;
        }

        public e(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0007H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\tJ\u001f\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\nH&¢\u0006\u0004\b\u001b\u0010\u001cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/m1$f;", "", "Landroidx/compose/ui/node/o1;", "a", "()I", "Landroidx/compose/ui/g0$d;", "node", "", "b", "(Landroidx/compose/ui/g0$d;)Z", "Landroidx/compose/ui/node/l0;", "parentLayoutNode", "e", "(Landroidx/compose/ui/node/l0;)Z", "layoutNode", "Lo0/g;", "pointerPosition", "Landroidx/compose/ui/node/w;", "hitTestResult", "Landroidx/compose/ui/input/pointer/t0;", "pointerType", "isInLayer", "", "d", "(Landroidx/compose/ui/node/l0;JLandroidx/compose/ui/node/w;IZ)V", "f", "child", "c", "(Landroidx/compose/ui/node/w;Landroidx/compose/ui/node/l0;)Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface f {
        int a();

        boolean b(@qd.l g0.d dVar);

        boolean c(@qd.l w wVar, @qd.l l0 l0Var);

        void d(@qd.l l0 l0Var, long j10, @qd.l w wVar, int i10, boolean z10);

        boolean e(@qd.l l0 l0Var);

        default boolean f(@qd.l g0.d dVar) {
            return true;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/graphics/z1;", "canvas", "Landroidx/compose/ui/graphics/layer/c;", "parentLayer", "", "d", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$drawBlock$1\n+ 2 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n*L\n1#1,1770:1\n138#2,2:1771\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$drawBlock$1\n*L\n517#1:1771,2\n*E\n"})
    static final class g extends Lambda implements Function2<androidx.compose.ui.graphics.z1, androidx.compose.ui.graphics.layer.c, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f34704c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Function0<Unit> function0) {
            super(2);
            this.f34704c = function0;
        }

        public final void d(androidx.compose.ui.graphics.z1 z1Var, androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
            if (!m1.this.C5().b0()) {
                m1.this.f34691p1 = true;
                return;
            }
            m1.this.Y = z1Var;
            m1.this.X = cVar;
            b2 b2VarN6 = m1.this.n6();
            b2VarN6.f34526a.m(m1.this, m1.B2, this.f34704c);
            m1.this.f34691p1 = false;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.z1 z1Var, androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
            d(z1Var, cVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function0<Unit> {
        h() {
            super(0);
        }

        public final void d() {
            m1 m1Var = m1.this;
            androidx.compose.ui.graphics.z1 z1Var = m1Var.Y;
            Intrinsics.m(z1Var);
            m1Var.b5(z1Var, m1.this.X);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class i extends Lambda implements Function0<Unit> {
        i() {
            super(0);
        }

        public final void d() {
            m1 m1VarY6 = m1.this.y6();
            if (m1VarY6 != null) {
                m1VarY6.f7();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$outOfBoundsHit$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1770:1\n83#2:1771\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$outOfBoundsHit$1\n*L\n802#1:1771\n*E\n"})
    static final class j extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g0.d f34708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f34709d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f34710e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ w f34711f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f34712g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f34713h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f34714i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f34715j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(g0.d dVar, f fVar, long j10, w wVar, int i10, boolean z10, float f10, boolean z11) {
            super(0);
            this.f34708c = dVar;
            this.f34709d = fVar;
            this.f34710e = j10;
            this.f34711f = wVar;
            this.f34712g = i10;
            this.f34713h = z10;
            this.f34714i = f10;
            this.f34715j = z11;
        }

        public final void d() {
            m1.this.c8(n1.d(this.f34708c, this.f34709d.a(), 2), this.f34709d, this.f34710e, this.f34711f, this.f34712g, this.f34713h, this.f34714i, this.f34715j);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$speculativeHit$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1770:1\n83#2:1771\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$speculativeHit$1\n*L\n905#1:1771\n*E\n"})
    static final class k extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g0.d f34717c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f34718d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f34719e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ w f34720f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f34721g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f34722h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f34723i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(g0.d dVar, f fVar, long j10, w wVar, int i10, boolean z10, float f10) {
            super(0);
            this.f34717c = dVar;
            this.f34718d = fVar;
            this.f34719e = j10;
            this.f34720f = wVar;
            this.f34721g = i10;
            this.f34722h = z10;
            this.f34723i = f10;
        }

        public final void d() {
            m1.this.c8(n1.d(this.f34717c, this.f34718d.a(), 2), this.f34718d, this.f34719e, this.f34720f, this.f34721g, this.f34722h, this.f34723i, false);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class l extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<j3, Unit> f34724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m1 f34725c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        l(Function1<? super j3, Unit> function1, m1 m1Var) {
            super(0);
            this.f34724b = function1;
            this.f34725c = m1Var;
        }

        public final void d() throws Throwable {
            this.f34724b.invoke(m1.C2);
            boolean zG = Intrinsics.g(this.f34725c.Q5(), m1.C2.w4());
            boolean z10 = this.f34725c.v5() != m1.C2.d();
            if (!zG || z10) {
                this.f34725c.L8(m1.C2.w4());
                this.f34725c.H8(m1.C2.d());
                if (this.f34725c.u6() && (z10 || (this.f34725c.v5() && !zG))) {
                    this.f34725c.C5().i1();
                }
            }
            this.f34725c.c9(true);
            m1.C2.T();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws Throwable {
            d();
            return Unit.f107790a;
        }
    }

    public m1(@qd.l l0 l0Var) {
        this.f34693s = l0Var;
        androidx.compose.ui.unit.r.f37255b.getClass();
        this.F = androidx.compose.ui.unit.r.f37256c;
        this.L = w4.a();
        this.f34690p0 = new i();
    }

    private final void E4(m1 m1Var, o0.e eVar, boolean z10) {
        if (m1Var == this) {
            return;
        }
        m1 m1Var2 = this.f34697w;
        if (m1Var2 != null) {
            m1Var2.E4(m1Var, eVar, z10);
        }
        l5(eVar, z10);
    }

    private final long F4(m1 m1Var, long j10, boolean z10) {
        if (m1Var == this) {
            return j10;
        }
        m1 m1Var2 = this.f34697w;
        return (m1Var2 == null || Intrinsics.g(m1Var, m1Var2)) ? h5(j10, z10) : h5(m1Var2.F4(m1Var, j10, z10), z10);
    }

    private final boolean F6(int i10) {
        g0.d dVarK6 = K6(p1.j(i10));
        return dVarK6 != null && androidx.compose.ui.node.k.l(dVarK6, i10);
    }

    private final void G9(m1 m1Var, float[] fArr) {
        m1 m1Var2 = this;
        while (!m1Var2.equals(m1Var)) {
            y1 y1Var = m1Var2.Q1;
            if (y1Var != null) {
                y1Var.a(fArr);
            }
            long jL2 = m1Var2.L2();
            androidx.compose.ui.unit.r.f37255b.getClass();
            if (!androidx.compose.ui.unit.r.k(jL2, androidx.compose.ui.unit.r.f37256c)) {
                float[] fArr2 = E2;
                v3.m(fArr2);
                v3.z(fArr2, (int) (jL2 >> 32), (int) (jL2 & 4294967295L), 0.0f, 4, null);
                v3.w(fArr, fArr2);
            }
            m1Var2 = m1Var2.f34697w;
            Intrinsics.m(m1Var2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g0.d K6(boolean z10) {
        g0.d dVarQ6;
        if (C5().H0() == this) {
            return C5().D0().l();
        }
        if (!z10) {
            m1 m1Var = this.f34697w;
            if (m1Var != null) {
                return m1Var.q6();
            }
            return null;
        }
        m1 m1Var2 = this.f34697w;
        if (m1Var2 == null || (dVarQ6 = m1Var2.q6()) == null) {
            return null;
        }
        return dVarQ6.zb();
    }

    private final void P6(g0.d dVar, f fVar, long j10, w wVar, int i10, boolean z10) {
        if (dVar == null) {
            e7(fVar, j10, wVar, i10, z10);
            return;
        }
        if (!fVar.f(dVar)) {
            P6(n1.d(dVar, fVar.a(), 2), fVar, j10, wVar, i10, z10);
            return;
        }
        int i11 = wVar.f34849c;
        wVar.X(wVar.f34849c + 1, wVar.size());
        wVar.f34849c++;
        wVar.f34847a.a0(dVar);
        wVar.f34848b.b0(x.a(-1.0f, z10, false));
        P6(n1.d(dVar, fVar.a(), 2), fVar, j10, wVar, i10, z10);
        wVar.f34849c = i11;
    }

    public static /* synthetic */ void P9(m1 m1Var, Function1 function1, boolean z10, int i10, Object obj) throws Throwable {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerBlock");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        m1Var.J9(function1, z10);
    }

    private final void S9(boolean z10) throws Throwable {
        z1 z1VarK0;
        if (this.f34692p2 != null) {
            return;
        }
        y1 y1Var = this.Q1;
        if (y1Var == null) {
            if (this.f34700z == null) {
                return;
            }
            u0.a.i("null layer with a non-null layerBlock");
            return;
        }
        Function1<? super j3, Unit> function1 = this.f34700z;
        if (function1 == null) {
            throw androidx.compose.ui.autofill.a.a("updateLayerParameters requires a non-null layerBlock");
        }
        e5 e5Var = C2;
        e5Var.G();
        e5Var.L(C5().a());
        e5Var.M(C5().getLayoutDirection());
        e5Var.S(androidx.compose.ui.unit.w.h(u1()));
        n6().f34526a.m(this, A2, new l(function1, this));
        e0 e0Var = this.I;
        if (e0Var == null) {
            e0Var = new e0();
            this.I = e0Var;
        }
        e0 e0Var2 = D2;
        e0Var2.b(e0Var);
        e0Var.a(e5Var);
        y1Var.n(e5Var);
        boolean z11 = this.f34699y;
        this.f34699y = e5Var.d();
        this.C = e5Var.getAlpha();
        boolean zC = e0Var2.c(e0Var);
        if (z10 && ((!zC || z11 != this.f34699y) && (z1VarK0 = C5().K0()) != null)) {
            z1VarK0.h0(C5());
        }
        if (zC) {
            return;
        }
        l0 l0VarC5 = C5();
        l0VarC5.H1(this);
        if (l0VarC5.f0() > 0) {
            p0.c(l0VarC5).l(l0VarC5);
        }
    }

    static /* synthetic */ void T9(m1 m1Var, boolean z10, int i10, Object obj) throws Throwable {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerParameters");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        m1Var.S9(z10);
    }

    private final void X6(g0.d dVar, f fVar, long j10, w wVar, int i10, boolean z10, float f10) {
        if (dVar == null) {
            e7(fVar, j10, wVar, i10, z10);
            return;
        }
        if (!fVar.f(dVar)) {
            X6(n1.d(dVar, fVar.a(), 2), fVar, j10, wVar, i10, z10, f10);
            return;
        }
        int i11 = wVar.f34849c;
        wVar.X(wVar.f34849c + 1, wVar.size());
        wVar.f34849c++;
        wVar.f34847a.a0(dVar);
        wVar.f34848b.b0(x.a(f10, z10, false));
        c8(n1.d(dVar, fVar.a(), 2), fVar, j10, wVar, i10, z10, f10, true);
        wVar.f34849c = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b5(androidx.compose.ui.graphics.z1 z1Var, androidx.compose.ui.graphics.layer.c cVar) {
        g0.d dVarI6 = I6(4);
        if (dVarI6 == null) {
            j8(z1Var, cVar);
        } else {
            C5().u0().w(z1Var, androidx.compose.ui.unit.w.h(u1()), this, dVarI6, cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c8(g0.d dVar, f fVar, long j10, w wVar, int i10, boolean z10, float f10, boolean z11) {
        if (dVar == null) {
            e7(fVar, j10, wVar, i10, z10);
            return;
        }
        if (!fVar.f(dVar)) {
            c8(n1.d(dVar, fVar.a(), 2), fVar, j10, wVar, i10, z10, f10, z11);
            return;
        }
        if (h7(dVar, j10, i10)) {
            wVar.E(dVar, z10, new j(dVar, fVar, j10, wVar, i10, z10, f10, z11));
        } else if (z11) {
            X6(dVar, fVar, j10, wVar, i10, z10, f10);
        } else {
            m9(dVar, fVar, j10, wVar, i10, z10, f10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARN: Type inference failed for: r8v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean h7(g0.d dVar, long j10, int i10) {
        if (dVar == 0) {
            return false;
        }
        t0.a aVar = androidx.compose.ui.input.pointer.t0.f33964b;
        aVar.getClass();
        if (i10 == androidx.compose.ui.input.pointer.t0.f33968f) {
            androidx.compose.runtime.collection.d dVar2 = null;
            while (dVar != 0) {
                if (dVar instanceof f2) {
                    long jU3 = ((f2) dVar).u3();
                    int i11 = (int) (j10 >> 32);
                    if (Float.intBitsToFloat(i11) >= (-p2.c(jU3, getLayoutDirection()))) {
                        if (Float.intBitsToFloat(i11) < p2.d(jU3, getLayoutDirection()) + Z()) {
                            int i12 = (int) (j10 & 4294967295L);
                            if (Float.intBitsToFloat(i12) >= (-p2.k(jU3))) {
                                if (Float.intBitsToFloat(i12) < p2.h(jU3) + t0()) {
                                    return true;
                                }
                            }
                        }
                    }
                    return false;
                }
                if ((dVar.Eb() & 16) != 0 && (dVar instanceof m)) {
                    g0.d dVarJc = ((m) dVar).jc();
                    int i13 = 0;
                    dVar = dVar;
                    while (dVarJc != null) {
                        if ((dVarJc.Eb() & 16) != 0) {
                            i13++;
                            if (i13 == 1) {
                                dVar = dVarJc;
                            } else {
                                if (dVar2 == null) {
                                    dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                }
                                if (dVar != 0) {
                                    dVar2.add(dVar);
                                    dVar = 0;
                                }
                                dVar2.add(dVarJc);
                            }
                        }
                        dVarJc = dVarJc.zb();
                        dVar = dVar;
                    }
                    if (i13 == 1) {
                    }
                }
                dVar = androidx.compose.ui.node.k.s(dVar2);
            }
        } else {
            aVar.getClass();
            if (i10 == androidx.compose.ui.input.pointer.t0.f33969g) {
            }
        }
        return false;
    }

    public static /* synthetic */ long k5(m1 m1Var, long j10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fromParentPosition-8S9VItk");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return m1Var.h5(j10, z10);
    }

    private final void l5(o0.e eVar, boolean z10) {
        float fL2 = (int) (L2() >> 32);
        eVar.D(eVar.k() - fL2);
        eVar.E(eVar.n() - fL2);
        float fL22 = (int) (L2() & 4294967295L);
        eVar.F(eVar.p() - fL22);
        eVar.C(eVar.c() - fL22);
        y1 y1Var = this.Q1;
        if (y1Var != null) {
            y1Var.h(eVar, true);
            if (this.f34699y && z10) {
                eVar.v(0.0f, 0.0f, (int) (u1() >> 32), (int) (u1() & 4294967295L));
            }
        }
    }

    private final Function2<androidx.compose.ui.graphics.z1, androidx.compose.ui.graphics.layer.c, Unit> m5() {
        Function2 function2 = this.Z;
        if (function2 != null) {
            return function2;
        }
        g gVar = new g(new h());
        this.Z = gVar;
        return gVar;
    }

    private final void m9(g0.d dVar, f fVar, long j10, w wVar, int i10, boolean z10, float f10) {
        if (dVar == null) {
            e7(fVar, j10, wVar, i10, z10);
            return;
        }
        if (!fVar.f(dVar)) {
            m9(n1.d(dVar, fVar.a(), 2), fVar, j10, wVar, i10, z10, f10);
        } else if (fVar.b(dVar)) {
            wVar.c0(dVar, f10, z10, new k(dVar, fVar, j10, wVar, i10, z10, f10));
        } else {
            c8(n1.d(dVar, fVar.a(), 2), fVar, j10, wVar, i10, z10, f10, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b2 n6() {
        return p0.c(C5()).B();
    }

    private final long n7(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat < 0.0f ? -fIntBitsToFloat : fIntBitsToFloat - Z());
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 < 0.0f ? -fIntBitsToFloat2 : fIntBitsToFloat2 - t0()))) & 4294967295L) | (((long) Float.floatToRawIntBits(fMax)) << 32);
    }

    private final void q8(long j10, float f10, Function1<? super j3, Unit> function1, androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
        if (cVar != null) {
            if (function1 != null) {
                u0.a.g("both ways to create layers shouldn't be used together");
            }
            if (this.f34692p2 != cVar) {
                this.f34692p2 = null;
                P9(this, null, false, 2, null);
                this.f34692p2 = cVar;
            }
            if (this.Q1 == null) {
                y1 y1VarI = p0.c(C5()).I(m5(), this.f34690p0, cVar);
                y1VarI.k(u1());
                y1VarI.q(j10);
                this.Q1 = y1VarI;
                C5().j2(true);
                this.f34690p0.invoke();
            }
        } else {
            if (this.f34692p2 != null) {
                this.f34692p2 = null;
                P9(this, null, false, 2, null);
            }
            P9(this, function1, false, 2, null);
        }
        if (!androidx.compose.ui.unit.r.k(L2(), j10)) {
            z1 z1VarC = p0.c(C5());
            androidx.compose.ui.t.f36138b.getClass();
            z1VarC.B0(androidx.compose.ui.t.f36141e);
            a9(j10);
            y1 y1Var = this.Q1;
            if (y1Var != null) {
                y1Var.q(j10);
            } else {
                m1 m1Var = this.f34697w;
                if (m1Var != null) {
                    m1Var.f7();
                }
            }
            C5().H1(this);
            g3(this);
            z1 z1VarK0 = C5().K0();
            if (z1VarK0 != null) {
                z1VarK0.h0(C5());
            }
        }
        this.G = f10;
        if (this == C5().H0()) {
            p0.c(C5()).m0().r(C5());
        }
        if (n3()) {
            return;
        }
        g2(z2());
    }

    private final m1 q9(androidx.compose.ui.layout.j0 j0Var) {
        m1 m1VarA;
        androidx.compose.ui.layout.z0 z0Var = j0Var instanceof androidx.compose.ui.layout.z0 ? (androidx.compose.ui.layout.z0) j0Var : null;
        if (z0Var != null && (m1VarA = z0Var.a()) != null) {
            return m1VarA;
        }
        Intrinsics.n(j0Var, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (m1) j0Var;
    }

    public static /* synthetic */ long t9(m1 m1Var, long j10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toParentPosition-8S9VItk");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return m1Var.s9(j10, z10);
    }

    public static /* synthetic */ void w8(m1 m1Var, o0.e eVar, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rectInParent");
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        m1Var.v8(eVar, z10, z11);
    }

    private final void x9(m1 m1Var, float[] fArr) {
        if (Intrinsics.g(m1Var, this)) {
            return;
        }
        m1 m1Var2 = this.f34697w;
        Intrinsics.m(m1Var2);
        m1Var2.x9(m1Var, fArr);
        long jL2 = L2();
        androidx.compose.ui.unit.r.f37255b.getClass();
        if (!androidx.compose.ui.unit.r.k(jL2, androidx.compose.ui.unit.r.f37256c)) {
            float[] fArr2 = E2;
            v3.m(fArr2);
            v3.z(fArr2, -((int) (L2() >> 32)), -((int) (L2() & 4294967295L)), 0.0f, 4, null);
            v3.w(fArr, fArr2);
        }
        y1 y1Var = this.Q1;
        if (y1Var != null) {
            y1Var.p(fArr);
        }
    }

    @Override // androidx.compose.ui.node.u0
    @qd.m
    public u0 A2() {
        return this.f34697w;
    }

    public final float A6() {
        return this.G;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.t2
    public void B1(long j10, float f10, @qd.l androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
        if (!this.f34694t) {
            q8(j10, f10, null, cVar);
            return;
        }
        v0 v0VarG6 = g6();
        Intrinsics.m(v0VarG6);
        q8(v0VarG6.L2(), f10, null, cVar);
    }

    public final void B8(boolean z10) {
        this.f34695u = z10;
    }

    @Override // androidx.compose.ui.layout.j0
    public long C0(long j10) {
        if (!z()) {
            u0.a.i("LayoutCoordinate operations are only valid when isAttached is true");
        }
        androidx.compose.ui.layout.j0 j0VarF = androidx.compose.ui.layout.k0.f(this);
        return w0(j0VarF, o0.g.v(p0.c(C5()).M(j10), androidx.compose.ui.layout.k0.h(j0VarF)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.t2
    public void C1(long j10, float f10, @qd.m Function1<? super j3, Unit> function1) throws Throwable {
        if (!this.f34694t) {
            q8(j10, f10, function1, null);
            return;
        }
        v0 v0VarG6 = g6();
        Intrinsics.m(v0VarG6);
        q8(v0VarG6.L2(), f10, function1, null);
    }

    @Override // androidx.compose.ui.node.u0
    public void C3() throws Throwable {
        androidx.compose.ui.graphics.layer.c cVar = this.f34692p2;
        if (cVar != null) {
            B1(L2(), this.G, cVar);
        } else {
            C1(L2(), this.G, this.f34700z);
        }
    }

    @Override // androidx.compose.ui.node.u0, androidx.compose.ui.node.c1
    @qd.l
    public l0 C5() {
        return this.f34693s;
    }

    @Override // androidx.compose.ui.layout.j0
    public void E0(@qd.l androidx.compose.ui.layout.j0 j0Var, @qd.l float[] fArr) {
        m1 m1VarQ9 = q9(j0Var);
        m1VarQ9.p7();
        m1 m1VarG5 = g5(m1VarQ9);
        v3.m(fArr);
        m1VarQ9.G9(m1VarG5, fArr);
        x9(m1VarG5, fArr);
    }

    @Override // androidx.compose.ui.node.a2
    public boolean E3() {
        return (this.Q1 == null || this.f34698x || !C5().z()) ? false : true;
    }

    @Override // androidx.compose.ui.layout.j0
    public long G(long j10) {
        if (!z()) {
            u0.a.i("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return p0.c(C5()).G(j0(j10));
    }

    protected final long G4(@qd.l o0.e eVar, long j10) {
        float fK = eVar.k();
        float fP = eVar.p();
        if (eVar.n() < 0.0f || fK > ((int) (u1() >> 32)) || eVar.c() < 0.0f || fP > ((int) (u1() & 4294967295L))) {
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        float fN = (fIntBitsToFloat - (eVar.n() - eVar.k())) / 2.0f;
        if (fN > 0.0f) {
            fK -= fN;
        } else {
            float f10 = (-fIntBitsToFloat) / 2.0f;
            if (fK < f10) {
                fK = f10;
            }
        }
        float fC = (fIntBitsToFloat2 - (eVar.c() - eVar.p())) / 2.0f;
        if (fC > 0.0f) {
            fP -= fC;
        } else {
            float f11 = (-fIntBitsToFloat2) / 2.0f;
            if (fP < f11) {
                fP = f11;
            }
        }
        return (((long) Float.floatToRawIntBits(fK)) << 32) | (((long) Float.floatToRawIntBits(fP)) & 4294967295L);
    }

    public final void G8(boolean z10) {
        this.f34694t = z10;
    }

    public final boolean H5() {
        return this.f34691p1;
    }

    public final void H8(boolean z10) {
        this.M = z10;
    }

    public final long I5() {
        return v1();
    }

    @qd.m
    public final g0.d I6(int i10) {
        boolean zJ = p1.j(i10);
        g0.d dVarQ6 = q6();
        if (!zJ && (dVarQ6 = dVarQ6.Hb()) == null) {
            return null;
        }
        for (g0.d dVarK6 = K6(zJ); dVarK6 != null && (dVarK6.yb() & i10) != 0; dVarK6 = dVarK6.zb()) {
            if ((dVarK6.Eb() & i10) != 0) {
                return dVarK6;
            }
            if (dVarK6 == dVarQ6) {
                return null;
            }
        }
        return null;
    }

    protected final long J4(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Z();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - t0();
        float fMax = Math.max(0.0f, fIntBitsToFloat / 2.0f);
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8 */
    protected void J7(int i10, int i11) throws Throwable {
        m1 m1Var;
        y1 y1Var = this.Q1;
        if (y1Var != null) {
            y1Var.k((((long) i10) << 32) | (((long) i11) & 4294967295L));
        } else if (C5().b0() && (m1Var = this.f34697w) != null) {
            m1Var.f7();
        }
        H1((((long) i11) & 4294967295L) | (((long) i10) << 32));
        if (this.f34700z != null) {
            S9(false);
        }
        boolean zJ = p1.j(4);
        g0.d dVarQ6 = q6();
        if (zJ || (dVarQ6 = dVarQ6.Hb()) != null) {
            for (g0.d dVarK6 = K6(zJ); dVarK6 != null && (dVarK6.yb() & 4) != 0; dVarK6 = dVarK6.zb()) {
                if ((dVarK6.Eb() & 4) != 0) {
                    g0.d dVarS = dVarK6;
                    androidx.compose.runtime.collection.d dVar = null;
                    while (dVarS != 0) {
                        if (dVarS instanceof t) {
                            ((t) dVarS).C4();
                        } else if ((dVarS.Eb() & 4) != 0 && (dVarS instanceof m)) {
                            g0.d dVarJc = ((m) dVarS).jc();
                            int i12 = 0;
                            dVarS = dVarS;
                            while (dVarJc != null) {
                                if ((dVarJc.Eb() & 4) != 0) {
                                    i12++;
                                    if (i12 == 1) {
                                        dVarS = dVarJc;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                        }
                                        if (dVarS != 0) {
                                            dVar.add(dVarS);
                                            dVarS = 0;
                                        }
                                        dVar.add(dVarJc);
                                    }
                                }
                                dVarJc = dVarJc.zb();
                                dVarS = dVarS;
                            }
                            if (i12 == 1) {
                            }
                        }
                        dVarS = androidx.compose.ui.node.k.s(dVar);
                    }
                }
                if (dVarK6 == dVarQ6) {
                    break;
                }
            }
        }
        z1 z1VarK0 = C5().K0();
        if (z1VarK0 != null) {
            z1VarK0.h0(C5());
        }
        C5().H1(this);
    }

    public final void J9(@qd.m Function1<? super j3, Unit> function1, boolean z10) throws Throwable {
        z1 z1VarK0;
        if (function1 != null && this.f34692p2 != null) {
            u0.a.g("layerBlock can't be provided when explicitLayer is provided");
        }
        l0 l0VarC5 = C5();
        boolean z11 = (!z10 && this.f34700z == function1 && Intrinsics.g(this.A, l0VarC5.a()) && this.B == l0VarC5.getLayoutDirection()) ? false : true;
        this.A = l0VarC5.a();
        this.B = l0VarC5.getLayoutDirection();
        if (l0VarC5.z() && function1 != null) {
            this.f34700z = function1;
            if (this.Q1 != null) {
                if (z11) {
                    T9(this, false, 1, null);
                    return;
                }
                return;
            }
            y1 y1VarP0 = z1.p0(p0.c(l0VarC5), m5(), this.f34690p0, null, 4, null);
            y1VarP0.k(u1());
            y1VarP0.q(L2());
            this.Q1 = y1VarP0;
            T9(this, false, 1, null);
            l0VarC5.j2(true);
            this.f34690p0.invoke();
            return;
        }
        this.f34700z = null;
        y1 y1Var = this.Q1;
        if (y1Var != null) {
            if (!w3.b(y1Var.b())) {
                l0VarC5.H1(this);
            }
            y1Var.destroy();
            this.Q1 = null;
            l0VarC5.j2(true);
            this.f34690p0.invoke();
            if (z() && l0VarC5.b0() && (z1VarK0 = l0VarC5.K0()) != null) {
                z1VarK0.h0(l0VarC5);
            }
        }
        this.f34691p1 = false;
    }

    @Override // androidx.compose.ui.node.u0
    public long L2() {
        return this.F;
    }

    protected final float L4(long j10, long j11) {
        if (Z() >= Float.intBitsToFloat((int) (j11 >> 32)) && t0() >= Float.intBitsToFloat((int) (j11 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jJ4 = J4(j11);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jJ4 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jJ4 & 4294967295L));
        long jN7 = n7(j10);
        if ((fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) && Float.intBitsToFloat((int) (jN7 >> 32)) <= fIntBitsToFloat && Float.intBitsToFloat((int) (jN7 & 4294967295L)) <= fIntBitsToFloat2) {
            return o0.g.n(jN7);
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void L8(@qd.l j5 j5Var) {
        this.L = j5Var;
    }

    public final void N4(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.m androidx.compose.ui.graphics.layer.c cVar) {
        y1 y1Var = this.Q1;
        if (y1Var != null) {
            y1Var.d(z1Var, cVar);
            return;
        }
        float fL2 = (int) (L2() >> 32);
        float fL22 = (int) (L2() & 4294967295L);
        z1Var.c(fL2, fL22);
        b5(z1Var, cVar);
        z1Var.c(-fL2, -fL22);
    }

    @Override // androidx.compose.ui.layout.j0
    public boolean P() {
        return M0();
    }

    @Override // androidx.compose.ui.layout.j0
    public void Q0(@qd.l float[] fArr) {
        z1 z1VarC = p0.c(C5());
        m1 m1VarQ9 = q9(androidx.compose.ui.layout.k0.f(this));
        G9(m1VarQ9, fArr);
        if (z1VarC instanceof androidx.compose.ui.input.pointer.i) {
            ((androidx.compose.ui.input.pointer.i) z1VarC).t(fArr);
            return;
        }
        long j10 = androidx.compose.ui.layout.k0.j(m1VarQ9);
        if ((9223372034707292159L & j10) != o0.d.f114479d) {
            v3.y(fArr, Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), 0.0f);
        }
    }

    @qd.l
    public final j5 Q5() {
        return this.L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    public final void Q7() {
        g0.d dVarHb;
        if (F6(128)) {
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                boolean zJ = p1.j(128);
                if (!zJ) {
                    dVarHb = q6().Hb();
                    if (dVarHb == null) {
                    }
                    Unit unit = Unit.f107790a;
                    aVar.z(mVarG, mVarM, function1L);
                }
                dVarHb = q6();
                for (g0.d dVarK6 = K6(zJ); dVarK6 != null && (dVarK6.yb() & 128) != 0; dVarK6 = dVarK6.zb()) {
                    if ((dVarK6.Eb() & 128) != 0) {
                        androidx.compose.runtime.collection.d dVar = null;
                        g0.d dVarS = dVarK6;
                        while (dVarS != 0) {
                            if (dVarS instanceof e1) {
                                ((e1) dVarS).w(u1());
                            } else if ((dVarS.Eb() & 128) != 0 && (dVarS instanceof m)) {
                                g0.d dVarJc = ((m) dVarS).jc();
                                int i10 = 0;
                                dVarS = dVarS;
                                while (dVarJc != null) {
                                    if ((dVarJc.Eb() & 128) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            dVarS = dVarJc;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS != 0) {
                                                dVar.add(dVarS);
                                                dVarS = 0;
                                            }
                                            dVar.add(dVarJc);
                                        }
                                    }
                                    dVarJc = dVarJc.zb();
                                    dVarS = dVarS;
                                }
                                if (i10 == 1) {
                                }
                            }
                            dVarS = androidx.compose.ui.node.k.s(dVar);
                        }
                    }
                    if (dVarK6 == dVarHb) {
                        break;
                    }
                }
                Unit unit2 = Unit.f107790a;
                aVar.z(mVarG, mVarM, function1L);
            } catch (Throwable th) {
                aVar.z(mVarG, mVarM, function1L);
                throw th;
            }
        }
    }

    @Override // androidx.compose.ui.layout.j0
    public long S(@qd.l androidx.compose.ui.layout.j0 j0Var, long j10, boolean z10) {
        if (j0Var instanceof androidx.compose.ui.layout.z0) {
            androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) j0Var;
            z0Var.a().p7();
            return z0Var.S(this, j10 ^ (-9223372034707292160L), z10) ^ (-9223372034707292160L);
        }
        m1 m1VarQ9 = q9(j0Var);
        m1VarQ9.p7();
        m1 m1VarG5 = g5(m1VarQ9);
        while (m1VarQ9 != m1VarG5) {
            j10 = m1VarQ9.s9(j10, z10);
            m1VarQ9 = m1VarQ9.f34697w;
            Intrinsics.m(m1VarQ9);
        }
        return F4(m1VarG5, j10, z10);
    }

    protected abstract void T8(@qd.m v0 v0Var);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    public final void U7() {
        boolean zJ = p1.j(4194304);
        g0.d dVarQ6 = q6();
        if (!zJ && (dVarQ6 = dVarQ6.Hb()) == null) {
            return;
        }
        for (g0.d dVarK6 = K6(zJ); dVarK6 != null && (dVarK6.yb() & 4194304) != 0; dVarK6 = dVarK6.zb()) {
            if ((dVarK6.Eb() & 4194304) != 0) {
                g0.d dVarS = dVarK6;
                androidx.compose.runtime.collection.d dVar = null;
                while (dVarS != 0) {
                    if (dVarS instanceof f0) {
                        ((f0) dVarS).G(this);
                    } else if ((dVarS.Eb() & 4194304) != 0 && (dVarS instanceof m)) {
                        g0.d dVarJc = ((m) dVarS).jc();
                        int i10 = 0;
                        dVarS = dVarS;
                        while (dVarJc != null) {
                            if ((dVarJc.Eb() & 4194304) != 0) {
                                i10++;
                                if (i10 == 1) {
                                    dVarS = dVarJc;
                                } else {
                                    if (dVar == null) {
                                        dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                    }
                                    if (dVarS != 0) {
                                        dVar.add(dVarS);
                                        dVarS = 0;
                                    }
                                    dVar.add(dVarJc);
                                }
                            }
                            dVarJc = dVarJc.zb();
                            dVarS = dVarS;
                        }
                        if (i10 == 1) {
                        }
                    }
                    dVarS = androidx.compose.ui.node.k.s(dVar);
                }
            }
            if (dVarK6 == dVarQ6) {
                return;
            }
        }
    }

    public void U8(@qd.l androidx.compose.ui.layout.g1 g1Var) throws Throwable {
        androidx.compose.ui.layout.g1 g1Var2 = this.D;
        if (g1Var != g1Var2) {
            this.D = g1Var;
            if (g1Var2 == null || g1Var.getWidth() != g1Var2.getWidth() || g1Var.getHeight() != g1Var2.getHeight()) {
                J7(g1Var.getWidth(), g1Var.getHeight());
            }
            androidx.collection.m2<androidx.compose.ui.layout.a> m2Var = this.E;
            if (((m2Var == null || !m2Var.y()) && g1Var.w().isEmpty()) || n1.c(this.E, g1Var.w())) {
                return;
            }
            ((b1) l2()).w().q();
            androidx.collection.m2<androidx.compose.ui.layout.a> m2VarD = this.E;
            if (m2VarD == null) {
                m2VarD = y2.d();
                this.E = m2VarD;
            }
            m2VarD.P();
            for (Map.Entry<androidx.compose.ui.layout.a, Integer> entry : g1Var.w().entrySet()) {
                m2VarD.l0(entry.getKey(), entry.getValue().intValue());
            }
        }
    }

    @qd.m
    public final y1 W5() {
        return this.Q1;
    }

    public final void W9(int i10, boolean z10, @qd.l Function1<? super g0.d, Unit> function1) {
        g0.d dVarQ6 = q6();
        if (!z10 && (dVarQ6 = dVarQ6.Hb()) == null) {
            return;
        }
        for (g0.d dVarK6 = K6(z10); dVarK6 != null && (dVarK6.yb() & i10) != 0; dVarK6 = dVarK6.zb()) {
            if ((dVarK6.Eb() & i10) != 0) {
                function1.invoke(dVarK6);
            }
            if (dVarK6 == dVarQ6) {
                return;
            }
        }
    }

    @Override // androidx.compose.ui.node.u0
    @qd.l
    public androidx.compose.ui.layout.j0 X() {
        return this;
    }

    public final void X7() throws Throwable {
        this.f34698x = true;
        this.f34690p0.invoke();
        y8();
        long jL2 = L2();
        androidx.compose.ui.unit.r.f37255b.getClass();
        if (androidx.compose.ui.unit.r.k(jL2, androidx.compose.ui.unit.r.f37256c)) {
            return;
        }
        C5().H1(this);
    }

    public final <T> void X9(int i10, Function1<? super T, Unit> function1) {
        boolean zJ = p1.j(i10);
        g0.d dVarQ6 = q6();
        if (!zJ && (dVarQ6 = dVarQ6.Hb()) == null) {
            return;
        }
        for (g0.d dVarK6 = K6(zJ); dVarK6 != null && (dVarK6.yb() & i10) != 0; dVarK6 = dVarK6.zb()) {
            if ((dVarK6.Eb() & i10) != 0) {
                Intrinsics.P();
                throw null;
            }
            if (dVarK6 == dVarQ6) {
                return;
            }
        }
    }

    @qd.m
    protected final Function1<j3, Unit> Y5() {
        return this.f34700z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    public final void Y7() {
        if (F6(1048576)) {
            boolean zJ = p1.j(1048576);
            g0.d dVarQ6 = q6();
            if (!zJ && (dVarQ6 = dVarQ6.Hb()) == null) {
                return;
            }
            for (g0.d dVarK6 = K6(zJ); dVarK6 != null && (dVarK6.yb() & 1048576) != 0; dVarK6 = dVarK6.zb()) {
                if ((dVarK6.Eb() & 1048576) != 0) {
                    g0.d dVarS = dVarK6;
                    androidx.compose.runtime.collection.d dVar = null;
                    while (dVarS != 0) {
                        if (dVarS instanceof u2) {
                            ((u2) dVarS).wb();
                        } else if ((dVarS.Eb() & 1048576) != 0 && (dVarS instanceof m)) {
                            g0.d dVarJc = ((m) dVarS).jc();
                            int i10 = 0;
                            dVarS = dVarS;
                            while (dVarJc != null) {
                                if ((dVarJc.Eb() & 1048576) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        dVarS = dVarJc;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                        }
                                        if (dVarS != 0) {
                                            dVar.add(dVarS);
                                            dVarS = 0;
                                        }
                                        dVar.add(dVarJc);
                                    }
                                }
                                dVarJc = dVarJc.zb();
                                dVarS = dVarS;
                            }
                            if (i10 == 1) {
                            }
                        }
                        dVarS = androidx.compose.ui.node.k.s(dVar);
                    }
                }
                if (dVarK6 == dVarQ6) {
                    return;
                }
            }
        }
    }

    protected final void Z4(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.l a4 a4Var) {
        z1Var.t(0.5f, 0.5f, ((int) (u1() >> 32)) - 0.5f, ((int) (u1() & 4294967295L)) - 0.5f, a4Var);
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return C5().a().a();
    }

    @Override // androidx.compose.ui.layout.j0
    @qd.l
    public Set<androidx.compose.ui.layout.a> a1() {
        androidx.collection.s2 s2VarB = null;
        for (m1 m1Var = this; m1Var != null; m1Var = m1Var.f34696v) {
            androidx.compose.ui.layout.g1 g1Var = m1Var.D;
            Map<androidx.compose.ui.layout.a, Integer> mapW = g1Var != null ? g1Var.w() : null;
            if (mapW != null && (!mapW.isEmpty())) {
                if (s2VarB == null) {
                    s2VarB = k3.b();
                }
                s2VarB.G(mapW.keySet());
            }
        }
        return s2VarB != null ? s2VarB.d() : EmptySet.f107857a;
    }

    protected void a9(long j10) {
        this.F = j10;
    }

    @Override // androidx.compose.ui.layout.j0
    public final long b() {
        return u1();
    }

    @Override // androidx.compose.ui.layout.j0
    public long b0(long j10) {
        return p0.c(C5()).d0(j0(j10));
    }

    @Override // androidx.compose.ui.layout.j0
    @qd.l
    public o0.j c0(@qd.l androidx.compose.ui.layout.j0 j0Var, boolean z10) {
        if (!z()) {
            u0.a.i("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!j0Var.z()) {
            u0.a.i("LayoutCoordinates " + j0Var + " is not attached!");
        }
        m1 m1VarQ9 = q9(j0Var);
        m1VarQ9.p7();
        m1 m1VarG5 = g5(m1VarQ9);
        o0.e eVarK6 = k6();
        eVarK6.D(0.0f);
        eVarK6.F(0.0f);
        eVarK6.E((int) (j0Var.b() >> 32));
        eVarK6.C((int) (j0Var.b() & 4294967295L));
        m1 m1Var = m1VarQ9;
        while (m1Var != m1VarG5) {
            boolean z11 = z10;
            w8(m1Var, eVarK6, z11, false, 4, null);
            if (eVarK6.w()) {
                o0.j.f114495e.getClass();
                return o0.j.f114497g;
            }
            m1Var = m1Var.f34697w;
            Intrinsics.m(m1Var);
            z10 = z11;
        }
        E4(m1VarG5, eVarK6, z10);
        return o0.f.d(eVarK6);
    }

    public abstract void c5();

    public final void c7(@qd.l f fVar, long j10, @qd.l w wVar, int i10, boolean z10) {
        boolean z11;
        g0.d dVarI6 = I6(fVar.a());
        boolean z12 = false;
        if (!da(j10)) {
            androidx.compose.ui.input.pointer.t0.f33964b.getClass();
            if (i10 == androidx.compose.ui.input.pointer.t0.f33966d) {
                float fL4 = L4(j10, j6());
                if ((Float.floatToRawIntBits(fL4) & Integer.MAX_VALUE) >= 2139095040 || !wVar.J(fL4, false)) {
                    return;
                }
                X6(dVarI6, fVar, j10, wVar, i10, false, fL4);
                return;
            }
            return;
        }
        if (dVarI6 == null) {
            e7(fVar, j10, wVar, i10, z10);
            return;
        }
        if (k7(j10)) {
            P6(dVarI6, fVar, j10, wVar, i10, z10);
            return;
        }
        androidx.compose.ui.input.pointer.t0.f33964b.getClass();
        float fL42 = i10 == androidx.compose.ui.input.pointer.t0.f33966d ? L4(j10, j6()) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(fL42) & Integer.MAX_VALUE) < 2139095040) {
            z11 = z10;
            if (wVar.J(fL42, z11)) {
                z12 = true;
            }
        } else {
            z11 = z10;
        }
        c8(dVarI6, fVar, j10, wVar, i10, z11, fL42, z12);
    }

    public final void c9(boolean z10) {
        this.Q = z10;
    }

    protected final void ca(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.l Function1<? super androidx.compose.ui.graphics.z1, Unit> function1) {
        float fL2 = (int) (L2() >> 32);
        float fL22 = (int) (L2() & 4294967295L);
        z1Var.c(fL2, fL22);
        function1.invoke(z1Var);
        z1Var.c(-fL2, -fL22);
    }

    public final void d9(@qd.m m1 m1Var) {
        this.f34696v = m1Var;
    }

    protected final boolean da(long j10) {
        if ((((o0.d.f114478c ^ (j10 & o0.d.f114478c)) - o0.d.f114482g) & (-9223372034707292160L)) != 0) {
            return false;
        }
        y1 y1Var = this.Q1;
        return y1Var == null || !this.f34699y || y1Var.m(j10);
    }

    public void e7(@qd.l f fVar, long j10, @qd.l w wVar, int i10, boolean z10) {
        m1 m1Var = this.f34696v;
        if (m1Var != null) {
            m1Var.c7(fVar, k5(m1Var, j10, false, 2, null), wVar, i10, z10);
        }
    }

    public final void e9(@qd.m m1 m1Var) {
        this.f34697w = m1Var;
    }

    public void f7() {
        y1 y1Var = this.Q1;
        if (y1Var != null) {
            y1Var.invalidate();
            return;
        }
        m1 m1Var = this.f34697w;
        if (m1Var != null) {
            m1Var.f7();
        }
    }

    @qd.l
    public final m1 g5(@qd.l m1 m1Var) {
        l0 l0VarC5 = m1Var.C5();
        l0 l0VarC52 = C5();
        if (l0VarC5 == l0VarC52) {
            g0.d dVarQ6 = m1Var.q6();
            g0.d dVarQ62 = q6();
            if (!dVarQ62.z().Lb()) {
                u0.a.i("visitLocalAncestors called on an unattached node");
            }
            for (g0.d dVarHb = dVarQ62.z().Hb(); dVarHb != null; dVarHb = dVarHb.Hb()) {
                if ((dVarHb.Eb() & 2) != 0 && dVarHb == dVarQ6) {
                    return m1Var;
                }
            }
            return this;
        }
        while (l0VarC5.d0() > l0VarC52.d0()) {
            l0VarC5 = l0VarC5.L0();
            Intrinsics.m(l0VarC5);
        }
        while (l0VarC52.d0() > l0VarC5.d0()) {
            l0VarC52 = l0VarC52.L0();
            Intrinsics.m(l0VarC52);
        }
        while (l0VarC5 != l0VarC52) {
            l0VarC5 = l0VarC5.L0();
            l0VarC52 = l0VarC52.L0();
            if (l0VarC5 == null || l0VarC52 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (l0VarC52 != C5()) {
            if (l0VarC5 != m1Var.C5()) {
                return l0VarC5.i0();
            }
            return m1Var;
        }
        return this;
    }

    @qd.m
    public abstract v0 g6();

    @Override // androidx.compose.ui.layout.b0
    @qd.l
    public androidx.compose.ui.unit.x getLayoutDirection() {
        return C5().getLayoutDirection();
    }

    @Override // androidx.compose.ui.layout.j0
    @qd.m
    public final androidx.compose.ui.layout.j0 h0() {
        if (!z()) {
            StringBuilder sb2 = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (l0 l0VarC5 = C5(); l0VarC5 != null; l0VarC5 = l0VarC5.L0()) {
                sb2.append("\n|");
                sb2.append(l0VarC5);
                sb2.append(" isAttached=");
                sb2.append(l0VarC5.z());
                sb2.append(" modifier=");
                sb2.append(l0VarC5.b());
                sb2.append(" tail=");
                sb2.append(q6());
            }
            u0.a.i(sb2.toString());
        }
        p7();
        return C5().H0().f34697w;
    }

    public long h5(long j10, boolean z10) {
        if (z10 || !M0()) {
            j10 = androidx.compose.ui.unit.s.c(j10, L2());
        }
        y1 y1Var = this.Q1;
        return y1Var != null ? y1Var.j(j10, true) : j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // androidx.compose.ui.layout.j1, androidx.compose.ui.layout.a0
    @qd.m
    public Object i() {
        if (!C5().D0().s(64)) {
            return null;
        }
        q6();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        for (g0.d dVarQ = C5().D0().q(); dVarQ != null; dVarQ = dVarQ.Hb()) {
            if ((dVarQ.Eb() & 64) != 0) {
                androidx.compose.runtime.collection.d dVar = null;
                g0.d dVarS = dVarQ;
                while (dVarS != 0) {
                    if (dVarS instanceof c2) {
                        objectRef.f108336a = ((c2) dVarS).Z(C5().a(), objectRef.f108336a);
                    } else if ((dVarS.Eb() & 64) != 0 && (dVarS instanceof m)) {
                        g0.d dVarJc = ((m) dVarS).jc();
                        int i10 = 0;
                        dVarS = dVarS;
                        while (dVarJc != null) {
                            if ((dVarJc.Eb() & 64) != 0) {
                                i10++;
                                if (i10 == 1) {
                                    dVarS = dVarJc;
                                } else {
                                    if (dVar == null) {
                                        dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                    }
                                    if (dVarS != 0) {
                                        dVar.add(dVarS);
                                        dVarS = 0;
                                    }
                                    dVar.add(dVarJc);
                                }
                            }
                            dVarJc = dVarJc.zb();
                            dVarS = dVarS;
                        }
                        if (i10 == 1) {
                        }
                    }
                    dVarS = androidx.compose.ui.node.k.s(dVar);
                }
            }
        }
        return objectRef.f108336a;
    }

    protected final void i9(float f10) {
        this.G = f10;
    }

    @Override // androidx.compose.ui.layout.j0
    public long j0(long j10) {
        if (!z()) {
            u0.a.i("LayoutCoordinate operations are only valid when isAttached is true");
        }
        p7();
        long jT9 = j10;
        for (m1 m1Var = this; m1Var != null; m1Var = m1Var.f34697w) {
            l0 l0VarC5 = m1Var.C5();
            if (m1Var == l0VarC5.H0() && !l0VarC5.h0()) {
                long jE = p0.c(l0VarC5).m0().e(l0VarC5);
                androidx.compose.ui.unit.r.f37255b.getClass();
                if (!androidx.compose.ui.unit.r.k(jE, androidx.compose.ui.unit.r.f37257d)) {
                    return androidx.compose.ui.unit.s.e(jT9, jE);
                }
            }
            jT9 = t9(m1Var, jT9, false, 2, null);
        }
        return jT9;
    }

    public final long j6() {
        return this.A.E5(C5().c().l());
    }

    public void j8(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.m androidx.compose.ui.graphics.layer.c cVar) {
        m1 m1Var = this.f34696v;
        if (m1Var != null) {
            m1Var.N4(z1Var, cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7 */
    public final boolean j9() {
        g0.d dVarK6 = K6(p1.j(16));
        if (dVarK6 != null && dVarK6.Lb()) {
            if (!dVarK6.z().Lb()) {
                u0.a.i("visitLocalDescendants called on an unattached node");
            }
            g0.d dVarZ = dVarK6.z();
            if ((dVarZ.yb() & 16) != 0) {
                while (dVarZ != null) {
                    if ((dVarZ.Eb() & 16) != 0) {
                        g0.d dVarS = dVarZ;
                        androidx.compose.runtime.collection.d dVar = null;
                        while (dVarS != 0) {
                            if (dVarS instanceof f2) {
                                if (((f2) dVarS).Ra()) {
                                    return true;
                                }
                            } else if ((dVarS.Eb() & 16) != 0 && (dVarS instanceof m)) {
                                g0.d dVarJc = ((m) dVarS).jc();
                                int i10 = 0;
                                dVarS = dVarS;
                                while (dVarJc != null) {
                                    if ((dVarJc.Eb() & 16) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            dVarS = dVarJc;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS != 0) {
                                                dVar.add(dVarS);
                                                dVarS = 0;
                                            }
                                            dVar.add(dVarJc);
                                        }
                                    }
                                    dVarJc = dVarJc.zb();
                                    dVarS = dVarS;
                                }
                                if (i10 == 1) {
                                }
                            }
                            dVarS = androidx.compose.ui.node.k.s(dVar);
                        }
                    }
                    dVarZ = dVarZ.zb();
                }
            }
        }
        return false;
    }

    @qd.l
    protected final o0.e k6() {
        o0.e eVar = this.H;
        if (eVar != null) {
            return eVar;
        }
        o0.e eVar2 = new o0.e(0.0f, 0.0f, 0.0f, 0.0f);
        this.H = eVar2;
        return eVar2;
    }

    protected final boolean k7(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < ((float) Z()) && fIntBitsToFloat2 < ((float) t0());
    }

    @Override // androidx.compose.ui.node.u0
    @qd.l
    public androidx.compose.ui.node.b l2() {
        return C5().n0().b();
    }

    public final boolean m7() {
        if (this.Q1 != null && this.C <= 0.0f) {
            return true;
        }
        m1 m1Var = this.f34697w;
        if (m1Var != null) {
            return m1Var.m7();
        }
        return false;
    }

    @qd.l
    protected final androidx.compose.ui.layout.t2 n8(long j10, @qd.l Function0<? extends androidx.compose.ui.layout.t2> function0) {
        J1(j10);
        return function0.invoke();
    }

    @Override // androidx.compose.ui.layout.j0
    public long o(long j10) {
        if (!z()) {
            u0.a.i("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return w0(androidx.compose.ui.layout.k0.f(this), p0.c(C5()).o(j10));
    }

    public final void p7() {
        C5().n0().H();
    }

    @Override // androidx.compose.ui.node.u0
    @qd.m
    public u0 q2() {
        return this.f34696v;
    }

    public final boolean q5() {
        return this.f34695u;
    }

    @qd.l
    public abstract g0.d q6();

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return C5().a().s0();
    }

    public final boolean s5() {
        return this.f34694t;
    }

    public long s9(long j10, boolean z10) {
        y1 y1Var = this.Q1;
        if (y1Var != null) {
            j10 = y1Var.j(j10, false);
        }
        return (z10 || !M0()) ? androidx.compose.ui.unit.s.e(j10, L2()) : j10;
    }

    public void t7() {
        y1 y1Var = this.Q1;
        if (y1Var != null) {
            y1Var.invalidate();
        }
    }

    public final void t8(long j10, float f10, @qd.m Function1<? super j3, Unit> function1, @qd.m androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
        q8(androidx.compose.ui.unit.r.s(j10, q1()), f10, function1, cVar);
    }

    public final boolean u6() {
        return this.Q;
    }

    public final void u7() throws Throwable {
        y8();
        if (C5().b0()) {
            Y7();
        }
    }

    @qd.l
    public final o0.j u9() {
        if (!z()) {
            o0.j.f114495e.getClass();
            return o0.j.f114497g;
        }
        androidx.compose.ui.layout.j0 j0VarF = androidx.compose.ui.layout.k0.f(this);
        o0.e eVarK6 = k6();
        long jJ4 = J4(j6());
        int i10 = (int) (jJ4 >> 32);
        eVarK6.D(-Float.intBitsToFloat(i10));
        int i11 = (int) (jJ4 & 4294967295L);
        eVarK6.F(-Float.intBitsToFloat(i11));
        eVarK6.E(Float.intBitsToFloat(i10) + Z());
        eVarK6.C(Float.intBitsToFloat(i11) + t0());
        m1 m1Var = this;
        while (m1Var != j0VarF) {
            m1Var.v8(eVarK6, false, true);
            if (eVarK6.w()) {
                o0.j.f114495e.getClass();
                return o0.j.f114497g;
            }
            m1Var = m1Var.f34697w;
            Intrinsics.m(m1Var);
        }
        return o0.f.d(eVarK6);
    }

    public final boolean v5() {
        return this.M;
    }

    @qd.m
    public final m1 v6() {
        return this.f34696v;
    }

    public final void v8(@qd.l o0.e eVar, boolean z10, boolean z11) {
        y1 y1Var = this.Q1;
        if (y1Var != null) {
            if (this.f34699y) {
                if (z11) {
                    long jJ6 = j6();
                    long jG4 = G4(eVar, jJ6);
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jG4 >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jG4 & 4294967295L));
                    long jU1 = u1();
                    float f10 = (int) (jU1 >> 32);
                    int i10 = (int) (jJ6 >> 32);
                    float f11 = (int) (jU1 & 4294967295L);
                    int i11 = (int) (jJ6 & 4294967295L);
                    eVar.v(fIntBitsToFloat, fIntBitsToFloat2, Math.min(Float.intBitsToFloat(i10) + f10, Math.max(f10, Float.intBitsToFloat(i10) + fIntBitsToFloat)), Math.min(Float.intBitsToFloat(i11) + f11, Math.max(f11, Float.intBitsToFloat(i11) + fIntBitsToFloat2)));
                } else if (z10) {
                    eVar.v(0.0f, 0.0f, (int) (u1() >> 32), (int) (u1() & 4294967295L));
                }
                if (eVar.w()) {
                    return;
                }
            }
            y1Var.h(eVar, false);
        }
        float fL2 = (int) (L2() >> 32);
        eVar.D(eVar.k() + fL2);
        eVar.E(eVar.n() + fL2);
        float fL22 = (int) (L2() & 4294967295L);
        eVar.F(eVar.p() + fL22);
        eVar.C(eVar.c() + fL22);
    }

    @Override // androidx.compose.ui.layout.j0
    public long w0(@qd.l androidx.compose.ui.layout.j0 j0Var, long j10) {
        return S(j0Var, j10, true);
    }

    @Override // androidx.compose.ui.layout.j0
    @qd.m
    public final androidx.compose.ui.layout.j0 x0() {
        if (!z()) {
            u0.a.i("LayoutCoordinate operations are only valid when isAttached is true");
        }
        p7();
        return this.f34697w;
    }

    @Override // androidx.compose.ui.node.u0
    public boolean y2() {
        return this.D != null;
    }

    @qd.m
    public final m1 y6() {
        return this.f34697w;
    }

    public final void y8() throws Throwable {
        if (this.Q1 != null) {
            if (this.f34692p2 != null) {
                this.f34692p2 = null;
            }
            P9(this, null, false, 2, null);
            l0.X1(C5(), false, 1, null);
        }
    }

    @Override // androidx.compose.ui.layout.j0
    public boolean z() {
        return q6().Lb();
    }

    @Override // androidx.compose.ui.node.u0
    @qd.l
    public androidx.compose.ui.layout.g1 z2() {
        androidx.compose.ui.layout.g1 g1Var = this.D;
        if (g1Var != null) {
            return g1Var;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }
}