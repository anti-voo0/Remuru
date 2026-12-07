package androidx.compose.runtime.collection;

import androidx.compose.runtime.internal.y0;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: MutableVector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0012\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00060\u0002j\u0002`\u0003:\u0004\u0015\u0089\u0001\u0017B!\b\u0001\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u0012J#\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u0019\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0086\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0086\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\u0004\b \u0010!J\u001b\u0010 \u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\u0004\b \u0010\"J/\u0010%\u001a\u00020\r2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0#H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b%\u0010&J/\u0010'\u001a\u00020\r2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0#H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b'\u0010&J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0011¢\u0006\u0004\b+\u0010,J\u0018\u0010-\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b-\u0010\u000fJ\u001b\u0010.\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b.\u0010\u001aJ\u001b\u0010/\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\u0004\b/\u0010\"J\u001b\u00100\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b0\u0010\u001cJ\u001b\u00102\u001a\u00020\r2\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b2\u0010\u001cJ\u0018\u00104\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u0006H\u0001¢\u0006\u0004\b6\u00105J\r\u00107\u001a\u00028\u0000¢\u0006\u0004\b7\u00108J/\u00109\u001a\u00028\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0#H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b9\u0010:J\u0010\u0010<\u001a\u00020;H\u0081\b¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020;2\u0006\u0010?\u001a\u00020>H\u0001¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00018\u0000H\u0086\b¢\u0006\u0004\bB\u00108J1\u0010C\u001a\u0004\u0018\u00018\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0#H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bC\u0010:JR\u0010K\u001a\u00028\u0001\"\u0004\b\u0001\u0010D2\u0006\u0010E\u001a\u00028\u00012'\u0010J\u001a#\u0012\u0013\u0012\u00118\u0001¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(I\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010FH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\bK\u0010LJg\u0010N\u001a\u00028\u0001\"\u0004\b\u0001\u0010D2\u0006\u0010E\u001a\u00028\u00012<\u0010J\u001a8\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00118\u0001¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(I\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010MH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\bN\u0010OJR\u0010P\u001a\u00028\u0001\"\u0004\b\u0001\u0010D2\u0006\u0010E\u001a\u00028\u00012'\u0010J\u001a#\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u00118\u0001¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(I\u0012\u0004\u0012\u00028\u00010FH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\bP\u0010LJg\u0010Q\u001a\u00028\u0001\"\u0004\b\u0001\u0010D2\u0006\u0010E\u001a\u00028\u00012<\u0010J\u001a8\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u00118\u0001¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(I\u0012\u0004\u0012\u00028\u00010MH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0004\bQ\u0010OJ/\u0010S\u001a\u00020\u00112\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110#H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bS\u0010TJ5\u0010U\u001a\u00020\u00112\u0018\u0010R\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110FH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bU\u0010VJ/\u0010W\u001a\u00020\u00112\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110#H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bW\u0010TJ5\u0010X\u001a\u00020\u00112\u0018\u0010R\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110FH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bX\u0010VJ\u0018\u0010Y\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0006H\u0086\n¢\u0006\u0004\bY\u0010ZJ\u0015\u0010[\u001a\u00020\u00062\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b[\u0010\\J/\u0010]\u001a\u00020\u00062\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0#H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b]\u0010^J/\u0010_\u001a\u00020\u00062\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0#H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b_\u0010^J\u0010\u0010`\u001a\u00020\rH\u0086\b¢\u0006\u0004\b`\u0010aJ\u0010\u0010b\u001a\u00020\rH\u0086\b¢\u0006\u0004\bb\u0010aJ\r\u0010c\u001a\u00028\u0000¢\u0006\u0004\bc\u00108J/\u0010d\u001a\u00028\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0#H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bd\u0010:J\u0015\u0010\u0001\u001a\u00020\u00062\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\u0001\u0010\\J\u0012\u0010e\u001a\u0004\u0018\u00018\u0000H\u0086\b¢\u0006\u0004\be\u00108J1\u0010f\u001a\u0004\u0018\u00018\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0#H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bf\u0010:J=\u0010h\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0006\b\u0001\u0010D\u0018\u00012\u0012\u0010g\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bh\u0010iJR\u0010j\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0006\b\u0001\u0010D\u0018\u00012'\u0010g\u001a#\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010FH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bj\u0010kJT\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\u0006\b\u0001\u0010D\u0018\u00012)\u0010g\u001a%\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010FH\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bl\u0010mJ?\u0010n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\u0006\b\u0001\u0010D\u0018\u00012\u0014\u0010g\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010#H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\bn\u0010oJ\u0018\u0010p\u001a\u00020\u00112\u0006\u0010\f\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\bp\u0010qJ\u0018\u0010r\u001a\u00020\u00112\u0006\u0010\f\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\br\u0010qJ\u0015\u0010s\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\bs\u0010\u000fJ\u001b\u0010t\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\bt\u0010\u001aJ\u001b\u0010u\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\bu\u0010\u001cJ\u001b\u0010v\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\u0004\bv\u0010\"J\u0015\u0010w\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\bw\u0010ZJ\u001d\u0010z\u001a\u00020\u00112\u0006\u0010x\u001a\u00020\u00062\u0006\u0010y\u001a\u00020\u0006¢\u0006\u0004\bz\u0010{J\u0017\u0010}\u001a\u00020\u00112\u0006\u0010|\u001a\u00020\u0006H\u0001¢\u0006\u0004\b}\u00105J$\u0010~\u001a\u00020\u00112\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0#H\u0086\b¢\u0006\u0004\b~\u0010TJ\u001b\u0010\u007f\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\u0004\b\u007f\u0010\"J#\u0010\u0080\u0001\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J+\u0010\u0085\u0001\u001a\u00020\u00112\u0019\u0010\u0084\u0001\u001a\u0014\u0012\u0004\u0012\u00028\u00000\u0082\u0001j\t\u0012\u0004\u0012\u00028\u0000`\u0083\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J2\u0010\u0088\u0001\u001a\u00020\u00062\u0013\u0010\u0087\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060#H\u0086\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0005\b\u0088\u0001\u0010^R'\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u000f\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u0012\u0005\b\u008b\u0001\u0010,R \u0010\u008d\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0017\u0010\u008c\u0001R(\u0010\u0007\u001a\u00020\u00062\u0007\u0010\u008e\u0001\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b\u0015\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0015\u0010\u0092\u0001\u001a\u00020\u00068Æ\u0002¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0091\u0001R\u0016\u0010\u0096\u0001\u001a\u00030\u0093\u00018Æ\u0002¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001¨\u0006\u0097\u0001"}, d2 = {"Landroidx/compose/runtime/collection/d;", "T", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "content", "", "size", "<init>", "([Ljava/lang/Object;I)V", "E", "()[Ljava/lang/Object;", "element", "", "add", "(Ljava/lang/Object;)Z", "index", "", "(ILjava/lang/Object;)V", "", "elements", "c", "(ILjava/util/List;)Z", "b", "(ILandroidx/compose/runtime/collection/d;)Z", "e", "(Ljava/util/List;)Z", "d", "(Landroidx/compose/runtime/collection/d;)Z", "f", "([Ljava/lang/Object;)Z", "", "addAll", "(ILjava/util/Collection;)Z", "(Ljava/util/Collection;)Z", "Lkotlin/Function1;", "predicate", "g", "(Lkotlin/jvm/functions/Function1;)Z", "k0", "", "i", "()Ljava/util/List;", "clear", "()V", "contains", "k", "containsAll", "j", "other", "l", "capacity", "m", "(I)V", "j0", "n", "()Ljava/lang/Object;", "o", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "o0", "()Ljava/lang/Void;", "", "message", "p0", "(Ljava/lang/String;)Ljava/lang/Void;", "q", "s", "R", "initial", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "acc", "operation", "t", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lkotlin/Function3;", "w", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "x", "y", "block", "z", "(Lkotlin/jvm/functions/Function1;)V", "A", "(Lkotlin/jvm/functions/Function2;)V", "B", "D", "get", "(I)Ljava/lang/Object;", "K", "(Ljava/lang/Object;)I", "M", "(Lkotlin/jvm/functions/Function1;)I", "N", "isEmpty", "()Z", "O", "Q", "S", "U", "V", "transform", "W", "(Lkotlin/jvm/functions/Function1;)[Ljava/lang/Object;", "X", "(Lkotlin/jvm/functions/Function2;)[Ljava/lang/Object;", "Y", "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/collection/d;", "Z", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/collection/d;", "c0", "(Ljava/lang/Object;)V", "a0", "remove", "f0", "e0", "removeAll", "g0", "start", "end", "i0", "(II)V", "newSize", "l0", "h0", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "m0", "(Ljava/util/Comparator;)V", "selector", "n0", "a", "[Ljava/lang/Object;", "F", "Ljava/util/List;", "list", "value", "I", "J", "()I", "lastIndex", "Lkotlin/ranges/IntRange;", "G", "()Lkotlin/ranges/IntRange;", "indices", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMutableVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 2 ArrayUtils.android.kt\nandroidx/compose/runtime/collection/ArrayUtils_androidKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1116:1\n289#1,4:1117\n289#1,4:1121\n289#1,4:1127\n289#1,4:1133\n289#1,4:1141\n289#1,4:1147\n44#1:1157\n472#1:1158\n48#1:1161\n472#1:1162\n44#1:1163\n472#1:1164\n516#1:1167\n332#1:1168\n472#1:1169\n516#1:1170\n472#1:1171\n516#1:1172\n44#1:1173\n472#1:1174\n516#1:1175\n44#1:1176\n472#1:1177\n472#1:1178\n472#1:1179\n44#1:1180\n472#1:1181\n44#1:1184\n44#1:1189\n44#1:1190\n472#1:1191\n27#2,2:1125\n27#2,2:1131\n27#2,2:1137\n27#2,2:1139\n27#2,2:1145\n27#2,2:1151\n27#2,2:1165\n27#2,2:1185\n27#2,2:1187\n1878#3,3:1153\n1869#3,2:1159\n1869#3,2:1182\n1#4:1156\n*S KotlinDebug\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n55#1:1117,4\n66#1:1121,4\n87#1:1127,4\n111#1:1133,4\n156#1:1141,4\n169#1:1147,4\n234#1:1157\n235#1:1158\n265#1:1161\n266#1:1162\n279#1:1163\n280#1:1164\n309#1:1167\n310#1:1168\n312#1:1169\n340#1:1170\n340#1:1171\n526#1:1172\n529#1:1173\n529#1:1174\n563#1:1175\n563#1:1176\n563#1:1177\n588#1:1178\n598#1:1179\n680#1:1180\n681#1:1181\n702#1:1184\n727#1:1189\n761#1:1190\n762#1:1191\n69#1:1125,2\n90#1:1131,2\n114#1:1137,2\n121#1:1139,2\n157#1:1145,2\n172#1:1151,2\n300#1:1165,2\n703#1:1185,2\n719#1:1187,2\n179#1:1153,3\n256#1:1159,2\n694#1:1182,2\n*E\n"})
public final class d<T> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f29586d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    @JvmField
    public T[] f29587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private List<T> f29588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f29589c;

    /* JADX INFO: compiled from: MutableVector.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010)\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010+\n\u0002\b\u0013\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001a\u0010\u0014J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\nJ\u001f\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u001dJ%\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\u001e\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010 \u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\"H\u0016¢\u0006\u0004\b#\u0010$J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\"2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010%J\u0017\u0010&\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0001H\u0016¢\u0006\u0004\b&\u0010\nJ\u001d\u0010'\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b'\u0010\u000eJ\u0017\u0010(\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b(\u0010\u0012J\u001d\u0010)\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b)\u0010\u000eJ \u0010*\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b*\u0010+J%\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000fH\u0016¢\u0006\u0004\b.\u0010/R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Landroidx/compose/runtime/collection/d$a;", "T", "", "Landroidx/compose/runtime/collection/d;", "vector", "<init>", "(Landroidx/compose/runtime/collection/d;)V", "element", "", "contains", "(Ljava/lang/Object;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "", "index", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "add", "", "(ILjava/lang/Object;)V", "addAll", "(ILjava/util/Collection;)Z", "clear", "()V", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "remove", "removeAll", "c", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "a", "Landroidx/compose/runtime/collection/d;", "b", "()I", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMutableVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector$MutableVectorList\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,1116:1\n472#2:1117\n516#2:1118\n*S KotlinDebug\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector$MutableVectorList\n*L\n852#1:1117\n857#1:1118\n*E\n"})
    private static final class a<T> implements List<T>, KMutableList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final d<T> f29590a;

        public a(@l d<T> dVar) {
            this.f29590a = dVar;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T t10) {
            this.f29590a.add(t10);
            return true;
        }

        @Override // java.util.List
        public boolean addAll(int i10, @l Collection<? extends T> collection) {
            return this.f29590a.addAll(i10, collection);
        }

        public int b() {
            return this.f29590a.J();
        }

        public T c(int i10) {
            f.d(this, i10);
            return this.f29590a.g0(i10);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            this.f29590a.clear();
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            return this.f29590a.contains(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@l Collection<?> collection) {
            return this.f29590a.containsAll(collection);
        }

        @Override // java.util.List
        public T get(int i10) {
            f.d(this, i10);
            return this.f29590a.f29587a[i10];
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            return this.f29590a.K(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f29590a.J() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @l
        public Iterator<T> iterator() {
            return new c(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return this.f29590a.T(obj);
        }

        @Override // java.util.List
        @l
        public ListIterator<T> listIterator() {
            return new c(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int i10) {
            return c(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@l Collection<?> collection) {
            return this.f29590a.removeAll(collection);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@l Collection<?> collection) {
            return this.f29590a.retainAll(collection);
        }

        @Override // java.util.List
        public T set(int i10, T t10) {
            f.d(this, i10);
            return this.f29590a.set(i10, t10);
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.f29590a.J();
        }

        @Override // java.util.List
        @l
        public List<T> subList(int i10, int i11) {
            f.e(this, i10, i11);
            return new b(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.a(this);
        }

        @Override // java.util.List
        public void add(int i10, T t10) {
            this.f29590a.add(i10, t10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(@l Collection<? extends T> collection) {
            return this.f29590a.addAll(collection);
        }

        @Override // java.util.List
        @l
        public ListIterator<T> listIterator(int i10) {
            return new c(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            return this.f29590a.remove(obj);
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) CollectionToArray.b(this, tArr);
        }
    }

    /* JADX INFO: compiled from: MutableVector.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\n\n\u0002\u0010)\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010+\n\u0002\b\u0014\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u0015J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\fJ\u001f\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001eJ%\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\u001f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b\u001f\u0010\u0010J\u000f\u0010!\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00010#H\u0016¢\u0006\u0004\b$\u0010%J\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00010#2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010&J\u0017\u0010'\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b'\u0010\fJ\u001d\u0010(\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b(\u0010\u0010J\u0017\u0010)\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010\u0013J\u001d\u0010*\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b*\u0010\u0010J \u0010+\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b+\u0010,J%\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u00100R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00104R\u0014\u00106\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00105¨\u00067"}, d2 = {"Landroidx/compose/runtime/collection/d$b;", "T", "", "list", "", "start", "end", "<init>", "(Ljava/util/List;II)V", "element", "", "contains", "(Ljava/lang/Object;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "index", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "add", "", "(ILjava/lang/Object;)V", "addAll", "(ILjava/util/Collection;)Z", "clear", "()V", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "remove", "removeAll", "c", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "a", "Ljava/util/List;", "b", "I", "()I", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMutableVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector$SubList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1116:1\n1869#2,2:1117\n1869#2,2:1119\n*S KotlinDebug\n*F\n+ 1 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector$SubList\n*L\n924#1:1117,2\n1008#1:1119,2\n*E\n"})
    private static final class b<T> implements List<T>, KMutableList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final List<T> f29591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f29592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f29593c;

        public b(@l List<T> list, int i10, int i11) {
            this.f29591a = list;
            this.f29592b = i10;
            this.f29593c = i11;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T t10) {
            List<T> list = this.f29591a;
            int i10 = this.f29593c;
            this.f29593c = i10 + 1;
            list.add(i10, t10);
            return true;
        }

        @Override // java.util.List
        public boolean addAll(int i10, @l Collection<? extends T> collection) {
            this.f29591a.addAll(i10 + this.f29592b, collection);
            int size = collection.size();
            this.f29593c += size;
            return size > 0;
        }

        public int b() {
            return this.f29593c - this.f29592b;
        }

        public T c(int i10) {
            f.d(this, i10);
            this.f29593c--;
            return this.f29591a.remove(i10 + this.f29592b);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            int i10 = this.f29593c - 1;
            int i11 = this.f29592b;
            if (i11 <= i10) {
                while (true) {
                    this.f29591a.remove(i10);
                    if (i10 == i11) {
                        break;
                    } else {
                        i10--;
                    }
                }
            }
            this.f29593c = this.f29592b;
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            int i10 = this.f29593c;
            for (int i11 = this.f29592b; i11 < i10; i11++) {
                if (Intrinsics.g(this.f29591a.get(i11), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@l Collection<?> collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public T get(int i10) {
            f.d(this, i10);
            return this.f29591a.get(i10 + this.f29592b);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int i10 = this.f29593c;
            for (int i11 = this.f29592b; i11 < i10; i11++) {
                if (Intrinsics.g(this.f29591a.get(i11), obj)) {
                    return i11 - this.f29592b;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f29593c == this.f29592b;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @l
        public Iterator<T> iterator() {
            return new c(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int i10 = this.f29593c - 1;
            int i11 = this.f29592b;
            if (i11 > i10) {
                return -1;
            }
            while (!Intrinsics.g(this.f29591a.get(i10), obj)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - this.f29592b;
        }

        @Override // java.util.List
        @l
        public ListIterator<T> listIterator() {
            return new c(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int i10) {
            return c(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(@l Collection<?> collection) {
            int i10 = this.f29593c;
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i10 != this.f29593c;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(@l Collection<?> collection) {
            int i10 = this.f29593c;
            int i11 = i10 - 1;
            int i12 = this.f29592b;
            if (i12 <= i11) {
                while (true) {
                    if (!collection.contains(this.f29591a.get(i11))) {
                        this.f29591a.remove(i11);
                        this.f29593c--;
                    }
                    if (i11 == i12) {
                        break;
                    }
                    i11--;
                }
            }
            return i10 != this.f29593c;
        }

        @Override // java.util.List
        public T set(int i10, T t10) {
            f.d(this, i10);
            return this.f29591a.set(i10 + this.f29592b, t10);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return b();
        }

        @Override // java.util.List
        @l
        public List<T> subList(int i10, int i11) {
            f.e(this, i10, i11);
            return new b(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.a(this);
        }

        @Override // java.util.List
        public void add(int i10, T t10) {
            this.f29591a.add(i10 + this.f29592b, t10);
            this.f29593c++;
        }

        @Override // java.util.List
        @l
        public ListIterator<T> listIterator(int i10) {
            return new c(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            int i10 = this.f29593c;
            for (int i11 = this.f29592b; i11 < i10; i11++) {
                if (Intrinsics.g(this.f29591a.get(i11), obj)) {
                    this.f29591a.remove(i11);
                    this.f29593c--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) CollectionToArray.b(this, tArr);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(@l Collection<? extends T> collection) {
            this.f29591a.addAll(this.f29593c, collection);
            int size = collection.size();
            this.f29593c += size;
            return size > 0;
        }
    }

    /* JADX INFO: compiled from: MutableVector.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/collection/d$c;", "T", "", "", "list", "", "index", "<init>", "(Ljava/util/List;I)V", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "remove", "()V", "hasPrevious", "nextIndex", "()I", "previous", "previousIndex", "element", "add", "(Ljava/lang/Object;)V", "set", "a", "Ljava/util/List;", "b", "I", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c<T> implements ListIterator<T>, KMutableListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final List<T> f29594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f29595b;

        public c(@l List<T> list, int i10) {
            this.f29594a = list;
            this.f29595b = i10;
        }

        @Override // java.util.ListIterator
        public void add(T t10) {
            this.f29594a.add(this.f29595b, t10);
            this.f29595b++;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f29595b < this.f29594a.size();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f29595b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            List<T> list = this.f29594a;
            int i10 = this.f29595b;
            this.f29595b = i10 + 1;
            return list.get(i10);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f29595b;
        }

        @Override // java.util.ListIterator
        public T previous() {
            int i10 = this.f29595b - 1;
            this.f29595b = i10;
            return this.f29594a.get(i10);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f29595b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            int i10 = this.f29595b - 1;
            this.f29595b = i10;
            this.f29594a.remove(i10);
        }

        @Override // java.util.ListIterator
        public void set(T t10) {
            this.f29594a.set(this.f29595b, t10);
        }
    }

    @PublishedApi
    public d(@l T[] tArr, int i10) {
        this.f29587a = tArr;
        this.f29589c = i10;
    }

    @PublishedApi
    public static /* synthetic */ void F() {
    }

    public final void A(@l Function2<? super Integer, ? super T, Unit> function2) {
        T[] tArr = this.f29587a;
        int i10 = this.f29589c;
        for (int i11 = 0; i11 < i10; i11++) {
            function2.invoke(Integer.valueOf(i11), tArr[i11]);
        }
    }

    public final void B(@l Function1<? super T, Unit> function1) {
        int i10 = this.f29589c - 1;
        T[] tArr = this.f29587a;
        if (i10 >= tArr.length) {
            return;
        }
        while (i10 >= 0) {
            function1.invoke(tArr[i10]);
            i10--;
        }
    }

    public final void D(@l Function2<? super Integer, ? super T, Unit> function2) {
        int i10 = this.f29589c - 1;
        T[] tArr = this.f29587a;
        if (i10 >= tArr.length) {
            return;
        }
        while (i10 >= 0) {
            function2.invoke(Integer.valueOf(i10), tArr[i10]);
            i10--;
        }
    }

    @l
    @PublishedApi
    public final T[] E() {
        return this.f29587a;
    }

    @l
    public final IntRange G() {
        return RangesKt.W1(0, this.f29589c);
    }

    public final int I() {
        return this.f29589c - 1;
    }

    public final int J() {
        return this.f29589c;
    }

    public final int K(T t10) {
        T[] tArr = this.f29587a;
        int i10 = this.f29589c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (Intrinsics.g(t10, tArr[i11])) {
                return i11;
            }
        }
        return -1;
    }

    public final int M(@l Function1<? super T, Boolean> function1) {
        T[] tArr = this.f29587a;
        int i10 = this.f29589c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (function1.invoke(tArr[i11]).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    public final int N(@l Function1<? super T, Boolean> function1) {
        int i10 = this.f29589c - 1;
        T[] tArr = this.f29587a;
        if (i10 >= tArr.length) {
            return -1;
        }
        while (i10 >= 0) {
            if (function1.invoke(tArr[i10]).booleanValue()) {
                return i10;
            }
            i10--;
        }
        return -1;
    }

    public final boolean O() {
        return this.f29589c != 0;
    }

    public final T Q() {
        int i10 = this.f29589c;
        if (i10 != 0) {
            return this.f29587a[i10 - 1];
        }
        p0("MutableVector is empty.");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    public final T S(@l Function1<? super T, Boolean> function1) {
        T[] tArr = this.f29587a;
        for (int i10 = this.f29589c - 1; i10 >= 0; i10--) {
            ?? r22 = (Object) tArr[i10];
            if (function1.invoke(r22).booleanValue()) {
                return r22;
            }
        }
        p0("MutableVector contains no element matching the predicate.");
        throw null;
    }

    public final int T(T t10) {
        T[] tArr = this.f29587a;
        for (int i10 = this.f29589c - 1; i10 >= 0; i10--) {
            if (Intrinsics.g(t10, tArr[i10])) {
                return i10;
            }
        }
        return -1;
    }

    @m
    public final T U() {
        int i10 = this.f29589c;
        if (i10 == 0) {
            return null;
        }
        return this.f29587a[i10 - 1];
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    @m
    public final T V(@l Function1<? super T, Boolean> function1) {
        T[] tArr = this.f29587a;
        for (int i10 = this.f29589c - 1; i10 >= 0; i10--) {
            ?? r22 = (Object) tArr[i10];
            if (function1.invoke(r22).booleanValue()) {
                return r22;
            }
        }
        return null;
    }

    public final <R> R[] W(Function1<? super T, ? extends R> function1) {
        Intrinsics.P();
        throw null;
    }

    public final <R> R[] X(Function2<? super Integer, ? super T, ? extends R> function2) {
        Intrinsics.P();
        throw null;
    }

    public final <R> d<R> Y(Function2<? super Integer, ? super T, ? extends R> function2) {
        Intrinsics.P();
        throw null;
    }

    public final <R> d<R> Z(Function1<? super T, ? extends R> function1) {
        Intrinsics.P();
        throw null;
    }

    public final void a0(T t10) {
        remove(t10);
    }

    public final boolean add(T t10) {
        int i10 = this.f29589c + 1;
        if (this.f29587a.length < i10) {
            j0(i10);
        }
        T[] tArr = this.f29587a;
        int i11 = this.f29589c;
        tArr[i11] = t10;
        this.f29589c = i11 + 1;
        return true;
    }

    public final boolean addAll(int i10, @l Collection<? extends T> collection) {
        int i11 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i12 = this.f29589c + size;
        if (this.f29587a.length < i12) {
            j0(i12);
        }
        T[] tArr = this.f29587a;
        int i13 = this.f29589c;
        if (i10 != i13) {
            System.arraycopy(tArr, i10, tArr, i10 + size, i13 - i10);
        }
        for (T t10 : collection) {
            int i14 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.b0();
                throw null;
            }
            tArr[i11 + i10] = t10;
            i11 = i14;
        }
        this.f29589c += size;
        return true;
    }

    public final boolean b(int i10, @l d<T> dVar) {
        int i11 = dVar.f29589c;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f29589c + i11;
        if (this.f29587a.length < i12) {
            j0(i12);
        }
        T[] tArr = this.f29587a;
        int i13 = this.f29589c;
        if (i10 != i13) {
            System.arraycopy(tArr, i10, tArr, i10 + i11, i13 - i10);
        }
        System.arraycopy(dVar.f29587a, 0, tArr, i10, i11);
        this.f29589c += i11;
        return true;
    }

    public final boolean c(int i10, @l List<? extends T> list) {
        if (list.isEmpty()) {
            return false;
        }
        int size = list.size();
        int i11 = this.f29589c + size;
        if (this.f29587a.length < i11) {
            j0(i11);
        }
        T[] tArr = this.f29587a;
        int i12 = this.f29589c;
        if (i10 != i12) {
            System.arraycopy(tArr, i10, tArr, i10 + size, i12 - i10);
        }
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            tArr[i10 + i13] = list.get(i13);
        }
        this.f29589c += size;
        return true;
    }

    public final void c0(T t10) {
        add(t10);
    }

    public final void clear() {
        T[] tArr = this.f29587a;
        int i10 = this.f29589c;
        for (int i11 = 0; i11 < i10; i11++) {
            tArr[i11] = null;
        }
        this.f29589c = 0;
    }

    public final boolean contains(T t10) {
        int i10 = this.f29589c - 1;
        if (i10 >= 0) {
            for (int i11 = 0; !Intrinsics.g(this.f29587a[i11], t10); i11++) {
                if (i11 != i10) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean containsAll(@l Collection<? extends T> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean d(@l d<T> dVar) {
        return b(this.f29589c, dVar);
    }

    public final boolean e(@l List<? extends T> list) {
        return c(this.f29589c, list);
    }

    public final boolean e0(@l d<T> dVar) {
        int i10 = this.f29589c;
        int i11 = dVar.f29589c - 1;
        if (i11 >= 0) {
            int i12 = 0;
            while (true) {
                remove(dVar.f29587a[i12]);
                if (i12 == i11) {
                    break;
                }
                i12++;
            }
        }
        return i10 != this.f29589c;
    }

    public final boolean f(@l T[] tArr) {
        int length = tArr.length;
        if (length == 0) {
            return false;
        }
        int i10 = this.f29589c + length;
        if (this.f29587a.length < i10) {
            j0(i10);
        }
        System.arraycopy(tArr, 0, this.f29587a, this.f29589c, length);
        this.f29589c += length;
        return true;
    }

    public final boolean f0(@l List<? extends T> list) {
        int i10 = this.f29589c;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            remove(list.get(i11));
        }
        return i10 != this.f29589c;
    }

    public final boolean g(@l Function1<? super T, Boolean> function1) {
        T[] tArr = this.f29587a;
        int i10 = this.f29589c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (function1.invoke(tArr[i11]).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final T g0(int i10) {
        T[] tArr = this.f29587a;
        T t10 = tArr[i10];
        int i11 = this.f29589c;
        if (i10 != i11 - 1) {
            int i12 = i10 + 1;
            System.arraycopy(tArr, i12, tArr, i10, i11 - i12);
        }
        int i13 = this.f29589c - 1;
        this.f29589c = i13;
        tArr[i13] = null;
        return t10;
    }

    public final T get(int i10) {
        return this.f29587a[i10];
    }

    public final void h0(@l Function1<? super T, Boolean> function1) {
        int i10 = this.f29589c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (function1.invoke(this.f29587a[i12]).booleanValue()) {
                i11++;
            } else if (i11 > 0) {
                T[] tArr = this.f29587a;
                tArr[i12 - i11] = tArr[i12];
            }
        }
        int i13 = i10 - i11;
        ArraysKt.M1(this.f29587a, null, i13, i10);
        this.f29589c = i13;
    }

    @l
    public final List<T> i() {
        List<T> list = this.f29588b;
        if (list != null) {
            return list;
        }
        a aVar = new a(this);
        this.f29588b = aVar;
        return aVar;
    }

    public final void i0(int i10, int i11) {
        if (i11 > i10) {
            int i12 = this.f29589c;
            if (i11 < i12) {
                T[] tArr = this.f29587a;
                System.arraycopy(tArr, i11, tArr, i10, i12 - i11);
            }
            int i13 = this.f29589c;
            int i14 = i13 - (i11 - i10);
            int i15 = i13 - 1;
            if (i14 <= i15) {
                int i16 = i14;
                while (true) {
                    this.f29587a[i16] = null;
                    if (i16 == i15) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.f29589c = i14;
        }
    }

    public final boolean isEmpty() {
        return this.f29589c == 0;
    }

    public final boolean j(@l d<T> dVar) {
        IntRange intRangeW1 = RangesKt.W1(0, dVar.f29589c);
        int iJ = intRangeW1.j();
        int iL = intRangeW1.l();
        if (iJ > iL) {
            return true;
        }
        while (contains(dVar.f29587a[iJ])) {
            if (iJ == iL) {
                return true;
            }
            iJ++;
        }
        return false;
    }

    @PublishedApi
    public final void j0(int i10) {
        T[] tArr = this.f29587a;
        int length = tArr.length;
        T[] tArr2 = (T[]) new Object[Math.max(i10, length * 2)];
        System.arraycopy(tArr, 0, tArr2, 0, length);
        this.f29587a = tArr2;
    }

    public final boolean k(@l List<? extends T> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!contains(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public final boolean k0(@l Function1<? super T, Boolean> function1) {
        T[] tArr = this.f29587a;
        for (int i10 = this.f29589c - 1; i10 >= 0; i10--) {
            if (function1.invoke(tArr[i10]).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean l(@l d<T> dVar) {
        int i10 = dVar.f29589c;
        int i11 = this.f29589c;
        if (i10 != i11) {
            return false;
        }
        int i12 = i11 - 1;
        if (i12 >= 0) {
            for (int i13 = 0; Intrinsics.g(dVar.f29587a[i13], this.f29587a[i13]); i13++) {
                if (i13 != i12) {
                }
            }
            return false;
        }
        return true;
    }

    @PublishedApi
    public final void l0(int i10) {
        this.f29589c = i10;
    }

    public final void m(int i10) {
        if (this.f29587a.length < i10) {
            j0(i10);
        }
    }

    public final void m0(@l Comparator<T> comparator) {
        ArraysKt.i4(this.f29587a, comparator, 0, this.f29589c);
    }

    public final T n() {
        if (this.f29589c != 0) {
            return this.f29587a[0];
        }
        p0("MutableVector is empty.");
        throw null;
    }

    public final int n0(@l Function1<? super T, Integer> function1) {
        T[] tArr = this.f29587a;
        int iIntValue = 0;
        for (int i10 = 0; i10 < this.f29589c; i10++) {
            iIntValue += function1.invoke(tArr[i10]).intValue();
        }
        return iIntValue;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object] */
    public final T o(@l Function1<? super T, Boolean> function1) {
        T[] tArr = this.f29587a;
        int i10 = this.f29589c;
        for (int i11 = 0; i11 < i10; i11++) {
            ?? r32 = (Object) tArr[i11];
            if (function1.invoke(r32).booleanValue()) {
                return r32;
            }
        }
        p0("MutableVector contains no element matching the predicate.");
        throw null;
    }

    @l
    @PublishedApi
    public final Void o0() {
        p0("MutableVector is empty.");
        throw null;
    }

    @l
    @PublishedApi
    public final Void p0(@l String str) {
        throw new NoSuchElementException(str);
    }

    @m
    public final T q() {
        if (this.f29589c == 0) {
            return null;
        }
        return this.f29587a[0];
    }

    public final boolean remove(T t10) {
        int iK = K(t10);
        if (iK < 0) {
            return false;
        }
        g0(iK);
        return true;
    }

    public final boolean removeAll(@l Collection<? extends T> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int i10 = this.f29589c;
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i10 != this.f29589c;
    }

    public final boolean retainAll(@l Collection<? extends T> collection) {
        int i10 = this.f29589c;
        for (int i11 = i10 - 1; -1 < i11; i11--) {
            if (!collection.contains(this.f29587a[i11])) {
                g0(i11);
            }
        }
        return i10 != this.f29589c;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object] */
    @m
    public final T s(@l Function1<? super T, Boolean> function1) {
        T[] tArr = this.f29587a;
        int i10 = this.f29589c;
        for (int i11 = 0; i11 < i10; i11++) {
            ?? r32 = (Object) tArr[i11];
            if (function1.invoke(r32).booleanValue()) {
                return r32;
            }
        }
        return null;
    }

    public final T set(int i10, T t10) {
        T[] tArr = this.f29587a;
        T t11 = tArr[i10];
        tArr[i10] = t10;
        return t11;
    }

    public final <R> R t(R r10, @l Function2<? super R, ? super T, ? extends R> function2) {
        T[] tArr = this.f29587a;
        int i10 = this.f29589c;
        for (int i11 = 0; i11 < i10; i11++) {
            r10 = function2.invoke(r10, tArr[i11]);
        }
        return r10;
    }

    public final <R> R w(R r10, @l Function3<? super Integer, ? super R, ? super T, ? extends R> function3) {
        T[] tArr = this.f29587a;
        int i10 = this.f29589c;
        for (int i11 = 0; i11 < i10; i11++) {
            r10 = function3.r(Integer.valueOf(i11), r10, tArr[i11]);
        }
        return r10;
    }

    public final <R> R x(R r10, @l Function2<? super T, ? super R, ? extends R> function2) {
        int i10 = this.f29589c - 1;
        T[] tArr = this.f29587a;
        if (i10 >= tArr.length) {
            return r10;
        }
        while (i10 >= 0) {
            r10 = function2.invoke(tArr[i10], r10);
            i10--;
        }
        return r10;
    }

    public final <R> R y(R r10, @l Function3<? super Integer, ? super T, ? super R, ? extends R> function3) {
        int i10 = this.f29589c - 1;
        T[] tArr = this.f29587a;
        if (i10 >= tArr.length) {
            return r10;
        }
        while (i10 >= 0) {
            r10 = function3.r(Integer.valueOf(i10), tArr[i10], r10);
            i10--;
        }
        return r10;
    }

    public final void z(@l Function1<? super T, Unit> function1) {
        T[] tArr = this.f29587a;
        int i10 = this.f29589c;
        for (int i11 = 0; i11 < i10; i11++) {
            function1.invoke(tArr[i11]);
        }
    }

    public final void add(int i10, T t10) {
        int i11 = this.f29589c + 1;
        if (this.f29587a.length < i11) {
            j0(i11);
        }
        T[] tArr = this.f29587a;
        int i12 = this.f29589c;
        if (i10 != i12) {
            System.arraycopy(tArr, i10, tArr, i10 + 1, i12 - i10);
        }
        tArr[i10] = t10;
        this.f29589c++;
    }

    public final boolean addAll(@l Collection<? extends T> collection) {
        return addAll(this.f29589c, collection);
    }
}