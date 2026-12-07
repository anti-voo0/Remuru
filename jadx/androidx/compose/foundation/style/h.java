package androidx.compose.foundation.style;

import androidx.collection.y1;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.s5;
import androidx.compose.ui.graphics.w4;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.f5;
import androidx.compose.ui.platform.k2;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r0;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.style.e;
import androidx.compose.ui.text.style.l;
import androidx.compose.ui.text.style.o;
import androidx.compose.ui.text.u0;
import androidx.compose.ui.text.v4;
import androidx.compose.ui.text.z3;
import androidx.compose.ui.unit.a0;
import androidx.compose.ui.unit.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: ResolvedStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000·\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0003\bÚ\u0001\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0082\b¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0010H\u0082\b¢\u0006\u0004\b\u001a\u0010\u0004J!\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0000H\u0000¢\u0006\u0004\b!\u0010 J\u0017\u0010#\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0000H\u0000¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0000H\u0000¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u0010H\u0000¢\u0006\u0004\b&\u0010\u0004J/\u0010,\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0014H\u0000¢\u0006\u0004\b,\u0010-J3\u00100\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00142\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.H\u0000¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u0000H\u0000¢\u0006\u0004\b3\u0010$J\u0017\u00106\u001a\u0002042\u0006\u00105\u001a\u000204H\u0000¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b<\u0010;J\u0017\u0010=\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b=\u0010;J\u0017\u0010>\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b>\u0010;J\u0017\u0010?\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b?\u0010;J\u0017\u0010@\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b@\u0010;J\u0017\u0010A\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bA\u0010;J/\u0010F\u001a\u00020\u00102\u0006\u0010B\u001a\u0002082\u0006\u0010C\u001a\u0002082\u0006\u0010D\u001a\u0002082\u0006\u0010E\u001a\u000208H\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010J\u001a\u00020\u00102\u0006\u0010H\u001a\u0002082\u0006\u0010I\u001a\u000208H\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bL\u0010;J\u0017\u0010M\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bM\u0010;J\u0017\u0010N\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bN\u0010;J\u0017\u0010O\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bO\u0010;J\u0017\u0010P\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bP\u0010;J\u0017\u0010Q\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bQ\u0010;J\u0017\u0010R\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bR\u0010;J/\u0010S\u001a\u00020\u00102\u0006\u0010B\u001a\u0002082\u0006\u0010C\u001a\u0002082\u0006\u0010D\u001a\u0002082\u0006\u0010E\u001a\u000208H\u0016¢\u0006\u0004\bS\u0010GJ\u001f\u0010T\u001a\u00020\u00102\u0006\u0010H\u001a\u0002082\u0006\u0010I\u001a\u000208H\u0016¢\u0006\u0004\bT\u0010KJ\u0017\u0010U\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bU\u0010;J\u0017\u0010W\u001a\u00020\u00102\u0006\u00109\u001a\u00020VH\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\u00102\u0006\u00109\u001a\u00020YH\u0016¢\u0006\u0004\bZ\u0010[J\u001f\u0010^\u001a\u00020\u00102\u0006\u0010\\\u001a\u0002082\u0006\u0010]\u001a\u00020VH\u0016¢\u0006\u0004\b^\u0010_J\u001f\u0010a\u001a\u00020\u00102\u0006\u0010\\\u001a\u0002082\u0006\u0010`\u001a\u00020YH\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bc\u0010;J\u0017\u0010d\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bd\u0010;J\u001f\u0010f\u001a\u00020\u00102\u0006\u0010\\\u001a\u0002082\u0006\u0010e\u001a\u000208H\u0016¢\u0006\u0004\bf\u0010KJ\u0017\u0010g\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bg\u0010;J\u0017\u0010i\u001a\u00020\u00102\u0006\u00109\u001a\u00020hH\u0016¢\u0006\u0004\bi\u0010XJ\u0017\u0010l\u001a\u00020\u00102\u0006\u0010k\u001a\u00020jH\u0016¢\u0006\u0004\bl\u0010;J\u0017\u0010m\u001a\u00020\u00102\u0006\u0010k\u001a\u00020jH\u0016¢\u0006\u0004\bm\u0010;J\u0017\u0010n\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bn\u0010;J\u0017\u0010o\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bo\u0010;J\u0017\u0010p\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bp\u0010;J\u0017\u0010q\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bq\u0010;J\u0017\u0010r\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\br\u0010;J\u0017\u0010s\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bs\u0010;J\u0017\u0010u\u001a\u00020\u00102\u0006\u0010t\u001a\u00020hH\u0016¢\u0006\u0004\bu\u0010XJ\u001f\u0010v\u001a\u00020\u00102\u0006\u0010\\\u001a\u0002082\u0006\u0010e\u001a\u000208H\u0016¢\u0006\u0004\bv\u0010KJ\u0017\u0010w\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bw\u0010;J\u0017\u0010x\u001a\u00020\u00102\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\bx\u0010;J\u0017\u0010y\u001a\u00020\u00102\u0006\u0010t\u001a\u00020hH\u0016¢\u0006\u0004\by\u0010XJ\u001f\u0010z\u001a\u00020\u00102\u0006\u0010\\\u001a\u0002082\u0006\u0010e\u001a\u000208H\u0016¢\u0006\u0004\bz\u0010KJ\u0017\u0010{\u001a\u00020\u00102\u0006\u00109\u001a\u00020jH\u0016¢\u0006\u0004\b{\u0010;J\u0017\u0010|\u001a\u00020\u00102\u0006\u00109\u001a\u00020jH\u0016¢\u0006\u0004\b|\u0010;J\u0017\u0010}\u001a\u00020\u00102\u0006\u00109\u001a\u00020jH\u0016¢\u0006\u0004\b}\u0010;J\u0017\u0010~\u001a\u00020\u00102\u0006\u00109\u001a\u00020jH\u0016¢\u0006\u0004\b~\u0010;J\u0017\u0010\u007f\u001a\u00020\u00102\u0006\u00109\u001a\u00020jH\u0016¢\u0006\u0004\b\u007f\u0010;J\u0019\u0010\u0080\u0001\u001a\u00020\u00102\u0006\u00109\u001a\u00020jH\u0016¢\u0006\u0005\b\u0080\u0001\u0010;J#\u0010\u0083\u0001\u001a\u00020\u00102\u0007\u0010\u0081\u0001\u001a\u00020j2\u0007\u0010\u0082\u0001\u001a\u00020jH\u0016¢\u0006\u0005\b\u0083\u0001\u0010KJ\u001b\u0010\u0086\u0001\u001a\u00020\u00102\b\u0010\u0085\u0001\u001a\u00030\u0084\u0001H\u0016¢\u0006\u0005\b\u0086\u0001\u0010XJ\u0019\u0010\u0087\u0001\u001a\u00020\u00102\u0006\u00109\u001a\u00020jH\u0016¢\u0006\u0005\b\u0087\u0001\u0010;J\u0019\u0010\u0088\u0001\u001a\u00020\u00102\u0006\u00109\u001a\u00020jH\u0016¢\u0006\u0005\b\u0088\u0001\u0010;J\u0019\u0010\u0089\u0001\u001a\u00020\u00102\u0006\u00109\u001a\u00020jH\u0016¢\u0006\u0005\b\u0089\u0001\u0010;J\u001a\u0010\u008b\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030\u008a\u0001H\u0016¢\u0006\u0005\b\u008b\u0001\u0010XJ\u001a\u0010\u008c\u0001\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u0014H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0019\u0010\u008e\u0001\u001a\u00020\u00102\u0006\u00109\u001a\u00020jH\u0016¢\u0006\u0005\b\u008e\u0001\u0010;J\u0019\u0010\u008f\u0001\u001a\u00020\u00102\u0006\u0010]\u001a\u00020VH\u0016¢\u0006\u0005\b\u008f\u0001\u0010XJ\u0019\u0010\u0090\u0001\u001a\u00020\u00102\u0006\u00109\u001a\u00020YH\u0016¢\u0006\u0005\b\u0090\u0001\u0010[J\u0019\u0010\u0091\u0001\u001a\u00020\u00102\u0006\u00109\u001a\u00020VH\u0016¢\u0006\u0005\b\u0091\u0001\u0010XJ\u0019\u0010\u0092\u0001\u001a\u00020\u00102\u0006\u00109\u001a\u00020YH\u0016¢\u0006\u0005\b\u0092\u0001\u0010[J\u001b\u0010\u0094\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030\u0093\u0001H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001a\u0010\u0096\u0001\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u0016H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J*\u0010\u009a\u0001\u001a\u00020\u00102\u000e\u0010\u0099\u0001\u001a\t\u0012\u0004\u0012\u00020j0\u0098\u00012\u0006\u00109\u001a\u00020\u0016H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J:\u0010\u009e\u0001\u001a\u00020\u00102\u000e\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020j0\u0098\u00012\u000e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020j0\u0098\u00012\u0006\u00109\u001a\u00020\u0016H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001b\u0010¡\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030 \u0001H\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J)\u0010¤\u0001\u001a\u00020\u00102\u0015\u00109\u001a\f\u0012\u0007\b\u0001\u0012\u00030 \u00010£\u0001\"\u00030 \u0001H\u0016¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u001b\u0010¦\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030 \u0001H\u0016¢\u0006\u0006\b¦\u0001\u0010¢\u0001J)\u0010§\u0001\u001a\u00020\u00102\u0015\u00109\u001a\f\u0012\u0007\b\u0001\u0012\u00030 \u00010£\u0001\"\u00030 \u0001H\u0016¢\u0006\u0006\b§\u0001\u0010¥\u0001J\u001a\u0010¨\u0001\u001a\u00020\u00102\u0006\u00109\u001a\u000204H\u0016¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0019\u0010ª\u0001\u001a\u00020\u00102\u0006\u00109\u001a\u00020VH\u0016¢\u0006\u0005\bª\u0001\u0010XJ\u0019\u0010«\u0001\u001a\u00020\u00102\u0006\u00109\u001a\u00020YH\u0016¢\u0006\u0005\b«\u0001\u0010[J\u001b\u0010\u00ad\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030¬\u0001H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001b\u0010°\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030¯\u0001H\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001b\u0010³\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030²\u0001H\u0016¢\u0006\u0006\b³\u0001\u0010´\u0001J\u001a\u0010¶\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030µ\u0001H\u0016¢\u0006\u0005\b¶\u0001\u0010XJ\u001a\u0010·\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030µ\u0001H\u0016¢\u0006\u0005\b·\u0001\u0010XJ\u001a\u0010¸\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030µ\u0001H\u0016¢\u0006\u0005\b¸\u0001\u0010XJ\u001a\u0010º\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030¹\u0001H\u0016¢\u0006\u0005\bº\u0001\u0010;J\u001b\u0010¼\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030»\u0001H\u0016¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u001b\u0010¿\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030¾\u0001H\u0016¢\u0006\u0006\b¿\u0001\u0010½\u0001J\u001b\u0010Á\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030À\u0001H\u0016¢\u0006\u0006\bÁ\u0001\u0010½\u0001J\u001b\u0010Ã\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030Â\u0001H\u0016¢\u0006\u0006\bÃ\u0001\u0010½\u0001J\u001b\u0010Å\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030Ä\u0001H\u0016¢\u0006\u0006\bÅ\u0001\u0010½\u0001J\u001b\u0010Ç\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030Æ\u0001H\u0016¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u001b\u0010Ê\u0001\u001a\u00020\u00102\u0007\u00109\u001a\u00030É\u0001H\u0016¢\u0006\u0006\bÊ\u0001\u0010½\u0001Jt\u0010Ð\u0001\u001a\u00020\u0010\"\u0005\b\u0000\u0010Ë\u00012\r\u0010\u000e\u001a\t\u0012\u0004\u0012\u00028\u00000Ì\u00012\u0006\u00109\u001a\u00020\u00162B\u0010\u0015\u001a>\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00028\u00000Ì\u0001¢\u0006\u000e\bÎ\u0001\u0012\t\bÏ\u0001\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u00130.¢\u0006\u000e\bÎ\u0001\u0012\t\bÏ\u0001\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00140Í\u0001H\u0016¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J*\u0010Ò\u0001\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0014H\u0000¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u0011\u0010Ô\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0005\bÔ\u0001\u0010\u0004R\u0019\u0010×\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u0019\u0010Ù\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ö\u0001R\u001b\u0010Ü\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u0019\u0010Þ\u0001\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Ö\u0001R\u0019\u0010á\u0001\u001a\u00020j8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u0019\u0010ã\u0001\u001a\u00020j8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010à\u0001R\u0018\u0010+\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u001a\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R'\u0010ë\u0001\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b3\u0010à\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0005\bê\u0001\u0010;R(\u0010ï\u0001\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bì\u0001\u0010à\u0001\u001a\u0006\bí\u0001\u0010é\u0001\"\u0005\bî\u0001\u0010;R(\u0010ó\u0001\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bð\u0001\u0010à\u0001\u001a\u0006\bñ\u0001\u0010é\u0001\"\u0005\bò\u0001\u0010;R(\u0010÷\u0001\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bô\u0001\u0010à\u0001\u001a\u0006\bõ\u0001\u0010é\u0001\"\u0005\bö\u0001\u0010;R(\u0010û\u0001\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bø\u0001\u0010à\u0001\u001a\u0006\bù\u0001\u0010é\u0001\"\u0005\bú\u0001\u0010;R(\u0010ÿ\u0001\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bü\u0001\u0010à\u0001\u001a\u0006\bý\u0001\u0010é\u0001\"\u0005\bþ\u0001\u0010;R(\u0010\u0083\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0080\u0002\u0010à\u0001\u001a\u0006\b\u0081\u0002\u0010é\u0001\"\u0005\b\u0082\u0002\u0010;R(\u0010\u0087\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0084\u0002\u0010à\u0001\u001a\u0006\b\u0085\u0002\u0010é\u0001\"\u0005\b\u0086\u0002\u0010;R(\u0010\u008b\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0088\u0002\u0010à\u0001\u001a\u0006\b\u0089\u0002\u0010é\u0001\"\u0005\b\u008a\u0002\u0010;R'\u0010\\\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u008c\u0002\u0010à\u0001\u001a\u0006\b\u008d\u0002\u0010é\u0001\"\u0005\b\u008e\u0002\u0010;R'\u0010e\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u008f\u0002\u0010à\u0001\u001a\u0006\b\u0090\u0002\u0010é\u0001\"\u0005\b\u0091\u0002\u0010;R(\u0010\u0095\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0092\u0002\u0010à\u0001\u001a\u0006\b\u0093\u0002\u0010é\u0001\"\u0005\b\u0094\u0002\u0010;R(\u0010\u0099\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0096\u0002\u0010à\u0001\u001a\u0006\b\u0097\u0002\u0010é\u0001\"\u0005\b\u0098\u0002\u0010;R(\u0010\u009d\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u009a\u0002\u0010à\u0001\u001a\u0006\b\u009b\u0002\u0010é\u0001\"\u0005\b\u009c\u0002\u0010;R&\u0010C\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b&\u0010à\u0001\u001a\u0006\b\u009e\u0002\u0010é\u0001\"\u0005\b\u009f\u0002\u0010;R(\u0010¢\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0081\u0001\u0010à\u0001\u001a\u0006\b \u0002\u0010é\u0001\"\u0005\b¡\u0002\u0010;R'\u0010E\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0082\u0001\u0010à\u0001\u001a\u0006\b£\u0002\u0010é\u0001\"\u0005\b¤\u0002\u0010;R(\u0010¨\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¥\u0002\u0010à\u0001\u001a\u0006\b¦\u0002\u0010é\u0001\"\u0005\b§\u0002\u0010;R(\u0010¬\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b©\u0002\u0010à\u0001\u001a\u0006\bª\u0002\u0010é\u0001\"\u0005\b«\u0002\u0010;R(\u0010°\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u00ad\u0002\u0010à\u0001\u001a\u0006\b®\u0002\u0010é\u0001\"\u0005\b¯\u0002\u0010;R(\u0010´\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b±\u0002\u0010à\u0001\u001a\u0006\b²\u0002\u0010é\u0001\"\u0005\b³\u0002\u0010;R(\u0010º\u0002\u001a\u00020V8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bµ\u0002\u0010¶\u0002\u001a\u0006\b·\u0002\u0010¸\u0002\"\u0005\b¹\u0002\u0010XR*\u0010À\u0002\u001a\u0004\u0018\u00010Y8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b»\u0002\u0010¼\u0002\u001a\u0006\b½\u0002\u0010¾\u0002\"\u0005\b¿\u0002\u0010[R(\u0010Ã\u0002\u001a\u00020V8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bà\u0001\u0010¶\u0002\u001a\u0006\bÁ\u0002\u0010¸\u0002\"\u0005\bÂ\u0002\u0010XR)\u0010Æ\u0002\u001a\u0004\u0018\u00010Y8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u001f\u0010¼\u0002\u001a\u0006\bÄ\u0002\u0010¾\u0002\"\u0005\bÅ\u0002\u0010[R(\u0010Ê\u0002\u001a\u00020V8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÇ\u0002\u0010¶\u0002\u001a\u0006\bÈ\u0002\u0010¸\u0002\"\u0005\bÉ\u0002\u0010XR*\u0010Í\u0002\u001a\u0004\u0018\u00010Y8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÖ\u0001\u0010¼\u0002\u001a\u0006\bË\u0002\u0010¾\u0002\"\u0005\bÌ\u0002\u0010[R)\u0010Ò\u0002\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÎ\u0002\u0010å\u0001\u001a\u0006\bÏ\u0002\u0010Ð\u0002\"\u0006\bÑ\u0002\u0010\u008d\u0001R)\u0010×\u0002\u001a\u00030\u0093\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b!\u0010Ó\u0002\u001a\u0006\bÔ\u0002\u0010Õ\u0002\"\u0006\bÖ\u0002\u0010\u0095\u0001R(\u0010Û\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bØ\u0002\u0010à\u0001\u001a\u0006\bÙ\u0002\u0010é\u0001\"\u0005\bÚ\u0002\u0010;R(\u0010ß\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÜ\u0002\u0010à\u0001\u001a\u0006\bÝ\u0002\u0010é\u0001\"\u0005\bÞ\u0002\u0010;R'\u0010â\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u001d\u0010à\u0001\u001a\u0006\bà\u0002\u0010é\u0001\"\u0005\bá\u0002\u0010;R(\u0010å\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bå\u0001\u0010à\u0001\u001a\u0006\bã\u0002\u0010é\u0001\"\u0005\bä\u0002\u0010;R(\u0010é\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bæ\u0002\u0010à\u0001\u001a\u0006\bç\u0002\u0010é\u0001\"\u0005\bè\u0002\u0010;R(\u0010ì\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bË\u0002\u0010à\u0001\u001a\u0006\bê\u0002\u0010é\u0001\"\u0005\bë\u0002\u0010;R(\u0010ð\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bí\u0002\u0010à\u0001\u001a\u0006\bî\u0002\u0010é\u0001\"\u0005\bï\u0002\u0010;R'\u0010ó\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b:\u0010à\u0001\u001a\u0006\bñ\u0002\u0010é\u0001\"\u0005\bò\u0002\u0010;R)\u0010÷\u0002\u001a\u00030\u008a\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bô\u0002\u0010¶\u0002\u001a\u0006\bõ\u0002\u0010¸\u0002\"\u0005\bö\u0002\u0010XR(\u0010û\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bø\u0002\u0010à\u0001\u001a\u0006\bù\u0002\u0010é\u0001\"\u0005\bú\u0002\u0010;R(\u0010ÿ\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bü\u0002\u0010à\u0001\u001a\u0006\bý\u0002\u0010é\u0001\"\u0005\bþ\u0002\u0010;R(\u0010\u0083\u0003\u001a\u00020V8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0080\u0003\u0010¶\u0002\u001a\u0006\b\u0081\u0003\u0010¸\u0002\"\u0005\b\u0082\u0003\u0010XR*\u0010\u0087\u0003\u001a\u0004\u0018\u00010Y8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0084\u0003\u0010¼\u0002\u001a\u0006\b\u0085\u0003\u0010¾\u0002\"\u0005\b\u0086\u0003\u0010[R,\u0010\u008d\u0003\u001a\u0005\u0018\u00010¯\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0088\u0003\u0010\u0089\u0003\u001a\u0006\b\u008a\u0003\u0010\u008b\u0003\"\u0006\b\u008c\u0003\u0010±\u0001R,\u0010\u0092\u0003\u001a\u0005\u0018\u00010²\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008e\u0003\u0010\u008f\u0003\u001a\u0006\b\u0084\u0003\u0010\u0090\u0003\"\u0006\b\u0091\u0003\u0010´\u0001R)\u0010\u0096\u0003\u001a\u00030µ\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0093\u0003\u0010¶\u0002\u001a\u0006\b\u0094\u0003\u0010¸\u0002\"\u0005\b\u0095\u0003\u0010XR)\u0010\u009a\u0003\u001a\u00030µ\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0097\u0003\u0010¶\u0002\u001a\u0006\b\u0098\u0003\u0010¸\u0002\"\u0005\b\u0099\u0003\u0010XR)\u0010\u009d\u0003\u001a\u00030µ\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u009e\u0002\u0010¶\u0002\u001a\u0006\b\u009b\u0003\u0010¸\u0002\"\u0005\b\u009c\u0003\u0010XR)\u0010¡\u0003\u001a\u00030¹\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u009e\u0003\u0010à\u0001\u001a\u0006\b\u009f\u0003\u0010é\u0001\"\u0005\b \u0003\u0010;R*\u0010¦\u0003\u001a\u00030»\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¢\u0003\u0010Ö\u0001\u001a\u0006\b£\u0003\u0010¤\u0003\"\u0006\b¥\u0003\u0010½\u0001R(\u0010¨\u0003\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b|\u0010Ö\u0001\u001a\u0006\b\u0080\u0003\u0010¤\u0003\"\u0006\b§\u0003\u0010½\u0001R,\u0010°\u0003\u001a\u0005\u0018\u00010©\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bª\u0003\u0010«\u0003\u001a\u0006\b¬\u0003\u0010\u00ad\u0003\"\u0006\b®\u0003\u0010¯\u0003R,\u0010´\u0003\u001a\u0005\u0018\u00010©\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b±\u0003\u0010«\u0003\u001a\u0006\b²\u0003\u0010\u00ad\u0003\"\u0006\b³\u0003\u0010¯\u0003R\u0018\u0010¶\u0003\u001a\u00020\t8Â\u0002X\u0082\u0004¢\u0006\b\u001a\u0006\bµ\u0003\u0010¤\u0003R\u001e\u0010º\u0003\u001a\t\u0012\u0004\u0012\u00020\u00060·\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b¸\u0003\u0010¹\u0003R\u0016\u0010*\u001a\u00020j8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÕ\u0001\u0010é\u0001R\u0017\u0010¼\u0003\u001a\u00020j8VX\u0096\u0004¢\u0006\b\u001a\u0006\b»\u0003\u0010é\u0001R\u0016\u0010/\u001a\u00020.8VX\u0096\u0004¢\u0006\b\u001a\u0006\b½\u0003\u0010¾\u0003R)\u0010Á\u0003\u001a\u00028\u0000\"\u0005\b\u0000\u0010Ë\u0001*\t\u0012\u0004\u0012\u00028\u00000¿\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bË\u0001\u0010À\u0003R\u0018\u0010Ã\u0003\u001a\u00030¾\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÂ\u0003\u0010¤\u0003R\u0018\u0010Å\u0003\u001a\u00030À\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÄ\u0003\u0010¤\u0003R\u0018\u0010Æ\u0003\u001a\u00030Â\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bü\u0002\u0010¤\u0003R\u0018\u0010È\u0003\u001a\u00030Ä\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÇ\u0003\u0010¤\u0003R\u0018\u0010Ë\u0003\u001a\u00030Æ\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÉ\u0003\u0010Ê\u0003R\u0017\u0010Í\u0003\u001a\u00020\u00148@X\u0080\u0004¢\u0006\b\u001a\u0006\bÌ\u0003\u0010Ð\u0002R\u0018\u0010Ï\u0003\u001a\u00030É\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÎ\u0003\u0010¤\u0003R\u0018\u0010Ò\u0003\u001a\u00030¬\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÐ\u0003\u0010Ñ\u0003¨\u0006Ó\u0003"}, d2 = {"Landroidx/compose/foundation/style/h;", "Landroidx/compose/foundation/style/a0;", "Landroidx/compose/ui/platform/k2;", "<init>", "()V", "", "Landroidx/compose/ui/platform/f5;", "h7", "()Ljava/util/List;", "", "index", "Landroidx/collection/y1;", "w3", "(I)Landroidx/collection/y1;", "key", "Lkotlin/Function0;", "", "block", "p3", "(ILkotlin/jvm/functions/Function0;)V", "", "active", "Landroidx/compose/foundation/style/k;", "style", "u3", "(IZLandroidx/compose/foundation/style/k;)V", "c7", "other", "filterFlags", "Y", "(Landroidx/compose/foundation/style/h;I)I", "G", "()Landroidx/compose/foundation/style/h;", "M", "target", "P", "(Landroidx/compose/foundation/style/h;)V", "S", "w", "Landroidx/compose/foundation/style/z;", "node", "Landroidx/compose/ui/unit/e;", "density", "animating", "C3", "(Landroidx/compose/foundation/style/k;Landroidx/compose/foundation/style/z;Landroidx/compose/ui/unit/e;Z)V", "Landroidx/compose/foundation/style/c0;", "state", "E3", "(Landroidx/compose/foundation/style/k;Landroidx/compose/ui/unit/e;ZLandroidx/compose/foundation/style/c0;)V", "source", "i", "Landroidx/compose/ui/text/v4;", "fallback", "f7", "(Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;", "Landroidx/compose/ui/unit/i;", "value", "p2", "(F)V", "l7", "l3", "Ja", "Y8", "K9", "M6", "start", "top", "end", "bottom", "A9", "(FFFF)V", "horizontal", "vertical", "i5", "(FF)V", "r6", "g8", "P5", "y5", "R4", "D7", "a2", "T4", "V3", "j1", "Landroidx/compose/ui/graphics/h2;", "mb", "(J)V", "Landroidx/compose/ui/graphics/x1;", "D9", "(Landroidx/compose/ui/graphics/x1;)V", "width", "color", "u8", "(FJ)V", "brush", "b6", "(FLandroidx/compose/ui/graphics/x1;)V", "T1", "E6", "height", "f2", "S8", "Landroidx/compose/ui/unit/m;", "B0", "", "fraction", "S3", "O5", "w5", "M3", "c1", "o8", "W2", "W0", "size", "S7", "p9", "N0", "n9", "o5", "I3", "e6", "I2", "v2", "H6", "m4", "t5", "x", "y", "N8", "Lo0/g;", "offset", "g1", "R3", "r3", "R2", "Landroidx/compose/ui/graphics/s5;", "H4", "h6", "(Z)V", "m8", "Y1", "a5", "F7", "S6", "Landroidx/compose/ui/graphics/j5;", "D1", "(Landroidx/compose/ui/graphics/j5;)V", "Ia", "(Landroidx/compose/foundation/style/k;)V", "Landroidx/compose/animation/core/n;", "spec", "j3", "(Landroidx/compose/animation/core/n;Landroidx/compose/foundation/style/k;)V", "toSpec", "fromSpec", "X8", "(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/foundation/style/k;)V", "Landroidx/compose/ui/graphics/shadow/l;", "A0", "(Landroidx/compose/ui/graphics/shadow/l;)V", "", "r7", "([Landroidx/compose/ui/graphics/shadow/l;)V", "c6", "r2", "I0", "(Landroidx/compose/ui/text/v4;)V", "Y3", "N6", "Landroidx/compose/ui/text/style/n;", "l1", "(Landroidx/compose/ui/text/style/n;)V", "Landroidx/compose/ui/text/font/y;", "I7", "(Landroidx/compose/ui/text/font/y;)V", "Landroidx/compose/ui/text/style/w;", "L6", "(Landroidx/compose/ui/text/style/w;)V", "Landroidx/compose/ui/unit/a0;", "s1", "o9", "y1", "Landroidx/compose/ui/text/style/a;", "j7", "Landroidx/compose/ui/text/style/g;", "x6", "(I)V", "Landroidx/compose/ui/text/font/q0;", "E9", "Landroidx/compose/ui/text/style/l;", "M1", "Landroidx/compose/ui/text/style/o;", "p5", "Landroidx/compose/ui/text/style/e;", "u5", "Landroidx/compose/ui/text/font/v0;", "N7", "(Landroidx/compose/ui/text/font/v0;)V", "Landroidx/compose/ui/text/font/r0;", "D6", "T", "Landroidx/compose/foundation/style/d0;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "x5", "(Landroidx/compose/foundation/style/d0;Landroidx/compose/foundation/style/k;Lkotlin/jvm/functions/Function2;)V", "e7", "(Landroidx/compose/foundation/style/z;Landroidx/compose/ui/unit/e;Z)V", "b0", "a", "I", "compositeHash", "b", "currentIndex", "c", "Landroidx/collection/y1;", "indexStack", "d", "flags", "e", "F", "_density", "f", "_fontScale", "g", "Z", "h", "Landroidx/compose/foundation/style/z;", "H0", "()F", "y4", "contentPaddingStart", "j", "F0", "v4", "contentPaddingEnd", "k", "L0", "C4", "contentPaddingTop", "l", "E0", "s4", "contentPaddingBottom", "m", "Y0", "J4", "externalPaddingStart", "n", "U0", "G4", "externalPaddingEnd", "o", "Z0", "L4", "externalPaddingTop", "p", "Q0", "F4", "externalPaddingBottom", "q", "t0", "e4", "borderWidth", "r", "k3", "K6", "s", "t1", "g5", "t", "m3", "P6", "widthFraction", "u", "u1", "h5", "heightFraction", "v", "A1", "l5", "left", "F2", "y6", "R1", "W5", "right", "w0", "l4", "z", "N1", "I5", "minHeight", "A", "J1", "v5", "maxHeight", "B", "P1", "Q5", "minWidth", "C", "L1", "H5", "maxWidth", "D", "J", "r0", "()J", "b4", "borderColor", "E", "Landroidx/compose/ui/graphics/x1;", "q0", "()Landroidx/compose/ui/graphics/x1;", "a4", "borderBrush", "h0", "X3", "backgroundColor", "e0", "W3", "backgroundBrush", "H", "q1", "c5", "foregroundColor", "p1", "b5", "foregroundBrush", "L", "y0", "()Z", "p4", "clip", "Landroidx/compose/ui/graphics/j5;", "k2", "()Landroidx/compose/ui/graphics/j5;", "q6", "shape", "Q", "c0", "L3", "alpha", "X", "g2", "k6", "scaleX", "j2", "n6", "scaleY", "b3", "F6", "translationX", "p0", "g3", "I6", "translationY", "S1", "Y5", "rotationX", "Q1", "V1", "g6", "rotationY", "c2", "j6", "rotationZ", "w2", "L2", "A6", "transformOrigin", "x2", "x0", "n4", "cameraDistance", "y2", "n3", "X6", "zIndex", "z2", "C0", "r4", "contentColor", "A2", "z0", "q4", "contentBrush", "B2", "Landroidx/compose/ui/text/font/y;", "a1", "()Landroidx/compose/ui/text/font/y;", "N4", "fontFamily", "C2", "Landroidx/compose/ui/text/style/w;", "()Landroidx/compose/ui/text/style/w;", "v6", "textIndent", "D2", "b1", "Z4", "fontSize", "E2", "H1", "s5", "lineHeight", "B1", "m5", "letterSpacing", "G2", "j0", "Z3", "baselineShift", "H2", "C1", "()I", "q5", "lineBreak", "u6", "textEnums", "", "J2", "Ljava/lang/Object;", "P0", "()Ljava/lang/Object;", "E4", "(Ljava/lang/Object;)V", "dropShadow", "K2", "w1", "k5", "innerShadow", "M0", "currentCompositeHash", "Lkotlin/sequences/Sequence;", "O", "()Lkotlin/sequences/Sequence;", "inspectableElements", "s0", "fontScale", "getState", "()Landroidx/compose/foundation/style/c0;", "Landroidx/compose/runtime/r0;", "(Landroidx/compose/runtime/r0;)Ljava/lang/Object;", "currentValue", "f1", "fontStyle", "l2", "textAlign", "textDirection", "v1", "hyphens", "m1", "()Landroidx/compose/ui/text/font/v0;", "fontWeight", "v3", "isFontWeightSpecified", "k1", "fontSynthesis", "q2", "()Landroidx/compose/ui/text/style/n;", "textDecoration", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nResolvedStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResolvedStyle.kt\nandroidx/compose/foundation/style/ResolvedStyle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ResolvedStyle.kt\nandroidx/compose/foundation/style/ResolvedStyleKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 6 LineBreak.kt\nandroidx/compose/ui/text/style/LineBreakKt\n+ 7 BaselineShift.kt\nandroidx/compose/ui/text/style/BaselineShiftKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 IntList.kt\nandroidx/collection/IntList\n+ 12 Hyphens.kt\nandroidx/compose/ui/text/style/HyphensKt\n+ 13 TextDirection.kt\nandroidx/compose/ui/text/style/TextDirectionKt\n+ 14 TextAlign.kt\nandroidx/compose/ui/text/style/TextAlignKt\n*L\n1#1,1452:1\n1117#1,6:1526\n1140#1:1532\n1123#1:1533\n1124#1,2:1536\n1117#1,7:1578\n1124#1,2:1587\n1136#1,2:1589\n1#2:1453\n1347#3:1454\n1343#3:1456\n1343#3:1463\n1343#3:1470\n1339#3:1477\n1335#3:1478\n1353#3,13:1480\n1343#3:1495\n1343#3:1502\n1343#3:1510\n1335#3:1517\n1382#3:1534\n1369#3:1562\n1369#3:1563\n1369#3:1564\n1369#3:1565\n1369#3:1566\n1369#3:1567\n1369#3:1568\n1369#3:1569\n1373#3:1570\n1373#3:1571\n1373#3:1572\n1373#3:1573\n1373#3:1574\n1380#3:1575\n1382#3:1576\n1382#3:1585\n635#4:1455\n646#4:1493\n635#4:1494\n635#4:1519\n635#4:1538\n247#5,6:1457\n247#5,6:1464\n247#5,6:1471\n247#5,6:1496\n247#5,6:1503\n247#5,6:1511\n247#5,6:1539\n247#5,6:1545\n247#5,6:1552\n83#6:1479\n83#6:1518\n83#6:1558\n56#7:1509\n56#7:1551\n65#8:1520\n69#8:1523\n60#9:1521\n70#9:1524\n23#10:1522\n23#10:1525\n65#11:1535\n65#11:1577\n65#11:1586\n114#12:1559\n106#13:1560\n113#14:1561\n*S KotlinDebug\n*F\n+ 1 ResolvedStyle.kt\nandroidx/compose/foundation/style/ResolvedStyle\n*L\n899#1:1526,6\n906#1:1532\n899#1:1533\n899#1:1536,2\n1129#1:1578,7\n1129#1:1587,2\n1131#1:1589,2\n375#1:1454\n379#1:1456\n380#1:1463\n381#1:1470\n382#1:1477\n383#1:1478\n384#1:1480,13\n395#1:1495\n403#1:1502\n418#1:1510\n422#1:1517\n899#1:1534\n961#1:1562\n967#1:1563\n970#1:1564\n973#1:1565\n976#1:1566\n979#1:1567\n984#1:1568\n990#1:1569\n1050#1:1570\n1055#1:1571\n1060#1:1572\n1065#1:1573\n1071#1:1574\n1114#1:1575\n1123#1:1576\n1129#1:1585\n375#1:1455\n394#1:1493\n394#1:1494\n474#1:1519\n940#1:1538\n379#1:1457,6\n380#1:1464,6\n381#1:1471,6\n395#1:1496,6\n403#1:1503,6\n418#1:1511,6\n941#1:1539,6\n942#1:1545,6\n952#1:1552,6\n383#1:1479\n422#1:1518\n953#1:1558\n405#1:1509\n945#1:1551\n814#1:1520\n815#1:1523\n814#1:1521\n815#1:1524\n814#1:1522\n815#1:1525\n899#1:1535\n1123#1:1577\n1129#1:1586\n954#1:1559\n955#1:1560\n956#1:1561\n*E\n"})
public final class h implements a0, k2 {
    public static final int L2 = 0;

