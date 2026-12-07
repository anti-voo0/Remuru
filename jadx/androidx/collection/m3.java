package androidx.collection;

import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: SieveCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b\u001d\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001Bâ\u0001\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u00128\b\u0002\u0010\f\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00040\u0007\u0012%\b\u0002\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\r\u0012d\b\u0002\u0010\u0015\u001a^\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010!\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b!\u0010\u0019J\u0019\u0010\"\u001a\u0004\u0018\u00018\u00012\u0006\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b$\u0010\u0019J\u0018\u0010%\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b%\u0010\u0019J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u0000H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u0000H\u0002¢\u0006\u0004\b(\u0010'J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00142\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00142\u0006\u0010-\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0012¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0012¢\u0006\u0004\b5\u00104J\r\u00106\u001a\u00020\u0012¢\u0006\u0004\b6\u00104J\r\u00107\u001a\u00020\u0012¢\u0006\u0004\b7\u00104J\u001a\u00108\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b8\u00109J \u0010:\u001a\u00020\u00142\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001H\u0086\n¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0004\b<\u0010=J)\u0010A\u001a\u00020\u00142\u001a\u0010@\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010?0>¢\u0006\u0004\bA\u0010BJ'\u0010D\u001a\u00020\u00142\u0018\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010?0C¢\u0006\u0004\bD\u0010EJ'\u0010G\u001a\u00020\u00142\u0018\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010?0F¢\u0006\u0004\bG\u0010HJ!\u0010K\u001a\u00020\u00142\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010I¢\u0006\u0004\bK\u0010LJ!\u0010N\u001a\u00020\u00142\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010M¢\u0006\u0004\bN\u0010OJ!\u0010P\u001a\u00020\u00142\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000¢\u0006\u0004\bP\u0010QJ$\u0010S\u001a\u00020\u00142\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010?H\u0086\n¢\u0006\u0004\bS\u0010TJ,\u0010U\u001a\u00020\u00142\u001a\u0010@\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010?0>H\u0086\n¢\u0006\u0004\bU\u0010BJ*\u0010V\u001a\u00020\u00142\u0018\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010?0CH\u0086\n¢\u0006\u0004\bV\u0010EJ*\u0010W\u001a\u00020\u00142\u0018\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010?0FH\u0086\n¢\u0006\u0004\bW\u0010HJ$\u0010\u0003\u001a\u00020\u00142\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010IH\u0086\n¢\u0006\u0004\b\u0003\u0010LJ$\u0010X\u001a\u00020\u00142\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010MH\u0086\n¢\u0006\u0004\bX\u0010OJ$\u0010Y\u001a\u00020\u00142\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0086\n¢\u0006\u0004\bY\u0010QJ\u0017\u0010Z\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\bZ\u00109J\u001d\u0010[\u001a\u00020\u00122\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0004\b[\u0010\\J'\u0010^\u001a\u00020\u00142\u0018\u0010]\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\u0004\b^\u0010_J\u0018\u0010`\u001a\u00020\u00142\u0006\u0010\n\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b`\u0010aJ \u0010c\u001a\u00020\u00142\u000e\u0010b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000>H\u0086\n¢\u0006\u0004\bc\u0010dJ\u001e\u0010e\u001a\u00020\u00142\f\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00000CH\u0086\n¢\u0006\u0004\be\u0010EJ\u001e\u0010f\u001a\u00020\u00142\f\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00000FH\u0086\n¢\u0006\u0004\bf\u0010HJ\u001e\u0010h\u001a\u00020\u00142\f\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00000gH\u0086\n¢\u0006\u0004\bh\u0010iJ\u001e\u0010\u0002\u001a\u00020\u00142\f\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00000jH\u0086\n¢\u0006\u0004\b\u0002\u0010kJ\r\u0010l\u001a\u00020\u0014¢\u0006\u0004\bl\u0010\u001dJ\u0017\u0010m\u001a\u00020\u00142\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bm\u0010\u0019J\u0015\u0010n\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bn\u0010\u0019JK\u0010p\u001a\u00020\u001426\u0010o\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00140\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\bp\u0010_J6\u0010q\u001a\u00020\u00142!\u0010o\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00140\rH\u0086\bø\u0001\u0000¢\u0006\u0004\bq\u0010rJ6\u0010s\u001a\u00020\u00142!\u0010o\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00140\rH\u0086\bø\u0001\u0000¢\u0006\u0004\bs\u0010rJ-\u0010t\u001a\u00020\u00122\u0018\u0010]\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00120\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\bt\u0010uJ-\u0010v\u001a\u00020\u00122\u0018\u0010]\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00120\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\bv\u0010uJ\r\u0010w\u001a\u00020\u0004¢\u0006\u0004\bw\u0010\u001fJ-\u0010x\u001a\u00020\u00042\u0018\u0010]\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00120\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\bx\u0010yJ\u0018\u0010z\u001a\u00020\u00122\u0006\u0010\n\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\bz\u0010{J\u0015\u0010|\u001a\u00020\u00122\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b|\u0010{J\u0015\u0010}\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0004\b}\u0010{J\u000f\u0010~\u001a\u00020\u0014H\u0000¢\u0006\u0004\b~\u0010\u001dJ\u000f\u0010\u007f\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u007f\u0010\u001dJ\u001a\u0010\u0081\u0001\u001a\u00020\u00142\u0007\u0010\u0080\u0001\u001a\u00020\u0004H\u0000¢\u0006\u0005\b\u0081\u0001\u0010\u0019J8\u0010\u0082\u0001\u001a\u00020\u00142!\u0010o\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00140\rH\u0081\bø\u0001\u0000¢\u0006\u0005\b\u0082\u0001\u0010rJ\u0011\u0010\u0083\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u0083\u0001\u0010\u001fJ\u001d\u0010\u0085\u0001\u001a\u00020\u00122\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0005\b\u0085\u0001\u0010{J\u0013\u0010\u0087\u0001\u001a\u00030\u0086\u0001H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001RE\u0010\f\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b~\u0010\u0089\u0001R2\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bt\u0010\u008a\u0001Rq\u0010\u0015\u001a^\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010\u008b\u0001R\u001f\u0010\u008e\u0001\u001a\u00020,8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0005\bv\u0010\u008c\u0001\u0012\u0005\b\u008d\u0001\u0010\u001dR&\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010>8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0005\bz\u0010\u008f\u0001\u0012\u0005\b\u0090\u0001\u0010\u001dR'\u0010\u0092\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010>8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0005\b|\u0010\u008f\u0001\u0012\u0005\b\u0091\u0001\u0010\u001dR\u0018\u0010\u0093\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b}\u0010\u008c\u0001R\u0017\u0010\u0094\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u00107R\u0017\u0010\u0095\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u00107R\u0017\u0010\u0096\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u00107R\u0017\u0010\u0097\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u00107R\u0017\u0010\u0098\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00107R\u0017\u0010\u0099\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u00107R\u0017\u0010\u009a\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u00107R\u0017\u0010\u009b\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00107R\u001d\u0010\u009e\u0001\u001a\u00020\u00048FX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u009d\u0001\u0010\u001d\u001a\u0005\b\u009c\u0001\u0010\u001fR\u0013\u0010 \u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010\u001fR\u0012\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010\u001fR\u0012\u0010\u001a\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b¢\u0001\u0010\u001f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006£\u0001"}, d2 = {"Landroidx/collection/m3;", "", "K", "V", "", "maxSize", "initialCapacity", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "key", "value", "sizeOf", "Lkotlin/Function1;", "createValueFromKey", "Lkotlin/Function4;", "oldValue", "newValue", "", "evicted", "", "onEntryRemoved", "<init>", "(IILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "G", "(I)V", "capacity", "F", "E", "()V", "l", "()I", "index", "Q", "k0", "(I)Ljava/lang/Object;", "j0", "J", "o", "(Ljava/lang/Object;)I", "n", "hash1", "m", "(I)I", "", "mapping", "q", "([J)V", "", "p", "([I)V", "c", "()Z", "R", "H", "I", "v", "(Ljava/lang/Object;)Ljava/lang/Object;", "n0", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Z", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "Lkotlin/Pair;", "pairs", "f0", "([Lkotlin/Pair;)V", "", "c0", "(Ljava/lang/Iterable;)V", "Lkotlin/sequences/Sequence;", "e0", "(Lkotlin/sequences/Sequence;)V", "", "from", "d0", "(Ljava/util/Map;)V", "Landroidx/collection/h3;", "a0", "(Landroidx/collection/h3;)V", "b0", "(Landroidx/collection/m3;)V", "pair", "W", "(Lkotlin/Pair;)V", "Y", "U", "X", "S", "T", "g0", "h0", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "predicate", "i0", "(Lkotlin/jvm/functions/Function2;)V", "N", "(Ljava/lang/Object;)V", "keys", "P", "([Ljava/lang/Object;)V", "M", "O", "Landroidx/collection/j3;", "L", "(Landroidx/collection/j3;)V", "Landroidx/collection/z2;", "(Landroidx/collection/z2;)V", "k", "l0", "o0", "block", "r", "t", "(Lkotlin/jvm/functions/Function1;)V", "u", "b", "(Lkotlin/jvm/functions/Function2;)Z", "d", "h", "i", "(Lkotlin/jvm/functions/Function2;)I", "e", "(Ljava/lang/Object;)Z", "f", "g", "a", "j", "newCapacity", "m0", "s", "hashCode", "other", "equals", "", "toString", "()Ljava/lang/String;", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function4;", "[J", "B", "metadata", "[Ljava/lang/Object;", "z", "D", "values", "nodes", "_capacity", "growthLimit", "_count", "_maxSize", "_size", "head", "tail", "hand", "x", "y", "count", "C", "size", "A", "w", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSieveCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SieveCache.kt\nandroidx/collection/SieveCache\n+ 2 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 SieveCache.kt\nandroidx/collection/SieveCacheKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 8 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 9 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,1148:1\n684#1,2:1161\n633#1:1163\n635#1,2:1165\n638#1,6:1168\n251#1,2:1174\n251#1,2:1176\n251#1,2:1178\n251#1,2:1181\n251#1,2:1201\n548#1,4:1210\n1025#1,6:1214\n1035#1,3:1221\n1038#1,2:1225\n251#1,2:1227\n1041#1,6:1229\n552#1:1235\n251#1,2:1236\n1025#1,6:1238\n1035#1,3:1245\n1038#1,9:1249\n1025#1,6:1289\n1035#1,3:1296\n1038#1,9:1300\n1025#1,6:1309\n1035#1,3:1316\n1038#1,9:1320\n1025#1,6:1329\n1035#1,3:1336\n1038#1,9:1340\n548#1,4:1349\n1025#1,6:1353\n1035#1,3:1360\n1038#1,9:1364\n552#1:1373\n548#1,4:1374\n1025#1,6:1378\n1035#1,3:1385\n1038#1,9:1389\n552#1:1398\n548#1,4:1399\n1025#1,6:1403\n1035#1,3:1410\n1038#1,9:1414\n552#1:1423\n1025#1,6:1424\n1035#1,3:1431\n1038#1,9:1435\n660#1,3:1462\n663#1:1466\n665#1,2:1468\n668#1,5:1471\n674#1,8:1477\n548#1,4:1638\n1025#1,6:1642\n1035#1,3:1649\n1038#1,9:1653\n552#1:1662\n548#1,4:1663\n1025#1,6:1667\n1035#1,3:1674\n1038#1,9:1678\n552#1:1687\n59#2,5:1149\n1#3:1154\n1254#4,6:1155\n1399#4:1194\n1270#4:1198\n1399#4:1220\n1270#4:1224\n1399#4:1244\n1270#4:1248\n1399#4:1268\n1270#4:1272\n1399#4:1295\n1270#4:1299\n1399#4:1315\n1270#4:1319\n1399#4:1335\n1270#4:1339\n1399#4:1359\n1270#4:1363\n1399#4:1384\n1270#4:1388\n1399#4:1409\n1270#4:1413\n1399#4:1430\n1270#4:1434\n1230#4:1450\n1254#4,6:1451\n1242#4:1457\n1241#4,4:1458\n1165#4,3:1489\n1179#4:1492\n1175#4:1493\n1372#4,3:1494\n1386#4,3:1497\n1312#4:1500\n1303#4:1501\n1297#4:1502\n1309#4:1503\n1393#4:1504\n1165#4,3:1505\n1175#4:1508\n1179#4:1509\n1372#4,3:1510\n1386#4,3:1513\n1312#4:1516\n1303#4:1517\n1297#4:1518\n1309#4:1519\n1393#4:1520\n1265#4:1521\n1220#4:1522\n1262#4:1523\n1220#4:1524\n1230#4:1525\n1254#4,6:1526\n1242#4:1532\n1241#4,4:1533\n1372#4,3:1537\n1399#4:1540\n1297#4:1541\n1144#4,14:1542\n1220#4:1556\n1165#4,3:1557\n1175#4:1560\n1179#4:1561\n1254#4,6:1562\n1220#4:1569\n1179#4:1570\n1254#4,6:1571\n1254#4,6:1577\n1179#4:1588\n1254#4,6:1589\n1268#4:1600\n1220#4:1601\n1165#4,3:1602\n1175#4:1605\n1179#4:1606\n1230#4:1607\n1254#4,6:1608\n1242#4:1614\n1241#4,4:1615\n1399#4:1636\n1270#4:1637\n1399#4:1648\n1270#4:1652\n1399#4:1673\n1270#4:1677\n1111#5:1164\n1114#5:1167\n1130#5:1444\n1123#5:1445\n1119#5:1446\n1123#5:1447\n1111#5:1448\n1114#5:1449\n1123#5:1465\n1127#5:1467\n1117#5:1470\n1114#5:1476\n1123#5:1485\n1127#5:1486\n1117#5:1487\n1114#5:1488\n1132#5:1568\n1144#5:1583\n1138#5:1584\n1141#5:1585\n1132#5:1586\n1132#5:1587\n1144#5:1595\n1138#5:1596\n1135#5:1597\n1132#5:1598\n1132#5:1599\n1123#5:1619\n1127#5:1620\n1096#5,2:1621\n1147#5:1623\n1098#5,2:1624\n1147#5:1626\n1147#5:1627\n1147#5:1628\n1147#5:1629\n1123#5:1630\n1127#5:1631\n1103#5,4:1632\n215#6:1180\n216#6:1183\n357#7,4:1184\n329#7,6:1188\n339#7,3:1195\n342#7,2:1199\n345#7,6:1203\n361#7:1209\n231#8,3:1258\n200#8,7:1261\n211#8,3:1269\n214#8,9:1273\n234#8:1282\n287#9,6:1283\n*S KotlinDebug\n*F\n+ 1 SieveCache.kt\nandroidx/collection/SieveCache\n*L\n229#1:1161,2\n288#1:1163\n288#1:1165,2\n288#1:1168,6\n300#1:1174,2\n311#1:1176,2\n322#1:1178,2\n332#1:1181,2\n341#1:1201,2\n350#1:1210,4\n350#1:1214,6\n350#1:1221,3\n350#1:1225,2\n350#1:1227,2\n350#1:1229,6\n350#1:1235\n358#1:1236,2\n447#1:1238,6\n447#1:1245,3\n447#1:1249,9\n551#1:1289,6\n551#1:1296,3\n551#1:1300,9\n563#1:1309,6\n563#1:1316,3\n563#1:1320,9\n575#1:1329,6\n575#1:1336,3\n575#1:1340,9\n580#1:1349,4\n580#1:1353,6\n580#1:1360,3\n580#1:1364,9\n580#1:1373\n586#1:1374,4\n586#1:1378,6\n586#1:1385,3\n586#1:1389,9\n586#1:1398\n596#1:1399,4\n596#1:1403,6\n596#1:1410,3\n596#1:1414,9\n596#1:1423\n609#1:1424,6\n609#1:1431,3\n609#1:1435,9\n654#1:1462,3\n654#1:1466\n654#1:1468,2\n654#1:1471,5\n654#1:1477,8\n1055#1:1638,4\n1055#1:1642,6\n1055#1:1649,3\n1055#1:1653,9\n1055#1:1662\n1081#1:1663,4\n1081#1:1667,6\n1081#1:1674,3\n1081#1:1678,9\n1081#1:1687\n131#1:1149,5\n211#1:1155,6\n341#1:1194\n341#1:1198\n350#1:1220\n350#1:1224\n447#1:1244\n447#1:1248\n486#1:1268\n486#1:1272\n551#1:1295\n551#1:1299\n563#1:1315\n563#1:1319\n575#1:1335\n575#1:1339\n580#1:1359\n580#1:1363\n586#1:1384\n586#1:1388\n596#1:1409\n596#1:1413\n609#1:1430\n609#1:1434\n648#1:1450\n648#1:1451,6\n648#1:1457\n648#1:1458,4\n688#1:1489,3\n689#1:1492\n692#1:1493\n696#1:1494,3\n697#1:1497,3\n698#1:1500\n699#1:1501\n699#1:1502\n703#1:1503\n706#1:1504\n718#1:1505,3\n719#1:1508\n720#1:1509\n727#1:1510,3\n728#1:1513,3\n729#1:1516\n730#1:1517\n730#1:1518\n734#1:1519\n737#1:1520\n746#1:1521\n746#1:1522\n752#1:1523\n752#1:1524\n753#1:1525\n753#1:1526,6\n753#1:1532\n753#1:1533,4\n764#1:1537,3\n765#1:1540\n767#1:1541\n841#1:1542,14\n847#1:1556\n861#1:1557,3\n862#1:1560\n873#1:1561\n874#1:1562,6\n888#1:1569\n891#1:1570\n892#1:1571,6\n893#1:1577,6\n915#1:1588\n916#1:1589,6\n980#1:1600\n980#1:1601\n982#1:1602,3\n983#1:1605\n985#1:1606\n985#1:1607\n985#1:1608,6\n985#1:1614\n985#1:1615,4\n1030#1:1636\n1037#1:1637\n1055#1:1648\n1055#1:1652\n1081#1:1673\n1081#1:1677\n288#1:1164\n288#1:1167\n619#1:1444\n621#1:1445\n622#1:1446\n626#1:1447\n633#1:1448\n636#1:1449\n654#1:1465\n654#1:1467\n654#1:1470\n654#1:1476\n662#1:1485\n663#1:1486\n666#1:1487\n672#1:1488\n878#1:1568\n905#1:1583\n907#1:1584\n908#1:1585\n910#1:1586\n912#1:1587\n931#1:1595\n933#1:1596\n934#1:1597\n936#1:1598\n940#1:1599\n1001#1:1619\n1002#1:1620\n1003#1:1621,2\n1003#1:1623\n1003#1:1624,2\n1003#1:1626\n1005#1:1627\n1006#1:1628\n1007#1:1629\n1014#1:1630\n1015#1:1631\n1016#1:1632,4\n332#1:1180\n332#1:1183\n341#1:1184,4\n341#1:1188,6\n341#1:1195,3\n341#1:1199,2\n341#1:1203,6\n341#1:1209\n486#1:1258,3\n486#1:1261,7\n486#1:1269,3\n486#1:1273,9\n486#1:1282\n491#1:1283,6\n*E\n"})
public final class m3<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function2<K, V, Integer> f6070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<K, V> f6071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function4<K, V, V, Boolean, Unit> f6072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public long[] f6073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public Object[] f6074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    public Object[] f6075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private long[] f6076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6082m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6083n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6084o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: SieveCache.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "K", "V", "<anonymous parameter 0>", "<anonymous parameter 1>", "", "d", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Integer;"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<K, V, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f6085b = new a(2);

        a() {
            super(2);
        }

        public final Integer d(K k10, V v10) {
            Intrinsics.p(k10, "<anonymous parameter 0>");
            Intrinsics.p(v10, "<anonymous parameter 1>");
            return 1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Object obj2) {
            d(obj, obj2);
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: SieveCache.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "K", "V", "it", "", "d", "(Ljava/lang/Object;)Ljava/lang/Void;"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f6086b = new b(1);

        b() {
            super(1);
        }

        public final Void d(K it) {
            Intrinsics.p(it, "it");
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            d(obj);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: SieveCache.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012\b\u0010\u0005\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"", "K", "V", "<anonymous parameter 0>", "<anonymous parameter 1>", "<anonymous parameter 2>", "", "<anonymous parameter 3>", "", "d", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements Function4<K, V, V, Boolean, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f6087b = new c(4);

        c() {
            super(4);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(Object obj, Object obj2, Object obj3, Boolean bool) {
            d(obj, obj2, obj3, bool.booleanValue());
            return Unit.f107790a;
        }

        public final void d(K k10, V v10, V v11, boolean z10) {
            Intrinsics.p(k10, "<anonymous parameter 0>");
            Intrinsics.p(v10, "<anonymous parameter 1>");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m3(@androidx.annotation.g0(from = 1, to = 2147483646) int i10, @androidx.annotation.g0(from = 0, to = 2147483646) int i11, @qd.l Function2<? super K, ? super V, Integer> sizeOf, @qd.l Function1<? super K, ? extends V> createValueFromKey, @qd.l Function4<? super K, ? super V, ? super V, ? super Boolean, Unit> onEntryRemoved) {
        Intrinsics.p(sizeOf, "sizeOf");
        Intrinsics.p(createValueFromKey, "createValueFromKey");
        Intrinsics.p(onEntryRemoved, "onEntryRemoved");
        this.f6070a = sizeOf;
        this.f6071b = createValueFromKey;
        this.f6072c = onEntryRemoved;
        this.f6073d = i3.f6016e;
        Object[] objArr = r.a.f118244c;
        this.f6074e = objArr;
        this.f6075f = objArr;
        this.f6076g = n3.j();
        this.f6082m = Integer.MAX_VALUE;
        this.f6083n = Integer.MAX_VALUE;
        this.f6084o = Integer.MAX_VALUE;
        if (!(i10 > 0)) {
            r.f.c("maxSize must be > 0");
            throw null;
        }
        this.f6080k = i10;
        G(i3.A(i11));
    }

    @PublishedApi
    public static /* synthetic */ void B() {
    }

    @PublishedApi
    public static /* synthetic */ void D() {
    }

    private final void E() {
        this.f6078i = i3.p(this.f6077h) - this.f6079j;
    }

    private final void F(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = i3.f6016e;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            ArraysKt.U1(jArr2, -9187201950435737472L, 0, 0, 6, null);
            int i11 = i10 >> 3;
            long j10 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j10)) | j10;
            jArr = jArr2;
        }
        this.f6073d = jArr;
        E();
    }

    private final void G(int i10) {
        long[] jArrJ;
        int iMax = i10 > 0 ? Math.max(7, i3.y(i10)) : 0;
        this.f6077h = iMax;
        F(iMax);
        this.f6074e = iMax == 0 ? r.a.f118244c : new Object[iMax];
        this.f6075f = iMax == 0 ? r.a.f118244c : new Object[iMax];
        if (iMax == 0) {
            jArrJ = n3.j();
        } else {
            long[] jArr = new long[iMax];
            ArraysKt.U1(jArr, 4611686018427387903L, 0, 0, 6, null);
            jArrJ = jArr;
        }
        this.f6076g = jArrJ;
    }

    private final void J(int i10) {
        long[] jArr = this.f6076g;
        jArr[i10] = (jArr[i10] & 4611686018427387903L) | 4611686018427387904L;
    }

    private final void Q(int i10) {
        long[] jArr = this.f6076g;
        int i11 = this.f6082m;
        jArr[i10] = (((long) i11) & n3.f6103c) | 4611686016279904256L;
        if (i11 != Integer.MAX_VALUE) {
            jArr[i11] = ((((long) i10) & n3.f6103c) << 31) | (jArr[i11] & n3.f6107g);
        }
        this.f6082m = i10;
        if (this.f6083n == Integer.MAX_VALUE) {
            this.f6083n = i10;
        }
    }

    private final void j0(int i10) {
        long[] jArr = this.f6076g;
        long j10 = jArr[i10];
        int i11 = (int) ((j10 >> 31) & n3.f6103c);
        int i12 = (int) (j10 & n3.f6103c);
        if (i11 != Integer.MAX_VALUE) {
            jArr[i11] = (jArr[i11] & n3.f6108h) | (((long) i12) & n3.f6103c);
        } else {
            this.f6082m = i12;
        }
        if (i12 != Integer.MAX_VALUE) {
            jArr[i12] = ((((long) i11) & n3.f6103c) << 31) | (jArr[i12] & n3.f6107g);
        } else {
            this.f6083n = i11;
        }
        if (this.f6084o == i10) {
            this.f6084o = i11;
        }
        jArr[i10] = 4611686018427387903L;
    }

    private final V k0(int i10) {
        this.f6079j--;
        long[] jArr = this.f6073d;
        int i11 = this.f6077h;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j10 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j10;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j10;
        this.f6074e[i10] = null;
        Object[] objArr = this.f6075f;
        V v10 = (V) objArr[i10];
        objArr[i10] = null;
        long[] jArr2 = this.f6076g;
        long j11 = jArr2[i10];
        int i14 = (int) ((j11 >> 31) & n3.f6103c);
        int i15 = (int) (j11 & n3.f6103c);
        if (i14 != Integer.MAX_VALUE) {
            jArr2[i14] = (jArr2[i14] & n3.f6108h) | (((long) i15) & n3.f6103c);
        } else {
            this.f6082m = i15;
        }
        if (i15 != Integer.MAX_VALUE) {
            jArr2[i15] = ((((long) i14) & n3.f6103c) << 31) | (jArr2[i15] & n3.f6107g);
        } else {
            this.f6083n = i14;
        }
        if (this.f6084o == i10) {
            this.f6084o = i14;
        }
        jArr2[i10] = 4611686018427387903L;
        return v10;
    }

    private final int l() {
        long[] jArr = this.f6076g;
        int i10 = this.f6084o;
        if (i10 == Integer.MAX_VALUE) {
            i10 = this.f6083n;
        }
        while (i10 != Integer.MAX_VALUE) {
            long j10 = jArr[i10];
            if (((int) ((j10 >> 62) & 1)) == 0) {
                break;
            }
            int i11 = (int) (n3.f6103c & (j10 >> 31));
            jArr[i10] = 4611686018427387903L & j10;
            i10 = i11 != Integer.MAX_VALUE ? i11 : this.f6083n;
        }
        int i12 = (int) (n3.f6103c & (jArr[i10] >> 31));
        this.f6084o = i12 != Integer.MAX_VALUE ? i12 : Integer.MAX_VALUE;
        return i10;
    }

    private final int m(int i10) {
        int i11 = this.f6077h;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f6073d;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j10 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j11 = j10 & ((~j10) << 7) & (-9187201950435737472L);
            if (j11 != 0) {
                return (i12 + (Long.numberOfTrailingZeros(j11) >> 3)) & i11;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
    }

    private final int n(K k10) {
        int iHashCode = (k10 != null ? k10.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 >>> 7;
        int i12 = i10 & 127;
        int i13 = this.f6077h;
        int i14 = i11 & i13;
        int i15 = 0;
        while (true) {
            long[] jArr = this.f6073d;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = i12;
            int i18 = i12;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j13) >> 3)) & i13;
                if (Intrinsics.g(this.f6074e[iNumberOfTrailingZeros], k10)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int iM = m(i11);
                if (this.f6078i == 0 && ((this.f6073d[iM >> 3] >> ((iM & 7) << 3)) & 255) != 254) {
                    a();
                    iM = m(i11);
                }
                this.f6079j++;
                int i19 = this.f6078i;
                long[] jArr2 = this.f6073d;
                int i20 = iM >> 3;
                long j14 = jArr2[i20];
                int i21 = (iM & 7) << 3;
                this.f6078i = i19 - (((j14 >> i21) & 255) == 128 ? 1 : 0);
                int i22 = this.f6077h;
                long j15 = ((~(255 << i21)) & j14) | (j11 << i21);
                jArr2[i20] = j15;
                jArr2[(((iM - 7) & i22) + (i22 & 7)) >> 3] = j15;
                return ~iM;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
            i12 = i18;
        }
    }

    private final int o(K k10) {
        int i10 = 0;
        int iHashCode = (k10 != null ? k10.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = this.f6077h;
        int i14 = i11 >>> 7;
        while (true) {
            int i15 = i14 & i13;
            long[] jArr = this.f6073d;
            int i16 = i15 >> 3;
            int i17 = (i15 & 7) << 3;
            long j10 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j11 = (((long) i12) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i15) & i13;
                if (Intrinsics.g(this.f6074e[iNumberOfTrailingZeros], k10)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i10 += 8;
            i14 = i15 + i10;
        }
    }

    private final void p(int[] iArr) {
        long[] jArr = this.f6076g;
        int length = jArr.length;
        int i10 = 0;
        while (true) {
            int i11 = Integer.MAX_VALUE;
            if (i10 >= length) {
                break;
            }
            long j10 = jArr[i10];
            int i12 = (int) ((j10 >> 31) & n3.f6103c);
            int i13 = (int) (j10 & n3.f6103c);
            long j11 = ((j10 & n3.f6106f) | ((long) (i12 == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[i12]))) << 31;
            if (i13 != Integer.MAX_VALUE) {
                i11 = iArr[i13];
            }
            jArr[i10] = j11 | ((long) i11);
            i10++;
        }
        int i14 = this.f6082m;
        if (i14 != Integer.MAX_VALUE) {
            this.f6082m = iArr[i14];
        }
        int i15 = this.f6083n;
        if (i15 != Integer.MAX_VALUE) {
            this.f6083n = iArr[i15];
        }
        int i16 = this.f6084o;
        if (i16 != Integer.MAX_VALUE) {
            this.f6084o = iArr[i16];
        }
    }

    private final void q(long[] jArr) {
        long[] jArr2 = this.f6076g;
        int length = jArr2.length;
        int i10 = 0;
        while (true) {
            int i11 = Integer.MAX_VALUE;
            if (i10 >= length) {
                break;
            }
            long j10 = jArr2[i10];
            int i12 = (int) ((j10 >> 31) & n3.f6103c);
            int i13 = (int) (j10 & n3.f6103c);
            long j11 = ((j10 & n3.f6106f) | ((long) (i12 == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr[i12] & 4294967295L)))) << 31;
            if (i13 != Integer.MAX_VALUE) {
                i11 = (int) (4294967295L & jArr[i13]);
            }
            jArr2[i10] = ((long) i11) | j11;
            i10++;
        }
        int i14 = this.f6082m;
        if (i14 != Integer.MAX_VALUE) {
            this.f6082m = (int) (jArr[i14] & 4294967295L);
        }
        int i15 = this.f6083n;
        if (i15 != Integer.MAX_VALUE) {
            this.f6083n = (int) (jArr[i15] & 4294967295L);
        }
        int i16 = this.f6084o;
        if (i16 != Integer.MAX_VALUE) {
            this.f6084o = (int) (jArr[i16] & 4294967295L);
        }
    }

    public static /* synthetic */ void y() {
    }

    @PublishedApi
    public static /* synthetic */ void z() {
    }

    public final int A() {
        return this.f6080k;
    }

    public final int C() {
        return this.f6081l;
    }

    public final boolean H() {
        return this.f6079j == 0;
    }

    public final boolean I() {
        return this.f6079j != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K(@qd.l z2<K> keys) {
        Intrinsics.p(keys, "keys");
        Object[] objArr = keys.f6297a;
        int i10 = keys.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            g0(objArr[i11]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L(@qd.l j3<K> keys) {
        Intrinsics.p(keys, "keys");
        Object[] objArr = keys.f6033b;
        long[] jArr = keys.f6032a;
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
                        g0(objArr[(i10 << 3) + i12]);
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

    public final void M(@qd.l Iterable<? extends K> keys) {
        Intrinsics.p(keys, "keys");
        Iterator<? extends K> it = keys.iterator();
        while (it.hasNext()) {
            g0(it.next());
        }
    }

    public final void N(@qd.l K key) {
        Intrinsics.p(key, "key");
        g0(key);
    }

    public final void O(@qd.l Sequence<? extends K> keys) {
        Intrinsics.p(keys, "keys");
        Iterator<? extends K> it = keys.iterator();
        while (it.hasNext()) {
            g0(it.next());
        }
    }

    public final void P(@qd.l K[] keys) {
        Intrinsics.p(keys, "keys");
        for (K k10 : keys) {
            g0(k10);
        }
    }

    public final boolean R() {
        return this.f6079j == 0;
    }

    public final void S(@qd.l h3<K, V> from) {
        Intrinsics.p(from, "from");
        a0(from);
    }

    public final void T(@qd.l m3<K, V> from) {
        Intrinsics.p(from, "from");
        b0(from);
    }

    public final void U(@qd.l Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.p(pairs, "pairs");
        c0(pairs);
    }

    public final void V(@qd.l Map<K, ? extends V> from) {
        Intrinsics.p(from, "from");
        d0(from);
    }

    public final void W(@qd.l Pair<? extends K, ? extends V> pair) {
        Intrinsics.p(pair, "pair");
        Z(pair.e(), pair.f());
    }

    public final void X(@qd.l Sequence<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.p(pairs, "pairs");
        e0(pairs);
    }

    public final void Y(@qd.l Pair<? extends K, ? extends V>[] pairs) {
        Intrinsics.p(pairs, "pairs");
        f0(pairs);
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
    @qd.m
    public final V Z(@qd.l K key, @qd.l V value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        int iN = n(key);
        if (iN < 0) {
            iN = ~iN;
        }
        Object[] objArr = this.f6075f;
        V v10 = (V) objArr[iN];
        objArr[iN] = value;
        this.f6074e[iN] = key;
        int iIntValue = this.f6070a.invoke(key, value).intValue() + this.f6081l;
        this.f6081l = iIntValue;
        if (v10 != null) {
            this.f6081l = iIntValue - ((Number) this.f6070a.invoke(key, v10)).intValue();
            this.f6072c.H(key, v10, value, Boolean.FALSE);
            o0(this.f6080k);
            return v10;
        }
        o0(this.f6080k);
        long[] jArr = this.f6076g;
        int i10 = this.f6082m;
        jArr[iN] = (((long) i10) & n3.f6103c) | 4611686016279904256L;
        if (i10 != Integer.MAX_VALUE) {
            jArr[i10] = (jArr[i10] & n3.f6107g) | ((n3.f6103c & ((long) iN)) << 31);
        }
        this.f6082m = iN;
        if (this.f6083n == Integer.MAX_VALUE) {
            this.f6083n = iN;
        }
        return v10;
    }

    public final void a() {
        if (this.f6077h > 8) {
            long j10 = this.f6079j;
            ULong.h(j10);
            if (Long.compareUnsigned(j10 * 32, ((long) this.f6077h) * 25) <= 0) {
                j();
                return;
            }
        }
        m0(i3.x(this.f6077h));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a0(@qd.l h3<K, V> from) {
        Intrinsics.p(from, "from");
        Object[] objArr = from.f6001b;
        Object[] objArr2 = from.f6002c;
        long[] jArr = from.f6000a;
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
                        Z(objArr[i13], objArr2[i13]);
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

    public final boolean b(@qd.l Function2<? super K, ? super V, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        Object[] objArr = this.f6074e;
        Object[] objArr2 = this.f6075f;
        long[] jArr = this.f6073d;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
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
                        Intrinsics.n(obj, "null cannot be cast to non-null type K of androidx.collection.SieveCache");
                        Object obj2 = objArr2[i13];
                        Intrinsics.n(obj2, "null cannot be cast to non-null type V of androidx.collection.SieveCache");
                        if (!predicate.invoke(obj, obj2).booleanValue()) {
                            return false;
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return true;
                }
            }
            if (i10 == length) {
                return true;
            }
            i10++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0(@qd.l m3<K, V> from) {
        Intrinsics.p(from, "from");
        Object[] objArr = from.f6074e;
        Object[] objArr2 = from.f6075f;
        long[] jArr = from.f6073d;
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
                        Intrinsics.n(obj, "null cannot be cast to non-null type K of androidx.collection.SieveCache");
                        Object obj2 = objArr2[i13];
                        Intrinsics.n(obj2, "null cannot be cast to non-null type V of androidx.collection.SieveCache");
                        Z(obj, obj2);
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

    public final boolean c() {
        return this.f6079j != 0;
    }

    public final void c0(@qd.l Iterable<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.p(pairs, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairs) {
            Z(pair.a(), pair.b());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(@qd.l Function2<? super K, ? super V, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        Object[] objArr = this.f6074e;
        Object[] objArr2 = this.f6075f;
        long[] jArr = this.f6073d;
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
                            Object obj = objArr[i13];
                            Intrinsics.n(obj, "null cannot be cast to non-null type K of androidx.collection.SieveCache");
                            Object obj2 = objArr2[i13];
                            Intrinsics.n(obj2, "null cannot be cast to non-null type V of androidx.collection.SieveCache");
                            if (predicate.invoke(obj, obj2).booleanValue()) {
                                return true;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return false;
    }

    public final void d0(@qd.l Map<K, ? extends V> from) {
        Intrinsics.p(from, "from");
        for (Map.Entry<K, ? extends V> entry : from.entrySet()) {
            Z(entry.getKey(), entry.getValue());
        }
    }

    public final boolean e(@qd.l K key) {
        Intrinsics.p(key, "key");
        return o(key) >= 0;
    }

    public final void e0(@qd.l Sequence<? extends Pair<? extends K, ? extends V>> pairs) {
        Intrinsics.p(pairs, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairs) {
            Z(pair.a(), pair.b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(@qd.m Object obj) {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m3)) {
            return false;
        }
        m3 m3Var = (m3) obj;
        if (m3Var.f6081l != this.f6081l || m3Var.f6079j != this.f6079j) {
            return false;
        }
        Object[] objArr = this.f6074e;
        Object[] objArr2 = this.f6075f;
        long[] jArr = this.f6073d;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                int i12 = 0;
                while (i12 < i11) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj2 = objArr[i13];
                        z11 = z12;
                        Intrinsics.n(obj2, "null cannot be cast to non-null type K of androidx.collection.SieveCache");
                        Object obj3 = objArr2[i13];
                        Intrinsics.n(obj3, "null cannot be cast to non-null type V of androidx.collection.SieveCache");
                        if (!obj3.equals(m3Var.v(obj2))) {
                            return false;
                        }
                    } else {
                        z11 = z12;
                    }
                    j10 >>= 8;
                    i12++;
                    z12 = z11;
                }
                z10 = z12;
                if (i11 != 8) {
                    return z10;
                }
            } else {
                z10 = z12;
            }
            if (i10 == length) {
                return z10;
            }
            i10++;
            z12 = z10;
        }
    }

    public final boolean f(@qd.l K key) {
        Intrinsics.p(key, "key");
        return o(key) >= 0;
    }

    public final void f0(@qd.l Pair<? extends K, ? extends V>[] pairs) {
        Intrinsics.p(pairs, "pairs");
        for (Pair<? extends K, ? extends V> pair : pairs) {
            Z(pair.a(), pair.b());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(@qd.l V value) {
        Intrinsics.p(value, "value");
        Object[] objArr = this.f6075f;
        long[] jArr = this.f6073d;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            Object obj = objArr[(i10 << 3) + i12];
                            Intrinsics.n(obj, "null cannot be cast to non-null type V of androidx.collection.SieveCache");
                            if (value.equals(obj)) {
                                return true;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return false;
    }

    @qd.m
    public final V g0(@qd.l K key) {
        V vK0;
        Intrinsics.p(key, "key");
        int iO = o(key);
        if (iO < 0 || (vK0 = k0(iO)) == null) {
            return null;
        }
        this.f6081l -= this.f6070a.invoke(key, vK0).intValue();
        this.f6072c.H(key, vK0, null, Boolean.FALSE);
        return vK0;
    }

    public final int h() {
        return this.f6081l;
    }

    public final boolean h0(@qd.l K key, @qd.l V value) {
        V vK0;
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        int iO = o(key);
        if (iO < 0 || !Intrinsics.g(this.f6075f[iO], value) || (vK0 = k0(iO)) == null) {
            return false;
        }
        this.f6081l -= this.f6070a.invoke(key, vK0).intValue();
        this.f6072c.H(key, vK0, null, Boolean.FALSE);
        return true;
    }

    public int hashCode() {
        Object[] objArr = this.f6074e;
        Object[] objArr2 = this.f6075f;
        long[] jArr = this.f6073d;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i10 = 0;
        int iHashCode = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = objArr[i13];
                        Intrinsics.n(obj, "null cannot be cast to non-null type K of androidx.collection.SieveCache");
                        Object obj2 = objArr2[i13];
                        Intrinsics.n(obj2, "null cannot be cast to non-null type V of androidx.collection.SieveCache");
                        iHashCode += obj2.hashCode() ^ obj.hashCode();
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return iHashCode;
                }
            }
            if (i10 == length) {
                return iHashCode;
            }
            i10++;
        }
    }

    public final int i(@qd.l Function2<? super K, ? super V, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        Object[] objArr = this.f6074e;
        Object[] objArr2 = this.f6075f;
        long[] jArr = this.f6073d;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j10) < 128) {
                        int i14 = (i10 << 3) + i13;
                        Object obj = objArr[i14];
                        Intrinsics.n(obj, "null cannot be cast to non-null type K of androidx.collection.SieveCache");
                        Object obj2 = objArr2[i14];
                        Intrinsics.n(obj2, "null cannot be cast to non-null type V of androidx.collection.SieveCache");
                        if (predicate.invoke(obj, obj2).booleanValue()) {
                            i11++;
                        }
                    }
                    j10 >>= 8;
                }
                if (i12 != 8) {
                    return i11;
                }
            }
            if (i10 == length) {
                return i11;
            }
            i10++;
        }
    }

    public final void i0(@qd.l Function2<? super K, ? super V, Boolean> predicate) {
        Intrinsics.p(predicate, "predicate");
        long[] jArr = this.f6073d;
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
                        Object obj = this.f6074e[i13];
                        Intrinsics.n(obj, "null cannot be cast to non-null type K of androidx.collection.SieveCache");
                        Object obj2 = this.f6075f[i13];
                        Intrinsics.n(obj2, "null cannot be cast to non-null type V of androidx.collection.SieveCache");
                        if (predicate.invoke(obj, obj2).booleanValue()) {
                            V vK0 = k0(i13);
                            if (vK0 == null) {
                                return;
                            }
                            this.f6081l -= this.f6070a.invoke((K) obj, vK0).intValue();
                            this.f6072c.H((K) obj, vK0, null, Boolean.FALSE);
                        } else {
                            continue;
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

    public final void j() {
        int i10;
        Object[] objArr;
        long[] jArr = this.f6073d;
        if (jArr == null) {
            return;
        }
        int i11 = this.f6077h;
        Object[] objArr2 = this.f6074e;
        Object[] objArr3 = this.f6075f;
        long[] jArr2 = this.f6076g;
        long[] jArr3 = new long[i11];
        long j10 = 9223372034707292159L;
        int i12 = 0;
        ArraysKt.L1(jArr3, 9223372034707292159L, 0, i11);
        int i13 = (i11 + 7) >> 3;
        for (int i14 = 0; i14 < i13; i14++) {
            long j11 = jArr[i14] & (-9187201950435737472L);
            jArr[i14] = (-72340172838076674L) & ((~j11) + (j11 >>> 7));
        }
        int iNe = ArraysKt.Ne(jArr);
        int i15 = iNe - 1;
        jArr[i15] = (jArr[i15] & 72057594037927935L) | (-72057594037927936L);
        jArr[iNe] = jArr[0];
        int i16 = 0;
        while (i16 != i11) {
            int i17 = i16 >> 3;
            int i18 = (i16 & 7) << 3;
            long j12 = (jArr[i17] >> i18) & 255;
            if (j12 != 128 && j12 == 254) {
                Object obj = objArr2[i16];
                int iHashCode = (obj != null ? obj.hashCode() : i12) * (-862048943);
                int i19 = iHashCode ^ (iHashCode << 16);
                int i20 = i19 >>> 7;
                long j13 = j10;
                int iM = m(i20);
                int i21 = i20 & i11;
                if (((iM - i21) & i11) / 8 == ((i16 - i21) & i11) / 8) {
                    int i22 = i12;
                    int i23 = i16;
                    jArr[i17] = (((long) (i19 & 127)) << i18) | ((~(255 << i18)) & jArr[i17]);
                    if (jArr3[i23] == j13) {
                        long j14 = i23;
                        jArr3[i23] = j14 | (j14 << 32);
                    }
                    jArr[jArr.length - 1] = jArr[i22];
                    i16 = i23 + 1;
                    j10 = j13;
                    i12 = i22;
                } else {
                    int i24 = i12;
                    int i25 = iM >> 3;
                    long j15 = jArr[i25];
                    int i26 = (iM & 7) << 3;
                    if (((j15 >> i26) & 255) == 128) {
                        i10 = i11;
                        objArr = objArr2;
                        jArr[i25] = (j15 & (~(255 << i26))) | (((long) (i19 & 127)) << i26);
                        jArr[i17] = (jArr[i17] & (~(255 << i18))) | (128 << i18);
                        objArr[iM] = objArr[i16];
                        objArr[i16] = null;
                        objArr3[iM] = objArr3[i16];
                        objArr3[i16] = null;
                        jArr2[iM] = jArr2[i16];
                        jArr2[i16] = 4611686018427387903L;
                        int i27 = (int) ((jArr3[i16] >> 32) & 4294967295L);
                        if (i27 != Integer.MAX_VALUE) {
                            jArr3[i27] = (jArr3[i27] & (-4294967296L)) | ((long) iM);
                            jArr3[i16] = (jArr3[i16] & 4294967295L) | (-4294967296L);
                        } else {
                            jArr3[i16] = (((long) Integer.MAX_VALUE) << 32) | ((long) iM);
                        }
                        jArr3[iM] = (((long) i16) << 32) | ((long) Integer.MAX_VALUE);
                    } else {
                        i10 = i11;
                        objArr = objArr2;
                        jArr[i25] = (((long) (i19 & 127)) << i26) | (j15 & (~(255 << i26)));
                        Object obj2 = objArr[iM];
                        objArr[iM] = objArr[i16];
                        objArr[i16] = obj2;
                        Object obj3 = objArr3[iM];
                        objArr3[iM] = objArr3[i16];
                        objArr3[i16] = obj3;
                        long j16 = jArr2[iM];
                        jArr2[iM] = jArr2[i16];
                        jArr2[i16] = j16;
                        int i28 = (int) ((jArr3[i16] >> 32) & 4294967295L);
                        if (i28 != Integer.MAX_VALUE) {
                            long j17 = iM;
                            jArr3[i28] = (jArr3[i28] & (-4294967296L)) | j17;
                            jArr3[i16] = (jArr3[i16] & 4294967295L) | (j17 << 32);
                        } else {
                            long j18 = iM;
                            jArr3[i16] = j18 | (j18 << 32);
                            i28 = i16;
                        }
                        jArr3[iM] = (((long) i28) << 32) | ((long) i16);
                        i16--;
                    }
                    jArr[jArr.length - 1] = jArr[i24];
                    i16++;
                    i11 = i10;
                    j10 = j13;
                    i12 = i24;
                    objArr2 = objArr;
                }
            } else {
                i16++;
            }
        }
        E();
        q(jArr3);
    }

    public final void k() {
        o0(-1);
    }

    public final void l0(@androidx.annotation.g0(from = 1, to = 2147483646) int i10) {
        this.f6080k = i10;
        o0(i10);
    }

    public final void m0(int i10) {
        long[] jArr;
        Object[] objArr;
        long[] jArr2 = this.f6073d;
        Object[] objArr2 = this.f6074e;
        Object[] objArr3 = this.f6075f;
        long[] jArr3 = this.f6076g;
        int i11 = this.f6077h;
        int[] iArr = new int[i11];
        G(i10);
        long[] jArr4 = this.f6073d;
        Object[] objArr4 = this.f6074e;
        Object[] objArr5 = this.f6075f;
        long[] jArr5 = this.f6076g;
        int i12 = this.f6077h;
        int i13 = 0;
        while (i13 < i11) {
            if (((jArr2[i13 >> 3] >> ((i13 & 7) << 3)) & 255) < 128) {
                Object obj = objArr2[i13];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i14 = iHashCode ^ (iHashCode << 16);
                int iM = m(i14 >>> 7);
                jArr = jArr2;
                objArr = objArr2;
                long j10 = i14 & 127;
                int i15 = iM >> 3;
                int i16 = (iM & 7) << 3;
                long j11 = (jArr4[i15] & (~(255 << i16))) | (j10 << i16);
                jArr4[i15] = j11;
                jArr4[(((iM - 7) & i12) + (i12 & 7)) >> 3] = j11;
                objArr4[iM] = obj;
                objArr5[iM] = objArr3[i13];
                jArr5[iM] = jArr3[i13];
                iArr[i13] = iM;
            } else {
                jArr = jArr2;
                objArr = objArr2;
            }
            i13++;
            jArr2 = jArr;
            objArr2 = objArr;
        }
        p(iArr);
    }

    public final void n0(@qd.l K key, @qd.l V value) {
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
        Z(key, value);
    }

    public final void o0(int i10) {
        int iL;
        while (this.f6081l > i10 && this.f6079j != 0 && (iL = l()) != Integer.MAX_VALUE) {
            Object obj = this.f6074e[iL];
            Intrinsics.n(obj, "null cannot be cast to non-null type K of androidx.collection.SieveCache");
            V vK0 = k0(iL);
            if (vK0 != null) {
                this.f6081l -= this.f6070a.invoke((K) obj, vK0).intValue();
                this.f6072c.H((K) obj, vK0, null, Boolean.TRUE);
            }
        }
    }

    public final void r(@qd.l Function2<? super K, ? super V, Unit> block) {
        Intrinsics.p(block, "block");
        Object[] objArr = this.f6074e;
        Object[] objArr2 = this.f6075f;
        long[] jArr = this.f6073d;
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
                        Intrinsics.n(obj, "null cannot be cast to non-null type K of androidx.collection.SieveCache");
                        Object obj2 = objArr2[i13];
                        Intrinsics.n(obj2, "null cannot be cast to non-null type V of androidx.collection.SieveCache");
                        block.invoke(obj, obj2);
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

    @PublishedApi
    public final void s(@qd.l Function1<? super Integer, Unit> block) {
        Intrinsics.p(block, "block");
        long[] jArr = this.f6073d;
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
                        p.a(i10 << 3, i12, block);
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

    public final void t(@qd.l Function1<? super K, Unit> block) {
        Intrinsics.p(block, "block");
        Object[] objArr = this.f6074e;
        long[] jArr = this.f6073d;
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
                        Object obj = objArr[(i10 << 3) + i12];
                        Intrinsics.n(obj, "null cannot be cast to non-null type K of androidx.collection.SieveCache");
                        block.invoke(obj);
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

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SieveCache[maxSize=");
        sb2.append(this.f6080k);
        sb2.append(", size=");
        sb2.append(this.f6081l);
        sb2.append(", capacity=");
        sb2.append(this.f6077h);
        sb2.append(", count=");
        return j0.a(sb2, this.f6079j, ']');
    }

    public final void u(@qd.l Function1<? super V, Unit> block) {
        Intrinsics.p(block, "block");
        Object[] objArr = this.f6075f;
        long[] jArr = this.f6073d;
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
                        Object obj = objArr[(i10 << 3) + i12];
                        Intrinsics.n(obj, "null cannot be cast to non-null type V of androidx.collection.SieveCache");
                        block.invoke(obj);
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

    @qd.m
    public final V v(@qd.l K key) {
        Intrinsics.p(key, "key");
        int iO = o(key);
        if (iO >= 0) {
            long[] jArr = this.f6076g;
            jArr[iO] = (jArr[iO] & 4611686018427387903L) | 4611686018427387904L;
            return (V) this.f6075f[iO];
        }
        V vInvoke = this.f6071b.invoke(key);
        if (vInvoke == null) {
            return null;
        }
        Z(key, vInvoke);
        return vInvoke;
    }

    public final int w() {
        return this.f6077h;
    }

    public final int x() {
        return this.f6079j;
    }

    public /* synthetic */ m3(int i10, int i11, Function2 function2, Function1 function1, Function4 function4, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i12 & 2) != 0 ? 6 : i11, (i12 & 4) != 0 ? a.f6085b : function2, (i12 & 8) != 0 ? b.f6086b : function1, (i12 & 16) != 0 ? c.f6087b : function4);
    }
}