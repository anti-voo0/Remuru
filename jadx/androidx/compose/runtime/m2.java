package androidx.compose.runtime;

import android.os.Trace;
import androidx.compose.runtime.external.kotlinx.collections.immutable.h;
import androidx.compose.runtime.internal.s0;
import e0.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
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

/* JADX INFO: compiled from: GapComposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Þ\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0002õ\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0004¸\u0001«\u0002BQ\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010\u0016J\u0019\u0010$\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020(2\u0006\u0010+\u001a\u00020\u0019H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020(2\u0006\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020(H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00142\u0006\u00102\u001a\u00020(H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0014H\u0002¢\u0006\u0004\b5\u0010\u0016J\u000f\u00106\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u0010\u0016J\u000f\u00107\u001a\u00020\u0014H\u0002¢\u0006\u0004\b7\u0010\u0016J!\u0010;\u001a\u00020\u00142\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b;\u0010<J3\u0010@\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010=\u001a\u0004\u0018\u00010\u001d2\u0006\u0010?\u001a\u00020>2\b\u0010:\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b@\u0010AJ!\u0010D\u001a\u00020\u00142\u0006\u00109\u001a\u0002082\b\u0010C\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u00192\u0006\u0010G\u001a\u000208H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00142\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0014H\u0002¢\u0006\u0004\bL\u0010\u0016J\u0017\u0010N\u001a\u00020\u00192\u0006\u0010M\u001a\u00020\u0019H\u0002¢\u0006\u0004\bN\u0010OJ\u001f\u0010Q\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00192\u0006\u0010P\u001a\u00020\u0019H\u0002¢\u0006\u0004\bQ\u0010RJ/\u0010V\u001a\u00020\u00192\u0006\u0010S\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00192\u0006\u0010T\u001a\u00020\u00192\u0006\u0010U\u001a\u00020\u0019H\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0019H\u0002¢\u0006\u0004\bX\u0010OJ\u0017\u0010Y\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0019H\u0002¢\u0006\u0004\bY\u0010OJ\u001f\u0010[\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00192\u0006\u0010Z\u001a\u00020\u0019H\u0002¢\u0006\u0004\b[\u0010RJ\u000f\u0010\\\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\\\u0010\u0016J'\u0010`\u001a\u00020\u00142\u0006\u0010]\u001a\u00020\u00192\u0006\u0010^\u001a\u00020\u00192\u0006\u0010_\u001a\u00020\u0019H\u0002¢\u0006\u0004\b`\u0010aJ\u001f\u0010c\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00192\u0006\u0010b\u001a\u00020\u0019H\u0002¢\u0006\u0004\bc\u0010RJ/\u0010g\u001a\u00060dj\u0002`e2\u0006\u0010+\u001a\u00020\u00192\u0006\u0010T\u001a\u00020\u00192\n\u0010f\u001a\u00060dj\u0002`eH\u0002¢\u0006\u0004\bg\u0010hJ\u001b\u0010j\u001a\u00020\u0019*\u00020i2\u0006\u0010+\u001a\u00020\u0019H\u0002¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020\u0014H\u0002¢\u0006\u0004\bl\u0010\u0016J\u000f\u0010m\u001a\u00020\u0014H\u0002¢\u0006\u0004\bm\u0010\u0016J\u0017\u0010p\u001a\u00020\u00142\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\bp\u0010qJ%\u0010t\u001a\u0010\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\u0014\u0018\u00010r2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\bt\u0010uJ9\u0010{\u001a\u00020\u00142\u000e\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0v2\u0006\u0010x\u001a\u00020(2\b\u0010y\u001a\u0004\u0018\u00010\u001d2\u0006\u0010z\u001a\u000208H\u0002¢\u0006\u0004\b{\u0010|J/\u0010\u0081\u0001\u001a\u00020\u00142\u001b\u0010\u0080\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u007f\u0012\u0006\u0012\u0004\u0018\u00010\u007f0~0}H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J3\u0010\u0087\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u0083\u00012\u0007\u0010\u0084\u0001\u001a\u00020i2\u000e\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0085\u0001H\u0082\b¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001Jp\u0010\u008d\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u0083\u00012\f\b\u0002\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\f\b\u0002\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0089\u00012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u00192\u001d\b\u0002\u0010\u008c\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0~0}2\u000e\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0085\u0001H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0015\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u0001H\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J,\u0010\u0094\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010}2\u0006\u0010+\u001a\u00020\u00192\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J?\u0010\u0099\u0001\u001a\u00020\u00142\u0014\u0010\u0097\u0001\u001a\u000f\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020\u001d0\u0096\u00012\u0015\u0010w\u001a\u0011\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0085\u0001¢\u0006\u0003\b\u0098\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J \u0010\u009b\u0001\u001a\u0004\u0018\u00010\u001d*\u00020i2\u0006\u0010M\u001a\u00020\u0019H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0011\u0010\u009d\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u009d\u0001\u0010\u0016J\u0011\u0010\u009e\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u009e\u0001\u0010\u0016J\u001c\u0010¡\u0001\u001a\u00020\u00142\b\u0010 \u0001\u001a\u00030\u009f\u0001H\u0002¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0011\u0010£\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b£\u0001\u0010\u0016J\u001a\u0010¥\u0001\u001a\u00020\u00142\u0007\u0010¤\u0001\u001a\u00020\u0019H\u0002¢\u0006\u0005\b¥\u0001\u0010\u001cJ\u0011\u0010¦\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¦\u0001\u0010\u0016J\u0011\u0010§\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b§\u0001\u0010\u0016J\u0011\u0010¨\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¨\u0001\u0010\u0016J9\u0010«\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00192\u0007\u0010ª\u0001\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010:\u001a\u0004\u0018\u00010\u001dH\u0082\b¢\u0006\u0006\b«\u0001\u0010¬\u0001J$\u0010\u00ad\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00192\u0007\u0010ª\u0001\u001a\u00020\u0019H\u0082\b¢\u0006\u0005\b\u00ad\u0001\u0010RJ9\u0010®\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00192\u0007\u0010ª\u0001\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010:\u001a\u0004\u0018\u00010\u001dH\u0082\b¢\u0006\u0006\b®\u0001\u0010¬\u0001J$\u0010¯\u0001\u001a\u00020\u00142\u0007\u0010©\u0001\u001a\u00020\u00192\u0007\u0010ª\u0001\u001a\u00020\u0019H\u0082\b¢\u0006\u0005\b¯\u0001\u0010RJ\u0019\u0010°\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0005\b°\u0001\u0010\u001cJ\u0011\u0010±\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b±\u0001\u0010\u0016J\u0019\u0010²\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0005\b²\u0001\u0010\u001cJ\u0011\u0010³\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b³\u0001\u0010\u0016J\u0011\u0010´\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b´\u0001\u0010\u0016J\u0011\u0010µ\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bµ\u0001\u0010\u0016J#\u0010¶\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0005\b¶\u0001\u0010 J\u0011\u0010·\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b·\u0001\u0010\u0016J\u0011\u0010¸\u0001\u001a\u00020\u0014H\u0010¢\u0006\u0005\b¸\u0001\u0010\u0016J\u0011\u0010¹\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¹\u0001\u0010\u0016J#\u0010¼\u0001\u001a\u00030»\u00012\u000e\u0010º\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0085\u0001H\u0016¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u0011\u0010¾\u0001\u001a\u00020\u0014H\u0010¢\u0006\u0005\b¾\u0001\u0010\u0016J\u0011\u0010¿\u0001\u001a\u00020\u0014H\u0010¢\u0006\u0005\b¿\u0001\u0010\u0016J\u0012\u0010À\u0001\u001a\u000208H\u0010¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u0011\u0010Â\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bÂ\u0001\u0010\u0016J\u0011\u0010Ã\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bÃ\u0001\u0010\u0016J)\u0010Æ\u0001\u001a\u00020\u0014\"\u0005\b\u0000\u0010Ä\u00012\u000e\u0010Å\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0085\u0001H\u0016¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u0011\u0010È\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bÈ\u0001\u0010\u0016J\u0011\u0010É\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bÉ\u0001\u0010\u0016J#\u0010Ê\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0005\bÊ\u0001\u0010 J\u0011\u0010Ë\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bË\u0001\u0010\u0016J\u0011\u0010Ì\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bÌ\u0001\u0010\u0016J\u0011\u0010Í\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bÍ\u0001\u0010\u0016J\u0011\u0010Î\u0001\u001a\u00020\u0014H\u0010¢\u0006\u0005\bÎ\u0001\u0010\u0016J\u0011\u0010Ï\u0001\u001a\u00020\u0014H\u0010¢\u0006\u0005\bÏ\u0001\u0010\u0016J\u001a\u0010Ñ\u0001\u001a\u00020\u00142\u0007\u0010Ð\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\bÑ\u0001\u0010\u001cJJ\u0010Õ\u0001\u001a\u00020\u0014\"\u0005\b\u0000\u0010Ò\u0001\"\u0005\b\u0001\u0010Ä\u00012\u0006\u0010#\u001a\u00028\u00002 \u0010\u0086\u0001\u001a\u001b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00140Ó\u0001¢\u0006\u0003\bÔ\u0001H\u0016¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J(\u0010Ù\u0001\u001a\u00020\u001d2\t\u0010×\u0001\u001a\u0004\u0018\u00010\u001d2\t\u0010Ø\u0001\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u0014\u0010Û\u0001\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J\u0014\u0010Ý\u0001\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0006\bÝ\u0001\u0010Ü\u0001J\u001c\u0010Þ\u0001\u001a\u0002082\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J\u001c\u0010à\u0001\u001a\u0002082\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0006\bà\u0001\u0010ß\u0001J\u001b\u0010â\u0001\u001a\u0002082\u0007\u0010#\u001a\u00030á\u0001H\u0017¢\u0006\u0006\bâ\u0001\u0010ã\u0001J\u001b\u0010Ò\u0001\u001a\u0002082\u0007\u0010#\u001a\u00030ä\u0001H\u0017¢\u0006\u0006\bÒ\u0001\u0010å\u0001J\u001b\u0010ç\u0001\u001a\u0002082\u0007\u0010#\u001a\u00030æ\u0001H\u0017¢\u0006\u0006\bç\u0001\u0010è\u0001J\u001a\u0010é\u0001\u001a\u0002082\u0006\u0010#\u001a\u000208H\u0017¢\u0006\u0006\bé\u0001\u0010ê\u0001J\u001b\u0010\u0083\u0001\u001a\u0002082\u0007\u0010#\u001a\u00030ë\u0001H\u0017¢\u0006\u0006\b\u0083\u0001\u0010ì\u0001J\u001a\u0010í\u0001\u001a\u0002082\u0006\u0010#\u001a\u00020dH\u0017¢\u0006\u0006\bí\u0001\u0010î\u0001J\u001b\u0010ð\u0001\u001a\u0002082\u0007\u0010#\u001a\u00030ï\u0001H\u0017¢\u0006\u0006\bð\u0001\u0010ñ\u0001J\u001a\u0010Ä\u0001\u001a\u0002082\u0006\u0010#\u001a\u00020\u0019H\u0017¢\u0006\u0006\bÄ\u0001\u0010ò\u0001J3\u0010ô\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010Ä\u00012\u0007\u0010ó\u0001\u001a\u0002082\u000e\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0085\u0001H\u0087\b¢\u0006\u0006\bô\u0001\u0010õ\u0001J\u001b\u0010ö\u0001\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0005\bö\u0001\u0010%J\u001b\u0010÷\u0001\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0005\b÷\u0001\u0010%J\"\u0010ù\u0001\u001a\u00020\u00142\u000e\u0010ø\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0085\u0001H\u0016¢\u0006\u0006\bù\u0001\u0010Ç\u0001J\u001f\u0010û\u0001\u001a\u00020\u00142\u000b\u0010#\u001a\u0007\u0012\u0002\b\u00030ú\u0001H\u0017¢\u0006\u0006\bû\u0001\u0010ü\u0001J\u0011\u0010ý\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bý\u0001\u0010\u0016J)\u0010\u0080\u0002\u001a\u00020\u00142\u0015\u0010ÿ\u0001\u001a\u0010\u0012\u000b\b\u0001\u0012\u0007\u0012\u0002\b\u00030ú\u00010þ\u0001H\u0017¢\u0006\u0006\b\u0080\u0002\u0010\u0081\u0002J\u0011\u0010\u0082\u0002\u001a\u00020\u0014H\u0017¢\u0006\u0005\b\u0082\u0002\u0010\u0016J(\u0010\u0084\u0002\u001a\u00028\u0000\"\u0005\b\u0000\u0010Ä\u00012\r\u0010\u001a\u001a\t\u0012\u0004\u0012\u00028\u00000\u0083\u0002H\u0017¢\u0006\u0006\b\u0084\u0002\u0010\u0085\u0002J\u0012\u0010\u0086\u0002\u001a\u00020\u0004H\u0016¢\u0006\u0006\b\u0086\u0002\u0010\u0087\u0002J%\u0010\u0089\u0002\u001a\u0002082\u0006\u0010o\u001a\u00020n2\t\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u001dH\u0010¢\u0006\u0006\b\u0089\u0002\u0010\u008a\u0002J\u0011\u0010\u008b\u0002\u001a\u00020\u0019H\u0011¢\u0006\u0005\b\u008b\u0002\u0010'J\u0011\u0010\u008c\u0002\u001a\u00020\u0014H\u0017¢\u0006\u0005\b\u008c\u0002\u0010\u0016J$\u0010\u008f\u0002\u001a\u0002082\u0007\u0010\u008d\u0002\u001a\u0002082\u0007\u0010\u008e\u0002\u001a\u00020\u0019H\u0017¢\u0006\u0006\b\u008f\u0002\u0010\u0090\u0002J\u0011\u0010\u0091\u0002\u001a\u00020\u0014H\u0017¢\u0006\u0005\b\u0091\u0002\u0010\u0016J\u001a\u0010\u0093\u0002\u001a\u00020\u00142\u0007\u0010\u0092\u0002\u001a\u000208H\u0017¢\u0006\u0005\b\u0093\u0002\u0010KJ\u001b\u0010\u0095\u0002\u001a\u00030\u0094\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0006\b\u0095\u0002\u0010\u0096\u0002J\u0015\u0010\u0098\u0002\u001a\u0005\u0018\u00010\u0097\u0002H\u0017¢\u0006\u0006\b\u0098\u0002\u0010\u0099\u0002J(\u0010\u009a\u0002\u001a\u00020\u00142\n\u0010#\u001a\u0006\u0012\u0002\b\u00030v2\b\u0010y\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0006\b\u009a\u0002\u0010\u009b\u0002J/\u0010\u009c\u0002\u001a\u00020\u00142\u001b\u0010\u0080\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u007f\u0012\u0006\u0012\u0004\u0018\u00010\u007f0~0}H\u0017¢\u0006\u0006\b\u009c\u0002\u0010\u0082\u0001J\u001c\u0010\u009f\u0002\u001a\u00020\u00142\b\u0010\u009e\u0002\u001a\u00030\u009d\u0002H\u0017¢\u0006\u0006\b\u009f\u0002\u0010 \u0002J$\u0010¡\u0002\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u009e\u0002\u001a\u00030\u009d\u0002H\u0017¢\u0006\u0006\b¡\u0002\u0010¢\u0002J\u0011\u0010£\u0002\u001a\u00020\u0014H\u0017¢\u0006\u0005\b£\u0002\u0010\u0016J\u0011\u0010¤\u0002\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¤\u0002\u0010\u0016J\u001d\u0010¥\u0002\u001a\u00030\u008f\u00012\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0010¢\u0006\u0006\b¥\u0002\u0010¦\u0002J\u0019\u0010§\u0002\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010}H\u0010¢\u0006\u0006\b§\u0002\u0010¨\u0002JI\u0010«\u0002\u001a\u00020\u00142\u0014\u0010\u0097\u0001\u001a\u000f\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020\u001d0\u0096\u00012\u0013\u0010w\u001a\u000f\u0012\u0004\u0012\u00020\u00140\u0085\u0001¢\u0006\u0003\b\u0098\u00012\n\u0010ª\u0002\u001a\u0005\u0018\u00010©\u0002H\u0010¢\u0006\u0006\b«\u0002\u0010¬\u0002J\"\u0010\u00ad\u0002\u001a\u00020\u00142\u000e\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0085\u0001H\u0010¢\u0006\u0006\b\u00ad\u0002\u0010Ç\u0001J4\u0010®\u0002\u001a\u0002082\u0014\u0010\u0097\u0001\u001a\u000f\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020\u001d0\u0096\u00012\n\u0010ª\u0002\u001a\u0005\u0018\u00010©\u0002H\u0010¢\u0006\u0006\b®\u0002\u0010¯\u0002J(\u0010°\u0002\u001a\u00020\u00142\u0014\u0010\u0097\u0001\u001a\u000f\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020\u001d0\u0096\u0001H\u0010¢\u0006\u0006\b°\u0002\u0010±\u0002J\u0011\u0010²\u0002\u001a\u00020\u0014H\u0010¢\u0006\u0005\b²\u0002\u0010\u0016J\u0011\u0010³\u0002\u001a\u00020\u0019H\u0010¢\u0006\u0005\b³\u0002\u0010'J\u0014\u0010´\u0002\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0006\b´\u0002\u0010Ü\u0001J\u001b\u0010µ\u0002\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0005\bµ\u0002\u0010%J\u001b\u0010·\u0002\u001a\u00020\u00142\u0007\u0010o\u001a\u00030¶\u0002H\u0016¢\u0006\u0006\b·\u0002\u0010¸\u0002R\"\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¿\u0001\u0010¹\u0002\u001a\u0006\bº\u0002\u0010»\u0002R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¼\u0002R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010½\u0002R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010¾\u0002R\u0018\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0002\u0010À\u0002R\u0018\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0002\u0010À\u0002R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0002\u0010Ã\u0002R\u001e\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¼\u0001\u0010Ä\u0002\u001a\u0006\bÅ\u0002\u0010Æ\u0002R \u0010Ê\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0Ç\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0002\u0010É\u0002R\u001b\u0010Í\u0002\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0002\u0010Ì\u0002R\u0019\u0010Î\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010·\u0002R\u0019\u0010Ð\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0002\u0010·\u0002R\u0019\u0010ª\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0002\u0010·\u0002R\u0018\u0010Ó\u0002\u001a\u00030Ñ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010Ò\u0002R\u001c\u0010×\u0002\u001a\u0005\u0018\u00010Ô\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0002\u0010Ö\u0002R\u001c\u0010Ú\u0002\u001a\u0005\u0018\u00010Ø\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010Ù\u0002R\u0019\u0010Ü\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0002\u0010\u008c\u0002R\u0019\u0010Ý\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010\u008c\u0002R\u0019\u0010ß\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0002\u0010\u008c\u0002R\u001f\u0010\u008c\u0001\u001a\n\u0012\u0005\u0012\u00030á\u00020à\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0001\u0010â\u0002R\u0018\u0010ä\u0002\u001a\u00030Ñ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0002\u0010Ò\u0002R\u0019\u0010æ\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010å\u0002R\"\u0010é\u0002\u001a\u000b\u0012\u0004\u0012\u00020(\u0018\u00010ç\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010è\u0002R\u0019\u0010ê\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010\u008c\u0002R\u0018\u0010ë\u0002\u001a\u00030Ñ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010Ò\u0002R\u0019\u0010ì\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010\u008c\u0002R\u0019\u0010î\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0002\u0010·\u0002R\u0019\u0010ï\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0002\u0010·\u0002R\u0019\u0010ð\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010·\u0002R(\u0010ô\u0002\u001a\u0002088\u0010@\u0010X\u0090\u000e¢\u0006\u0017\n\u0006\bñ\u0002\u0010\u008c\u0002\u001a\u0006\bò\u0002\u0010Á\u0001\"\u0005\bó\u0002\u0010KR\u0018\u0010÷\u0002\u001a\u00030õ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0002\u0010ö\u0002R\u001e\u0010ù\u0002\u001a\t\u0012\u0004\u0012\u00020n0Ç\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0002\u0010É\u0002R)\u0010û\u0002\u001a\u0002082\u0006\u0010#\u001a\u0002088\u0010@RX\u0090\u000e¢\u0006\u0010\n\u0006\b·\u0002\u0010\u008c\u0002\u001a\u0006\bú\u0002\u0010Á\u0001R)\u0010ý\u0002\u001a\u0002082\u0006\u0010#\u001a\u0002088\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\b³\u0001\u0010\u008c\u0002\u001a\u0006\bü\u0002\u0010Á\u0001R)\u0010\u0084\u0001\u001a\u00020i8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0086\u0002\u0010þ\u0002\u001a\u0006\bÿ\u0002\u0010\u0080\u0003\"\u0006\b\u0081\u0003\u0010\u0082\u0003R)\u0010\u0087\u0003\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b£\u0002\u0010½\u0002\u001a\u0006\b\u0083\u0003\u0010\u0084\u0003\"\u0006\b\u0085\u0003\u0010\u0086\u0003R\u001a\u0010\u008a\u0003\u001a\u00030\u0088\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010\u0089\u0003R\u0019\u0010\u008b\u0003\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010\u008c\u0002R\u001b\u0010\u008c\u0003\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010å\u0002R,\u0010\u0093\u0003\u001a\u0005\u0018\u00010\u008d\u00038\u0010@\u0010X\u0090\u000e¢\u0006\u0018\n\u0006\bé\u0001\u0010\u008e\u0003\u001a\u0006\b\u008f\u0003\u0010\u0090\u0003\"\u0006\b\u0091\u0003\u0010\u0092\u0003R\u0018\u0010\u0096\u0003\u001a\u00030\u0094\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0001\u0010\u0095\u0003R\u001a\u0010\u0098\u0003\u001a\u00030\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0097\u0003R\u001a\u0010\u009b\u0003\u001a\u00030\u0099\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010\u009a\u0003R\u0019\u0010\u009c\u0003\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010\u008c\u0002R\u001c\u0010\u009e\u0003\u001a\u0005\u0018\u00010©\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010\u009d\u0003R\"\u0010£\u0003\u001a\u0005\u0018\u00010\u009f\u00038PX\u0090\u0004¢\u0006\u0010\n\u0006\bÒ\u0001\u0010 \u0003\u001a\u0006\b¡\u0003\u0010¢\u0003R \u0010¨\u0003\u001a\u00030¤\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bâ\u0001\u0010¥\u0003\u001a\u0006\b¦\u0003\u0010§\u0003R/\u0010G\u001a\u0002082\u0006\u0010#\u001a\u0002088\u0016@RX\u0097\u000e¢\u0006\u0017\n\u0006\bð\u0001\u0010\u008c\u0002\u0012\u0005\bË\u0002\u0010\u0016\u001a\u0006\b©\u0003\u0010Á\u0001R8\u0010¬\u0003\u001a\u00060dj\u0002`e2\n\u0010#\u001a\u00060dj\u0002`e8\u0016@RX\u0097\u000e¢\u0006\u0017\n\u0006\b©\u0003\u0010³\u0001\u0012\u0005\b«\u0003\u0010\u0016\u001a\u0006\bÕ\u0002\u0010ª\u0003R\u001c\u0010¯\u0003\u001a\u0005\u0018\u00010\u00ad\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010®\u0003R\u001e\u0010°\u0003\u001a\u0002088VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bñ\u0002\u0010\u0016\u001a\u0006\bø\u0002\u0010Á\u0001R\u001e\u0010²\u0003\u001a\u0002088VX\u0097\u0004¢\u0006\u000f\u0012\u0005\b±\u0003\u0010\u0016\u001a\u0006\bÏ\u0002\u0010Á\u0001R\u001d\u0010µ\u0003\u001a\u0004\u0018\u00010\u001d*\u00020i8BX\u0082\u0004¢\u0006\b\u001a\u0006\b³\u0003\u0010´\u0003R\u0017\u0010¶\u0003\u001a\u0002088PX\u0090\u0004¢\u0006\b\u001a\u0006\b¿\u0002\u0010Á\u0001R\u0017\u0010¸\u0003\u001a\u0002088PX\u0090\u0004¢\u0006\b\u001a\u0006\b·\u0003\u0010Á\u0001R\u0016\u0010¹\u0003\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÈ\u0002\u0010'R\u0018\u0010¼\u0003\u001a\u00030\u00ad\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bº\u0003\u0010»\u0003R\u0018\u0010¿\u0003\u001a\u00030½\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bÞ\u0002\u0010¾\u0003R\u0019\u0010Á\u0003\u001a\u0004\u0018\u00010n8PX\u0090\u0004¢\u0006\b\u001a\u0006\bÁ\u0002\u0010À\u0003R\u0014\u0010Ã\u0003\u001a\u0002088F¢\u0006\b\u001a\u0006\bÂ\u0003\u0010Á\u0001R\u001a\u0010Æ\u0003\u001a\u0005\u0018\u00010¶\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÄ\u0003\u0010Å\u0003R\u0019\u0010Ç\u0003\u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004¢\u0006\b\u001a\u0006\bí\u0002\u0010Ü\u0001¨\u0006È\u0003"}, d2 = {"Landroidx/compose/runtime/m2;", "Landroidx/compose/runtime/e3;", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/m0;", "parentContext", "Landroidx/compose/runtime/composer/gapbuffer/n;", "slotTable", "", "Landroidx/compose/runtime/f7;", "abandonSet", "Landroidx/compose/runtime/o;", "changes", "lateChanges", "Landroidx/compose/runtime/b1;", "observerHolder", "Landroidx/compose/runtime/p0;", "composition", "<init>", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/composer/gapbuffer/n;Ljava/util/Set;Landroidx/compose/runtime/o;Landroidx/compose/runtime/o;Landroidx/compose/runtime/b1;Landroidx/compose/runtime/p0;)V", "", "w2", "()V", "u1", "c1", "", "key", "t2", "(I)V", "", "dataKey", "u2", "(ILjava/lang/Object;)V", "t1", "o2", "value", "F2", "(Ljava/lang/Object;)V", "d2", "()I", "Landroidx/compose/runtime/y5;", "m1", "()Landroidx/compose/runtime/y5;", "group", "n1", "(I)Landroidx/compose/runtime/y5;", "parentScope", "currentProviders", "E2", "(Landroidx/compose/runtime/y5;Landroidx/compose/runtime/y5;)Landroidx/compose/runtime/y5;", "providers", "b2", "(Landroidx/compose/runtime/y5;)V", "v1", "l1", "B1", "", "isNode", "data", "v2", "(ZLjava/lang/Object;)V", "objectKey", "Le0/c;", "kind", "s2", "(ILjava/lang/Object;ILjava/lang/Object;)V", "Landroidx/compose/runtime/r2;", "newPending", "w1", "(ZLandroidx/compose/runtime/r2;)V", "expectedNodeCount", "inserting", "y1", "(IZ)V", "s1", "(Z)V", "Y1", "index", "M1", "(I)I", "newCount", "D2", "(II)V", "groupLocation", "recomposeGroup", "recomposeIndex", "U1", "(IIII)I", "V1", "H2", "count", "C2", "j1", "oldGroup", "newGroup", "commonRoot", "c2", "(III)V", "nearestCommonRoot", "r1", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "recomposeKey", "k1", "(IIJ)J", "Landroidx/compose/runtime/composer/gapbuffer/l;", "I1", "(Landroidx/compose/runtime/composer/gapbuffer/l;I)I", "p2", "g1", "Landroidx/compose/runtime/m6;", "scope", "x1", "(Landroidx/compose/runtime/m6;)V", "Lkotlin/Function1;", "Landroidx/compose/runtime/l0;", "z1", "(Landroidx/compose/runtime/m6;)Lkotlin/jvm/functions/Function1;", "Landroidx/compose/runtime/c4;", "content", "locals", "parameter", "force", "N1", "(Landroidx/compose/runtime/c4;Landroidx/compose/runtime/y5;Ljava/lang/Object;Z)V", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/v4;", "references", "J1", "(Ljava/util/List;)V", "R", "reader", "Lkotlin/Function0;", "block", "K2", "(Landroidx/compose/runtime/composer/gapbuffer/l;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroidx/compose/runtime/j1;", "from", "to", "invalidations", "W1", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/j1;Ljava/lang/Integer;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroidx/compose/runtime/tooling/a;", "o1", "()Landroidx/compose/runtime/tooling/a;", "dataOffset", "Landroidx/compose/runtime/tooling/d;", "q2", "(ILjava/lang/Integer;)Ljava/util/List;", "Landroidx/compose/runtime/collection/i;", "invalidationsRequested", "Landroidx/compose/runtime/q;", "p1", "(Landroidx/collection/r2;Lkotlin/jvm/functions/Function2;)V", "T1", "(Landroidx/compose/runtime/composer/gapbuffer/l;I)Ljava/lang/Object;", "I2", "J2", "Landroidx/compose/runtime/composer/gapbuffer/e;", "anchor", "a2", "(Landroidx/compose/runtime/composer/gapbuffer/e;)V", "Z1", "groupBeingRemoved", "f2", "e2", "A1", "i1", "groupKey", "rGroupIndex", "y2", "(IILjava/lang/Object;Ljava/lang/Object;)V", "z2", "A2", "B2", "q0", "F0", "N", "J", "u0", "i0", "v0", "E0", "a", "n0", "action", "Landroidx/compose/runtime/m;", "j", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;", "d", "c", "f", "()Z", "e0", "A", "T", "factory", "z0", "(Lkotlin/jvm/functions/Function0;)V", "v", "y", "B", "p0", "x0", "S", "S0", "e", "marker", "t", "V", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "p", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "left", "right", "d0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "R1", "()Ljava/lang/Object;", "S1", "M", "(Ljava/lang/Object;)Z", "t0", "", "W", "(C)Z", "", "(B)Z", "", "Q", "(S)Z", "P", "(Z)Z", "", "(F)Z", "U", "(J)Z", "", "X", "(D)Z", "(I)Z", "invalid", "h1", "(ZLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "G2", "x2", "effect", "z", "Landroidx/compose/runtime/h6;", "y0", "(Landroidx/compose/runtime/h6;)V", "x", "", "values", "O", "([Landroidx/compose/runtime/h6;)V", "B0", "Landroidx/compose/runtime/r0;", "f0", "(Landroidx/compose/runtime/r0;)Ljava/lang/Object;", "K", "()Landroidx/compose/runtime/m0;", "instance", "T0", "(Landroidx/compose/runtime/m6;Ljava/lang/Object;)Z", "M0", "Z", "parametersChanged", "flags", "r", "(ZI)Z", "E", "changed", "m", "Landroidx/compose/runtime/h0;", "a0", "(I)Landroidx/compose/runtime/h0;", "Landroidx/compose/runtime/o7;", "c0", "()Landroidx/compose/runtime/o7;", "k0", "(Landroidx/compose/runtime/c4;Ljava/lang/Object;)V", "o", "", "sourceInformation", "D", "(Ljava/lang/String;)V", "G", "(ILjava/lang/String;)V", "L", "l0", "Q0", "(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/a;", "N0", "()Ljava/util/List;", "Landroidx/compose/runtime/p7;", "shouldPause", "b", "(Landroidx/collection/r2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/p7;)V", "O0", "P0", "(Landroidx/collection/r2;Landroidx/compose/runtime/p7;)Z", "U0", "(Landroidx/collection/r2;)V", "V0", "R0", "r0", "h0", "Landroidx/compose/runtime/k6;", "I", "(Landroidx/compose/runtime/k6;)V", "Landroidx/compose/runtime/h;", "b0", "()Landroidx/compose/runtime/h;", "Landroidx/compose/runtime/m0;", "Landroidx/compose/runtime/composer/gapbuffer/n;", "Ljava/util/Set;", "g", "Landroidx/compose/runtime/o;", "h", "i", "Landroidx/compose/runtime/b1;", "Landroidx/compose/runtime/p0;", "C1", "()Landroidx/compose/runtime/p0;", "Landroidx/compose/runtime/c9;", "k", "Ljava/util/ArrayList;", "pendingStack", "l", "Landroidx/compose/runtime/r2;", "pending", "nodeIndex", "n", "groupNodeCount", "Landroidx/compose/runtime/a3;", "Landroidx/compose/runtime/a3;", "parentStateStack", "", "q", "[I", "nodeCountOverrides", "Landroidx/collection/x1;", "Landroidx/collection/x1;", "nodeCountVirtualOverrides", "s", "forceRecomposeScopes", "forciblyRecompose", "u", "nodeExpected", "", "Landroidx/compose/runtime/f3;", "Ljava/util/List;", "w", "entersStack", "Landroidx/compose/runtime/y5;", "rootProvider", "Landroidx/collection/a2;", "Landroidx/collection/a2;", "providerUpdates", "providersInvalid", "providersInvalidStack", "reusing", "C", "reusingGroup", "childrenComposing", "compositionToken", "F", "K0", "n2", "sourceMarkersEnabled", "androidx/compose/runtime/m2$c", "Landroidx/compose/runtime/m2$c;", "derivedStateObserver", "H", "invalidateStack", "L0", "isComposing", "Q1", "isDisposed", "Landroidx/compose/runtime/composer/gapbuffer/l;", "H1", "()Landroidx/compose/runtime/composer/gapbuffer/l;", "m2", "(Landroidx/compose/runtime/composer/gapbuffer/l;)V", "F1", "()Landroidx/compose/runtime/composer/gapbuffer/n;", "l2", "(Landroidx/compose/runtime/composer/gapbuffer/n;)V", "insertTable", "Landroidx/compose/runtime/composer/gapbuffer/q;", "Landroidx/compose/runtime/composer/gapbuffer/q;", "writer", "writerHasAProvider", "providerCache", "Landroidx/compose/runtime/composer/gapbuffer/changelist/a;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/a;", "D1", "()Landroidx/compose/runtime/composer/gapbuffer/changelist/a;", "k2", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/a;)V", "deferredChanges", "Landroidx/compose/runtime/composer/gapbuffer/changelist/c;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/c;", "changeListWriter", "Landroidx/compose/runtime/composer/gapbuffer/e;", "insertAnchor", "Landroidx/compose/runtime/composer/gapbuffer/changelist/d;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/d;", "insertFixups", "pausable", "Landroidx/compose/runtime/p7;", "shouldPauseCallback", "Landroidx/compose/runtime/tooling/n;", "Landroidx/compose/runtime/tooling/n;", "I0", "()Landroidx/compose/runtime/tooling/n;", "errorContext", "Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/CoroutineContext;", "g0", "()Lkotlin/coroutines/CoroutineContext;", "applyCoroutineContext", "Y", "()J", "m0", "compositeKeyHashCode", "Landroidx/compose/runtime/tooling/j;", "Landroidx/compose/runtime/tooling/j;", "_compositionData", "defaultsInvalid", "C0", "skipping", "G1", "(Landroidx/compose/runtime/composer/gapbuffer/l;)Ljava/lang/Object;", "node", "areChildrenComposing", "J0", "hasPendingChanges", "currentMarker", "s0", "()Landroidx/compose/runtime/tooling/j;", "compositionData", "Landroidx/compose/runtime/z0;", "()Landroidx/compose/runtime/z0;", "currentCompositionLocalMap", "()Landroidx/compose/runtime/m6;", "currentRecomposeScope", "E1", "hasInvalidations", "o0", "()Landroidx/compose/runtime/k6;", "recomposeScope", "recomposeScopeIdentity", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nGapComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GapComposer.kt\nandroidx/compose/runtime/GapComposer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n+ 4 CompositeKeyHashCode.jvmAndAndroid.kt\nandroidx/compose/runtime/CompositeKeyHashCode_jvmKt\n+ 5 BitwiseOperators.kt\nandroidx/compose/runtime/BitwiseOperatorsKt\n+ 6 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 9 CompositionLocalMap.kt\nandroidx/compose/runtime/CompositionLocalMapKt\n+ 10 GroupKind.kt\nandroidx/compose/runtime/composer/GroupKind\n+ 11 IntIntMap.kt\nandroidx/collection/IntIntMap\n+ 12 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/ComposerChangeListWriter\n+ 13 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 14 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 15 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 16 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 17 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 18 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 19 GapComposer.kt\nandroidx/compose/runtime/GapComposerKt\n+ 20 ScatterSet.kt\nandroidx/collection/ScatterSet\n*L\n1#1,3423:1\n3091#1,11:3432\n3102#1:3445\n3094#1,9:3446\n3091#1,11:3479\n3102#1:3492\n3094#1,9:3493\n3110#1,11:3504\n3121#1:3517\n3113#1,9:3518\n3110#1,11:3527\n3121#1:3540\n3113#1,9:3541\n3091#1,11:3560\n3102#1:3573\n3094#1,9:3574\n3110#1,11:3583\n3121#1:3596\n3113#1,9:3597\n2421#1,8:3637\n2430#1,3:3660\n3100#1,2:3769\n3102#1:3773\n3100#1,2:3774\n3102#1:3778\n3100#1,2:3779\n3102#1:3783\n3100#1,2:3784\n3102#1:3788\n3119#1,2:3791\n3121#1:3795\n3119#1,2:3796\n3121#1:3800\n3119#1,2:3801\n3121#1:3805\n3119#1,2:3806\n3121#1:3810\n2421#1,8:3820\n2430#1,3:3836\n1#2:3424\n191#3,7:3425\n191#3,7:3627\n191#3,3:3634\n195#3,3:3663\n191#3,7:3675\n191#3,7:3682\n191#3,3:3751\n195#3,3:3762\n34#4:3443\n31#4:3455\n34#4:3490\n37#4:3515\n37#4:3538\n31#4:3551\n45#4:3552\n40#4:3554\n40#4:3556\n40#4:3558\n34#4:3571\n37#4:3594\n31#4:3614\n34#4:3771\n34#4:3776\n34#4:3781\n34#4:3786\n34#4:3789\n37#4:3793\n37#4:3798\n37#4:3803\n37#4:3808\n37#4:3811\n35#5:3444\n35#5:3491\n27#5:3516\n27#5:3539\n35#5:3553\n35#5:3555\n35#5:3557\n35#5:3559\n35#5:3572\n27#5:3595\n35#5:3772\n35#5:3777\n35#5:3782\n35#5:3787\n35#5:3790\n27#5:3794\n27#5:3799\n27#5:3804\n27#5:3809\n27#5:3812\n45#6,5:3456\n45#6,5:3615\n45#6,3:3730\n49#6:3742\n1395#7,4:3461\n1395#7,4:3465\n1416#7:3474\n1395#7,4:3475\n1395#7,4:3606\n1395#7,4:3610\n1395#7,4:3689\n1395#7,4:3693\n1395#7,4:3697\n1395#7,4:3726\n1395#7,4:3743\n1395#7,4:3747\n1395#7,4:3765\n34#8,4:3469\n80#9:3473\n25#10:3502\n28#10:3503\n430#11:3550\n173#12,4:3620\n173#12,4:3645\n183#12,8:3649\n178#12,3:3657\n178#12,3:3667\n173#12,8:3754\n173#12,4:3816\n183#12,8:3828\n178#12,3:3839\n35#13,3:3624\n39#13:3666\n35#13,5:3670\n357#14,4:3701\n329#14,6:3705\n339#14,3:3712\n342#14,9:3716\n361#14:3725\n1399#15:3711\n1270#15:3715\n1399#15:3861\n1270#15:3865\n402#16,6:3733\n408#16,2:3740\n44#17:3739\n53#18:3813\n53#18:3814\n53#18:3815\n3332#19,9:3842\n231#20,3:3851\n200#20,7:3854\n211#20,3:3862\n214#20,9:3866\n234#20:3875\n*S KotlinDebug\n*F\n+ 1 GapComposer.kt\nandroidx/compose/runtime/GapComposer\n*L\n355#1:3432,11\n355#1:3445\n355#1:3446,9\n1312#1:3479,11\n1312#1:3492\n1312#1:3493,9\n1455#1:3504,11\n1455#1:3517\n1455#1:3518,9\n1463#1:3527,11\n1463#1:3540\n1463#1:3541,9\n2012#1:3560,11\n2012#1:3573\n2012#1:3574,9\n2016#1:3583,11\n2016#1:3596\n2016#1:3597,9\n2384#1:3637,8\n2384#1:3660,3\n3093#1:3769,2\n3093#1:3773\n3094#1:3774,2\n3094#1:3778\n3095#1:3779,2\n3095#1:3783\n3096#1:3784,2\n3096#1:3788\n3112#1:3791,2\n3112#1:3795\n3113#1:3796,2\n3113#1:3800\n3114#1:3801,2\n3114#1:3805\n3115#1:3806,2\n3115#1:3810\n2332#1:3820,8\n2332#1:3836,3\n290#1:3425,7\n2326#1:3627,7\n2383#1:3634,3\n2383#1:3663,3\n2515#1:3675,7\n2524#1:3682,7\n2881#1:3751,3\n2881#1:3762,3\n355#1:3443\n549#1:3455\n1312#1:3490\n1455#1:3515\n1463#1:3538\n1929#1:3551\n1934#1:3552\n1940#1:3554\n1947#1:3556\n1948#1:3558\n2012#1:3571\n2016#1:3594\n2230#1:3614\n3093#1:3771\n3094#1:3776\n3095#1:3781\n3096#1:3786\n3101#1:3789\n3112#1:3793\n3113#1:3798\n3114#1:3803\n3115#1:3808\n3120#1:3811\n355#1:3444\n1312#1:3491\n1455#1:3516\n1463#1:3539\n1934#1:3553\n1940#1:3555\n1947#1:3557\n1948#1:3559\n2012#1:3572\n2016#1:3595\n3093#1:3772\n3094#1:3777\n3095#1:3782\n3096#1:3787\n3101#1:3790\n3112#1:3794\n3113#1:3799\n3114#1:3804\n3115#1:3809\n3120#1:3812\n618#1:3456,5\n2284#1:3615,5\n2621#1:3730,3\n2621#1:3742\n689#1:3461,4\n700#1:3465,4\n1284#1:3474\n1284#1:3475,4\n2060#1:3606,4\n2079#1:3610,4\n2542#1:3689,4\n2552#1:3693,4\n2569#1:3697,4\n2619#1:3726,4\n2681#1:3743,4\n2688#1:3747,4\n2893#1:3765,4\n747#1:3469,4\n1111#1:3473\n1318#1:3502\n1343#1:3503\n1834#1:3550\n2303#1:3620,4\n2389#1:3645,4\n2390#1:3649,8\n2389#1:3657,3\n2303#1:3667,3\n2883#1:3754,8\n2331#1:3816,4\n2333#1:3828,8\n2331#1:3839,3\n2305#1:3624,3\n2305#1:3666\n2448#1:3670,5\n2603#1:3701,4\n2603#1:3705,6\n2603#1:3712,3\n2603#1:3716,9\n2603#1:3725\n2603#1:3711\n2603#1:3715\n2812#1:3861\n2812#1:3865\n2640#1:3733,6\n2640#1:3740,2\n2640#1:3739\n3125#1:3813\n3127#1:3814\n3129#1:3815\n2729#1:3842,9\n2812#1:3851,3\n2812#1:3854,7\n2812#1:3862,3\n2812#1:3866,9\n2812#1:3875\n*E\n"})
public final class m2 extends e3 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f30879a0 = 8;
    private boolean B;
    private int D;
    private int E;
    private boolean F;

    @qd.l
    private final c G;

    @qd.l
    private final ArrayList<m6> H;
    private boolean I;
    private boolean J;

    @qd.l
    private androidx.compose.runtime.composer.gapbuffer.l K;

    @qd.l
    private androidx.compose.runtime.composer.gapbuffer.n L;

    @qd.l
    private androidx.compose.runtime.composer.gapbuffer.q M;
    private boolean N;

    @qd.m
    private y5 O;

    @qd.m
    private androidx.compose.runtime.composer.gapbuffer.changelist.a P;

    @qd.l
    private final androidx.compose.runtime.composer.gapbuffer.changelist.c Q;

    @qd.l
    private androidx.compose.runtime.composer.gapbuffer.e R;

    @qd.l
    private androidx.compose.runtime.composer.gapbuffer.changelist.d S;
    private boolean T;

    @qd.m
    private p7 U;

    @qd.m
    private final androidx.compose.runtime.tooling.n V;

    @qd.l
    private final CoroutineContext W;
    private boolean X;
    private long Y;

    @qd.m
    private androidx.compose.runtime.tooling.j Z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final h<?> f30880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final m0 f30881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.composer.gapbuffer.n f30882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Set<f7> f30883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private o f30884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private o f30885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final b1 f30886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final p0 f30887j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private r2 f30889l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f30890m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f30891n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f30892o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private int[] f30894q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private androidx.collection.x1 f30895r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f30896s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f30897t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f30898u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private androidx.collection.a2<y5> f30902y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f30903z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final ArrayList<r2> f30888k = c9.d(null, 1, null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final a3 f30893p = new a3();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final List<f3> f30899v = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final a3 f30900w = new a3();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private y5 f30901x = androidx.compose.runtime.internal.t0.b();

    @qd.l
    private final a3 A = new a3();
    private int C = -1;

    /* JADX INFO: compiled from: GapComposer.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/m2$a;", "Landroidx/compose/runtime/f7;", "Landroidx/compose/runtime/m2$b;", "Landroidx/compose/runtime/m2;", "ref", "<init>", "(Landroidx/compose/runtime/m2$b;)V", "", "j", "()V", "q", "w", "a", "Landroidx/compose/runtime/m2$b;", "()Landroidx/compose/runtime/m2$b;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class a implements f7 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f30904b = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final b f30905a;

        public a(@qd.l b bVar) {
            this.f30905a = bVar;
        }

        @qd.l
        public final b a() {
            return this.f30905a;
        }

        @Override // androidx.compose.runtime.f7
        public void j() {
        }

        @Override // androidx.compose.runtime.f7
        public void q() {
            this.f30905a.C();
        }

        @Override // androidx.compose.runtime.f7
        public void w() {
            this.f30905a.C();
        }
    }

    /* JADX INFO: compiled from: GapComposer.kt */
    @Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B-\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ*\u0010 \u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\f0\u001d¢\u0006\u0002\b\u001eH\u0011¢\u0006\u0004\b \u0010!J8\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190$2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"2\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\f0\u001d¢\u0006\u0002\b\u001eH\u0011¢\u0006\u0004\b%\u0010&J3\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00190$2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00190$H\u0010¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b*\u0010\u0017J\u0017\u0010+\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0010¢\u0006\u0004\b+\u0010\u001cJ\u000f\u0010-\u001a\u00020,H\u0010¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020,¢\u0006\u0004\b/\u00100J\u001d\u00104\u001a\u00020\f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020201H\u0010¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\fH\u0010¢\u0006\u0004\b6\u0010\u000eJ\u000f\u00107\u001a\u00020\fH\u0010¢\u0006\u0004\b7\u0010\u000eJ\u0017\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u000208H\u0010¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\f2\u0006\u00109\u001a\u000208H\u0010¢\u0006\u0004\b<\u0010;J\u0019\u0010>\u001a\u0004\u0018\u00010=2\u0006\u00109\u001a\u000208H\u0010¢\u0006\u0004\b>\u0010?J+\u0010C\u001a\u00020\f2\u0006\u00109\u001a\u0002082\u0006\u0010@\u001a\u00020=2\n\u0010B\u001a\u0006\u0012\u0002\b\u00030AH\u0010¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\bE\u0010\u0017J\u001d\u0010H\u001a\u00020G2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\f0\u001dH\u0016¢\u0006\u0004\bH\u0010IR\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b%\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010\u0006\u001a\u00020\u00058\u0010X\u0090\u0004¢\u0006\f\n\u0004\b<\u0010M\u001a\u0004\bN\u0010OR\u001a\u0010\u0007\u001a\u00020\u00058\u0010X\u0090\u0004¢\u0006\f\n\u0004\b7\u0010M\u001a\u0004\bP\u0010OR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR0\u0010Y\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020201\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u00105R\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020[0Z8\u0006¢\u0006\f\n\u0004\bP\u0010\\\u001a\u0004\b]\u0010^R+\u0010d\u001a\u00020,2\u0006\u0010`\u001a\u00020,8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bK\u0010a\u001a\u0004\bb\u0010.\"\u0004\bc\u00100R\u0014\u0010e\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010OR\u0014\u0010g\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bf\u0010OR\u0014\u0010k\u001a\u00020h8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bi\u0010jR\u0014\u0010\u0015\u001a\u00020l8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bm\u0010n¨\u0006o"}, d2 = {"Landroidx/compose/runtime/m2$b;", "Landroidx/compose/runtime/m0;", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "compositeKeyHashCode", "", "collectingParameterInformation", "collectingSourceInformation", "Landroidx/compose/runtime/b1;", "observerHolder", "<init>", "(Landroidx/compose/runtime/m2;JZZLandroidx/compose/runtime/b1;)V", "", "C", "()V", "Landroidx/compose/runtime/h0;", "composer", "u", "(Landroidx/compose/runtime/h0;)V", "A", "Landroidx/compose/runtime/j1;", "composition", "v", "(Landroidx/compose/runtime/j1;)V", "B", "Landroidx/compose/runtime/m6;", "scope", "w", "(Landroidx/compose/runtime/m6;)V", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "content", "a", "(Landroidx/compose/runtime/j1;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/runtime/p7;", "shouldPause", "Landroidx/collection/j3;", "b", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Lkotlin/jvm/functions/Function2;)Landroidx/collection/j3;", "invalidScopes", "s", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Landroidx/collection/j3;)Landroidx/collection/j3;", "o", "p", "Landroidx/compose/runtime/y5;", "j", "()Landroidx/compose/runtime/y5;", "I", "(Landroidx/compose/runtime/y5;)V", "", "Landroidx/compose/runtime/tooling/j;", "table", "t", "(Ljava/util/Set;)V", "z", "d", "Landroidx/compose/runtime/v4;", "reference", "n", "(Landroidx/compose/runtime/v4;)V", "c", "Landroidx/compose/runtime/u4;", "r", "(Landroidx/compose/runtime/v4;)Landroidx/compose/runtime/u4;", "data", "Landroidx/compose/runtime/h;", "applier", "q", "(Landroidx/compose/runtime/v4;Landroidx/compose/runtime/u4;Landroidx/compose/runtime/h;)V", "x", "action", "Landroidx/compose/runtime/m;", "y", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;", "J", "h", "()J", "Z", "f", "()Z", "g", "e", "Landroidx/compose/runtime/b1;", "l", "()Landroidx/compose/runtime/b1;", "Ljava/util/Set;", "F", "()Ljava/util/Set;", "H", "inspectionTables", "Landroidx/collection/s2;", "Landroidx/compose/runtime/m2;", "Landroidx/collection/s2;", "D", "()Landroidx/collection/s2;", "composers", "<set-?>", "Landroidx/compose/runtime/e5;", "E", "G", "compositionLocalScope", "collectingCallByInformation", "m", "stackTraceEnabled", "Lkotlin/coroutines/CoroutineContext;", "k", "()Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", "Landroidx/compose/runtime/l0;", "i", "()Landroidx/compose/runtime/l0;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGapComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GapComposer.kt\nandroidx/compose/runtime/GapComposer$CompositionContextImpl\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3423:1\n231#2,3:3424\n200#2,7:3427\n211#2,3:3435\n214#2,9:3439\n234#2:3448\n1399#3:3434\n1270#3:3438\n1869#4,2:3449\n85#5:3451\n117#5,2:3452\n1#6:3454\n*S KotlinDebug\n*F\n+ 1 GapComposer.kt\nandroidx/compose/runtime/GapComposer$CompositionContextImpl\n*L\n2948#1:3424,3\n2948#1:3427,7\n2948#1:3435,3\n2948#1:3439,9\n2948#1:3448\n2948#1:3434\n2948#1:3438\n2962#1:3449,2\n3027#1:3451\n3027#1:3452,2\n*E\n"})
    public final class b extends m0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f30906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f30907c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f30908d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private final b1 f30909e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private Set<Set<androidx.compose.runtime.tooling.j>> f30910f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private final androidx.collection.s2<m2> f30911g = androidx.collection.k3.b();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private final e5 f30912h = new ParcelableSnapshotMutableState(androidx.compose.runtime.internal.t0.b(), x8.b());

        public b(long j10, boolean z10, boolean z11, @qd.m b1 b1Var) {
            this.f30906b = j10;
            this.f30907c = z10;
            this.f30908d = z11;
            this.f30909e = b1Var;
        }

        private final y5 E() {
            return (y5) this.f30912h.getValue();
        }

        private final void G(y5 y5Var) {
            this.f30912h.setValue(y5Var);
        }

        @Override // androidx.compose.runtime.m0
        public void A(@qd.l h0 h0Var) {
            Set<Set<androidx.compose.runtime.tooling.j>> set = this.f30910f;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    Set set2 = (Set) it.next();
                    Intrinsics.n(h0Var, "null cannot be cast to non-null type androidx.compose.runtime.GapComposer");
                    set2.remove(((m2) h0Var).s0());
                }
            }
            if (h0Var instanceof m2) {
                this.f30911g.g0(h0Var);
            }
        }

        @Override // androidx.compose.runtime.m0
        public void B(@qd.l j1 j1Var) {
            m2.this.f30881d.B(j1Var);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void C() {
            if (this.f30911g.s()) {
                Set<Set<androidx.compose.runtime.tooling.j>> set = this.f30910f;
                if (set != null) {
                    androidx.collection.s2<m2> s2Var = this.f30911g;
                    Object[] objArr = s2Var.f6033b;
                    long[] jArr = s2Var.f6032a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8 - ((~(i10 - length)) >>> 31);
                                for (int i12 = 0; i12 < i11; i12++) {
                                    if ((255 & j10) < 128) {
                                        m2 m2Var = (m2) objArr[(i10 << 3) + i12];
                                        Iterator<Set<androidx.compose.runtime.tooling.j>> it = set.iterator();
                                        while (it.hasNext()) {
                                            it.next().remove(m2Var.s0());
                                        }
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
                }
                this.f30911g.L();
            }
        }

        @qd.l
        public final androidx.collection.s2<m2> D() {
            return this.f30911g;
        }

        @qd.m
        public final Set<Set<androidx.compose.runtime.tooling.j>> F() {
            return this.f30910f;
        }

        public final void H(@qd.m Set<Set<androidx.compose.runtime.tooling.j>> set) {
            this.f30910f = set;
        }

        public final void I(@qd.l y5 y5Var) {
            G(y5Var);
        }

        @Override // androidx.compose.runtime.m0
        @r(scheme = "[0[0]]")
        public void a(@qd.l j1 j1Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2) {
            m2.this.f30881d.a(j1Var, function2);
        }

        @Override // androidx.compose.runtime.m0
        @r(scheme = "[0[0]]")
        @qd.l
        public androidx.collection.j3<m6> b(@qd.l j1 j1Var, @qd.l p7 p7Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2) {
            return m2.this.f30881d.b(j1Var, p7Var, function2);
        }

        @Override // androidx.compose.runtime.m0
        public void c(@qd.l v4 v4Var) {
            m2.this.f30881d.c(v4Var);
        }

        @Override // androidx.compose.runtime.m0
        public void d() {
            m2.this.D--;
        }

        @Override // androidx.compose.runtime.m0
        public boolean e() {
            return m2.this.f30881d.e();
        }

        @Override // androidx.compose.runtime.m0
        public boolean f() {
            return this.f30907c;
        }

        @Override // androidx.compose.runtime.m0
        public boolean g() {
            return this.f30908d;
        }

        @Override // androidx.compose.runtime.m0
        public long h() {
            return this.f30906b;
        }

        @Override // androidx.compose.runtime.m0
        @qd.l
        public l0 i() {
            return m2.this.C1();
        }

        @Override // androidx.compose.runtime.m0
        @qd.l
        public y5 j() {
            return E();
        }

        @Override // androidx.compose.runtime.m0
        @qd.l
        public CoroutineContext k() {
            return m2.this.f30881d.k();
        }

        @Override // androidx.compose.runtime.m0
        @qd.m
        public b1 l() {
            return this.f30909e;
        }

        @Override // androidx.compose.runtime.m0
        public boolean m() {
            return m2.this.f30881d.m();
        }

        @Override // androidx.compose.runtime.m0
        public void n(@qd.l v4 v4Var) {
            m2.this.f30881d.n(v4Var);
        }

        @Override // androidx.compose.runtime.m0
        public void o(@qd.l j1 j1Var) {
            m2.this.f30881d.o(m2.this.C1());
            m2.this.f30881d.o(j1Var);
        }

        @Override // androidx.compose.runtime.m0
        public void p(@qd.l m6 m6Var) {
            m2.this.f30881d.p(m6Var);
        }

        @Override // androidx.compose.runtime.m0
        public void q(@qd.l v4 v4Var, @qd.l u4 u4Var, @qd.l h<?> hVar) {
            m2.this.f30881d.q(v4Var, u4Var, hVar);
        }

        @Override // androidx.compose.runtime.m0
        @qd.m
        public u4 r(@qd.l v4 v4Var) {
            return m2.this.f30881d.r(v4Var);
        }

        @Override // androidx.compose.runtime.m0
        @qd.l
        public androidx.collection.j3<m6> s(@qd.l j1 j1Var, @qd.l p7 p7Var, @qd.l androidx.collection.j3<m6> j3Var) {
            return m2.this.f30881d.s(j1Var, p7Var, j3Var);
        }

        @Override // androidx.compose.runtime.m0
        public void t(@qd.l Set<androidx.compose.runtime.tooling.j> set) {
            Set hashSet = this.f30910f;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.f30910f = hashSet;
            }
            hashSet.add(set);
        }

        @Override // androidx.compose.runtime.m0
        public void u(@qd.l h0 h0Var) {
            Intrinsics.n(h0Var, "null cannot be cast to non-null type androidx.compose.runtime.GapComposer");
            this.f30911g.C(h0Var);
        }

        @Override // androidx.compose.runtime.m0
        public void v(@qd.l j1 j1Var) {
            m2.this.f30881d.v(j1Var);
        }

        @Override // androidx.compose.runtime.m0
        public void w(@qd.l m6 m6Var) {
            m2.this.f30881d.w(m6Var);
        }

        @Override // androidx.compose.runtime.m0
        public void x(@qd.l j1 j1Var) {
            m2.this.f30881d.x(j1Var);
        }

        @Override // androidx.compose.runtime.m0
        @qd.l
        public m y(@qd.l Function0<Unit> function0) {
            return m2.this.f30881d.y(function0);
        }

        @Override // androidx.compose.runtime.m0
        public void z() {
            m2.this.D++;
        }
    }

    /* JADX INFO: compiled from: GapComposer.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/runtime/m2$c", "Landroidx/compose/runtime/o1;", "Landroidx/compose/runtime/n1;", "derivedState", "", "b", "(Landroidx/compose/runtime/n1;)V", "a", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements o1 {
        c() {
        }

        @Override // androidx.compose.runtime.o1
        public void a(n1<?> n1Var) {
            m2.this.D--;
        }

        @Override // androidx.compose.runtime.o1
        public void b(n1<?> n1Var) {
            m2.this.D++;
        }
    }

    public m2(@qd.l h<?> hVar, @qd.l m0 m0Var, @qd.l androidx.compose.runtime.composer.gapbuffer.n nVar, @qd.l Set<f7> set, @qd.l o oVar, @qd.l o oVar2, @qd.l b1 b1Var, @qd.l p0 p0Var) {
        this.f30880c = hVar;
        this.f30881d = m0Var;
        this.f30882e = nVar;
        this.f30883f = set;
        this.f30884g = oVar;
        this.f30885h = oVar2;
        this.f30886i = b1Var;
        this.f30887j = p0Var;
        this.F = m0Var.g() || m0Var.e();
        this.G = new c();
        this.H = c9.d(null, 1, null);
        androidx.compose.runtime.composer.gapbuffer.l lVarD0 = nVar.D0();
        lVarD0.e();
        this.K = lVarD0;
        androidx.compose.runtime.composer.gapbuffer.n nVar2 = new androidx.compose.runtime.composer.gapbuffer.n();
        if (m0Var.g()) {
            nVar2.w();
        }
        if (m0Var.e()) {
            nVar2.t();
        }
        this.L = nVar2;
        androidx.compose.runtime.composer.gapbuffer.q qVarE0 = nVar2.E0();
        qVarE0.N(true);
        this.M = qVarE0;
        this.Q = new androidx.compose.runtime.composer.gapbuffer.changelist.c(this, androidx.compose.runtime.composer.gapbuffer.changelist.b.a(this.f30884g));
        androidx.compose.runtime.composer.gapbuffer.l lVarD02 = this.L.D0();
        try {
            androidx.compose.runtime.composer.gapbuffer.e eVarA = lVarD02.a(0);
            lVarD02.e();
            this.R = eVarA;
            this.S = new androidx.compose.runtime.composer.gapbuffer.changelist.d();
            this.V = new androidx.compose.runtime.tooling.n(this);
            CoroutineContext coroutineContextK = m0Var.k();
            CoroutineContext coroutineContextI0 = I0();
            this.W = coroutineContextK.P(coroutineContextI0 == null ? EmptyCoroutineContext.f108033a : coroutineContextI0);
        } catch (Throwable th) {
            lVarD02.e();
            throw th;
        }
    }

    private final void A1() {
        this.Q.o();
        if (!this.f30888k.isEmpty()) {
            j0.d("Start/end imbalance");
        }
        i1();
    }

    private final void A2(int i10, int i11, Object obj, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                this.Y = Long.rotateRight(Long.rotateRight(this.Y ^ ((long) 0), 3) ^ ((long) ((Enum) obj).ordinal()), 3);
                return;
            } else {
                this.Y = Long.rotateRight(Long.rotateRight(this.Y ^ ((long) 0), 3) ^ ((long) obj.hashCode()), 3);
                return;
            }
        }
        if (obj2 == null || i10 != 207 || obj2.equals(h0.f30440a.a())) {
            this.Y = Long.rotateRight(Long.rotateRight(this.Y ^ ((long) i11), 3) ^ ((long) i10), 3);
        } else {
            this.Y = Long.rotateRight(Long.rotateRight(this.Y ^ ((long) i11), 3) ^ ((long) obj2.hashCode()), 3);
        }
    }

    private final void B1() {
        androidx.compose.runtime.composer.gapbuffer.n nVar = new androidx.compose.runtime.composer.gapbuffer.n();
        if (this.F) {
            nVar.w();
        }
        if (this.f30881d.e()) {
            nVar.t();
        }
        this.L = nVar;
        androidx.compose.runtime.composer.gapbuffer.q qVarE0 = nVar.E0();
        qVarE0.N(true);
        this.M = qVarE0;
    }

    private final void B2(int i10, int i11) {
        this.Y = Long.rotateRight(Long.rotateRight(this.Y ^ ((long) i11), 3) ^ ((long) i10), 3);
    }

    @b0
    public static /* synthetic */ void C0() {
    }

    private final void C2(int i10, int i11) {
        if (H2(i10) != i11) {
            if (i10 < 0) {
                androidx.collection.x1 x1Var = this.f30895r;
                if (x1Var == null) {
                    x1Var = new androidx.collection.x1(0, 1, null);
                    this.f30895r = x1Var;
                }
                x1Var.k0(i10, i11);
                return;
            }
            int[] iArr = this.f30894q;
            if (iArr == null) {
                int[] iArr2 = new int[this.K.C()];
                ArraysKt.T1(iArr2, -1, 0, 0, 6, null);
                this.f30894q = iArr2;
                iArr = iArr2;
            }
            iArr[i10] = i11;
        }
    }

    private final void D2(int i10, int i11) {
        int iH2 = H2(i10);
        if (iH2 != i11) {
            int i12 = i11 - iH2;
            int size = this.f30888k.size() - 1;
            while (i10 != -1) {
                int iH22 = H2(i10) + i12;
                C2(i10, iH22);
                int i13 = size;
                while (true) {
                    if (-1 < i13) {
                        r2 r2Var = this.f30888k.get(i13);
                        if (r2Var != null && r2Var.n(i10, iH22)) {
                            size = i13 - 1;
                            break;
                        }
                        i13--;
                    } else {
                        break;
                    }
                }
                if (i10 < 0) {
                    i10 = this.K.z();
                } else if (this.K.R(i10)) {
                    return;
                } else {
                    i10 = this.K.X(i10);
                }
            }
        }
    }

    private final y5 E2(y5 y5Var, y5 y5Var2) {
        h.a<r0<Object>, r9<Object>> aVarBuilder = y5Var.builder();
        ((androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.f) aVarBuilder).putAll(y5Var2);
        androidx.compose.runtime.internal.s0 s0VarBuild = ((s0.a) aVarBuilder).build();
        u2(204, j0.u());
        F2(s0VarBuild);
        F2(y5Var2);
        s1(false);
        return s0VarBuild;
    }

    @b0
    public static /* synthetic */ void F() {
    }

    private final void F2(Object obj) {
        R1();
        G2(obj);
    }

    private final Object G1(androidx.compose.runtime.composer.gapbuffer.l lVar) {
        return lVar.T(lVar.z());
    }

    private final int H2(int i10) {
        int i11;
        if (i10 >= 0) {
            int[] iArr = this.f30894q;
            return (iArr == null || (i11 = iArr[i10]) < 0) ? this.K.V(i10) : i11;
        }
        androidx.collection.x1 x1Var = this.f30895r;
        if (x1Var == null || !x1Var.e(i10)) {
            return 0;
        }
        return x1Var.n(i10);
    }

    private final int I1(androidx.compose.runtime.composer.gapbuffer.l lVar, int i10) {
        Object objF;
        if (!lVar.O(i10)) {
            int iJ = lVar.J(i10);
            return (iJ != 207 || (objF = lVar.F(i10)) == null || objF.equals(h0.f30440a.a())) ? iJ : objF.hashCode();
        }
        Object objL = lVar.L(i10);
        if (objL != null) {
            return objL instanceof Enum ? ((Enum) objL).ordinal() : objL instanceof c4 ? t4.f31363a : objL.hashCode();
        }
        return 0;
    }

    private final void I2() {
        if (!this.f30898u) {
            j0.d("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f30898u = false;
    }

    private final void J1(List<Pair<v4, v4>> list) throws Throwable {
        androidx.compose.runtime.composer.gapbuffer.changelist.c cVar;
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVar;
        androidx.compose.runtime.composer.gapbuffer.changelist.c cVar2;
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVar2;
        g gVarA;
        androidx.compose.runtime.composer.gapbuffer.l lVar;
        int[] iArr;
        androidx.collection.a2<y5> a2Var;
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVar3;
        int i10;
        int i11;
        u7 u7VarB;
        List<Pair<v4, v4>> list2 = list;
        androidx.compose.runtime.composer.gapbuffer.changelist.c cVar3 = this.Q;
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVarA = androidx.compose.runtime.composer.gapbuffer.changelist.b.a(this.f30885h);
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVarP = cVar3.p();
        try {
            cVar3.W(aVarA);
            this.Q.U();
            int size = list2.size();
            int i12 = 0;
            int i13 = 0;
            while (i13 < size) {
                try {
                    Pair<v4, v4> pair = list2.get(i13);
                    final v4 v4VarA = pair.a();
                    v4 v4VarB = pair.b();
                    androidx.compose.runtime.composer.gapbuffer.e eVarA = androidx.compose.runtime.composer.gapbuffer.f.a(v4VarA.a());
                    androidx.compose.runtime.composer.gapbuffer.n nVarZ = androidx.compose.runtime.composer.gapbuffer.p.z(v4VarA.h());
                    int iA0 = nVarZ.a0(eVarA);
                    androidx.compose.runtime.internal.m0 m0Var = new androidx.compose.runtime.internal.m0(i12, 1, null);
                    this.Q.e(m0Var, eVarA);
                    if (v4VarB == null) {
                        if (nVarZ.equals(this.L)) {
                            l1();
                        }
                        final androidx.compose.runtime.composer.gapbuffer.l lVarD0 = nVarZ.D0();
                        try {
                            lVarD0.Z(iA0);
                            this.Q.B(iA0);
                            final androidx.compose.runtime.composer.gapbuffer.changelist.a aVar4 = new androidx.compose.runtime.composer.gapbuffer.changelist.a();
                            X1(this, null, null, null, null, new Function0() { // from class: androidx.compose.runtime.g2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return m2.K1(this.f30431a, aVar4, lVarD0, v4VarA);
                                }
                            }, 15, null);
                            this.Q.t(aVar4, m0Var);
                            Unit unit = Unit.f107790a;
                            lVarD0.e();
                            cVar2 = cVar3;
                            aVar2 = aVarP;
                            i10 = size;
                            i11 = i13;
                        } finally {
                        }
                    } else {
                        u4 u4VarR = this.f30881d.r(v4VarB);
                        androidx.compose.runtime.composer.gapbuffer.n nVarZ2 = (u4VarR == null || (u7VarB = u4VarR.b()) == null) ? null : androidx.compose.runtime.composer.gapbuffer.p.z(u7VarB);
                        androidx.compose.runtime.composer.gapbuffer.n nVarZ3 = nVarZ2 == null ? androidx.compose.runtime.composer.gapbuffer.p.z(v4VarB.h()) : nVarZ2;
                        if (nVarZ2 == null || (gVarA = nVarZ2.Y(0)) == null) {
                            gVarA = v4VarB.a();
                        }
                        androidx.compose.runtime.composer.gapbuffer.e eVarA2 = androidx.compose.runtime.composer.gapbuffer.f.a(gVarA);
                        List<? extends Object> listU = p2.u(nVarZ3, eVarA2);
                        if (!listU.isEmpty()) {
                            this.Q.b(listU, m0Var);
                            if (nVarZ.equals(this.f30882e)) {
                                int iA02 = this.f30882e.a0(eVarA);
                                C2(iA02, H2(iA02) + ((ArrayList) listU).size());
                            }
                        }
                        this.Q.c(u4VarR, this.f30881d, v4VarB, v4VarA);
                        androidx.compose.runtime.composer.gapbuffer.l lVarD02 = nVarZ3.D0();
                        try {
                            androidx.compose.runtime.composer.gapbuffer.l lVar2 = this.K;
                            int[] iArr2 = this.f30894q;
                            androidx.collection.a2<y5> a2Var2 = this.f30902y;
                            this.f30894q = null;
                            this.f30902y = null;
                            try {
                                this.K = lVarD02;
                                int iA03 = nVarZ3.a0(androidx.compose.runtime.composer.gapbuffer.f.a(eVarA2));
                                lVarD02.Z(iA03);
                                this.Q.B(iA03);
                                androidx.compose.runtime.composer.gapbuffer.changelist.a aVar5 = new androidx.compose.runtime.composer.gapbuffer.changelist.a();
                                androidx.compose.runtime.composer.gapbuffer.changelist.c cVar4 = this.Q;
                                androidx.compose.runtime.composer.gapbuffer.changelist.a aVarP2 = cVar4.p();
                                try {
                                    cVar4.W(aVar5);
                                    lVar = lVarD02;
                                    try {
                                        androidx.compose.runtime.composer.gapbuffer.changelist.c cVar5 = this.Q;
                                        i10 = size;
                                        boolean zQ = cVar5.q();
                                        try {
                                            cVar5.X(false);
                                            try {
                                                i11 = i13;
                                                iArr = iArr2;
                                                cVar2 = cVar3;
                                                a2Var = a2Var2;
                                                aVar2 = aVarP;
                                                aVar3 = aVarP2;
                                                try {
                                                    W1(v4VarB.b(), v4VarA.b(), Integer.valueOf(lVar.m()), v4VarB.d(), new Function0() { // from class: androidx.compose.runtime.h2
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return m2.L1(this.f30445a, v4VarA);
                                                        }
                                                    });
                                                    try {
                                                        cVar5.X(zQ);
                                                        try {
                                                            cVar4.W(aVar3);
                                                            this.Q.t(aVar5, m0Var);
                                                            Unit unit2 = Unit.f107790a;
                                                            try {
                                                                this.K = lVar2;
                                                                this.f30894q = iArr;
                                                                this.f30902y = a2Var;
                                                                try {
                                                                    lVar.e();
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    cVar = cVar2;
                                                                    aVar = aVar2;
                                                                    cVar.W(aVar);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                lVar.e();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            this.K = lVar2;
                                                            this.f30894q = iArr;
                                                            this.f30902y = a2Var;
                                                            throw th;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        cVar4.W(aVar3);
                                                        throw th;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    cVar5.X(zQ);
                                                    throw th;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                iArr = iArr2;
                                                aVar3 = aVarP2;
                                                a2Var = a2Var2;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            iArr = iArr2;
                                            a2Var = a2Var2;
                                            aVar3 = aVarP2;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        iArr = iArr2;
                                        a2Var = a2Var2;
                                        aVar3 = aVarP2;
                                        cVar4.W(aVar3);
                                        throw th;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    iArr = iArr2;
                                    lVar = lVarD02;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                iArr = iArr2;
                                lVar = lVarD02;
                                a2Var = a2Var2;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            lVar = lVarD02;
                        }
                    }
                    this.Q.Z();
                    i13 = i11 + 1;
                    list2 = list;
                    size = i10;
                    cVar3 = cVar2;
                    aVarP = aVar2;
                    i12 = 0;
                } catch (Throwable th12) {
                    th = th12;
                    cVar2 = cVar3;
                    aVar2 = aVarP;
                }
            }
            androidx.compose.runtime.composer.gapbuffer.changelist.c cVar6 = cVar3;
            androidx.compose.runtime.composer.gapbuffer.changelist.a aVar6 = aVarP;
            this.Q.h();
            this.Q.B(0);
            cVar6.W(aVar6);
        } catch (Throwable th13) {
            th = th13;
            cVar = cVar3;
            aVar = aVarP;
            cVar.W(aVar);
            throw th;
        }
    }

    private final void J2() {
        if (this.f30898u) {
            j0.d("A call to createNode(), emitNode() or useNode() expected");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K1(m2 m2Var, androidx.compose.runtime.composer.gapbuffer.changelist.a aVar, androidx.compose.runtime.composer.gapbuffer.l lVar, v4 v4Var) {
        androidx.compose.runtime.composer.gapbuffer.changelist.c cVar = m2Var.Q;
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVarP = cVar.p();
        try {
            cVar.W(aVar);
            androidx.compose.runtime.composer.gapbuffer.l lVar2 = m2Var.K;
            int[] iArr = m2Var.f30894q;
            androidx.collection.a2<y5> a2Var = m2Var.f30902y;
            m2Var.f30894q = null;
            m2Var.f30902y = null;
            try {
                m2Var.K = lVar;
                androidx.compose.runtime.composer.gapbuffer.changelist.c cVar2 = m2Var.Q;
                boolean zQ = cVar2.q();
                try {
                    cVar2.X(false);
                    m2Var.N1(v4Var.c(), v4Var.e(), v4Var.g(), true);
                    cVar2.X(zQ);
                    return Unit.f107790a;
                } catch (Throwable th) {
                    cVar2.X(zQ);
                    throw th;
                }
            } finally {
                m2Var.K = lVar2;
                m2Var.f30894q = iArr;
                m2Var.f30902y = a2Var;
            }
        } finally {
            cVar.W(aVarP);
        }
    }

    private final <R> R K2(androidx.compose.runtime.composer.gapbuffer.l lVar, Function0<? extends R> function0) {
        androidx.compose.runtime.composer.gapbuffer.l lVar2 = this.K;
        int[] iArr = this.f30894q;
        androidx.collection.a2<y5> a2Var = this.f30902y;
        this.f30894q = null;
        this.f30902y = null;
        try {
            this.K = lVar;
            return function0.invoke();
        } finally {
            this.K = lVar2;
            this.f30894q = iArr;
            this.f30902y = a2Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L1(m2 m2Var, v4 v4Var) {
        m2Var.N1(v4Var.c(), v4Var.e(), v4Var.g(), true);
        return Unit.f107790a;
    }

    private final int M1(int i10) {
        return (-2) - i10;
    }

    private final void N1(final c4<Object> c4Var, y5 y5Var, final Object obj, boolean z10) {
        v0(t4.f31363a, c4Var);
        F2(obj);
        long j10 = this.Y;
        try {
            this.Y = t4.f31363a;
            if (this.X) {
                androidx.compose.runtime.composer.gapbuffer.q.M0(this.M, 0, 1, null);
            }
            boolean z11 = (this.X || Intrinsics.g(this.K.n(), y5Var)) ? false : true;
            if (z11) {
                b2(y5Var);
            }
            Object objJ = j0.j();
            e0.c.f96522b.getClass();
            s2(202, objJ, e0.c.f96523c, y5Var);
            this.O = null;
            if (!this.X || z10) {
                boolean z12 = this.f30903z;
                this.f30903z = z11;
                androidx.compose.runtime.internal.j0.a(this, new androidx.compose.runtime.internal.z(-59194059, true, new Function2() { // from class: androidx.compose.runtime.i2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return m2.O1(c4Var, obj, (h0) obj2, ((Integer) obj3).intValue());
                    }
                }));
                this.f30903z = z12;
            } else {
                this.N = true;
                androidx.compose.runtime.composer.gapbuffer.q qVar = this.M;
                this.f30881d.n(new v4(c4Var, obj, this.f30887j, this.L, qVar.C(qVar.Z0(qVar.l0())), EmptyList.f107855a, m1(), null));
            }
        } catch (Throwable th) {
            try {
                androidx.compose.runtime.tooling.e.f(th, new Function0() { // from class: androidx.compose.runtime.j2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return m2.X0(this.f30803a);
                    }
                });
                throw th;
            } finally {
                s1(false);
                this.O = null;
                this.Y = j10;
                s1(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 91056, key = -59194059, startOffset = 91026)
    @q
    public static final Unit O1(c4 c4Var, Object obj, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-59194059, i10, -1, "androidx.compose.runtime.GapComposer.invokeMovableContentLambda.<anonymous> (GapComposer.kt:2265)");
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

    private static final androidx.compose.runtime.tooling.a P1(m2 m2Var) {
        return m2Var.o1();
    }

    private final Object T1(androidx.compose.runtime.composer.gapbuffer.l lVar, int i10) {
        return lVar.T(i10);
    }

    private final int U1(int i10, int i11, int i12, int i13) {
        int iX = this.K.X(i11);
        while (iX != i12 && !this.K.R(iX)) {
            iX = this.K.X(iX);
        }
        if (this.K.R(iX)) {
            i13 = 0;
        }
        if (iX == i11) {
            return i13;
        }
        int iH2 = (H2(iX) - this.K.V(i11)) + i13;
        loop1: while (i13 < iH2 && iX != i10) {
            iX++;
            while (iX < i10) {
                int iM = this.K.M(iX) + iX;
                if (i10 >= iM) {
                    i13 += this.K.R(iX) ? 1 : H2(iX);
                    iX = iM;
                }
            }
            break loop1;
        }
        return i13;
    }

    private final int V1(int i10) {
        int iX = this.K.X(i10) + 1;
        int i11 = 0;
        while (iX < i10) {
            if (!this.K.O(iX)) {
                i11++;
            }
            iX += this.K.M(iX);
        }
        return i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042 A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #0 {all -> 0x0029, blocks: (B:3:0x0005, B:5:0x0013, B:7:0x0025, B:11:0x002f, B:10:0x002b, B:14:0x0036, B:16:0x003c, B:18:0x0042), top: B:23:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final <R> R W1(j1 j1Var, j1 j1Var2, Integer num, List<? extends Pair<m6, ? extends Object>> list, Function0<? extends R> function0) {
        R rInvoke;
        boolean z10 = this.I;
        int i10 = this.f30890m;
        try {
            this.I = true;
            this.f30890m = 0;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Pair<m6, ? extends Object> pair = list.get(i11);
                m6 m6VarA = pair.a();
                Object objB = pair.b();
                if (objB != null) {
                    T0(m6VarA, objB);
                } else {
                    T0(m6VarA, null);
                }
            }
            if (j1Var == null) {
                rInvoke = function0.invoke();
            } else {
                rInvoke = (R) j1Var.y0(j1Var2, num != null ? num.intValue() : -1, function0);
                if (rInvoke == null) {
                }
            }
            this.I = z10;
            this.f30890m = i10;
            return rInvoke;
        } catch (Throwable th) {
            this.I = z10;
            this.f30890m = i10;
            throw th;
        }
    }

    public static androidx.compose.runtime.tooling.a X0(m2 m2Var) {
        return m2Var.o1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static Object X1(m2 m2Var, j1 j1Var, j1 j1Var2, Integer num, List list, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j1Var = null;
        }
        if ((i10 & 2) != 0) {
            j1Var2 = null;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        if ((i10 & 8) != 0) {
            list = EmptyList.f107855a;
        }
        return m2Var.W1(j1Var, j1Var2, num, list, function0);
    }

    private final void Y1() {
        boolean z10 = this.I;
        this.I = true;
        int iZ = this.K.z();
        int iM = this.K.M(iZ) + iZ;
        int i10 = this.f30890m;
        long j10 = this.Y;
        int i11 = this.f30891n;
        int i12 = this.f30892o;
        f3 f3VarB = p2.B(this.f30899v, this.K.m(), iM);
        boolean z11 = false;
        int i13 = iZ;
        while (f3VarB != null) {
            int iB = f3VarB.b();
            m6 m6VarC = f3VarB.c();
            p2.J(this.f30899v, iB);
            if (f3VarB.d()) {
                this.K.Z(iB);
                int iM2 = this.K.m();
                c2(i13, iM2, iZ);
                this.f30890m = U1(iB, iM2, iZ, i10);
                this.f30892o = V1(iM2);
                this.Y = k1(this.K.X(iM2), iZ, j10);
                this.O = null;
                m6VarC.f(this);
                this.O = null;
                this.K.a0(iZ);
                z11 = true;
                i13 = iM2;
            } else {
                this.H.add(m6VarC);
                androidx.compose.runtime.tooling.s sVarA = this.f30886i.a();
                if (sVarA != null) {
                    try {
                        sVarA.a(m6VarC);
                        m6VarC.F();
                    } finally {
                        sVarA.c(m6VarC);
                    }
                } else {
                    m6VarC.F();
                }
                c9.m(this.H);
            }
            f3VarB = p2.B(this.f30899v, this.K.m(), iM);
        }
        if (z11) {
            c2(i13, iZ, iZ);
            this.K.d0();
            int iH2 = H2(iZ);
            this.f30890m = i10 + iH2;
            this.f30891n = i11 + iH2;
            this.f30892o = i12;
        } else {
            p2();
        }
        this.Y = j10;
        this.I = z10;
    }

    public static androidx.compose.runtime.tooling.a Z0(m2 m2Var) {
        return m2Var.o1();
    }

    private final void Z1() {
        f2(this.K.m());
        this.Q.S();
    }

    private final void a2(androidx.compose.runtime.composer.gapbuffer.e eVar) {
        if (this.S.h()) {
            this.Q.v(eVar, this.L);
        } else {
            this.Q.w(eVar, this.L, this.S);
            this.S = new androidx.compose.runtime.composer.gapbuffer.changelist.d();
        }
    }

    private final void b2(y5 y5Var) {
        androidx.collection.a2<y5> a2Var = this.f30902y;
        if (a2Var == null) {
            a2Var = new androidx.collection.a2<>(0, 1, null);
            this.f30902y = a2Var;
        }
        a2Var.j0(this.K.m(), y5Var);
    }

    private final void c1() {
        i1();
        this.f30888k.clear();
        this.f30893p.f29555b = 0;
        this.f30900w.f29555b = 0;
        this.A.f29555b = 0;
        this.f30902y = null;
        this.S.c();
        this.Y = 0;
        this.D = 0;
        this.f30898u = false;
        this.X = false;
        this.B = false;
        this.I = false;
        this.f30897t = false;
        this.C = -1;
        if (!this.K.k()) {
            this.K.e();
        }
        if (this.M.f0()) {
            return;
        }
        B1();
    }

    private final void c2(int i10, int i11, int i12) {
        androidx.compose.runtime.composer.gapbuffer.l lVar = this.K;
        int iH = p2.H(lVar, i10, i11, i12);
        while (i10 > 0 && i10 != iH) {
            if (lVar.R(i10)) {
                this.Q.C();
            }
            i10 = lVar.X(i10);
        }
        r1(i11, iH);
    }

    private final int d2() {
        return this.f30892o - 1;
    }

    private final void e2() {
        if (this.f30882e.h0()) {
            this.f30887j.h0();
            androidx.compose.runtime.composer.gapbuffer.changelist.a aVar = new androidx.compose.runtime.composer.gapbuffer.changelist.a();
            this.P = aVar;
            androidx.compose.runtime.composer.gapbuffer.l lVarD0 = this.f30882e.D0();
            try {
                this.K = lVarD0;
                androidx.compose.runtime.composer.gapbuffer.changelist.c cVar = this.Q;
                androidx.compose.runtime.composer.gapbuffer.changelist.a aVarP = cVar.p();
                try {
                    cVar.W(aVar);
                    f2(0);
                    this.Q.O();
                    cVar.W(aVarP);
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    cVar.W(aVarP);
                    throw th;
                }
            } finally {
                lVarD0.e();
            }
        }
    }

    private final void f2(int i10) {
        boolean zR = this.K.R(i10);
        if (zR) {
            this.Q.i();
            this.Q.y(this.K.T(i10));
        }
        j2(this, i10, i10, zR, 0);
        this.Q.i();
        if (zR) {
            this.Q.C();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void g1() {
        m6 m6Var;
        boolean z10;
        if (this.X) {
            p0 p0Var = this.f30887j;
            Intrinsics.n(p0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            m6 m6Var2 = new m6(p0Var);
            this.H.add(m6Var2);
            G2(m6Var2);
            x1(m6Var2);
            return;
        }
        f3 f3VarJ = p2.J(this.f30899v, this.K.z());
        Object objS = this.K.S();
        if (Intrinsics.g(objS, h0.f30440a.a())) {
            p0 p0Var2 = this.f30887j;
            Intrinsics.n(p0Var2, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            m6Var = new m6(p0Var2);
            G2(m6Var);
        } else {
            Intrinsics.n(objS, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            m6Var = (m6) objS;
        }
        if (f3VarJ != null) {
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
        this.H.add(m6Var);
        x1(m6Var);
        if (m6Var.q()) {
            m6Var.N(false);
            m6Var.R(true);
            this.Q.a0(m6Var);
            if (this.B || !m6Var.v()) {
                return;
            }
            this.B = true;
            this.C = this.K.z();
            m6Var.Q(true);
        }
    }

    private static final v4 g2(m2 m2Var, int i10, List<v4> list) {
        Object objL = m2Var.K.L(i10);
        Intrinsics.n(objL, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        c4 c4Var = (c4) objL;
        Object objI = m2Var.K.I(i10, 0);
        androidx.compose.runtime.composer.gapbuffer.e eVarA = m2Var.K.a(i10);
        int iM = m2Var.K.M(i10) + i10;
        ArrayList arrayList = new ArrayList();
        List<f3> list2 = m2Var.f30899v;
        for (int iZ = p2.z(list2, i10); iZ < list2.size(); iZ++) {
            f3 f3Var = list2.get(iZ);
            if (f3Var.b() >= iM) {
                break;
            }
            arrayList.add(new Pair(f3Var.c(), f3Var.a()));
        }
        return new v4(c4Var, objI, m2Var.f30887j, m2Var.f30882e, eVarA, arrayList, m2Var.n1(i10), list);
    }

    private static final v4 h2(m2 m2Var, int i10) {
        int iJ = m2Var.K.J(i10);
        Object objL = m2Var.K.L(i10);
        ArrayList arrayList = null;
        if (iJ != 126665345 || !(objL instanceof c4)) {
            return null;
        }
        if (m2Var.K.f(i10)) {
            ArrayList arrayList2 = new ArrayList();
            i2(m2Var, arrayList2, i10);
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return g2(m2Var, i10, arrayList);
    }

    private final void i1() {
        this.f30889l = null;
        this.f30890m = 0;
        this.f30891n = 0;
        this.Y = 0L;
        this.f30898u = false;
        this.Q.V();
        this.H.clear();
        j1();
    }

    private static final void i2(m2 m2Var, List<v4> list, int i10) {
        int iM = m2Var.K.M(i10) + i10;
        int iM2 = i10 + 1;
        while (iM2 < iM) {
            if (m2Var.K.N(iM2)) {
                v4 v4VarH2 = h2(m2Var, iM2);
                if (v4VarH2 != null) {
                    list.add(v4VarH2);
                }
            } else if (m2Var.K.f(iM2)) {
                i2(m2Var, list, iM2);
            }
            iM2 += m2Var.K.M(iM2);
        }
    }

    private final void j1() {
        this.f30894q = null;
        this.f30895r = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final int j2(m2 m2Var, int i10, int i11, boolean z10, int i12) {
        androidx.compose.runtime.composer.gapbuffer.l lVar = m2Var.K;
        if (lVar.N(i11)) {
            int iJ = lVar.J(i11);
            Object objL = lVar.L(i11);
            if (iJ == 126665345 && (objL instanceof c4)) {
                v4 v4VarH2 = h2(m2Var, i11);
                if (v4VarH2 != null) {
                    m2Var.f30881d.c(v4VarH2);
                    m2Var.Q.N();
                    m2Var.Q.P(m2Var.f30887j, m2Var.f30881d, v4VarH2);
                }
                if (!z10 || i11 == i10) {
                    return lVar.V(i11);
                }
                m2Var.Q.j(i12, i11);
                return 0;
            }
            if (iJ == 206 && Intrinsics.g(objL, j0.A())) {
                Object objI = lVar.I(i11, 0);
                g7 g7Var = objI instanceof g7 ? (g7) objI : null;
                f7 f7VarA = g7Var != null ? g7Var.a() : null;
                a aVar = f7VarA instanceof a ? (a) f7VarA : null;
                if (aVar != null) {
                    androidx.collection.s2<m2> s2VarD = aVar.a().D();
                    Object[] objArr = s2VarD.f6033b;
                    long[] jArr = s2VarD.f6032a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i13 = 0;
                        while (true) {
                            long j10 = jArr[i13];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i14 = 8 - ((~(i13 - length)) >>> 31);
                                for (int i15 = 0; i15 < i14; i15++) {
                                    if ((255 & j10) < 128) {
                                        m2 m2Var2 = (m2) objArr[(i13 << 3) + i15];
                                        m2Var2.e2();
                                        m2Var.f30881d.x(m2Var2.f30887j);
                                    }
                                    j10 >>= 8;
                                }
                                if (i14 != 8) {
                                    break;
                                }
                                if (i13 == length) {
                                    break;
                                }
                                i13++;
                            }
                        }
                    }
                }
                return lVar.V(i11);
            }
            if (!lVar.R(i11)) {
                return lVar.V(i11);
            }
        } else if (lVar.f(i11)) {
            int iM = lVar.M(i11) + i11;
            int iJ2 = 0;
            for (int iM2 = i11 + 1; iM2 < iM; iM2 += lVar.M(iM2)) {
                boolean zR = lVar.R(iM2);
                if (zR) {
                    m2Var.Q.i();
                    m2Var.Q.y(lVar.T(iM2));
                }
                iJ2 += j2(m2Var, i10, iM2, zR || z10, zR ? 0 : i12 + iJ2);
                if (zR) {
                    m2Var.Q.i();
                    m2Var.Q.C();
                }
            }
            if (!lVar.R(i11)) {
                return iJ2;
            }
        } else if (!lVar.R(i11)) {
            return lVar.V(i11);
        }
        return 1;
    }

    private final long k1(int i10, int i11, long j10) {
        long jRotateLeft;
        long jRotateLeft2 = 0;
        int i12 = 3;
        int i13 = 0;
        while (i10 >= 0) {
            if (i10 == i11) {
                jRotateLeft = Long.rotateLeft(j10, i13);
            } else {
                int iI1 = I1(this.K, i10);
                if (iI1 == 126665345) {
                    jRotateLeft = Long.rotateLeft(iI1, i13);
                } else {
                    jRotateLeft2 = (jRotateLeft2 ^ Long.rotateLeft(iI1, i12)) ^ Long.rotateLeft(this.K.O(i10) ? 0 : V1(i10), i13);
                    i12 = (i12 + 6) % 64;
                    i13 = (i13 + 6) % 64;
                    i10 = this.K.X(i10);
                }
            }
            return jRotateLeft ^ jRotateLeft2;
        }
        return jRotateLeft2;
    }

    @b0
    public static /* synthetic */ void l() {
    }

    private final void l1() {
        if (!this.M.f0()) {
            j0.d("Check failed");
        }
        B1();
    }

    @c3
    public static /* synthetic */ void m0() {
    }

    private final y5 m1() {
        y5 y5Var = this.O;
        return y5Var != null ? y5Var : n1(this.K.z());
    }

    private final y5 n1(int i10) {
        y5 y5Var;
        if (this.X && this.N) {
            int iL0 = this.M.l0();
            while (iL0 > 0) {
                if (this.M.s0(iL0) == 202 && Intrinsics.g(this.M.t0(iL0), j0.j())) {
                    Object objQ0 = this.M.q0(iL0);
                    Intrinsics.n(objQ0, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    y5 y5Var2 = (y5) objQ0;
                    this.O = y5Var2;
                    return y5Var2;
                }
                iL0 = this.M.Z0(iL0);
            }
        }
        if (this.K.C() > 0) {
            while (i10 > 0) {
                if (this.K.J(i10) == 202 && Intrinsics.g(this.K.L(i10), j0.j())) {
                    androidx.collection.a2<y5> a2Var = this.f30902y;
                    if (a2Var == null || (y5Var = (y5) a2Var.n(i10)) == null) {
                        Object objF = this.K.F(i10);
                        Intrinsics.n(objF, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        y5Var = (y5) objF;
                    }
                    this.O = y5Var;
                    return y5Var;
                }
                i10 = this.K.X(i10);
            }
        }
        y5 y5Var3 = this.f30901x;
        this.O = y5Var3;
        return y5Var3;
    }

    private final androidx.compose.runtime.tooling.a o1() {
        if (!this.f30881d.m()) {
            return null;
        }
        List listJ = CollectionsKt.j();
        ListBuilder listBuilder = (ListBuilder) listJ;
        listBuilder.addAll(androidx.compose.runtime.tooling.c.c(this.M, null, 0, null, 7, null));
        listBuilder.addAll(androidx.compose.runtime.tooling.c.a(this.K));
        listBuilder.addAll(N0());
        return new androidx.compose.runtime.tooling.a(CollectionsKt.b(listJ), this.F);
    }

    private final void o2() {
        this.f30891n = this.K.c0() + this.f30891n;
    }

    private final void p1(androidx.collection.r2<Object, Object> r2Var, Function2<? super h0, ? super Integer, Unit> function2) {
        if (this.I) {
            j0.d("Reentrant composition is not supported");
        }
        androidx.compose.runtime.tooling.s sVarA = this.f30886i.a();
        androidx.compose.runtime.internal.d1 d1Var = androidx.compose.runtime.internal.d1.f30517a;
        d1Var.getClass();
        Trace.beginSection("Compose:recompose");
        try {
            this.E = Long.hashCode(androidx.compose.runtime.snapshots.a0.L().p());
            this.f30902y = null;
            U0(r2Var);
            this.f30890m = 0;
            this.I = true;
            if (sVarA != null) {
                sVarA.e(this.f30887j);
            }
            try {
                w2();
                Object objR1 = R1();
                if (objR1 != function2 && function2 != null) {
                    G2(function2);
                }
                c cVar = this.G;
                androidx.compose.runtime.collection.d<o1> dVarB = u8.b();
                try {
                    dVarB.add(cVar);
                    if (function2 != null) {
                        u2(200, j0.n());
                        androidx.compose.runtime.internal.j0.a(this, function2);
                        s1(false);
                    } else if ((!this.f30897t && !this.f30903z) || objR1 == null || objR1.equals(h0.f30440a.a())) {
                        Z();
                    } else {
                        u2(200, j0.n());
                        TypeIntrinsics.q(objR1, 2);
                        androidx.compose.runtime.internal.j0.a(this, (Function2) objR1);
                        s1(false);
                    }
                    dVarB.g0(dVarB.J() - 1);
                    u1();
                    if (sVarA != null) {
                        sVarA.g(this.f30887j);
                    }
                    this.I = false;
                    this.f30899v.clear();
                    l1();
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

    private final void p2() {
        this.f30891n = this.K.A();
        this.K.d0();
    }

    private static final androidx.compose.runtime.tooling.a q1(m2 m2Var) {
        return m2Var.o1();
    }

    private final List<androidx.compose.runtime.tooling.d> q2(int i10, Integer num) {
        androidx.compose.runtime.composer.gapbuffer.l lVarD0 = this.f30882e.D0();
        try {
            return androidx.compose.runtime.tooling.c.g(lVarD0, i10, num);
        } finally {
            lVarD0.e();
        }
    }

    private final void r1(int i10, int i11) {
        if (i10 <= 0 || i10 == i11) {
            return;
        }
        r1(this.K.X(i10), i11);
        if (this.K.R(i10)) {
            this.Q.y(this.K.T(i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r2(Object obj, Object obj2) {
        if (obj2 == obj) {
            return true;
        }
        g7 g7Var = obj2 instanceof g7 ? (g7) obj2 : null;
        return (g7Var != null ? g7Var.a() : null) == obj;
    }

    private final void s1(boolean z10) {
        long jRotateRight;
        long j10;
        int iB;
        List<androidx.compose.runtime.composer.gapbuffer.i> list;
        List<androidx.compose.runtime.composer.gapbuffer.i> list2;
        long jRotateRight2;
        long j11;
        int iH = this.f30893p.h() - 1;
        if (this.X) {
            int iL0 = this.M.l0();
            int iS0 = this.M.s0(iL0);
            Object objT0 = this.M.t0(iL0);
            Object objQ0 = this.M.q0(iL0);
            if (objT0 != null) {
                int iOrdinal = objT0 instanceof Enum ? ((Enum) objT0).ordinal() : objT0.hashCode();
                jRotateRight2 = Long.rotateRight(this.Y ^ ((long) 0), 3);
                j11 = iOrdinal;
            } else if (objQ0 == null || iS0 != 207 || objQ0.equals(h0.f30440a.a())) {
                jRotateRight2 = Long.rotateRight(this.Y ^ ((long) iH), 3);
                j11 = iS0;
            } else {
                this.Y = Long.rotateRight(((long) objQ0.hashCode()) ^ Long.rotateRight(this.Y ^ ((long) iH), 3), 3);
            }
            this.Y = Long.rotateRight(jRotateRight2 ^ j11, 3);
        } else {
            int iZ = this.K.z();
            int iJ = this.K.J(iZ);
            Object objL = this.K.L(iZ);
            Object objF = this.K.F(iZ);
            if (objL != null) {
                int iOrdinal2 = objL instanceof Enum ? ((Enum) objL).ordinal() : objL.hashCode();
                jRotateRight = Long.rotateRight(this.Y ^ ((long) 0), 3);
                j10 = iOrdinal2;
            } else if (objF == null || iJ != 207 || objF.equals(h0.f30440a.a())) {
                jRotateRight = Long.rotateRight(this.Y ^ ((long) iH), 3);
                j10 = iJ;
            } else {
                this.Y = Long.rotateRight(((long) objF.hashCode()) ^ Long.rotateRight(this.Y ^ ((long) iH), 3), 3);
            }
            this.Y = Long.rotateRight(jRotateRight ^ j10, 3);
        }
        int i10 = this.f30891n;
        r2 r2Var = this.f30889l;
        if (r2Var != null && r2Var.b().size() > 0) {
            List<androidx.compose.runtime.composer.gapbuffer.i> listB = r2Var.b();
            List<androidx.compose.runtime.composer.gapbuffer.i> listF = r2Var.f();
            Set setP = androidx.compose.runtime.snapshots.d.p(listF);
            androidx.collection.s2 s2VarB = androidx.collection.k3.b();
            int size = listF.size();
            int size2 = listB.size();
            int i11 = 0;
            int i12 = 0;
            int iO = 0;
            while (i11 < size2) {
                androidx.compose.runtime.composer.gapbuffer.i iVar = listB.get(i11);
                if (((HashSet) setP).contains(iVar)) {
                    list = listB;
                    if (!s2VarB.e(iVar)) {
                        if (i12 < size) {
                            androidx.compose.runtime.composer.gapbuffer.i iVar2 = listF.get(i12);
                            if (iVar2 != iVar) {
                                int iG = r2Var.g(iVar2);
                                s2VarB.C(iVar2);
                                if (iG != iO) {
                                    int iO2 = r2Var.o(iVar2);
                                    list2 = listF;
                                    this.Q.z(r2Var.e() + iG, iO + r2Var.e(), iO2);
                                    r2Var.j(iG, iO, iO2);
                                } else {
                                    list2 = listF;
                                }
                            } else {
                                list2 = listF;
                                i11++;
                            }
                            i12++;
                            iO += r2Var.o(iVar2);
                            listB = list;
                            listF = list2;
                        }
                    }
                    listB = list;
                } else {
                    this.Q.T(r2Var.g(iVar) + r2Var.e(), iVar.d());
                    r2Var.n(iVar.c(), 0);
                    this.Q.A(iVar.c());
                    this.K.Z(iVar.c());
                    Z1();
                    this.K.c0();
                    list = listB;
                    p2.K(this.f30899v, iVar.c(), this.K.M(iVar.c()) + iVar.c());
                }
                i11++;
                listB = list;
            }
            this.Q.i();
            if (listB.size() > 0) {
                this.Q.A(this.K.o());
                this.K.d0();
            }
        }
        boolean z11 = this.X;
        if (!z11 && (iB = this.K.B()) > 0) {
            this.Q.b0(iB);
        }
        int i13 = this.f30890m;
        while (!this.K.P()) {
            int iM = this.K.m();
            Z1();
            this.Q.T(i13, this.K.c0());
            p2.K(this.f30899v, iM, this.K.m());
        }
        if (z11) {
            if (z10) {
                this.S.e();
                i10 = 1;
            }
            this.K.g();
            int iL02 = this.M.l0();
            this.M.W();
            if (!this.K.x()) {
                int i14 = (-2) - iL02;
                this.M.X();
                this.M.N(true);
                a2(this.R);
                this.X = false;
                if (!this.f30882e.isEmpty()) {
                    C2(i14, 0);
                    D2(i14, i10);
                }
            }
        } else {
            if (z10) {
                this.Q.C();
            }
            this.Q.g();
            int iZ2 = this.K.z();
            if (i10 != H2(iZ2)) {
                D2(iZ2, i10);
            }
            if (z10) {
                i10 = 1;
            }
            this.K.h();
            this.Q.i();
        }
        y1(i10, z11);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void s2(int i10, Object obj, int i11, Object obj2) {
        long jRotateLeft;
        Object objA = obj;
        J2();
        int i12 = this.f30892o;
        if (objA != null) {
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.Y, 3) ^ ((long) (objA instanceof Enum ? ((Enum) objA).ordinal() : obj.hashCode())), 3) ^ ((long) 0);
        } else {
            if (obj2 != null && i10 == 207 && !obj2.equals(h0.f30440a.a())) {
                this.Y = ((long) i12) ^ Long.rotateLeft(Long.rotateLeft(this.Y, 3) ^ ((long) obj2.hashCode()), 3);
                if (objA == null) {
                    this.f30892o++;
                }
                c.a aVar = e0.c.f96522b;
                aVar.getClass();
                boolean z10 = i11 == e0.c.f96523c;
                r2 r2Var = null;
                if (!this.X) {
                    this.K.d();
                    int iI0 = this.M.i0();
                    if (z10) {
                        this.M.L1(i10, h0.f30440a.a());
                    } else if (obj2 != null) {
                        androidx.compose.runtime.composer.gapbuffer.q qVar = this.M;
                        if (objA == null) {
                            objA = h0.f30440a.a();
                        }
                        qVar.G1(i10, objA, obj2);
                    } else {
                        androidx.compose.runtime.composer.gapbuffer.q qVar2 = this.M;
                        if (objA == null) {
                            objA = h0.f30440a.a();
                        }
                        qVar2.J1(i10, objA);
                    }
                    r2 r2Var2 = this.f30889l;
                    if (r2Var2 != null) {
                        androidx.compose.runtime.composer.gapbuffer.i iVar = new androidx.compose.runtime.composer.gapbuffer.i(i10, -1, (-2) - iI0, -1, 0);
                        r2Var2.i(iVar, this.f30890m - r2Var2.e());
                        r2Var2.h(iVar);
                    }
                    w1(z10, null);
                    return;
                }
                aVar.getClass();
                boolean z11 = i11 == e0.c.f96524d && this.B;
                if (this.f30889l == null) {
                    int iP = this.K.p();
                    if (!z11 && iP == i10 && Intrinsics.g(obj, this.K.r())) {
                        v2(z10, obj2);
                    } else {
                        this.f30889l = new r2(this.K.i(), this.f30890m);
                    }
                }
                r2 r2Var3 = this.f30889l;
                if (r2Var3 != null) {
                    androidx.compose.runtime.composer.gapbuffer.i iVarD = r2Var3.d(i10, obj);
                    if (z11 || iVarD == null) {
                        this.K.d();
                        this.X = true;
                        this.O = null;
                        v1();
                        this.M.I();
                        int iI02 = this.M.i0();
                        if (z10) {
                            this.M.L1(i10, h0.f30440a.a());
                        } else if (obj2 != null) {
                            androidx.compose.runtime.composer.gapbuffer.q qVar3 = this.M;
                            if (objA == null) {
                                objA = h0.f30440a.a();
                            }
                            qVar3.G1(i10, objA, obj2);
                        } else {
                            androidx.compose.runtime.composer.gapbuffer.q qVar4 = this.M;
                            if (objA == null) {
                                objA = h0.f30440a.a();
                            }
                            qVar4.J1(i10, objA);
                        }
                        this.R = this.M.C(iI02);
                        androidx.compose.runtime.composer.gapbuffer.i iVar2 = new androidx.compose.runtime.composer.gapbuffer.i(i10, -1, (-2) - iI02, -1, 0);
                        r2Var3.i(iVar2, this.f30890m - r2Var3.e());
                        r2Var3.h(iVar2);
                        r2Var = new r2(new ArrayList(), z10 ? 0 : this.f30890m);
                    } else {
                        r2Var3.h(iVarD);
                        int iC = iVarD.c();
                        this.f30890m = r2Var3.g(iVarD) + r2Var3.e();
                        int iM = r2Var3.m(iVarD);
                        int iA = iM - r2Var3.a();
                        r2Var3.k(iM, r2Var3.a());
                        this.Q.A(iC);
                        this.K.Z(iC);
                        if (iA > 0) {
                            this.Q.x(iA);
                        }
                        v2(z10, obj2);
                    }
                }
                w1(z10, r2Var);
                return;
            }
            jRotateLeft = ((long) i12) ^ Long.rotateLeft(Long.rotateLeft(this.Y, 3) ^ ((long) i10), 3);
        }
        this.Y = jRotateLeft;
        if (objA == null) {
        }
        c.a aVar2 = e0.c.f96522b;
        aVar2.getClass();
        if (i11 == e0.c.f96523c) {
        }
        r2 r2Var4 = null;
        if (!this.X) {
        }
    }

    private final void t1() {
        s1(false);
    }

    private final void t2(int i10) {
        e0.c.f96522b.getClass();
        s2(i10, null, e0.c.f96523c, null);
    }

    private final void u1() {
        s1(false);
        this.f30881d.d();
        s1(false);
        this.Q.l();
        A1();
        this.K.e();
        this.f30897t = false;
        this.f30903z = this.A.j() != 0;
    }

    private final void u2(int i10, Object obj) {
        e0.c.f96522b.getClass();
        s2(i10, obj, e0.c.f96523c, null);
    }

    private final void v1() {
        if (this.M.f0()) {
            androidx.compose.runtime.composer.gapbuffer.q qVarE0 = this.L.E0();
            this.M = qVarE0;
            qVarE0.w1();
            this.N = false;
            this.O = null;
        }
    }

    private final void v2(boolean z10, Object obj) {
        if (z10) {
            this.K.g0();
            return;
        }
        if (obj != null && this.K.n() != obj) {
            this.Q.d0(obj);
        }
        this.K.f0();
    }

    private final void w1(boolean z10, r2 r2Var) {
        this.f30888k.add(this.f30889l);
        this.f30889l = r2Var;
        this.f30893p.l(this.f30891n);
        this.f30893p.l(this.f30892o);
        this.f30893p.l(this.f30890m);
        if (z10) {
            this.f30890m = 0;
        }
        this.f30891n = 0;
        this.f30892o = 0;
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
    private final void w2() {
        this.f30892o = 0;
        this.K = this.f30882e.D0();
        t2(100);
        this.f30881d.z();
        y5 y5VarJ = this.f30881d.j();
        this.A.l(this.f30903z ? 1 : 0);
        this.f30903z = M(y5VarJ);
        this.O = null;
        if (!this.f30896s) {
            this.f30896s = this.f30881d.f();
        }
        if (!this.F) {
            this.F = this.f30881d.g();
        }
        if (this.F) {
            r0<androidx.compose.runtime.tooling.l> r0VarC = androidx.compose.runtime.tooling.p.c();
            Intrinsics.n(r0VarC, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
            y5VarJ = y5VarJ.K0(r0VarC, new f9(I0()));
        }
        this.f30901x = y5VarJ;
        Set<androidx.compose.runtime.tooling.j> set = (Set) a1.c(y5VarJ, androidx.compose.runtime.tooling.y.c());
        if (set != null) {
            set.add(s0());
            this.f30881d.t(set);
        }
        t2(Long.hashCode(this.f30881d.h()));
    }

    private final void x1(m6 m6Var) {
        m6Var.V(this.E);
        androidx.compose.runtime.tooling.s sVarA = this.f30886i.a();
        if (sVarA != null) {
            sVarA.a(m6Var);
        }
    }

    private final void y1(int i10, boolean z10) {
        r2 r2Var = (r2) c9.m(this.f30888k);
        if (r2Var != null && !z10) {
            r2Var.l(r2Var.a() + 1);
        }
        this.f30889l = r2Var;
        this.f30890m = this.f30893p.j() + i10;
        this.f30892o = this.f30893p.j();
        this.f30891n = this.f30893p.j() + i10;
    }

    private final void y2(int i10, int i11, Object obj, Object obj2) {
        if (obj != null) {
            if (obj instanceof Enum) {
                this.Y = ((long) 0) ^ Long.rotateLeft(Long.rotateLeft(this.Y, 3) ^ ((long) ((Enum) obj).ordinal()), 3);
                return;
            } else {
                this.Y = ((long) 0) ^ Long.rotateLeft(Long.rotateLeft(this.Y, 3) ^ ((long) obj.hashCode()), 3);
                return;
            }
        }
        if (obj2 == null || i10 != 207 || obj2.equals(h0.f30440a.a())) {
            this.Y = ((long) i11) ^ Long.rotateLeft(Long.rotateLeft(this.Y, 3) ^ ((long) i10), 3);
        } else {
            this.Y = ((long) i11) ^ Long.rotateLeft(Long.rotateLeft(this.Y, 3) ^ ((long) obj2.hashCode()), 3);
        }
    }

    private final Function1<l0, Unit> z1(m6 m6Var) {
        androidx.compose.runtime.tooling.s sVarA = this.f30886i.a();
        if (sVarA != null) {
            sVarA.c(m6Var);
        }
        return m6Var.g(this.E);
    }

    private final void z2(int i10, int i11) {
        this.Y = ((long) i11) ^ Long.rotateLeft(Long.rotateLeft(this.Y, 3) ^ ((long) i10), 3);
    }

    @Override // androidx.compose.runtime.h0
    public void A() {
        e0.c.f96522b.getClass();
        s2(125, null, e0.c.f96525e, null);
        this.f30898u = true;
    }

    @Override // androidx.compose.runtime.h0
    public void B(int i10, @qd.m Object obj) {
        if (!this.X && this.K.p() == i10 && !Intrinsics.g(this.K.n(), obj) && this.C < 0) {
            this.C = this.K.m();
            this.B = true;
        }
        e0.c.f96522b.getClass();
        s2(i10, null, e0.c.f96523c, obj);
    }

    @Override // androidx.compose.runtime.h0
    @c3
    public void B0() {
        s1(false);
        s1(false);
        this.f30903z = this.A.j() != 0;
        this.O = null;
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

    @qd.l
    public p0 C1() {
        return this.f30887j;
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void D(@qd.l String str) {
        if (this.X && this.F) {
            this.M.g1(str);
        }
    }

    @qd.m
    public androidx.compose.runtime.composer.gapbuffer.changelist.a D1() {
        return this.P;
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void E() {
        if (!(this.f30891n == 0)) {
            j0.d("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.X) {
            return;
        }
        m6 m6VarH = h();
        if (m6VarH != null) {
            m6VarH.G();
        }
        if (this.f30899v.isEmpty()) {
            p2();
        } else {
            Y1();
        }
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void E0() {
        s1(false);
    }

    public final boolean E1() {
        return !this.f30899v.isEmpty();
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void F0() {
        s1(false);
    }

    @qd.l
    public final androidx.compose.runtime.composer.gapbuffer.n F1() {
        return this.L;
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void G(int i10, @qd.l String str) {
        if (this.X && this.F) {
            this.M.i1(i10, str);
        }
    }

    @PublishedApi
    public final void G2(@qd.m Object obj) {
        if (this.X) {
            this.M.R1(obj);
            return;
        }
        if (!this.K.v()) {
            androidx.compose.runtime.composer.gapbuffer.changelist.c cVar = this.Q;
            androidx.compose.runtime.composer.gapbuffer.l lVar = this.K;
            cVar.a(lVar.a(lVar.z()), obj);
            return;
        }
        int iU = this.K.u() - 1;
        if (!this.Q.r()) {
            this.Q.f0(obj, iU);
            return;
        }
        androidx.compose.runtime.composer.gapbuffer.changelist.c cVar2 = this.Q;
        androidx.compose.runtime.composer.gapbuffer.l lVar2 = this.K;
        cVar2.c0(obj, lVar2.a(lVar2.z()), iU);
    }

    @Override // androidx.compose.runtime.h0
    public boolean H() {
        m6 m6VarH;
        return !n() || this.f30903z || ((m6VarH = h()) != null && m6VarH.l());
    }

    @Override // androidx.compose.runtime.e3
    public o H0() {
        return this.P;
    }

    @qd.l
    public final androidx.compose.runtime.composer.gapbuffer.l H1() {
        return this.K;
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
        if (this.f30881d.m()) {
            return this.V;
        }
        return null;
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void J() {
        s1(false);
    }

    @Override // androidx.compose.runtime.e3
    public boolean J0() {
        return this.f30884g.f();
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    public m0 K() {
        u2(206, j0.A());
        if (this.X) {
            androidx.compose.runtime.composer.gapbuffer.q.M0(this.M, 0, 1, null);
        }
        Object objR1 = R1();
        g7 k7Var = objR1 instanceof g7 ? (g7) objR1 : null;
        if (k7Var == null) {
            k7Var = new k7(new a(new b(this.Y, this.f30896s, this.F, this.f30887j.M())), -1);
            G2(k7Var);
        }
        f7 f7VarA = k7Var.a();
        Intrinsics.n(f7VarA, "null cannot be cast to non-null type androidx.compose.runtime.GapComposer.CompositionContextHolder");
        a aVar = (a) f7VarA;
        aVar.a().I(m1());
        s1(false);
        return aVar.a();
    }

    @Override // androidx.compose.runtime.e3
    public boolean K0() {
        return this.F;
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void L() {
        if (this.X && this.F) {
            this.M.h1();
        }
    }

    @Override // androidx.compose.runtime.e3
    public boolean L0() {
        return this.I;
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public boolean M(@qd.m Object obj) {
        if (Intrinsics.g(R1(), obj)) {
            return false;
        }
        G2(obj);
        return true;
    }

    @Override // androidx.compose.runtime.e3
    @qd.p
    public int M0() {
        if (this.X) {
            androidx.compose.runtime.composer.gapbuffer.q qVar = this.M;
            return qVar.s0(qVar.l0());
        }
        androidx.compose.runtime.composer.gapbuffer.l lVar = this.K;
        return lVar.J(lVar.z());
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void N(int i10) {
        if (this.f30889l != null) {
            e0.c.f96522b.getClass();
            s2(i10, null, e0.c.f96523c, null);
            return;
        }
        J2();
        this.Y = Long.rotateLeft(Long.rotateLeft(this.Y, 3) ^ ((long) i10), 3) ^ ((long) this.f30892o);
        this.f30892o++;
        androidx.compose.runtime.composer.gapbuffer.l lVar = this.K;
        if (this.X) {
            lVar.d();
            this.M.J1(i10, h0.f30440a.a());
            w1(false, null);
            return;
        }
        if (lVar.p() == i10 && !lVar.w()) {
            lVar.f0();
            w1(false, null);
            return;
        }
        if (!lVar.P()) {
            int i11 = this.f30890m;
            int iM = lVar.m();
            Z1();
            this.Q.T(i11, lVar.c0());
            p2.K(this.f30899v, iM, lVar.m());
        }
        lVar.d();
        this.X = true;
        this.O = null;
        v1();
        androidx.compose.runtime.composer.gapbuffer.q qVar = this.M;
        qVar.I();
        int iI0 = qVar.i0();
        qVar.J1(i10, h0.f30440a.a());
        this.R = qVar.C(iI0);
        w1(false, null);
    }

    @Override // androidx.compose.runtime.e3
    @qd.l
    public List<androidx.compose.runtime.tooling.d> N0() {
        l0 l0VarI = this.f30881d.i();
        p0 p0Var = l0VarI != null ? (p0) l0VarI : null;
        if (p0Var == null) {
            return EmptyList.f107855a;
        }
        Integer numE = androidx.compose.runtime.tooling.c.e(androidx.compose.runtime.composer.gapbuffer.p.z(p0Var.Q()), this.f30881d);
        if (numE == null) {
            return EmptyList.f107855a;
        }
        androidx.compose.runtime.composer.gapbuffer.l lVarD0 = androidx.compose.runtime.composer.gapbuffer.p.z(p0Var.Q()).D0();
        try {
            List<androidx.compose.runtime.tooling.d> listG = androidx.compose.runtime.tooling.c.g(lVarD0, numE.intValue(), 0);
            lVarD0.e();
            return CollectionsKt.I4(listG, p0Var.I().N0());
        } catch (Throwable th) {
            lVarD0.e();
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
        y5 y5VarE2;
        y5 y5VarM1 = m1();
        u2(201, j0.r());
        boolean z10 = true;
        boolean z11 = false;
        if (this.X) {
            y5VarE2 = E2(y5VarM1, a1.e(h6VarArr, y5VarM1, null, 4, null));
            this.N = true;
        } else {
            Object objH = this.K.H(0);
            Intrinsics.n(objH, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            y5 y5Var = (y5) objH;
            Object objH2 = this.K.H(1);
            Intrinsics.n(objH2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            y5 y5Var2 = (y5) objH2;
            y5 y5VarD = a1.d(h6VarArr, y5VarM1, y5Var2);
            if (n() && !this.B && y5Var2.equals(y5VarD)) {
                o2();
                y5VarE2 = y5Var;
            } else {
                y5VarE2 = E2(y5VarM1, y5VarD);
                if (!this.B && Intrinsics.g(y5VarE2, y5Var)) {
                    z10 = false;
                }
                z11 = z10;
            }
        }
        if (z11 && !this.X) {
            b2(y5VarE2);
        }
        this.A.l(this.f30903z ? 1 : 0);
        this.f30903z = z11;
        this.O = y5VarE2;
        Object objJ = j0.j();
        e0.c.f96522b.getClass();
        s2(202, objJ, e0.c.f96523c, y5VarE2);
    }

    @Override // androidx.compose.runtime.e3
    public void O0(@qd.l Function0<Unit> function0) {
        if (this.I) {
            j0.d("Preparing a composition while composing is not supported");
        }
        this.I = true;
        try {
            function0.invoke();
        } finally {
            this.I = false;
        }
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public boolean P(boolean z10) {
        Object objR1 = R1();
        if ((objR1 instanceof Boolean) && z10 == ((Boolean) objR1).booleanValue()) {
            return false;
        }
        G2(Boolean.valueOf(z10));
        return true;
    }

    @Override // androidx.compose.runtime.e3
    public boolean P0(@qd.l androidx.collection.r2<Object, Object> r2Var, @qd.m p7 p7Var) {
        if (!this.f30884g.e()) {
            j0.d("Expected applyChanges() to have been called");
        }
        if (r2Var.f6004e <= 0 && this.f30899v.isEmpty() && !this.f30897t) {
            return false;
        }
        this.U = p7Var;
        try {
            p1(r2Var, null);
            this.U = null;
            return this.f30884g.f();
        } catch (Throwable th) {
            this.U = null;
            throw th;
        }
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public boolean Q(short s10) {
        Object objR1 = R1();
        if ((objR1 instanceof Short) && s10 == ((Number) objR1).shortValue()) {
            return false;
        }
        G2(Short.valueOf(s10));
        return true;
    }

    @Override // androidx.compose.runtime.e3
    @qd.l
    public androidx.compose.runtime.tooling.a Q0(@qd.m final Object obj) {
        androidx.compose.runtime.tooling.a0 a0VarD = androidx.compose.runtime.tooling.c.d(this.f30882e, new Function1() { // from class: androidx.compose.runtime.f2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(m2.r2(obj, obj2));
            }
        });
        return new androidx.compose.runtime.tooling.a(a0VarD != null ? CollectionsKt.I4(q2(a0VarD.a(), a0VarD.b()), N0()) : EmptyList.f107855a, this.F);
    }

    public final boolean Q1() {
        return this.J;
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public boolean R(float f10) {
        Object objR1 = R1();
        if ((objR1 instanceof Float) && f10 == ((Number) objR1).floatValue()) {
            return false;
        }
        G2(Float.valueOf(f10));
        return true;
    }

    @Override // androidx.compose.runtime.e3
    public int R0() {
        return this.f30888k.size() + this.H.size() + this.f30900w.f29555b + this.A.f29555b + this.f30893p.f29555b;
    }

    @qd.m
    @PublishedApi
    public final Object R1() {
        if (this.X) {
            J2();
            return h0.f30440a.a();
        }
        Object objS = this.K.S();
        return (!this.B || (objS instanceof m7)) ? objS : h0.f30440a.a();
    }

    @Override // androidx.compose.runtime.h0
    public void S() {
        this.B = this.C >= 0;
    }

    @Override // androidx.compose.runtime.e3
    public void S0() {
        this.C = 0;
        this.B = true;
    }

    @qd.m
    @PublishedApi
    public final Object S1() {
        if (this.X) {
            J2();
            return h0.f30440a.a();
        }
        Object objS = this.K.S();
        return (!this.B || (objS instanceof m7)) ? objS instanceof g7 ? ((g7) objS).a() : objS : h0.f30440a.a();
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public boolean T(int i10) {
        Object objR1 = R1();
        if ((objR1 instanceof Integer) && i10 == ((Number) objR1).intValue()) {
            return false;
        }
        G2(Integer.valueOf(i10));
        return true;
    }

    @Override // androidx.compose.runtime.e3
    public boolean T0(@qd.l m6 m6Var, @qd.m Object obj) {
        g gVarI = m6Var.i();
        if (gVarI == null) {
            return false;
        }
        int iA0 = this.K.E().a0(androidx.compose.runtime.composer.gapbuffer.f.a(gVarI));
        if (!this.I || iA0 < this.K.m()) {
            return false;
        }
        p2.F(this.f30899v, iA0, m6Var, obj);
        return true;
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public boolean U(long j10) {
        Object objR1 = R1();
        if ((objR1 instanceof Long) && j10 == ((Number) objR1).longValue()) {
            return false;
        }
        G2(Long.valueOf(j10));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    @Override // androidx.compose.runtime.e3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void U0(@qd.l androidx.collection.r2<Object, Object> r2Var) {
        for (int iL = CollectionsKt.L(this.f30899v); -1 < iL; iL--) {
            f3 f3Var = this.f30899v.get(iL);
            g gVarI = f3Var.c().i();
            androidx.compose.runtime.composer.gapbuffer.e eVarA = gVarI != null ? androidx.compose.runtime.composer.gapbuffer.f.a(gVarI) : null;
            if (eVarA == null || !eVarA.a()) {
                this.f30899v.remove(iL);
            } else if (f3Var.b() != eVarA.b()) {
                f3Var.f(eVarA.b());
            }
        }
        Object[] objArr = r2Var.f6001b;
        Object[] objArr2 = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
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
                            Object obj2 = objArr2[i13];
                            Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                            m6 m6Var = (m6) obj;
                            g gVarI2 = m6Var.i();
                            if (gVarI2 != null) {
                                int iB = androidx.compose.runtime.composer.gapbuffer.f.a(gVarI2).b();
                                List<f3> list = this.f30899v;
                                if (obj2 == n7.f30950a) {
                                    obj2 = null;
                                }
                                list.add(new f3(m6Var, iB, obj2));
                            }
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
        CollectionsKt.r0(this.f30899v, p2.f30994a);
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public boolean V(byte b10) {
        Object objR1 = R1();
        if ((objR1 instanceof Byte) && b10 == ((Number) objR1).byteValue()) {
            return false;
        }
        G2(Byte.valueOf(b10));
        return true;
    }

    @Override // androidx.compose.runtime.e3
    public void V0() {
        this.L.U();
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public boolean W(char c10) {
        Object objR1 = R1();
        if ((objR1 instanceof Character) && c10 == ((Character) objR1).charValue()) {
            return false;
        }
        G2(Character.valueOf(c10));
        return true;
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public boolean X(double d10) {
        Object objR1 = R1();
        if ((objR1 instanceof Double) && d10 == ((Number) objR1).doubleValue()) {
            return false;
        }
        G2(Double.valueOf(d10));
        return true;
    }

    @Override // androidx.compose.runtime.h0
    public boolean Y() {
        return this.X;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf  */
    @Override // androidx.compose.runtime.h0
    @b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Z() {
        long jRotateLeft;
        long j10;
        if (this.f30899v.isEmpty()) {
            o2();
            return;
        }
        androidx.compose.runtime.composer.gapbuffer.l lVar = this.K;
        int iP = lVar.p();
        Object objR = lVar.r();
        Object objN = lVar.n();
        int i10 = this.f30892o;
        if (objR != null) {
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.Y, 3) ^ ((long) (objR instanceof Enum ? ((Enum) objR).ordinal() : objR.hashCode())), 3);
            j10 = 0;
        } else {
            if (objN != null && iP == 207 && !objN.equals(h0.f30440a.a())) {
                this.Y = Long.rotateLeft(Long.rotateLeft(this.Y, 3) ^ ((long) objN.hashCode()), 3) ^ ((long) i10);
                v2(lVar.Q(), null);
                Y1();
                lVar.h();
                if (objR == null) {
                    if (objR instanceof Enum) {
                        this.Y = Long.rotateRight(Long.rotateRight(this.Y ^ ((long) 0), 3) ^ ((long) ((Enum) objR).ordinal()), 3);
                        return;
                    } else {
                        this.Y = Long.rotateRight(Long.rotateRight(this.Y ^ ((long) 0), 3) ^ ((long) objR.hashCode()), 3);
                        return;
                    }
                }
                if (objN == null || iP != 207 || objN.equals(h0.f30440a.a())) {
                    this.Y = Long.rotateRight(((long) iP) ^ Long.rotateRight(this.Y ^ ((long) i10), 3), 3);
                    return;
                } else {
                    this.Y = Long.rotateRight(Long.rotateRight(this.Y ^ ((long) i10), 3) ^ ((long) objN.hashCode()), 3);
                    return;
                }
            }
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.Y, 3) ^ ((long) iP), 3);
            j10 = i10;
        }
        this.Y = jRotateLeft ^ j10;
        v2(lVar.Q(), null);
        Y1();
        lVar.h();
        if (objR == null) {
        }
    }

    @Override // androidx.compose.runtime.e3
    public void a() {
        this.f30902y = null;
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    @b0
    public h0 a0(int i10) {
        N(i10);
        g1();
        return this;
    }

    @Override // androidx.compose.runtime.e3
    public void b(@qd.l androidx.collection.r2<Object, Object> r2Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2, @qd.m p7 p7Var) {
        if (!this.f30884g.e()) {
            j0.d("Expected applyChanges() to have been called");
        }
        this.U = p7Var;
        try {
            p1(r2Var, function2);
        } finally {
            this.U = null;
        }
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    public h<?> b0() {
        return this.f30880c;
    }

    @Override // androidx.compose.runtime.e3
    public void c() {
        this.H.clear();
        this.f30899v.clear();
        this.f30884g.c();
        this.f30902y = null;
    }

    @Override // androidx.compose.runtime.h0
    @qd.m
    @b0
    public o7 c0() {
        androidx.compose.runtime.composer.gapbuffer.e eVarA;
        m6 m6Var = null;
        m6 m6Var2 = c9.j(this.H) ? (m6) c9.m(this.H) : null;
        if (m6Var2 != null) {
            m6Var2.O(false);
            Function1<l0, Unit> function1Z1 = z1(m6Var2);
            if (function1Z1 != null) {
                this.Q.f(function1Z1, this.f30887j);
            }
            if (m6Var2.u()) {
                m6Var2.R(false);
                this.Q.k(m6Var2);
                m6Var2.S(false);
                if (m6Var2.t()) {
                    m6Var2.Q(false);
                    if (this.C == this.K.z()) {
                        this.B = false;
                        this.C = -1;
                    }
                }
            }
        }
        if (m6Var2 != null && !m6Var2.w() && (m6Var2.x() || this.f30896s)) {
            if (m6Var2.i() == null) {
                if (this.X) {
                    androidx.compose.runtime.composer.gapbuffer.q qVar = this.M;
                    eVarA = qVar.C(qVar.l0());
                } else {
                    androidx.compose.runtime.composer.gapbuffer.l lVar = this.K;
                    eVarA = lVar.a(lVar.z());
                }
                m6Var2.H(eVarA);
            }
            m6Var2.J(false);
            m6Var = m6Var2;
        }
        s1(false);
        return m6Var;
    }

    @Override // androidx.compose.runtime.e3
    public void d() {
        androidx.compose.runtime.internal.d1 d1Var = androidx.compose.runtime.internal.d1.f30517a;
        d1Var.getClass();
        Trace.beginSection("Compose:Composer.dispose");
        try {
            this.f30881d.A(this);
            c();
            this.f30880c.clear();
            this.J = true;
            Unit unit = Unit.f107790a;
            d1Var.getClass();
            Trace.endSection();
        } catch (Throwable th) {
            androidx.compose.runtime.internal.d1.f30517a.getClass();
            Trace.endSection();
            throw th;
        }
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    @b0
    public Object d0(@qd.m Object obj, @qd.m Object obj2) {
        Object objE = p2.E(this.K.r(), obj, obj2);
        return objE == null ? new h3(obj, obj2) : objE;
    }

    @Override // androidx.compose.runtime.e3
    public void e() {
        if (!(!this.I && this.C == 0)) {
            z5.d("Cannot disable reuse from root if it was caused by other groups");
        }
        this.C = -1;
        this.B = false;
    }

    @Override // androidx.compose.runtime.h0
    public void e0() {
        e0.c.f96522b.getClass();
        s2(125, null, e0.c.f96524d, null);
        this.f30898u = true;
    }

    @Override // androidx.compose.runtime.e3
    public boolean f() {
        if (this.f30896s) {
            return false;
        }
        this.f30896s = true;
        this.f30897t = true;
        return true;
    }

    @Override // androidx.compose.runtime.h0
    @c3
    public <T> T f0(@qd.l r0<T> r0Var) {
        return (T) a1.c(m1(), r0Var);
    }

    @Override // androidx.compose.runtime.e3
    public boolean g() {
        return this.D > 0;
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    public CoroutineContext g0() {
        return this.W;
    }

    @Override // androidx.compose.runtime.e3
    @qd.m
    public m6 h() {
        ArrayList<m6> arrayList = this.H;
        if (this.D == 0 && c9.j(arrayList)) {
            return (m6) l2.a(arrayList, 1);
        }
        return null;
    }

    @Override // androidx.compose.runtime.h0
    public void h0(@qd.m Object obj) {
        x2(obj);
    }

    @b0
    public final <T> T h1(boolean z10, @qd.l Function0<? extends T> function0) {
        T t10 = (T) S1();
        if (t10 != h0.f30440a.a() && !z10) {
            return t10;
        }
        T tInvoke = function0.invoke();
        x2(tInvoke);
        return tInvoke;
    }

    @Override // androidx.compose.runtime.h0
    public j1 i() {
        return this.f30887j;
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void i0() {
        s1(false);
        m6 m6VarH = h();
        if (m6VarH == null || !m6VarH.x()) {
            return;
        }
        m6VarH.I(true);
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    public m j(@qd.l Function0<Unit> function0) {
        return this.f30881d.y(function0);
    }

    @Override // androidx.compose.runtime.h0
    public int k() {
        return this.X ? -this.M.l0() : this.K.z();
    }

    @Override // androidx.compose.runtime.h0
    @c3
    public void k0(@qd.l c4<?> c4Var, @qd.m Object obj) {
        Intrinsics.n(c4Var, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        N1(c4Var, m1(), obj, false);
    }

    public void k2(@qd.m androidx.compose.runtime.composer.gapbuffer.changelist.a aVar) {
        this.P = aVar;
    }

    @Override // androidx.compose.runtime.h0
    public void l0() {
        this.F = false;
    }

    public final void l2(@qd.l androidx.compose.runtime.composer.gapbuffer.n nVar) {
        this.L = nVar;
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void m(boolean z10) {
        if (!(this.f30891n == 0)) {
            j0.d("No nodes can be emitted before calling deactivateToEndGroup");
        }
        if (this.X) {
            return;
        }
        if (!z10) {
            p2();
            return;
        }
        int iM = this.K.m();
        int iL = this.K.l();
        this.Q.d();
        p2.K(this.f30899v, iM, iL);
        this.K.d0();
    }

    public final void m2(@qd.l androidx.compose.runtime.composer.gapbuffer.l lVar) {
        this.K = lVar;
    }

    @Override // androidx.compose.runtime.h0
    public boolean n() {
        m6 m6VarH;
        return (this.X || this.B || this.f30903z || (m6VarH = h()) == null || m6VarH.r() || this.f30897t) ? false : true;
    }

    @Override // androidx.compose.runtime.h0
    public void n0() {
        this.f30896s = true;
        this.F = true;
        this.f30882e.w();
        this.L.w();
        this.M.b2();
    }

    public void n2(boolean z10) {
        this.F = z10;
    }

    @Override // androidx.compose.runtime.h0
    @c3
    public void o(@qd.l List<Pair<v4, v4>> list) {
        androidx.compose.runtime.internal.d1 d1Var = androidx.compose.runtime.internal.d1.f30517a;
        d1Var.getClass();
        Trace.beginSection("Compose:insertMovableContent");
        try {
            try {
                J1(list);
                i1();
                Unit unit = Unit.f107790a;
                d1Var.getClass();
                Trace.endSection();
            } catch (Throwable th) {
                c1();
                throw th;
            }
        } catch (Throwable th2) {
            androidx.compose.runtime.internal.d1.f30517a.getClass();
            Trace.endSection();
            throw th2;
        }
    }

    @Override // androidx.compose.runtime.h0
    @qd.m
    public k6 o0() {
        return h();
    }

    @Override // androidx.compose.runtime.h0
    public <V, T> void p(V v10, @qd.l Function2<? super T, ? super V, Unit> function2) {
        if (this.X) {
            this.S.j(v10, function2);
        } else {
            this.Q.e0(v10, function2);
        }
    }

    @Override // androidx.compose.runtime.h0
    public void p0() {
        if (this.B && this.K.z() == this.C) {
            this.C = -1;
            this.B = false;
        }
        s1(false);
    }

    @Override // androidx.compose.runtime.h0
    public long q() {
        return this.Y;
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void q0(int i10) {
        e0.c.f96522b.getClass();
        s2(i10, null, e0.c.f96523c, null);
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public boolean r(boolean z10, int i10) {
        m6 m6VarH;
        if ((i10 & 1) != 0 || (!this.X && !this.B)) {
            return z10 || !n();
        }
        p7 p7Var = this.U;
        if (p7Var == null || (m6VarH = h()) == null || !p7Var.a() || m6VarH.u()) {
            return true;
        }
        m6VarH.U(true);
        m6VarH.S(this.B);
        m6VarH.N(true);
        this.Q.R(m6VarH);
        this.f30881d.w(m6VarH);
        return false;
    }

    @Override // androidx.compose.runtime.h0
    @qd.m
    public Object r0() {
        return S1();
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    public androidx.compose.runtime.tooling.j s0() {
        androidx.compose.runtime.tooling.j jVar = this.Z;
        if (jVar != null) {
            return jVar;
        }
        q2 q2Var = new q2(this.f30887j);
        this.Z = q2Var;
        return q2Var;
    }

    @Override // androidx.compose.runtime.h0
    public void t(int i10) {
        if (i10 < 0) {
            int i11 = -i10;
            androidx.compose.runtime.composer.gapbuffer.q qVar = this.M;
            while (true) {
                int iL0 = qVar.l0();
                if (iL0 <= i11) {
                    return;
                } else {
                    s1(qVar.I0(iL0));
                }
            }
        } else {
            if (this.X) {
                androidx.compose.runtime.composer.gapbuffer.q qVar2 = this.M;
                while (this.X) {
                    s1(qVar2.I0(qVar2.l0()));
                }
            }
            androidx.compose.runtime.composer.gapbuffer.l lVar = this.K;
            while (true) {
                int iZ = lVar.z();
                if (iZ <= i10) {
                    return;
                } else {
                    s1(lVar.R(iZ));
                }
            }
        }
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public boolean t0(@qd.m Object obj) {
        if (R1() == obj) {
            return false;
        }
        G2(obj);
        return true;
    }

    @Override // androidx.compose.runtime.h0
    @qd.l
    public z0 u() {
        return m1();
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void u0() {
        e0.c.f96522b.getClass();
        s2(j0.f30785c, null, e0.c.f96523c, null);
    }

    @Override // androidx.compose.runtime.h0
    public void v() {
        I2();
        if (this.X) {
            j0.d("useNode() called while inserting");
        }
        Object objG1 = G1(this.K);
        this.Q.y(objG1);
        if (this.B && (objG1 instanceof c0)) {
            this.Q.g0(objG1);
        }
    }

    @Override // androidx.compose.runtime.h0
    @b0
    public void v0(int i10, @qd.m Object obj) {
        e0.c.f96522b.getClass();
        s2(i10, obj, e0.c.f96523c, null);
    }

    @Override // androidx.compose.runtime.h0
    @c3
    public void x() {
        s1(false);
        s1(false);
        this.f30903z = this.A.j() != 0;
        this.O = null;
    }

    @Override // androidx.compose.runtime.h0
    public void x0() {
        this.B = false;
    }

    @PublishedApi
    public final void x2(@qd.m Object obj) {
        boolean z10 = obj instanceof f7;
        Object obj2 = obj;
        if (z10) {
            s2 s2Var = new s2((f7) obj, this.f30892o - 1);
            if (this.X) {
                this.Q.Q(s2Var);
            }
            this.f30883f.add(obj);
            obj2 = s2Var;
        }
        G2(obj2);
    }

    @Override // androidx.compose.runtime.h0
    public void y() {
        s1(true);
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
        r9<?> r9Var;
        y5 y5VarM1 = m1();
        u2(201, j0.r());
        Object objS1 = S1();
        if (Intrinsics.g(objS1, h0.f30440a.a())) {
            r9Var = null;
        } else {
            Intrinsics.n(objS1, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            r9Var = (r9) objS1;
        }
        r0<?> r0VarB = h6Var.b();
        Intrinsics.n(r0VarB, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        r9<?> r9VarD = r0VarB.d(h6Var, r9Var);
        boolean zEquals = r9VarD.equals(r9Var);
        if (!zEquals) {
            x2(r9VarD);
        }
        boolean z10 = true;
        boolean z11 = false;
        if (this.X) {
            if (h6Var.a() || !a1.a(y5VarM1, r0VarB)) {
                y5VarM1 = y5VarM1.K0(r0VarB, r9VarD);
            }
            this.N = true;
        } else {
            androidx.compose.runtime.composer.gapbuffer.l lVar = this.K;
            Object objF = lVar.F(lVar.m());
            Intrinsics.n(objF, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            y5 y5Var = (y5) objF;
            if (!(n() && zEquals) && (h6Var.a() || !a1.a(y5VarM1, r0VarB))) {
                y5VarM1 = y5VarM1.K0(r0VarB, r9VarD);
            } else if ((zEquals && !this.f30903z) || !this.f30903z) {
                y5VarM1 = y5Var;
            }
            if (!this.B && y5Var == y5VarM1) {
                z10 = false;
            }
            z11 = z10;
        }
        if (z11 && !this.X) {
            b2(y5VarM1);
        }
        this.A.l(this.f30903z ? 1 : 0);
        this.f30903z = z11;
        this.O = y5VarM1;
        Object objJ = j0.j();
        e0.c.f96522b.getClass();
        s2(202, objJ, e0.c.f96523c, y5VarM1);
    }

    @Override // androidx.compose.runtime.h0
    public void z(@qd.l Function0<Unit> function0) {
        this.Q.Y(function0);
    }

    @Override // androidx.compose.runtime.h0
    public <T> void z0(@qd.l Function0<? extends T> function0) {
        I2();
        if (!this.X) {
            j0.d("createNode() can only be called when inserting");
        }
        int iF = this.f30893p.f();
        androidx.compose.runtime.composer.gapbuffer.q qVar = this.M;
        androidx.compose.runtime.composer.gapbuffer.e eVarC = qVar.C(qVar.l0());
        this.f30891n++;
        this.S.d(function0, iF, eVarC);
    }
}