    @qd.m
    private x1 A2;

    @qd.m
    private androidx.compose.ui.text.font.y B2;

    @qd.m
    private androidx.compose.ui.text.style.w C2;
    private long D;
    private long D2;

    @qd.m
    private x1 E;
    private long E2;
    private long F;
    private long F2;

    @qd.m
    private x1 G;
    private float G2;
    private long H;
    private int H2;

    @qd.m
    private x1 I;
    private int I2;

    @qd.m
    private Object J2;

    @qd.m
    private Object K2;
    private boolean L;

    @qd.l
    private j5 M;
    private float Q;
    private float Q1;
    private float X;
    private float Y;
    private float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private y1 f12901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    public int f12902d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f12905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private z f12906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f12907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f12908j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f12909k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f12910l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f12911m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f12912n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f12913o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f12914p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f12915p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private float f12916p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private float f12917p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f12918q;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private long f12925w2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private float f12927x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private float f12929y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private long f12931z2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f12903e = 1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f12904f = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f12919r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f12920s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f12921t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f12922u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f12923v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f12924w = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f12926x = Float.NaN;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f12928y = Float.NaN;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f12930z = Float.NaN;
    private float A = Float.NaN;
    private float B = Float.NaN;
    private float C = Float.NaN;

    public h() {
        h2.a aVar = h2.f32494b;
        aVar.getClass();
        this.D = h2.f32495c;
        aVar.getClass();
        this.F = h2.f32506n;
        aVar.getClass();
        this.H = h2.f32507o;
        this.M = w4.a();
        this.Q = 1.0f;
        this.X = 1.0f;
        this.Y = 1.0f;
        s5.f32902b.getClass();
        this.f12925w2 = s5.f32903c;
        this.f12927x2 = 1.0f;
        aVar.getClass();
        this.f12931z2 = h2.f32507o;
        a0.a aVar2 = androidx.compose.ui.unit.a0.f37194b;
        aVar2.getClass();
        this.D2 = androidx.compose.ui.unit.a0.f37196d;
        aVar2.getClass();
        this.E2 = androidx.compose.ui.unit.a0.f37196d;
        aVar2.getClass();
        this.F2 = androidx.compose.ui.unit.a0.f37196d;
        androidx.compose.ui.text.style.a.f36984b.getClass();
        this.G2 = androidx.compose.ui.text.style.a.f36988f;
        androidx.compose.ui.text.style.g.f36998b.getClass();
        this.H2 = androidx.compose.ui.text.style.g.f37002f;
    }

    public static /* synthetic */ void H3(h hVar, k kVar, androidx.compose.ui.unit.e eVar, boolean z10, c0 c0Var, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            c0Var = null;
        }
        hVar.E3(kVar, eVar, z10, c0Var);
    }

    private final int M0() {
        return this.f12899a ^ this.f12900b;
    }

    public static /* synthetic */ int Z(h hVar, h hVar2, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = -1;
        }
        return hVar.Y(hVar2, i10);
    }

    private final void c7() {
        this.f12900b++;
    }

    private final List<f5> h7() {
        ArrayList arrayList = new ArrayList();
        h hVar = j.f12933b;
        float f10 = hVar.f12907i;
        float f11 = this.f12907i;
        if (f10 != f11) {
            k7(arrayList, "contentPaddingStart", Float.valueOf(f11));
        }
        float f12 = hVar.f12908j;
        float f13 = this.f12908j;
        if (f12 != f13) {
            k7(arrayList, "contentPaddingEnd", Float.valueOf(f13));
        }
        float f14 = hVar.f12909k;
        float f15 = this.f12909k;
        if (f14 != f15) {
            k7(arrayList, "contentPaddingTop", Float.valueOf(f15));
        }
        float f16 = hVar.f12910l;
        float f17 = this.f12910l;
        if (f16 != f17) {
            k7(arrayList, "contentPaddingBottom", Float.valueOf(f17));
        }
        float f18 = hVar.f12911m;
        float f19 = this.f12911m;
        if (f18 != f19) {
            k7(arrayList, "externalPaddingStart", Float.valueOf(f19));
        }
        float f20 = hVar.f12912n;
        float f21 = this.f12912n;
        if (f20 != f21) {
            k7(arrayList, "externalPaddingEnd", Float.valueOf(f21));
        }
        float f22 = hVar.f12913o;
        float f23 = this.f12913o;
        if (f22 != f23) {
            k7(arrayList, "externalPaddingTop", Float.valueOf(f23));
        }
        float f24 = hVar.f12914p;
        float f25 = this.f12914p;
        if (f24 != f25) {
            k7(arrayList, "externalPaddingBottom", Float.valueOf(f25));
        }
        float f26 = hVar.f12918q;
        float f27 = this.f12918q;
        if (f26 != f27) {
            k7(arrayList, "borderWidth", Float.valueOf(f27));
        }
        float f28 = hVar.f12919r;
        float f29 = this.f12919r;
        if (f28 != f29) {
            k7(arrayList, "width", Float.valueOf(f29));
        }
        float f30 = hVar.f12920s;
        float f31 = this.f12920s;
        if (f30 != f31) {
            k7(arrayList, "height", Float.valueOf(f31));
        }
        if (Float.floatToRawIntBits(hVar.f12921t) != Float.floatToRawIntBits(this.f12921t)) {
            k7(arrayList, "widthFraction", Float.valueOf(this.f12921t));
        }
        if (Float.floatToRawIntBits(hVar.f12922u) != Float.floatToRawIntBits(this.f12922u)) {
            k7(arrayList, "heightFraction", Float.valueOf(this.f12922u));
        }
        float f32 = hVar.Q;
        float f33 = this.Q;
        if (f32 != f33) {
            k7(arrayList, "alpha", Float.valueOf(f33));
        }
        float f34 = hVar.X;
        float f35 = this.X;
        if (f34 != f35) {
            k7(arrayList, "scaleX", Float.valueOf(f35));
        }
        float f36 = hVar.Y;
        float f37 = this.Y;
        if (f36 != f37) {
            k7(arrayList, "scaleY", Float.valueOf(f37));
        }
        float f38 = hVar.Z;
        float f39 = this.Z;
        if (f38 != f39) {
            k7(arrayList, "translationX", Float.valueOf(f39));
        }
        float f40 = hVar.f12915p0;
        float f41 = this.f12915p0;
        if (f40 != f41) {
            k7(arrayList, "translationY", Float.valueOf(f41));
        }
        float f42 = hVar.f12916p1;
        float f43 = this.f12916p1;
        if (f42 != f43) {
            k7(arrayList, "rotationX", Float.valueOf(f43));
        }
        float f44 = hVar.Q1;
        float f45 = this.Q1;
        if (f44 != f45) {
            k7(arrayList, "rotationY", Float.valueOf(f45));
        }
        float f46 = hVar.f12917p2;
        float f47 = this.f12917p2;
        if (f46 != f47) {
            k7(arrayList, "rotationZ", Float.valueOf(f47));
        }
        if (!s5.i(hVar.f12925w2, this.f12925w2)) {
            k7(arrayList, "transformOrigin", s5.b(this.f12925w2));
        }
        float f48 = hVar.f12929y2;
        float f49 = this.f12929y2;
        if (f48 != f49) {
            k7(arrayList, "zIndex", Float.valueOf(f49));
        }
        float f50 = hVar.f12927x2;
        float f51 = this.f12927x2;
        if (f50 != f51) {
            k7(arrayList, "cameraDistance", Float.valueOf(f51));
        }
        if (!ULong.o(hVar.D, this.D)) {
            k7(arrayList, "borderColor", h2.n(this.D));
        }
        if (!Intrinsics.g(hVar.E, this.E)) {
            k7(arrayList, "borderBrush", this.E);
        }
        if (!ULong.o(hVar.F, this.F)) {
            k7(arrayList, "backgroundColor", h2.n(this.F));
        }
        if (!Intrinsics.g(hVar.G, this.G)) {
            k7(arrayList, "backgroundBrush", this.G);
        }
        if (!Intrinsics.g(hVar.I, this.I)) {
            k7(arrayList, "foregroundBrush", this.I);
        }
        boolean z10 = hVar.L;
        boolean z11 = this.L;
        if (z10 != z11) {
            k7(arrayList, "clip", Boolean.valueOf(z11));
        }
        if (!Intrinsics.g(hVar.M, this.M)) {
            k7(arrayList, "shape", this.M);
        }
        if (hVar.f12931z2 != 16) {
            k7(arrayList, "contentColor", h2.n(this.f12931z2));
        }
        if (!Intrinsics.g(hVar.A2, this.G)) {
            k7(arrayList, "contentBrush", this.A2);
        }
        if (!Intrinsics.g(hVar.B2, this.B2)) {
            k7(arrayList, "fontFamily", this.B2);
        }
        if (!Intrinsics.g(hVar.C2, this.C2)) {
            k7(arrayList, "textIndent", this.C2);
        }
        if (!androidx.compose.ui.unit.a0.j(hVar.D2, this.D2)) {
            k7(arrayList, "fontSize", androidx.compose.ui.unit.a0.c(this.D2));
        }
        if (!androidx.compose.ui.unit.a0.j(hVar.E2, this.E2)) {
            k7(arrayList, "lineHeight", androidx.compose.ui.unit.a0.c(this.E2));
        }
        if (!androidx.compose.ui.unit.a0.j(hVar.F2, this.F2)) {
            k7(arrayList, "letterSpacing", androidx.compose.ui.unit.a0.c(this.F2));
        }
        if (!androidx.compose.ui.text.style.a.h(hVar.G2, this.G2)) {
            k7(arrayList, "baselineShift", androidx.compose.ui.text.style.a.e(this.G2));
        }
        if (!androidx.compose.ui.text.style.g.k(hVar.H2, this.H2)) {
            k7(arrayList, "lineBreak", androidx.compose.ui.text.style.g.e(this.H2));
        }
        if (hVar.l2() != l2()) {
            k7(arrayList, "textAlign", androidx.compose.ui.text.style.l.h(l2()));
        }
        if (hVar.y2() != y2()) {
            k7(arrayList, "textDirection", androidx.compose.ui.text.style.o.g(y2()));
        }
        if (hVar.v1() != v1()) {
            k7(arrayList, "hyphens", androidx.compose.ui.text.style.e.d(v1()));
        }
        if (hVar.f1() != f1()) {
            k7(arrayList, "fontStyle", q0.c(f1()));
        }
        if (!hVar.m1().equals(m1())) {
            k7(arrayList, "fontWeight", m1());
        }
        if (hVar.k1() != k1()) {
            k7(arrayList, "fontSynthesis", r0.e(k1()));
        }
        if (!Intrinsics.g(hVar.q2(), q2())) {
            k7(arrayList, "textDecoration", q2());
        }
        return arrayList;
    }

    private static final boolean k7(List<f5> list, String str, Object obj) {
        return list.add(new f5(str, obj));
    }

    private final void p3(int i10, Function0<Unit> function0) {
        int i11 = this.f12900b;
        int i12 = i10 ^ i11;
        this.f12899a = j.I(this.f12899a, i12);
        y1 y1VarW3 = w3(i11);
        this.f12900b = 0;
        function0.invoke();
        this.f12900b = y1VarW3.s0(y1VarW3.f6066b - 1) + 1;
        this.f12899a = j.J(this.f12899a, i12);
    }

    private final void u3(int i10, boolean z10, k kVar) {
        if (!z10) {
            this.f12900b++;
            return;
        }
        int i11 = this.f12900b;
        int i12 = i10 ^ i11;
        this.f12899a = j.I(this.f12899a, i12);
        y1 y1VarW3 = w3(i11);
        this.f12900b = 0;
        kVar.a(this);
        this.f12900b = y1VarW3.s0(y1VarW3.f6066b - 1) + 1;
        this.f12899a = j.J(this.f12899a, i12);
    }

    private final y1 w3(int i10) {
        y1 y1Var = this.f12901c;
        if (y1Var == null) {
            y1Var = new y1(0, 1, null);
            this.f12901c = y1Var;
        }
        y1Var.b0(i10);
        return y1Var;
    }

    @Override // androidx.compose.foundation.style.a0
    public void A0(@qd.l androidx.compose.ui.graphics.shadow.l lVar) {
        this.J2 = lVar;
        this.f12902d |= 2;
    }

    public final float A1() {
        return this.f12923v;
    }

    @qd.m
    public final androidx.compose.ui.text.style.w A2() {
        return this.C2;
    }

    public final void A6(long j10) {
        this.f12925w2 = j10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void A9(float f10, float f11, float f12, float f13) {
        this.f12902d |= 1;
        this.f12909k = f8(f11);
        this.f12908j = f8(f12);
        this.f12910l = f8(f13);
        this.f12907i = f8(f10);
    }

    @Override // androidx.compose.foundation.style.a0
    public void B0(long j10) {
        this.f12902d |= 8;
        this.f12919r = androidx.compose.ui.unit.m.p(j10) * this.f12903e;
        this.f12921t = Float.NaN;
        this.f12920s = androidx.compose.ui.unit.m.m(j10) * this.f12903e;
        this.f12922u = Float.NaN;
    }

    public final long B1() {
        return this.F2;
    }

    public final long C0() {
        return this.f12931z2;
    }

    public final int C1() {
        return this.H2;
    }

    public final void C3(@qd.l k kVar, @qd.l z zVar, @qd.l androidx.compose.ui.unit.e eVar, boolean z10) {
        e7(zVar, eVar, z10);
        kVar.a(this);
        b0();
    }

    public final void C4(float f10) {
        this.f12909k = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void D1(@qd.l j5 j5Var) {
        this.f12902d |= 6;
        this.M = j5Var;
    }

    @Override // androidx.compose.foundation.style.a0
    public void D6(int i10) {
        this.f12902d |= 32;
        this.I2 = (((i10 & 7) | 8) << 10) | this.I2;
    }

    @Override // androidx.compose.foundation.style.a0
    public void D7(float f10) {
        this.f12902d |= 8;
        float fF8 = f8(f10);
        this.f12913o = fF8;
        this.f12914p = fF8;
    }

    @Override // androidx.compose.foundation.style.a0
    public void D9(@qd.l x1 x1Var) {
        this.f12902d |= 2;
        this.E = x1Var;
        h2.f32494b.getClass();
        this.D = h2.f32507o;
    }

    public final float E0() {
        return this.f12910l;
    }

    public final void E3(@qd.l k kVar, @qd.l androidx.compose.ui.unit.e eVar, boolean z10, @qd.m c0 c0Var) {
        this.f12900b = 0;
        this.f12899a = 0;
        this.f12906h = new z(c0Var, kVar);
        this.f12903e = eVar.a();
        this.f12905g = z10;
        kVar.a(this);
        b0();
    }

    public final void E4(@qd.m Object obj) {
        this.J2 = obj;
    }

    @Override // androidx.compose.foundation.style.a0
    public void E6(float f10) {
        this.f12902d |= 8;
        this.f12920s = f10 * this.f12903e;
        this.f12922u = Float.NaN;
    }

    @Override // androidx.compose.foundation.style.a0
    public void E9(int i10) {
        this.f12902d |= 32;
        this.I2 = ((i10 | 2) & 3) | (this.I2 & (-4));
    }

    public final float F0() {
        return this.f12908j;
    }

    public final float F2() {
        return this.f12924w;
    }

    public final void F4(float f10) {
        this.f12914p = f10;
    }

    public final void F6(float f10) {
        this.Z = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void F7(long j10) {
        this.f12902d |= 2;
        this.H = j10;
        this.I = null;
    }

    @qd.l
    public final h G() {
        h hVar = new h();
        S(hVar);
        return hVar;
    }

    public final void G4(float f10) {
        this.f12912n = f10;
    }

    public final float H0() {
        return this.f12907i;
    }

    public final long H1() {
        return this.E2;
    }

    @Override // androidx.compose.foundation.style.a0
    public void H4(long j10) {
        this.f12902d |= 4;
        this.f12925w2 = j10;
    }

    public final void H5(float f10) {
        this.C = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void H6(float f10) {
        this.f12902d |= 4;
        this.X = f10;
        this.Y = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void I0(@qd.l v4 v4Var) {
        z3 z3VarO0 = v4Var.o0();
        if (z3VarO0.m() != 16) {
            Y3(z3VarO0.m());
        }
        if ((z3VarO0.q() & 1095216660480L) != 0) {
            s1(z3VarO0.q());
        }
        if ((z3VarO0.u() & 1095216660480L) != 0) {
            y1(z3VarO0.u());
        }
        x1 x1VarL = z3VarO0.l();
        if (x1VarL != null) {
            N6(x1VarL);
        }
        q0 q0VarR = z3VarO0.r();
        if (q0VarR != null) {
            E9(q0VarR.j());
        }
        androidx.compose.ui.text.style.a aVarK = z3VarO0.k();
        if (aVarK != null) {
            float fL = aVarK.l();
            if (!Float.isNaN(fL)) {
                j7(fL);
            }
        }
        v0 v0VarT = z3VarO0.t();
        if (v0VarT != null) {
            N7(v0VarT);
        }
        androidx.compose.ui.text.style.n nVarY = z3VarO0.y();
        if (nVarY != null) {
            l1(nVarY);
        }
        r0 r0VarS = z3VarO0.s();
        if (r0VarS != null) {
            D6(r0VarS.n());
        }
        u0 u0VarN0 = v4Var.n0();
        androidx.compose.ui.text.style.w wVarZ = u0VarN0.z();
        if (wVarZ != null) {
            L6(wVarZ);
        }
        if ((u0VarN0.q() & 1095216660480L) != 0) {
            o9(u0VarN0.q());
        }
        int iP = u0VarN0.p();
        androidx.compose.ui.text.style.g.f36998b.getClass();
        if (iP != androidx.compose.ui.text.style.g.f37002f) {
            x6(u0VarN0.p());
        }
        if (u0VarN0.m() != 0) {
            u5(u0VarN0.m());
        }
        if (u0VarN0.y() != 0) {
            p5(u0VarN0.y());
        }
        if (u0VarN0.v() != 0) {
            M1(u0VarN0.v());
        }
    }

    @Override // androidx.compose.foundation.style.a0
    public void I2(float f10) {
        this.f12902d |= 4;
        this.X = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void I3(float f10, float f11) {
        N0(f10);
        n9(f11);
    }

    public final void I5(float f10) {
        this.f12930z = f10;
    }

    public final void I6(float f10) {
        this.f12915p0 = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void I7(@qd.l androidx.compose.ui.text.font.y yVar) {
        this.f12902d |= 32;
        this.B2 = yVar;
    }

    @Override // androidx.compose.foundation.style.a0
    public void Ia(@qd.l k kVar) {
        X8(j.f12932a, j.f12932a, kVar);
    }

    public final float J1() {
        return this.A;
    }

    public final void J4(float f10) {
        this.f12911m = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void Ja(float f10) {
        this.f12902d |= 1;
        this.f12910l = f8(f10);
    }

    public final void K6(float f10) {
        this.f12919r = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void K9(float f10) {
        this.f12902d |= 1;
        float fF8 = f8(f10);
        this.f12909k = fF8;
        this.f12910l = fF8;
    }

    public final float L0() {
        return this.f12909k;
    }

    public final float L1() {
        return this.C;
    }

    public final long L2() {
        return this.f12925w2;
    }

    public final void L3(float f10) {
        this.Q = f10;
    }

    public final void L4(float f10) {
        this.f12913o = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void L6(@qd.l androidx.compose.ui.text.style.w wVar) {
        this.f12902d |= 32;
        this.C2 = wVar;
    }

    @qd.l
    public final h M() {
        h hVar = new h();
        P(hVar);
        return hVar;
    }

    @Override // androidx.compose.foundation.style.a0
    public void M1(int i10) {
        this.f12902d |= 32;
        this.I2 = ((i10 << 2) & 28) | (this.I2 & (-29));
    }

    @Override // androidx.compose.foundation.style.a0
    public void M3(float f10) {
        this.f12902d |= 8;
        this.f12924w = f10 * this.f12903e;
    }

    @Override // androidx.compose.foundation.style.a0
    public void M6(float f10) {
        this.f12902d |= 1;
        float fF8 = f8(f10);
        this.f12907i = fF8;
        this.f12908j = fF8;
        this.f12909k = fF8;
        this.f12910l = fF8;
    }

    @Override // androidx.compose.foundation.style.a0
    public void N0(float f10) {
        this.f12902d |= 8;
        this.C = f10 * this.f12903e;
    }

    public final float N1() {
        return this.f12930z;
    }

    public final void N4(@qd.m androidx.compose.ui.text.font.y yVar) {
        this.B2 = yVar;
    }

    @Override // androidx.compose.foundation.style.a0
    public void N6(@qd.l x1 x1Var) {
        this.f12902d |= 64;
        this.A2 = x1Var;
        h2.f32494b.getClass();
        this.f12931z2 = h2.f32507o;
    }

    @Override // androidx.compose.foundation.style.a0
    public void N7(@qd.l v0 v0Var) {
        this.f12902d |= 32;
        this.I2 = ((v0Var.u() << 17) & 134086656) | (this.I2 & (-134086657));
    }

    @Override // androidx.compose.foundation.style.a0
    public void N8(float f10, float f11) {
        this.f12902d |= 4;
        this.Z = f10;
        this.f12915p0 = f11;
    }

    @Override // androidx.compose.ui.platform.k2
    @qd.l
    public Sequence<f5> O() {
        return CollectionsKt.E1(h7());
    }

    @Override // androidx.compose.foundation.style.a0
    public void O5(float f10) {
        this.f12902d |= 8;
        this.f12922u = f10;
        this.f12920s = Float.NaN;
    }

    public final void P(@qd.l h hVar) {
        hVar.f12931z2 = this.f12931z2;
        hVar.A2 = this.A2;
        hVar.B2 = this.B2;
        hVar.C2 = this.C2;
        hVar.D2 = this.D2;
        hVar.E2 = this.E2;
        hVar.F2 = this.F2;
        hVar.G2 = this.G2;
        hVar.H2 = this.H2;
        hVar.I2 = this.I2;
    }

    @qd.m
    public final Object P0() {
        return this.J2;
    }

    public final float P1() {
        return this.B;
    }

    @Override // androidx.compose.foundation.style.a0
    public void P5(float f10) {
        this.f12902d |= 8;
        this.f12913o = f8(f10);
    }

    public final void P6(float f10) {
        this.f12921t = f10;
    }

    public final float Q0() {
        return this.f12914p;
    }

    public final void Q5(float f10) {
        this.B = f10;
    }

    public final float R1() {
        return this.f12926x;
    }

    @Override // androidx.compose.foundation.style.a0
    public void R2(float f10) {
        this.f12902d |= 4;
        this.f12917p2 = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void R3(float f10) {
        this.f12902d |= 4;
        this.f12916p1 = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void R4(float f10) {
        this.f12902d |= 8;
        float fF8 = f8(f10);
        this.f12911m = fF8;
        this.f12912n = fF8;
    }

    public final void S(@qd.l h hVar) {
        hVar.f12902d = this.f12902d;
        hVar.f12923v = this.f12923v;
        hVar.f12924w = this.f12924w;
        hVar.f12926x = this.f12926x;
        hVar.f12928y = this.f12928y;
        hVar.f12930z = this.f12930z;
        hVar.A = this.A;
        hVar.B = this.B;
        hVar.C = this.C;
        hVar.f12907i = this.f12907i;
        hVar.f12908j = this.f12908j;
        hVar.f12909k = this.f12909k;
        hVar.f12910l = this.f12910l;
        hVar.f12911m = this.f12911m;
        hVar.f12912n = this.f12912n;
        hVar.f12913o = this.f12913o;
        hVar.f12914p = this.f12914p;
        hVar.f12918q = this.f12918q;
        hVar.M = this.M;
        hVar.Q = this.Q;
        hVar.X = this.X;
        hVar.Y = this.Y;
        hVar.Z = this.Z;
        hVar.f12915p0 = this.f12915p0;
        hVar.f12916p1 = this.f12916p1;
        hVar.Q1 = this.Q1;
        hVar.f12917p2 = this.f12917p2;
        hVar.f12925w2 = this.f12925w2;
        hVar.f12929y2 = this.f12929y2;
        hVar.f12927x2 = this.f12927x2;
        hVar.D = this.D;
        hVar.E = this.E;
        hVar.F = this.F;
        hVar.G = this.G;
        hVar.I = this.I;
        hVar.J2 = this.J2;
        hVar.K2 = this.K2;
        hVar.L = this.L;
        hVar.f12919r = this.f12919r;
        hVar.f12920s = this.f12920s;
        hVar.f12921t = this.f12921t;
        hVar.f12922u = this.f12922u;
        P(hVar);
    }

    public final float S1() {
        return this.f12916p1;
    }

    @Override // androidx.compose.foundation.style.a0
    public void S3(float f10) {
        this.f12902d |= 8;
        this.f12921t = f10;
        this.f12919r = Float.NaN;
    }

    @Override // androidx.compose.foundation.style.a0
    public void S6(@qd.l x1 x1Var) {
        this.f12902d |= 2;
        this.I = x1Var;
        h2.f32494b.getClass();
        this.H = h2.f32507o;
    }

    @Override // androidx.compose.foundation.style.a0
    public void S7(long j10) {
        W2(androidx.compose.ui.unit.m.p(j10));
        W0(androidx.compose.ui.unit.m.m(j10));
    }

    @Override // androidx.compose.foundation.style.a0
    public void S8(float f10) {
        this.f12902d |= 8;
        float f11 = f10 * this.f12903e;
        this.f12919r = f11;
        this.f12921t = Float.NaN;
        this.f12920s = f11;
        this.f12922u = Float.NaN;
    }

    @Override // androidx.compose.runtime.s0
    public <T> T T(@qd.l androidx.compose.runtime.r0<T> r0Var) {
        z zVar = this.f12906h;
        Intrinsics.m(zVar);
        return (T) androidx.compose.ui.node.i.a(zVar, r0Var);
    }

    @Override // androidx.compose.foundation.style.a0
    public void T1(float f10) {
        this.f12902d |= 8;
        this.f12919r = f10 * this.f12903e;
        this.f12921t = Float.NaN;
    }

    @Override // androidx.compose.foundation.style.a0
    public void T4(float f10, float f11, float f12, float f13) {
        this.f12902d |= 8;
        this.f12913o = f8(f11);
        this.f12912n = f8(f12);
        this.f12914p = f8(f13);
        this.f12911m = f8(f10);
    }

    public final float U0() {
        return this.f12912n;
    }

    public final float V1() {
        return this.Q1;
    }

    @Override // androidx.compose.foundation.style.a0
    public void V3(float f10, float f11) {
        this.f12902d |= 8;
        float fF8 = f8(f11);
        this.f12913o = fF8;
        this.f12914p = fF8;
        float fF82 = f8(f10);
        this.f12912n = fF82;
        this.f12911m = fF82;
    }

    @Override // androidx.compose.foundation.style.a0
    public void W0(float f10) {
        this.f12902d |= 8;
        this.f12930z = f10 * this.f12903e;
    }

    @Override // androidx.compose.foundation.style.a0
    public void W2(float f10) {
        this.f12902d |= 8;
        this.B = f10 * this.f12903e;
    }

    public final void W3(@qd.m x1 x1Var) {
        this.G = x1Var;
    }

    public final void W5(float f10) {
        this.f12926x = f10;
    }

    public final void X3(long j10) {
        this.F = j10;
    }

    public final void X6(float f10) {
        this.f12929y2 = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void X8(@qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l androidx.compose.animation.core.n<Float> nVar2, @qd.l k kVar) {
        this.f12902d |= 16;
        int i10 = this.f12900b;
        int i11 = 1318433304 ^ i10;
        this.f12899a = j.I(this.f12899a, i11);
        y1 y1VarW3 = w3(i10);
        this.f12900b = 0;
        if (this.f12905g) {
            kVar.a(this);
        } else {
            z zVar = this.f12906h;
            Intrinsics.m(zVar);
            l lVarJc = zVar.Jc();
            if (lVarJc == null) {
                lVarJc = new l(zVar);
                zVar.id(lVarJc);
            }
            lVarJc.k(this.f12899a ^ this.f12900b, kVar, nVar, nVar2);
        }
        this.f12900b = y1VarW3.s0(y1VarW3.f6066b - 1) + 1;
        this.f12899a = j.J(this.f12899a, i11);
    }

    public final int Y(@qd.l h hVar, int i10) {
        int i11 = this.f12902d;
        int i12 = hVar.f12902d;
        int i13 = i11 ^ i12;
        int i14 = i10 & i11 & i12;
        if ((i14 & 1) != 0 && (this.f12907i != hVar.f12907i || this.f12908j != hVar.f12908j || this.f12909k != hVar.f12909k || this.f12910l != hVar.f12910l || this.f12918q != hVar.f12918q)) {
            i13 |= 1;
        }
        if ((i14 & 8) != 0 && (this.f12919r != hVar.f12919r || this.f12920s != hVar.f12920s || this.f12921t != hVar.f12921t || this.f12922u != hVar.f12922u || this.f12911m != hVar.f12911m || this.f12912n != hVar.f12912n || this.f12913o != hVar.f12913o || this.f12914p != hVar.f12914p || Float.floatToRawIntBits(this.f12923v) != Float.floatToRawIntBits(hVar.f12923v) || Float.floatToRawIntBits(this.f12924w) != Float.floatToRawIntBits(hVar.f12924w) || Float.floatToRawIntBits(this.f12926x) != Float.floatToRawIntBits(hVar.f12926x) || Float.floatToRawIntBits(this.f12928y) != Float.floatToRawIntBits(hVar.f12928y) || Float.floatToRawIntBits(this.B) != Float.floatToRawIntBits(hVar.B) || Float.floatToRawIntBits(this.C) != Float.floatToRawIntBits(hVar.C) || Float.floatToRawIntBits(this.f12930z) != Float.floatToRawIntBits(hVar.f12930z) || Float.floatToRawIntBits(this.A) != Float.floatToRawIntBits(hVar.A))) {
            i13 |= 8;
        }
        if ((i14 & 2) != 0 && (this.f12918q != hVar.f12918q || !h2.y(this.D, hVar.D) || !Intrinsics.g(this.E, hVar.E) || !ULong.o(this.F, hVar.F) || !Intrinsics.g(this.G, hVar.G) || !Intrinsics.g(this.I, hVar.I) || !Intrinsics.g(this.K2, hVar.K2) || !Intrinsics.g(this.J2, hVar.J2) || !Intrinsics.g(this.M, hVar.M))) {
            i13 |= 2;
        }
        if ((i14 & 4) != 0 && (this.Q != hVar.Q || this.X != hVar.X || this.Y != hVar.Y || this.Z != hVar.Z || this.f12915p0 != hVar.f12915p0 || this.f12916p1 != hVar.f12916p1 || this.Q1 != hVar.Q1 || this.f12917p2 != hVar.f12917p2 || !s5.i(this.f12925w2, hVar.f12925w2) || this.L != hVar.L)) {
            i13 |= 4;
        }
        if (!Intrinsics.g(this.M, hVar.M)) {
            i13 |= 6;
        }
        if ((i14 & 64) != 0 && (!h2.y(this.f12931z2, hVar.f12931z2) || !Intrinsics.g(this.A2, hVar.A2))) {
            i13 |= 64;
        }
        return ((i14 & 32) == 0 || (Intrinsics.g(this.B2, hVar.B2) && Intrinsics.g(this.C2, hVar.C2) && androidx.compose.ui.unit.a0.j(this.D2, hVar.D2) && androidx.compose.ui.unit.a0.j(this.E2, hVar.E2) && androidx.compose.ui.unit.a0.j(this.F2, hVar.F2) && androidx.compose.ui.text.style.a.h(this.G2, hVar.G2) && androidx.compose.ui.text.style.g.k(this.H2, hVar.H2) && this.I2 == hVar.I2)) ? i13 : i13 | 96;
    }

    public final float Y0() {
        return this.f12911m;
    }

    @Override // androidx.compose.foundation.style.a0
    public void Y1(long j10) {
        this.f12902d |= 2;
        this.F = j10;
        this.G = null;
    }

    @Override // androidx.compose.foundation.style.a0
    public void Y3(long j10) {
        this.f12902d |= 64;
        this.f12931z2 = j10;
        this.A2 = null;
    }

    public final void Y5(float f10) {
        this.f12916p1 = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void Y8(float f10) {
        this.f12902d |= 1;
        float fF8 = f8(f10);
        this.f12907i = fF8;
        this.f12908j = fF8;
    }

    public final float Z0() {
        return this.f12913o;
    }

    public final void Z3(float f10) {
        this.G2 = f10;
    }

    public final void Z4(long j10) {
        this.D2 = j10;
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f12903e;
    }

    @qd.m
    public final androidx.compose.ui.text.font.y a1() {
        return this.B2;
    }

    @Override // androidx.compose.foundation.style.a0
    public void a2(float f10) {
        this.f12902d |= 8;
        float fF8 = f8(f10);
        this.f12911m = fF8;
        this.f12912n = fF8;
        this.f12913o = fF8;
        this.f12914p = fF8;
    }

    public final void a4(@qd.m x1 x1Var) {
        this.E = x1Var;
    }

    @Override // androidx.compose.foundation.style.a0
    public void a5(@qd.l x1 x1Var) {
        this.f12902d |= 2;
        this.G = x1Var;
        h2.f32494b.getClass();
        this.F = h2.f32507o;
    }

    public final void b0() {
        this.f12906h = null;
        this.f12905g = false;
    }

    public final long b1() {
        return this.D2;
    }

    public final float b3() {
        return this.Z;
    }

    public final void b4(long j10) {
        this.D = j10;
    }

    public final void b5(@qd.m x1 x1Var) {
        this.I = x1Var;
    }

    @Override // androidx.compose.foundation.style.a0
    public void b6(float f10, @qd.l x1 x1Var) {
        j1(f10);
        D9(x1Var);
    }

    public final float c0() {
        return this.Q;
    }

    @Override // androidx.compose.foundation.style.a0
    public void c1(float f10) {
        this.f12902d |= 8;
        this.f12926x = f10 * this.f12903e;
    }

    public final float c2() {
        return this.f12917p2;
    }

    public final void c5(long j10) {
        this.H = j10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void c6(@qd.l androidx.compose.ui.graphics.shadow.l lVar) {
        this.K2 = lVar;
        this.f12902d |= 2;
    }

    @qd.m
    public final x1 e0() {
        return this.G;
    }

    public final void e4(float f10) {
        this.f12918q = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void e6(float f10) {
        this.f12902d |= 4;
        this.Q = f10;
    }

    public final void e7(@qd.l z zVar, @qd.l androidx.compose.ui.unit.e eVar, boolean z10) {
        this.f12900b = 0;
        this.f12899a = 0;
        this.f12906h = zVar;
        this.f12903e = eVar.a();
        this.f12905g = z10;
    }

    public final int f1() {
        if ((this.I2 & 1) == 1) {
            q0.f36507b.getClass();
            return q0.f36509d;
        }
        q0.f36507b.getClass();
        return q0.f36508c;
    }

    @Override // androidx.compose.foundation.style.a0
    public void f2(float f10, float f11) {
        this.f12902d |= 8;
        float f12 = this.f12903e;
        this.f12919r = f10 * f12;
        this.f12921t = Float.NaN;
        this.f12920s = f11 * f12;
        this.f12922u = Float.NaN;
    }

    @qd.l
    public final v4 f7(@qd.l v4 v4Var) {
        h hVar = j.f12933b;
        long jT = this.f12931z2;
        if (jT == 16) {
            jT = v4Var.t();
        }
        long j10 = jT;
        long j11 = this.D2;
        long jX = v4Var.x();
        if (!((j11 & 1095216660480L) == 0)) {
            jX = j11;
        }
        v0 v0VarM1 = v3() ? m1() : v4Var.A();
        q0 q0VarY = f1() == hVar.f1() ? v4Var.y() : q0.c(f1());
        r0 r0VarZ = k1() == hVar.k1() ? v4Var.z() : r0.e(k1());
        androidx.compose.ui.text.font.y yVarV = this.B2;
        if (yVarV == null) {
            yVarV = v4Var.v();
        }
        String strW = v4Var.w();
        long j12 = this.F2;
        long jE = v4Var.E();
        if ((j12 & 1095216660480L) == 0) {
            j12 = jE;
        }
        androidx.compose.ui.text.style.a aVarE = !Float.isNaN(this.G2) ? androidx.compose.ui.text.style.a.e(this.G2) : v4Var.r();
        androidx.compose.ui.text.style.u uVarW = v4Var.W();
        a1.e eVarK = v4Var.K();
        long jQ = v4Var.q();
        androidx.compose.ui.text.style.n nVarQ2 = !Intrinsics.g(q2(), hVar.q2()) ? q2() : v4Var.S();
        h5 h5VarN = v4Var.N();
        androidx.compose.ui.graphics.drawscope.i iVarU = v4Var.u();
        int iR = l2() == hVar.l2() ? v4Var.R() : l2();
        int iV = y2() == hVar.y2() ? v4Var.V() : y2();
        v0 v0Var = v0VarM1;
        long j13 = this.E2;
        long jI = !(((j13 & 1095216660480L) > 0L ? 1 : ((j13 & 1095216660480L) == 0L ? 0 : -1)) == 0) ? j13 : v4Var.I();
        androidx.compose.ui.text.style.w wVarX = this.C2;
        if (wVarX == null) {
            wVarX = v4Var.X();
        }
        b1 b1VarM = v4Var.M();
        androidx.compose.ui.text.style.j jVarJ = v4Var.J();
        int i10 = this.H2;
        int iH = v4Var.H();
        androidx.compose.ui.text.style.g.f36998b.getClass();
        androidx.compose.ui.text.style.w wVar = wVarX;
        if (!(i10 == androidx.compose.ui.text.style.g.f37002f)) {
            iH = i10;
        }
        long j14 = j12;
        q0 q0Var = q0VarY;
        androidx.compose.ui.text.font.y yVar = yVarV;
        v4 v4Var2 = new v4(j10, jX, v0Var, q0Var, r0VarZ, yVar, strW, j14, aVarE, uVarW, eVarK, jQ, nVarQ2, h5VarN, iVarU, iR, iV, jI, wVar, b1VarM, jVarJ, iH, v1() == hVar.v1() ? v4Var.D() : v1(), v4Var.Y(), (DefaultConstructorMarker) null);
        x1 x1Var = this.A2;
        return x1Var != null ? v4.i(v4Var2, x1Var, 0.0f, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 33554430, null) : v4Var2;
    }

    @Override // androidx.compose.foundation.style.a0
    public void g1(long j10) {
        this.f12902d |= 4;
        this.Z = Float.intBitsToFloat((int) (j10 >> 32));
        this.f12915p0 = Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public final float g2() {
        return this.X;
    }

    public final float g3() {
        return this.f12915p0;
    }

    public final void g5(float f10) {
        this.f12920s = f10;
    }

    public final void g6(float f10) {
        this.Q1 = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void g8(float f10) {
        this.f12902d |= 8;
        this.f12912n = f8(f10);
    }

    @Override // androidx.compose.foundation.style.a0
    @qd.l
    public c0 getState() {
        z zVar = this.f12906h;
        Intrinsics.m(zVar);
        return zVar.Sc();
    }

    public final long h0() {
        return this.F;
    }

    public final void h5(float f10) {
        this.f12922u = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void h6(boolean z10) {
        this.f12902d |= 4;
        this.L = z10;
    }

    public final void i(@qd.l h hVar) {
        int i10 = hVar.f12902d & 96;
        if (i10 == 0) {
            return;
        }
        this.f12902d = i10 | this.f12902d;
        long j10 = hVar.f12931z2;
        long j11 = this.f12931z2;
        if (j10 == 16) {
            j10 = j11;
        }
        this.f12931z2 = j10;
        x1 x1Var = hVar.A2;
        if (x1Var == null) {
            x1Var = this.A2;
        }
        this.A2 = x1Var;
        androidx.compose.ui.text.font.y yVar = hVar.B2;
        if (yVar == null) {
            yVar = this.B2;
        }
        this.B2 = yVar;
        androidx.compose.ui.text.style.w wVar = hVar.C2;
        if (wVar == null) {
            wVar = this.C2;
        }
        this.C2 = wVar;
        long j12 = hVar.D2;
        long j13 = this.D2;
        if (androidx.compose.ui.unit.a0.l(j12) == 0) {
            j12 = j13;
        }
        this.D2 = j12;
        long j14 = hVar.E2;
        long j15 = this.E2;
        if ((j14 & 1095216660480L) == 0) {
            j14 = j15;
        }
        this.E2 = j14;
        long j16 = hVar.F2;
        long j17 = this.F2;
        if ((1095216660480L & j16) == 0) {
            j16 = j17;
        }
        this.F2 = j16;
        float f10 = hVar.G2;
        float f11 = this.G2;
        androidx.compose.ui.text.style.a.f36984b.getClass();
        if (!androidx.compose.ui.text.style.a.h(f10, androidx.compose.ui.text.style.a.f36988f)) {
            f10 = f11;
        }
        this.G2 = f10;
        int i11 = hVar.H2;
        int i12 = this.H2;
        androidx.compose.ui.text.style.g.f36998b.getClass();
        if (i11 == androidx.compose.ui.text.style.g.f37002f) {
            i11 = i12;
        }
        this.H2 = i11;
        int i13 = this.I2;
        int i14 = hVar.I2;
        int i15 = i14 & 3;
        int i16 = i13 & (-4);
        if (i15 != 0) {
            i13 = i15;
        }
        int i17 = i13 | i16;
        int i18 = i14 & 28;
        int i19 = i17 & (-29);
        if (i18 != 0) {
            i17 = i18;
        }
        int i20 = i17 | i19;
        int i21 = i14 & org.objectweb.asm.w.Y1;
        int i22 = i20 & (-113);
        if (i21 != 0) {
            i20 = i21;
        }
        int i23 = i20 | i22;
        int i24 = i14 & com.google.android.material.internal.g0.f79620a;
        int i25 = i23 & (-769);
        if (i24 != 0) {
            i23 = i24;
        }
        int i26 = i23 | i25;
        int i27 = i14 & 15360;
        int i28 = i26 & (-15361);
        if (i27 != 0) {
            i26 = i27;
        }
        int i29 = i26 | i28;
        int i30 = i14 & 134086656;
        int i31 = (-134086657) & i29;
        if (i30 != 0) {
            i29 = i30;
        }
        this.I2 = i31 | i29;
    }

    @Override // androidx.compose.foundation.style.a0
    public void i5(float f10, float f11) {
        this.f12902d |= 1;
        float fF8 = f8(f11);
        this.f12909k = fF8;
        this.f12910l = fF8;
        float fF82 = f8(f10);
        this.f12908j = fF82;
        this.f12907i = fF82;
    }

    public final float j0() {
        return this.G2;
    }

    @Override // androidx.compose.foundation.style.a0
    public void j1(float f10) {
        float fCeil;
        this.f12902d |= 3;
        i.a aVar = androidx.compose.ui.unit.i.f37235b;
        aVar.getClass();
        if (androidx.compose.ui.unit.i.l(f10, androidx.compose.ui.unit.i.f37238e)) {
            fCeil = 0.0f;
        } else {
            aVar.getClass();
            fCeil = androidx.compose.ui.unit.i.l(f10, androidx.compose.ui.unit.i.f37236c) ? 1.0f : (float) Math.ceil(f10 * this.f12903e);
        }
        this.f12918q = fCeil;
    }

    public final float j2() {
        return this.Y;
    }

    @Override // androidx.compose.foundation.style.a0
    public void j3(@qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l k kVar) {
        X8(nVar, nVar, kVar);
    }

    public final void j6(float f10) {
        this.f12917p2 = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void j7(float f10) {
        this.f12902d |= 32;
        this.G2 = f10;
    }

    public final int k1() {
        r0.a aVar = r0.f36516b;
        int i10 = ((this.I2 & 15360) >> 10) & 7;
        aVar.e(i10);
        return i10;
    }

    @qd.l
    public final j5 k2() {
        return this.M;
    }

    public final float k3() {
        return this.f12919r;
    }

    public final void k5(@qd.m Object obj) {
        this.K2 = obj;
    }

    public final void k6(float f10) {
        this.X = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void l1(@qd.l androidx.compose.ui.text.style.n nVar) {
        this.f12902d |= 64;
        this.I2 = ((nVar.e() | 4) << 14) | this.I2;
    }

    public final int l2() {
        l.a aVar = androidx.compose.ui.text.style.l.f37047b;
        int i10 = (this.I2 & 28) >> 2;
        aVar.h(i10);
        return i10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void l3(float f10) {
        this.f12902d |= 1;
        this.f12909k = f8(f10);
    }

    public final void l4(float f10) {
        this.f12928y = f10;
    }

    public final void l5(float f10) {
        this.f12923v = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void l7(float f10) {
        this.f12902d |= 1;
        this.f12908j = f8(f10);
    }

    @qd.l
    public final v0 m1() {
        return new v0((this.I2 & 134086656) >> 17);
    }

    public final float m3() {
        return this.f12921t;
    }

    @Override // androidx.compose.foundation.style.a0
    public void m4(float f10) {
        this.f12902d |= 4;
        this.Z = f10;
    }

    public final void m5(long j10) {
        this.F2 = j10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void m8(float f10) {
        this.f12929y2 = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void mb(long j10) {
        this.f12902d |= 2;
        this.D = j10;
        this.E = null;
    }

    public final float n3() {
        return this.f12929y2;
    }

    public final void n4(float f10) {
        this.f12927x2 = f10;
    }

    public final void n6(float f10) {
        this.Y = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void n9(float f10) {
        this.f12902d |= 8;
        this.A = f10 * this.f12903e;
    }

    @Override // androidx.compose.foundation.style.a0
    public void o5(long j10) {
        N0(androidx.compose.ui.unit.m.p(j10));
        n9(androidx.compose.ui.unit.m.m(j10));
    }

    @Override // androidx.compose.foundation.style.a0
    public void o8(float f10) {
        this.f12902d |= 8;
        this.f12928y = f10 * this.f12903e;
    }

    @Override // androidx.compose.foundation.style.a0
    public void o9(long j10) {
        this.f12902d |= 32;
        this.E2 = j10;
    }

    @qd.m
    public final x1 p1() {
        return this.I;
    }

    @Override // androidx.compose.foundation.style.a0
    public void p2(float f10) {
        this.f12902d |= 1;
        this.f12907i = f8(f10);
    }

    public final void p4(boolean z10) {
        this.L = z10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void p5(int i10) {
        this.f12902d |= 32;
        this.I2 = ((i10 << 4) & org.objectweb.asm.w.Y1) | (this.I2 & (-113));
    }

    @Override // androidx.compose.foundation.style.a0
    public void p9(float f10, float f11) {
        W2(f10);
        W0(f11);
    }

    @qd.m
    public final x1 q0() {
        return this.E;
    }

    public final long q1() {
        return this.H;
    }

    @qd.l
    public final androidx.compose.ui.text.style.n q2() {
        return androidx.compose.ui.text.style.n.f37056b.h(((this.I2 & 114688) >> 14) & 3);
    }

    public final void q4(@qd.m x1 x1Var) {
        this.A2 = x1Var;
    }

    public final void q5(int i10) {
        this.H2 = i10;
    }

    public final void q6(@qd.l j5 j5Var) {
        this.M = j5Var;
    }

    public final long r0() {
        return this.D;
    }

    @Override // androidx.compose.foundation.style.a0
    public void r2(@qd.l androidx.compose.ui.graphics.shadow.l... lVarArr) {
        this.K2 = lVarArr;
        this.f12902d |= 2;
    }

    @Override // androidx.compose.foundation.style.a0
    public void r3(float f10) {
        this.f12902d |= 4;
        this.Q1 = f10;
    }

    public final void r4(long j10) {
        this.f12931z2 = j10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void r6(float f10) {
        this.f12902d |= 8;
        this.f12911m = f8(f10);
    }

    @Override // androidx.compose.foundation.style.a0
    public void r7(@qd.l androidx.compose.ui.graphics.shadow.l... lVarArr) {
        this.J2 = lVarArr;
        this.f12902d |= 2;
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f12904f;
    }

    @Override // androidx.compose.foundation.style.a0
    public void s1(long j10) {
        this.f12902d |= 32;
        this.D2 = j10;
    }

    public final void s4(float f10) {
        this.f12910l = f10;
    }

    public final void s5(long j10) {
        this.E2 = j10;
    }

    public final float t0() {
        return this.f12918q;
    }

    public final float t1() {
        return this.f12920s;
    }

    @Override // androidx.compose.foundation.style.a0
    public void t5(float f10) {
        this.f12902d |= 4;
        this.f12915p0 = f10;
    }

    public final float u1() {
        return this.f12922u;
    }

    @Override // androidx.compose.foundation.style.a0
    public void u5(int i10) {
        this.f12902d |= 32;
        this.I2 = ((i10 << 8) & com.google.android.material.internal.g0.f79620a) | (this.I2 & (-769));
    }

    public final void u6(int i10) {
        this.I2 = i10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void u8(float f10, long j10) {
        j1(f10);
        mb(j10);
    }

    public final int v1() {
        e.a aVar = androidx.compose.ui.text.style.e.f36993b;
        int i10 = (this.I2 & com.google.android.material.internal.g0.f79620a) >> 8;
        aVar.d(i10);
        return i10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void v2(float f10) {
        this.f12902d |= 4;
        this.Y = f10;
    }

    public final boolean v3() {
        return ((this.I2 & 134086656) >> 17) != 0;
    }

    public final void v4(float f10) {
        this.f12908j = f10;
    }

    public final void v5(float f10) {
        this.A = f10;
    }

    public final void v6(@qd.m androidx.compose.ui.text.style.w wVar) {
        this.C2 = wVar;
    }

    public final void w() {
        j.f12933b.S(this);
    }

    public final float w0() {
        return this.f12928y;
    }

    @qd.m
    public final Object w1() {
        return this.K2;
    }

    @Override // androidx.compose.foundation.style.a0
    public void w5(float f10) {
        this.f12902d |= 8;
        this.f12923v = f10 * this.f12903e;
    }

    public final float x0() {
        return this.f12927x2;
    }

    @Override // androidx.compose.foundation.style.a0
    public <T> void x5(@qd.l d0<T> d0Var, @qd.l k kVar, @qd.l Function2<? super d0<T>, ? super c0, Boolean> function2) {
        u3(d0Var.hashCode(), function2.invoke(d0Var, getState()).booleanValue(), kVar);
    }

    @Override // androidx.compose.foundation.style.a0
    public void x6(int i10) {
        this.f12902d |= 32;
        this.H2 = i10;
    }

    public final boolean y0() {
        return this.L;
    }

    @Override // androidx.compose.foundation.style.a0
    public void y1(long j10) {
        this.f12902d |= 32;
        this.F2 = j10;
    }

    public final int y2() {
        o.a aVar = androidx.compose.ui.text.style.o.f37062b;
        int i10 = (this.I2 & org.objectweb.asm.w.Y1) >> 4;
        aVar.g(i10);
        return i10;
    }

    public final void y4(float f10) {
        this.f12907i = f10;
    }

    @Override // androidx.compose.foundation.style.a0
    public void y5(float f10) {
        this.f12902d |= 8;
        this.f12914p = f8(f10);
    }

    public final void y6(float f10) {
        this.f12924w = f10;
    }

    @qd.m
    public final x1 z0() {
        return this.A2;
    }

    public final int z2() {
        return this.I2;
    }
}