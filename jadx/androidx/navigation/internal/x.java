package androidx.navigation.internal;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.c1;
import androidx.annotation.l0;
import androidx.camera.camera2.internal.o3;
import androidx.camera.camera2.internal.y4;
import androidx.lifecycle.d0;
import androidx.lifecycle.n0;
import androidx.lifecycle.n2;
import androidx.lifecycle.o0;
import androidx.lifecycle.o2;
import androidx.navigation.a2;
import androidx.navigation.c3;
import androidx.navigation.d3;
import androidx.navigation.e1;
import androidx.navigation.g2;
import androidx.navigation.h4;
import androidx.navigation.i3;
import androidx.navigation.p0;
import androidx.navigation.r0;
import androidx.navigation.t3;
import androidx.navigation.u3;
import androidx.navigation.y0;
import androidx.navigation.y1;
import androidx.navigation.y2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.TakeWhileSequence;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.flow.z0;
import kotlinx.serialization.k0;

/* JADX INFO: compiled from: NavControllerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 Ù\u00022\u00020\u0001:\u0002É\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJA\u0010 \u001a\u00020\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b \u0010!J%\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0002¢\u0006\u0004\b%\u0010&J?\u0010*\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u000e\u0010'\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\u0006\u0010(\u001a\u00020\u001e2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u001eH\u0000¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u0004\u0018\u00010\u001e2\u0006\u0010,\u001a\u00020\u001eH\u0000¢\u0006\u0004\b0\u00101Jf\u00108\u001a\u00020\u00052\u000e\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t022\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152#\b\u0002\u00107\u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u000504H\u0000¢\u0006\u0004\b8\u00109JT\u0010<\u001a\u00020\u00052\u000e\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t022\u0006\u0010:\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020\u000e2#\b\u0002\u00107\u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(:\u0012\u0004\u0012\u00020\u000504H\u0000¢\u0006\u0004\b<\u0010=J#\u0010@\u001a\u00020\u00052\n\u0010?\u001a\u00060>R\u00020\u00022\u0006\u0010(\u001a\u00020\u001eH\u0000¢\u0006\u0004\b@\u0010AJ'\u0010D\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020\t2\u000e\u0010C\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0004\bD\u0010EJ9\u0010G\u001a\u00020\u00052\n\u0010?\u001a\u00060>R\u00020\u00022\u0006\u0010:\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020\u000e2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\bG\u0010HJ1\u0010J\u001a\u00020\u00052\n\u0010?\u001a\u00060>R\u00020\u00022\u0006\u0010I\u001a\u00020\u001e2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u00052\u0006\u0010I\u001a\u00020\u001eH\u0000¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00052\u0006\u0010O\u001a\u00020NH\u0000¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u00052\u0006\u0010O\u001a\u00020NH\u0000¢\u0006\u0004\bR\u0010QJ\u000f\u0010S\u001a\u00020\u000eH\u0000¢\u0006\u0004\bS\u0010TJ\u001f\u0010W\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u00112\u0006\u0010V\u001a\u00020\u000eH\u0000¢\u0006\u0004\bW\u0010XJ'\u0010Y\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u00112\u0006\u0010V\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000eH\u0000¢\u0006\u0004\bY\u0010ZJ'\u0010[\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010V\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000eH\u0000¢\u0006\u0004\b[\u0010\\J7\u0010_\u001a\u00020\u000e\"\b\b\u0000\u0010]*\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000^2\u0006\u0010V\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000eH\u0000¢\u0006\u0004\b_\u0010`J1\u0010a\u001a\u00020\u000e\"\b\b\u0000\u0010]*\u00020\u00012\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010V\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000eH\u0000¢\u0006\u0004\ba\u0010bJ)\u0010c\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u00112\u0006\u0010V\u001a\u00020\u000e2\b\b\u0002\u0010;\u001a\u00020\u000eH\u0000¢\u0006\u0004\bc\u0010ZJ3\u0010d\u001a\u00020\u000e\"\b\b\u0000\u0010]*\u00020\u00012\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010V\u001a\u00020\u000e2\b\b\u0002\u0010;\u001a\u00020\u000eH\u0000¢\u0006\u0004\bd\u0010bJ'\u0010e\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010V\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000eH\u0000¢\u0006\u0004\be\u0010\\J9\u0010h\u001a\u00020\u000e2\u0010\u0010f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003020\u001d2\u0006\u0010g\u001a\u00020\t2\u0006\u0010V\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000eH\u0000¢\u0006\u0004\bh\u0010iJ%\u0010k\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u001e2\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\bk\u0010lJ1\u0010n\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u001e2\b\b\u0002\u0010;\u001a\u00020\u000e2\u000e\b\u0002\u0010m\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0000¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\bp\u0010\u001cJ\u0017\u0010q\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u0011H\u0000¢\u0006\u0004\bq\u0010rJ'\u0010s\u001a\u00020\u000e\"\b\b\u0000\u0010]*\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000^H\u0000¢\u0006\u0004\bs\u0010tJ!\u0010u\u001a\u00020\u000e\"\b\b\u0000\u0010]*\u00020\u00012\u0006\u0010\u001a\u001a\u00028\u0000H\u0000¢\u0006\u0004\bu\u0010vJ\u0017\u0010w\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u0011H\u0000¢\u0006\u0004\bw\u0010rJ\u0017\u0010x\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\bx\u0010\u001cJ\u000f\u0010y\u001a\u00020\u000eH\u0000¢\u0006\u0004\by\u0010TJ\u000f\u0010z\u001a\u00020\u0005H\u0000¢\u0006\u0004\bz\u0010{J\u0015\u0010|\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0000¢\u0006\u0004\b|\u0010}J+\u0010\u0081\u0001\u001a\u00020\u00052\u0006\u0010\u007f\u001a\u00020~2\u000f\u0010\u0080\u0001\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J#\u0010\u0083\u0001\u001a\u00020\u00052\u000f\u0010\u0080\u0001\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001e\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00192\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0000¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J)\u0010\u008a\u0001\u001a\u0004\u0018\u00010\t2\u0006\u0010U\u001a\u00020\u00112\u000b\b\u0002\u0010\u0089\u0001\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J:\u0010\u008d\u0001\u001a\u0004\u0018\u00010\t2\u0006\u0010B\u001a\u00020\t2\u0006\u0010U\u001a\u00020\u00112\u0007\u0010\u008c\u0001\u001a\u00020\u000e2\u000b\b\u0002\u0010\u0089\u0001\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001c\u0010\u008f\u0001\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0012\u0010\u0091\u0001\u001a\u00020~H\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J$\u0010\u0093\u0001\u001a\u00020\u0019\"\b\b\u0000\u0010]*\u00020\u00012\u0006\u0010\u001a\u001a\u00028\u0000H\u0000¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J!\u0010\u0097\u0001\u001a\u00020\u00052\r\u0010\u0086\u0001\u001a\b0\u0095\u0001j\u0003`\u0096\u0001H\u0000¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J+\u0010\u0099\u0001\u001a\u00020\u00052\r\u0010\u0086\u0001\u001a\b0\u0095\u0001j\u0003`\u0096\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J5\u0010\u009b\u0001\u001a\u00020\u00052\r\u0010\u0086\u0001\u001a\b0\u0095\u0001j\u0003`\u0096\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001c\u0010\u009f\u0001\u001a\u00020\u00052\b\u0010\u009e\u0001\u001a\u00030\u009d\u0001H\u0000¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J&\u0010¡\u0001\u001a\u00020\u00052\b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0006\b¡\u0001\u0010¢\u0001J0\u0010£\u0001\u001a\u00020\u00052\b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0006\b£\u0001\u0010¤\u0001J>\u0010¥\u0001\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0006\b¥\u0001\u0010¦\u0001J6\u0010ª\u0001\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u001a\u0010©\u0001\u001a\u0015\u0012\u0005\u0012\u00030§\u0001\u0012\u0004\u0012\u00020\u000504¢\u0006\u0003\b¨\u0001H\u0000¢\u0006\u0006\bª\u0001\u0010«\u0001J0\u0010¬\u0001\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J@\u0010®\u0001\u001a\u00020\u0005\"\b\b\u0000\u0010]*\u00020\u00012\u0006\u0010\u001a\u001a\u00028\u00002\u001a\u0010©\u0001\u001a\u0015\u0012\u0005\u0012\u00030§\u0001\u0012\u0004\u0012\u00020\u000504¢\u0006\u0003\b¨\u0001H\u0000¢\u0006\u0006\b®\u0001\u0010¯\u0001J:\u0010°\u0001\u001a\u00020\u0005\"\b\b\u0000\u0010]*\u00020\u00012\u0006\u0010\u001a\u001a\u00028\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001a\u0010²\u0001\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0006\b²\u0001\u0010³\u0001J#\u0010µ\u0001\u001a\u00020\u00052\u000f\u0010´\u0001\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0006\bµ\u0001\u0010\u0084\u0001J\u001c\u0010¸\u0001\u001a\u00020\u00052\b\u0010·\u0001\u001a\u00030¶\u0001H\u0001¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u001c\u0010¼\u0001\u001a\u00020\u00052\b\u0010»\u0001\u001a\u00030º\u0001H\u0000¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u001c\u0010À\u0001\u001a\u00030¿\u00012\u0007\u0010¾\u0001\u001a\u00020\u0011H\u0000¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u001a\u0010Â\u0001\u001a\u00020\u001e2\u0006\u0010U\u001a\u00020\u0011H\u0000¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u001a\u0010Ä\u0001\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J*\u0010Æ\u0001\u001a\u00020\u001e\"\b\b\u0000\u0010]*\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000^H\u0000¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\"\u0010]\u001a\u00020\u001e\"\b\b\u0000\u0010]*\u00020\u00012\u0006\u0010\u001a\u001a\u00028\u0000H\u0000¢\u0006\u0005\b]\u0010È\u0001R\u001b\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001R.\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R+\u0010Ø\u0001\u001a\u0004\u0018\u00010~8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÓ\u0001\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010\u0092\u0001\"\u0006\bÖ\u0001\u0010×\u0001R1\u0010Ý\u0001\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010³\u0001\"\u0006\bÜ\u0001\u0010\u0084\u0001R6\u0010å\u0001\u001a\u000f\u0012\b\u0012\u00060\u000bj\u0002`\f\u0018\u00010Þ\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001\"\u0006\bã\u0001\u0010ä\u0001R%\u0010ê\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\"8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001R,\u0010ð\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0ë\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bì\u0001\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001R,\u0010ö\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0ñ\u00018AX\u0080\u0004¢\u0006\u0010\n\u0006\bò\u0001\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001R,\u0010ù\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0ë\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b÷\u0001\u0010í\u0001\u001a\u0006\bø\u0001\u0010ï\u0001R,\u0010ü\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0ñ\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bú\u0001\u0010ó\u0001\u001a\u0006\bû\u0001\u0010õ\u0001R,\u0010\u0082\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0ý\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bþ\u0001\u0010ÿ\u0001\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002R-\u0010\u0086\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0005\u0012\u00030\u0083\u00020ý\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0084\u0002\u0010ÿ\u0001\u001a\u0006\b\u0085\u0002\u0010\u0081\u0002R.\u0010\u0089\u0002\u001a\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00190ý\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0087\u0002\u0010ÿ\u0001\u001a\u0006\b\u0088\u0002\u0010\u0081\u0002R2\u0010\u008c\u0002\u001a\u0015\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0ý\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008a\u0002\u0010ÿ\u0001\u001a\u0006\b\u008b\u0002\u0010\u0081\u0002R0\u0010\u0092\u0002\u001a\u0005\u0018\u00010¶\u00012\n\u0010\u008d\u0002\u001a\u0005\u0018\u00010¶\u00018\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\b\u008e\u0002\u0010\u008f\u0002\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002R+\u0010\u0099\u0002\u001a\u0005\u0018\u00010\u0093\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b*\u0010\u0094\u0002\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002\"\u0006\b\u0097\u0002\u0010\u0098\u0002R%\u0010\u009e\u0002\u001a\t\u0012\u0004\u0012\u00020N0\u009a\u00028\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b\u009b\u0002\u0010\u009c\u0002\u001a\u0005\b\u009d\u0002\u0010}R)\u0010¥\u0002\u001a\u00030\u009f\u00028@@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bP\u0010 \u0002\u001a\u0006\b¡\u0002\u0010¢\u0002\"\u0006\b£\u0002\u0010¤\u0002R\u001f\u0010ª\u0002\u001a\u00030¦\u00028\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bq\u0010§\u0002\u001a\u0006\b¨\u0002\u0010©\u0002R)\u0010±\u0002\u001a\u00030«\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bu\u0010¬\u0002\u001a\u0006\b\u00ad\u0002\u0010®\u0002\"\u0006\b¯\u0002\u0010°\u0002R7\u0010³\u0002\u001a\u001b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t02\u0012\b\u0012\u00060>R\u00020\u00020ý\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bp\u0010ÿ\u0001\u001a\u0006\b²\u0002\u0010\u0081\u0002RE\u0010¹\u0002\u001a\u001f\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u0005\u0018\u0001048\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bs\u0010´\u0002\u001a\u0006\bµ\u0002\u0010¶\u0002\"\u0006\b·\u0002\u0010¸\u0002RF\u0010½\u0002\u001a\u001f\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(:\u0012\u0004\u0012\u00020\u0005\u0018\u0001048\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bº\u0002\u0010´\u0002\u001a\u0006\b»\u0002\u0010¶\u0002\"\u0006\b¼\u0002\u0010¸\u0002R+\u0010¿\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e0ý\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bw\u0010ÿ\u0001\u001a\u0006\b¾\u0002\u0010\u0081\u0002R\u0018\u0010Á\u0002\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bx\u0010À\u0002R\u001d\u0010Â\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0\u009a\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bD\u0010\u009c\u0002R%\u0010Ç\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0Ã\u00028\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\by\u0010Ä\u0002\u001a\u0006\bÅ\u0002\u0010Æ\u0002R\u0015\u0010Ë\u0002\u001a\u00030È\u00028F¢\u0006\b\u001a\u0006\bÉ\u0002\u0010Ê\u0002R(\u0010\u007f\u001a\u00020~2\u0006\u0010\u007f\u001a\u00020~8A@AX\u0080\u000e¢\u0006\u0010\u001a\u0006\bÌ\u0002\u0010\u0092\u0001\"\u0006\bÍ\u0002\u0010×\u0001R,\u0010Î\u0002\u001a\u00030«\u00022\b\u0010Î\u0002\u001a\u00030«\u00028@@AX\u0080\u000e¢\u0006\u0010\u001a\u0006\bÏ\u0002\u0010®\u0002\"\u0006\bÐ\u0002\u0010°\u0002R\u0019\u0010Ó\u0002\u001a\u0004\u0018\u00010\t8@X\u0080\u0004¢\u0006\b\u001a\u0006\bÑ\u0002\u0010Ò\u0002R\u0019\u0010Ö\u0002\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\b\u001a\u0006\bÔ\u0002\u0010Õ\u0002R\u0019\u0010Ø\u0002\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\b\u001a\u0006\b×\u0002\u0010Õ\u0002¨\u0006Ú\u0002"}, d2 = {"Landroidx/navigation/internal/x;", "", "Landroidx/navigation/y0;", "navController", "Lkotlin/Function0;", "", "updateOnBackPressedCallbackEnabledCallback", "<init>", "(Landroidx/navigation/y0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/navigation/a2;", "node", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "", "C0", "(Landroidx/navigation/a2;Landroid/os/Bundle;)Z", "", "id", "Landroidx/navigation/y2;", "navOptions", "Landroidx/navigation/t3$a;", "navigatorExtras", "x1", "(ILandroid/os/Bundle;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)Z", "", "route", "y1", "(Ljava/lang/String;)Z", "", "Landroidx/navigation/p0;", "entries", "H", "(Ljava/util/List;Landroid/os/Bundle;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)Z", "Lkotlin/collections/ArrayDeque;", "Landroidx/navigation/r0;", "backStackState", "B0", "(Lkotlin/collections/ArrayDeque;)Ljava/util/List;", "finalArgs", "backStackEntry", "restoredEntries", "p", "(Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/navigation/p0;Ljava/util/List;)V", "child", "parent", "F0", "(Landroidx/navigation/p0;Landroidx/navigation/p0;)V", "Q1", "(Landroidx/navigation/p0;)Landroidx/navigation/p0;", "Landroidx/navigation/t3;", "navigator", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "handler", "W0", "(Landroidx/navigation/t3;Ljava/util/List;Landroidx/navigation/y2;Landroidx/navigation/t3$a;Lkotlin/jvm/functions/Function1;)V", "popUpTo", "saveState", "j1", "(Landroidx/navigation/t3;Landroidx/navigation/p0;ZLkotlin/jvm/functions/Function1;)V", "Landroidx/navigation/y0$b;", "state", "u1", "(Landroidx/navigation/y0$b;Landroidx/navigation/p0;)V", "destination", "arguments", "z", "(Landroidx/navigation/a2;Landroid/os/Bundle;)Landroidx/navigation/p0;", "superCallback", "a1", "(Landroidx/navigation/y0$b;Landroidx/navigation/p0;ZLkotlin/jvm/functions/Function0;)V", "entry", "G0", "(Landroidx/navigation/y0$b;Landroidx/navigation/p0;Lkotlin/jvm/functions/Function0;)V", "t1", "(Landroidx/navigation/p0;)V", "Landroidx/navigation/y0$c;", "listener", "r", "(Landroidx/navigation/y0$c;)V", "v1", "b1", "()Z", "destinationId", "inclusive", "c1", "(IZ)Z", "d1", "(IZZ)Z", "f1", "(Ljava/lang/String;ZZ)Z", "T", "Lkotlin/reflect/KClass;", "g1", "(Lkotlin/reflect/KClass;ZZ)Z", "e1", "(Ljava/lang/Object;ZZ)Z", "k1", "l1", "m1", "popOperations", "foundDestination", "G", "(Ljava/util/List;Landroidx/navigation/a2;ZZ)Z", "onComplete", "h1", "(Landroidx/navigation/p0;Lkotlin/jvm/functions/Function0;)V", "savedState", "q1", "(Landroidx/navigation/p0;ZLkotlin/collections/ArrayDeque;)V", "u", "s", "(I)Z", "v", "(Lkotlin/reflect/KClass;)Z", "t", "(Ljava/lang/Object;)Z", "x", "y", "A", "R1", "()V", "s1", "()Ljava/util/List;", "Landroidx/navigation/g2;", "graph", "startDestinationArgs", "F1", "(Landroidx/navigation/g2;Landroid/os/Bundle;)V", "Y0", "(Landroid/os/Bundle;)V", "", "deepLink", "O", "([I)Ljava/lang/String;", "matchingDest", "J", "(ILandroidx/navigation/a2;)Landroidx/navigation/a2;", "searchChildren", "M", "(Landroidx/navigation/a2;IZLandroidx/navigation/a2;)Landroidx/navigation/a2;", "K", "(Ljava/lang/String;)Landroidx/navigation/a2;", "r0", "()Landroidx/navigation/g2;", "P", "(Ljava/lang/Object;)Ljava/lang/String;", "Landroid/net/Uri;", "Landroidx/navigation/NavUri;", "I0", "(Landroid/net/Uri;)V", "J0", "(Landroid/net/Uri;Landroidx/navigation/y2;)V", "K0", "(Landroid/net/Uri;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "Landroidx/navigation/y1;", "request", "L0", "(Landroidx/navigation/y1;)V", "M0", "(Landroidx/navigation/y1;Landroidx/navigation/y2;)V", "N0", "(Landroidx/navigation/y1;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "O0", "(Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "Landroidx/navigation/c3;", "Lkotlin/ExtensionFunctionType;", "builder", "S0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "R0", "(Ljava/lang/String;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "Q0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "P0", "(Ljava/lang/Object;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "B1", "()Landroid/os/Bundle;", "navState", "w1", "Landroidx/lifecycle/o0;", "owner", "H1", "(Landroidx/lifecycle/o0;)V", "Landroidx/lifecycle/n2;", "viewModelStore", "N1", "(Landroidx/lifecycle/n2;)V", "navGraphId", "Landroidx/lifecycle/o2;", "u0", "(I)Landroidx/lifecycle/o2;", "S", "(I)Landroidx/navigation/p0;", "U", "(Ljava/lang/String;)Landroidx/navigation/p0;", "V", "(Lkotlin/reflect/KClass;)Landroidx/navigation/p0;", "(Ljava/lang/Object;)Landroidx/navigation/p0;", "a", "Landroidx/navigation/y0;", "j0", "()Landroidx/navigation/y0;", "b", "Lkotlin/jvm/functions/Function0;", "s0", "()Lkotlin/jvm/functions/Function0;", "L1", "(Lkotlin/jvm/functions/Function0;)V", "c", "Landroidx/navigation/g2;", "y0", "O1", "(Landroidx/navigation/g2;)V", "_graph", "d", "Landroid/os/Bundle;", "m0", "J1", "navigatorStateToRestore", "", "e", "[Landroid/os/Bundle;", "Y", "()[Landroid/os/Bundle;", "D1", "([Landroid/os/Bundle;)V", "backStackToRestore", "f", "Lkotlin/collections/ArrayDeque;", "R", "()Lkotlin/collections/ArrayDeque;", "backQueue", "Lkotlinx/coroutines/flow/i0;", "g", "Lkotlinx/coroutines/flow/i0;", "w0", "()Lkotlinx/coroutines/flow/i0;", "_currentBackStack", "Lkotlinx/coroutines/flow/x0;", "h", "Lkotlinx/coroutines/flow/x0;", "a0", "()Lkotlinx/coroutines/flow/x0;", "currentBackStack", "i", "A0", "_visibleEntries", "j", "v0", "visibleEntries", "", "k", "Ljava/util/Map;", "Z", "()Ljava/util/Map;", "childToParentEntries", "Landroidx/navigation/internal/a;", "l", "o0", "parentToChildCount", "m", "W", "backStackMap", "n", "X", "backStackStates", "value", "o", "Landroidx/lifecycle/o0;", "h0", "()Landroidx/lifecycle/o0;", "lifecycleOwner", "Landroidx/navigation/e1;", "Landroidx/navigation/e1;", "t0", "()Landroidx/navigation/e1;", "M1", "(Landroidx/navigation/e1;)V", "viewModel", "", "q", "Ljava/util/List;", "n0", "onDestinationChangedListeners", "Landroidx/lifecycle/d0$b;", "Landroidx/lifecycle/d0$b;", "f0", "()Landroidx/lifecycle/d0$b;", "G1", "(Landroidx/lifecycle/d0$b;)V", "hostLifecycleState", "Landroidx/lifecycle/n0;", "Landroidx/lifecycle/n0;", "g0", "()Landroidx/lifecycle/n0;", "lifecycleObserver", "Landroidx/navigation/u3;", "Landroidx/navigation/u3;", "z0", "()Landroidx/navigation/u3;", "P1", "(Landroidx/navigation/u3;)V", "_navigatorProvider", "l0", "navigatorState", "Lkotlin/jvm/functions/Function1;", "Q", "()Lkotlin/jvm/functions/Function1;", "C1", "(Lkotlin/jvm/functions/Function1;)V", "addToBackStackHandler", "w", "p0", "K1", "popFromBackStackHandler", "d0", "entrySavedState", "I", "dispatchReentrantCount", "backStackEntriesToDispatch", "Lkotlinx/coroutines/flow/h0;", "Lkotlinx/coroutines/flow/h0;", "x0", "()Lkotlinx/coroutines/flow/h0;", "_currentBackStackEntryFlow", "Landroidx/navigation/internal/h;", "i0", "()Landroidx/navigation/internal/h;", "navContext", "e0", "E1", "navigatorProvider", "k0", "I1", "c0", "()Landroidx/navigation/a2;", "currentDestination", "b0", "()Landroidx/navigation/p0;", "currentBackStackEntry", "q0", "previousBackStackEntry", "B", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavControllerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavControllerImpl.kt\nandroidx/navigation/internal/NavControllerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 NavigatorProvider.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProviderKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 8 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 9 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 10 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 11 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n+ 12 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1780:1\n1#2:1781\n1#2:1869\n1#2:1940\n1#2:1962\n1#2:1985\n1#2:2007\n1#2:2030\n1#2:2053\n84#3:1782\n84#3:1783\n84#3:1784\n2632#4,3:1785\n543#4,6:1788\n1863#4,2:1798\n1863#4,2:1800\n1863#4,2:1802\n1863#4,2:1804\n1863#4:1806\n774#4:1807\n865#4,2:1808\n1864#4:1810\n774#4:1811\n865#4,2:1812\n774#4:1814\n865#4,2:1815\n1863#4,2:1817\n1863#4:1819\n1797#4,3:1820\n1864#4:1823\n827#4:1832\n855#4,2:1833\n1863#4:1835\n1864#4:1843\n1246#4,4:1846\n1863#4,2:1872\n1863#4,2:1874\n388#4,7:1876\n1557#4:1883\n1628#4,3:1884\n1863#4,2:1887\n1863#4,2:1889\n827#4:1891\n855#4,2:1892\n1863#4,2:1894\n1863#4,2:1896\n543#4,6:1898\n543#4,6:1905\n543#4,6:1911\n1863#4,2:1917\n1863#4,2:1919\n1863#4,2:2056\n1863#4,2:2066\n543#4,6:2068\n543#4,6:2074\n543#4,6:2080\n1317#5,2:1794\n1317#5,2:1796\n183#5,2:2086\n90#6:1824\n106#6:1870\n90#6:1904\n106#6:1941\n106#6:1963\n106#6:1965\n106#6:1986\n106#6:1987\n106#6:2008\n106#6:2010\n106#6:2031\n106#6:2033\n106#6:2054\n106#6:2058\n106#6:2059\n90#6:2060\n381#7,7:1825\n381#7,7:1836\n462#7:1844\n412#7:1845\n27#8:1850\n46#8:1851\n32#8,4:1852\n31#8,7:1862\n27#8:1921\n46#8:1922\n32#8,4:1923\n31#8,7:1933\n27#8:1943\n46#8:1944\n32#8,4:1945\n31#8,7:1955\n27#8:1966\n46#8:1967\n32#8,4:1968\n31#8,7:1978\n27#8:1988\n46#8:1989\n32#8,4:1990\n31#8,7:2000\n27#8:2011\n46#8:2012\n32#8,4:2013\n31#8,7:2023\n27#8:2034\n46#8:2035\n32#8,4:2036\n31#8,7:2046\n126#9:1856\n153#9,3:1857\n126#9:1927\n153#9,3:1928\n126#9:1949\n153#9,3:1950\n126#9:1972\n153#9,3:1973\n126#9:1994\n153#9,3:1995\n126#9:2017\n153#9,3:2018\n126#9:2040\n153#9,3:2041\n37#10,2:1860\n37#10,2:1931\n37#10,2:1953\n37#10,2:1976\n37#10,2:1998\n37#10,2:2021\n37#10,2:2044\n37#10,2:2061\n46#11:1871\n46#11:1942\n46#11:1964\n46#11:2009\n46#11:2032\n46#11:2055\n13504#12,3:2063\n*S KotlinDebug\n*F\n+ 1 NavControllerImpl.kt\nandroidx/navigation/internal/NavControllerImpl\n*L\n1140#1:1869\n1547#1:1940\n1576#1:1962\n1585#1:1985\n1592#1:2007\n1602#1:2030\n1618#1:2053\n121#1:1782\n208#1:1783\n242#1:1784\n272#1:1785,3\n449#1:1788,6\n650#1:1798,2\n653#1:1800,2\n658#1:1802,2\n660#1:1804,2\n858#1:1806\n860#1:1807\n860#1:1808,2\n858#1:1810\n868#1:1811\n868#1:1812,2\n871#1:1814\n871#1:1815,2\n885#1:1817,2\n899#1:1819\n903#1:1820,3\n899#1:1823\n962#1:1832\n962#1:1833,2\n963#1:1835\n963#1:1843\n1093#1:1846,4\n1159#1:1872,2\n1222#1:1874,2\n1232#1:1876,7\n1241#1:1883\n1241#1:1884,3\n1258#1:1887,2\n1268#1:1889,2\n1335#1:1891\n1335#1:1892,2\n1339#1:1894,2\n1383#1:1896,2\n1425#1:1898,6\n1457#1:1905,6\n1486#1:1911,6\n1500#1:1917,2\n1516#1:1919,2\n1624#1:2056,2\n1662#1:2066,2\n1708#1:2068,6\n1718#1:2074,6\n1734#1:2080,6\n511#1:1794,2\n532#1:1796,2\n1762#1:2086,2\n921#1:1824\n1140#1:1870\n1455#1:1904\n1547#1:1941\n1576#1:1963\n1581#1:1965\n1585#1:1986\n1586#1:1987\n1592#1:2008\n1598#1:2010\n1602#1:2031\n1611#1:2033\n1618#1:2054\n1627#1:2058\n1629#1:2059\n1638#1:2060\n947#1:1825,7\n965#1:1836,7\n1093#1:1844\n1093#1:1845\n1140#1:1850\n1140#1:1851\n1140#1:1852,4\n1140#1:1862,7\n1547#1:1921\n1547#1:1922\n1547#1:1923,4\n1547#1:1933,7\n1576#1:1943\n1576#1:1944\n1576#1:1945,4\n1576#1:1955,7\n1585#1:1966\n1585#1:1967\n1585#1:1968,4\n1585#1:1978,7\n1592#1:1988\n1592#1:1989\n1592#1:1990,4\n1592#1:2000,7\n1602#1:2011\n1602#1:2012\n1602#1:2013,4\n1602#1:2023,7\n1618#1:2034\n1618#1:2035\n1618#1:2036,4\n1618#1:2046,7\n1140#1:1856\n1140#1:1857,3\n1547#1:1927\n1547#1:1928,3\n1576#1:1949\n1576#1:1950,3\n1585#1:1972\n1585#1:1973,3\n1592#1:1994\n1592#1:1995,3\n1602#1:2017\n1602#1:2018,3\n1618#1:2040\n1618#1:2041,3\n1140#1:1860,2\n1547#1:1931,2\n1576#1:1953,2\n1585#1:1976,2\n1592#1:1998,2\n1602#1:2021,2\n1618#1:2044,2\n1645#1:2061,2\n1140#1:1871\n1547#1:1942\n1576#1:1964\n1592#1:2009\n1602#1:2032\n1618#1:2055\n1651#1:2063,3\n*E\n"})
public final class x {

    @qd.l
    private final kotlinx.coroutines.flow.h0<p0> A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final y0 f59176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f59177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private g2 f59178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Bundle f59179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private Bundle[] f59180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final ArrayDeque<p0> f59181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i0<List<p0>> f59182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final x0<List<p0>> f59183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i0<List<p0>> f59184i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final x0<List<p0>> f59185j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Map<p0, p0> f59186k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final Map<p0, androidx.navigation.internal.a> f59187l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final Map<Integer, String> f59188m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final Map<String, ArrayDeque<r0>> f59189n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private o0 f59190o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private e1 f59191p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final List<y0.c> f59192q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private d0.b f59193r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final n0 f59194s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private u3 f59195t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final Map<t3<? extends a2>, y0.b> f59196u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private Function1<? super p0, Unit> f59197v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private Function1<? super p0, Unit> f59198w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final Map<p0, Boolean> f59199x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f59200y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final List<p0> f59201z;

    @qd.l
    public static final String C = "NavController";

    @qd.l
    private static final String D = "android-support-nav:controller:navigatorState";

    @qd.l
    private static final String E = "android-support-nav:controller:navigatorState:names";

    @qd.l
    private static final String F = "android-support-nav:controller:backStack";

    @qd.l
    private static final String G = "android-support-nav:controller:backStackDestIds";

    @qd.l
    private static final String H = "android-support-nav:controller:backStackIds";

    @qd.l
    private static final String I = "android-support-nav:controller:backStackStates";

    @qd.l
    private static final String J = "android-support-nav:controller:backStackStates:";

    @qd.l
    public static final a B = new a();

    /* JADX INFO: compiled from: NavControllerImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006¨\u0006\u000e"}, d2 = {"Landroidx/navigation/internal/x$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "KEY_NAVIGATOR_STATE", "KEY_NAVIGATOR_STATE_NAMES", "KEY_BACK_STACK", "KEY_BACK_STACK_DEST_IDS", "KEY_BACK_STACK_IDS", "KEY_BACK_STACK_STATES_IDS", "KEY_BACK_STACK_STATES_PREFIX", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public x(@qd.l y0 navController, @qd.l Function0<Unit> updateOnBackPressedCallbackEnabledCallback) {
        Intrinsics.p(navController, "navController");
        Intrinsics.p(updateOnBackPressedCallbackEnabledCallback, "updateOnBackPressedCallbackEnabledCallback");
        this.f59176a = navController;
        this.f59177b = updateOnBackPressedCallbackEnabledCallback;
        this.f59181f = new ArrayDeque<>();
        EmptyList emptyList = EmptyList.f107855a;
        kotlinx.coroutines.flow.i0<List<p0>> i0VarA = z0.a(emptyList);
        this.f59182g = i0VarA;
        this.f59183h = kotlinx.coroutines.flow.k.l(i0VarA);
        kotlinx.coroutines.flow.i0<List<p0>> i0VarA2 = z0.a(emptyList);
        this.f59184i = i0VarA2;
        this.f59185j = kotlinx.coroutines.flow.k.l(i0VarA2);
        this.f59186k = new LinkedHashMap();
        this.f59187l = new LinkedHashMap();
        this.f59188m = new LinkedHashMap();
        this.f59189n = new LinkedHashMap();
        this.f59192q = new ArrayList();
        this.f59193r = d0.b.INITIALIZED;
        this.f59194s = new androidx.lifecycle.j0() { // from class: androidx.navigation.internal.q
            @Override // androidx.lifecycle.j0
            public final void k(o0 o0Var, d0.a aVar) {
                x.E0(this.f59162a, o0Var, aVar);
            }
        };
        this.f59195t = new u3();
        this.f59196u = new LinkedHashMap();
        this.f59199x = new LinkedHashMap();
        this.f59201z = new ArrayList();
        this.A = kotlinx.coroutines.flow.o0.b(1, 0, kotlinx.coroutines.channels.j.DROP_OLDEST, 2, null);
    }

    private static final boolean A1(String str, String str2) {
        return Intrinsics.g(str2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, x xVar, boolean z10, ArrayDeque arrayDeque, p0 entry) {
        Intrinsics.p(entry, "entry");
        booleanRef.f108329a = true;
        booleanRef2.f108329a = true;
        xVar.q1(entry, z10, arrayDeque);
        return Unit.f107790a;
    }

    private final List<p0> B0(ArrayDeque<r0> arrayDeque) {
        a2 a2VarE0;
        ArrayList arrayList = new ArrayList();
        p0 p0VarW = this.f59181f.w();
        if (p0VarW == null || (a2VarE0 = p0VarW.f()) == null) {
            a2VarE0 = e0();
        }
        if (arrayDeque != null) {
            for (r0 r0Var : arrayDeque) {
                a2 a2VarM = M(a2VarE0, r0Var.b(), true, null);
                if (a2VarM == null) {
                    throw new IllegalStateException(("Restore State failed: destination " + a2.f58648f.d(this.f59176a.N(), r0Var.b()) + " cannot be found from the current destination " + a2VarE0).toString());
                }
                arrayList.add(r0Var.e(this.f59176a.N(), a2VarM, f0(), this.f59191p));
                a2VarE0 = a2VarM;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a2 C(a2 destination) {
        Intrinsics.p(destination, "destination");
        g2 g2VarM = destination.M();
        if (g2VarM == null || g2VarM.P0() != destination.E()) {
            return null;
        }
        return destination.M();
    }

    private final boolean C0(a2 a2Var, Bundle bundle) {
        int iNextIndex;
        a2 a2VarF;
        p0 p0VarB0 = b0();
        ArrayDeque<p0> arrayDeque = this.f59181f;
        ListIterator<p0> listIterator = arrayDeque.listIterator(arrayDeque.b());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            if (listIterator.previous().f() == a2Var) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex == -1) {
            return false;
        }
        if (a2Var instanceof g2) {
            List listI3 = SequencesKt.I3(SequencesKt.N1(g2.f59067i.b((g2) a2Var), new n()));
            if (this.f59181f.b() - iNextIndex != listI3.size()) {
                return false;
            }
            ArrayDeque<p0> arrayDeque2 = this.f59181f;
            List<p0> listSubList = arrayDeque2.subList(iNextIndex, arrayDeque2.b());
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(listSubList, 10));
            Iterator<T> it = listSubList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((p0) it.next()).f().E()));
            }
            if (!arrayList.equals(listI3)) {
                return false;
            }
        } else if (p0VarB0 == null || (a2VarF = p0VarB0.f()) == null || a2Var.E() != a2VarF.E()) {
            return false;
        }
        ArrayDeque<p0> arrayDeque3 = new ArrayDeque();
        while (CollectionsKt.L(this.f59181f) >= iNextIndex) {
            p0 p0Var = (p0) CollectionsKt.Q0(this.f59181f);
            Q1(p0Var);
            arrayDeque3.addFirst(new p0(p0Var, p0Var.f().j(bundle)));
        }
        for (p0 p0Var2 : arrayDeque3) {
            g2 g2VarM = p0Var2.f().M();
            if (g2VarM != null) {
                F0(p0Var2, S(g2VarM.E()));
            }
            this.f59181f.addLast(p0Var2);
        }
        for (p0 p0Var3 : arrayDeque3) {
            this.f59195t.f(p0Var3.f().J()).k(p0Var3);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(x xVar, a2 destination) {
        Intrinsics.p(destination, "destination");
        return !xVar.f59188m.containsKey(Integer.valueOf(destination.E()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D0(a2 it) {
        Intrinsics.p(it, "it");
        return it.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a2 E(a2 destination) {
        Intrinsics.p(destination, "destination");
        g2 g2VarM = destination.M();
        if (g2VarM == null || g2VarM.P0() != destination.E()) {
            return null;
        }
        return destination.M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(x xVar, o0 o0Var, d0.a event) {
        Intrinsics.p(o0Var, "<unused var>");
        Intrinsics.p(event, "event");
        xVar.f59193r = event.e();
        if (xVar.f59178c != null) {
            ArrayList arrayList = (ArrayList) CollectionsKt.d6(xVar.f59181f);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((p0) obj).q(event);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F(x xVar, a2 destination) {
        Intrinsics.p(destination, "destination");
        return !xVar.f59188m.containsKey(Integer.valueOf(destination.E()));
    }

    private final boolean H(final List<p0> list, final Bundle bundle, y2 y2Var, t3.a aVar) {
        p0 p0Var;
        a2 a2VarF;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!(((p0) obj).f() instanceof g2)) {
                arrayList2.add(obj);
            }
        }
        int size = arrayList2.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList2.get(i11);
            i11++;
            p0 p0Var2 = (p0) obj2;
            List list2 = (List) CollectionsKt.A3(arrayList);
            if (Intrinsics.g((list2 == null || (p0Var = (p0) CollectionsKt.u3(list2)) == null || (a2VarF = p0Var.f()) == null) ? null : a2VarF.J(), p0Var2.f().J())) {
                list2.add(p0Var2);
            } else {
                arrayList.add(CollectionsKt.U(p0Var2));
            }
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        int size2 = arrayList.size();
        while (i10 < size2) {
            Object obj3 = arrayList.get(i10);
            i10++;
            List<p0> list3 = (List) obj3;
            t3<? extends a2> t3VarF = this.f59195t.f(((p0) CollectionsKt.G2(list3)).f().J());
            final Ref.IntRef intRef = new Ref.IntRef();
            W0(t3VarF, list3, y2Var, aVar, new Function1() { // from class: androidx.navigation.internal.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return x.I(booleanRef, list, intRef, this, bundle, (p0) obj4);
                }
            });
        }
        return booleanRef.f108329a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H0(Ref.BooleanRef booleanRef, x xVar, a2 a2Var, Bundle bundle, p0 it) {
        Intrinsics.p(it, "it");
        booleanRef.f108329a = true;
        q(xVar, a2Var, bundle, it, null, 8, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(Ref.BooleanRef booleanRef, List list, Ref.IntRef intRef, x xVar, Bundle bundle, p0 entry) {
        List<p0> listSubList;
        Intrinsics.p(entry, "entry");
        booleanRef.f108329a = true;
        int iIndexOf = list.indexOf(entry);
        if (iIndexOf != -1) {
            int i10 = iIndexOf + 1;
            listSubList = list.subList(intRef.f108334a, i10);
            intRef.f108334a = i10;
        } else {
            listSubList = EmptyList.f107855a;
        }
        xVar.p(entry.f(), bundle, entry, listSubList);
        return Unit.f107790a;
    }

    public static /* synthetic */ a2 L(x xVar, int i10, a2 a2Var, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            a2Var = null;
        }
        return xVar.J(i10, a2Var);
    }

    public static /* synthetic */ a2 N(x xVar, a2 a2Var, int i10, boolean z10, a2 a2Var2, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            a2Var2 = null;
        }
        return xVar.M(a2Var, i10, z10, a2Var2);
    }

    public static /* synthetic */ void T0(x xVar, Object obj, y2 y2Var, t3.a aVar, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        xVar.P0(obj, y2Var, aVar);
    }

    public static /* synthetic */ void U0(x xVar, String str, y2 y2Var, t3.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        xVar.R0(str, y2Var, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V0(p0 it) {
        Intrinsics.p(it, "it");
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void X0(x xVar, t3 t3Var, List list, y2 y2Var, t3.a aVar, Function1 function1, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            function1 = new p();
        }
        xVar.W0(t3Var, list, y2Var, aVar, function1);
    }

    private static final Unit Z0(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    public static boolean a(String str, String str2) {
        return Intrinsics.g(str2, str);
    }

    public static boolean c(String str, String str2) {
        return Intrinsics.g(str2, str);
    }

    public static Unit h(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i1(p0 it) {
        Intrinsics.p(it, "it");
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void n1(x xVar, t3 t3Var, p0 p0Var, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function1 = new i();
        }
        xVar.j1(t3Var, p0Var, z10, function1);
    }

    public static /* synthetic */ boolean o1(x xVar, int i10, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return xVar.k1(i10, z10, z11);
    }

    private final void p(a2 a2Var, Bundle bundle, p0 p0Var, List<p0> list) {
        Bundle bundle2;
        ArrayDeque<p0> arrayDeque;
        a2 a2VarF;
        List<p0> list2;
        p0 p0Var2;
        g2 g2Var;
        p0 p0VarPrevious;
        p0 p0VarPrevious2;
        List<p0> list3 = list;
        a2 a2VarF2 = p0Var.f();
        if (!(a2VarF2 instanceof androidx.navigation.v)) {
            while (!this.f59181f.isEmpty() && (this.f59181f.last().f() instanceof androidx.navigation.v) && o1(this, this.f59181f.last().f().E(), true, false, 4, null)) {
            }
        }
        ArrayDeque arrayDeque2 = new ArrayDeque();
        p0 p0Var3 = null;
        if (a2Var instanceof g2) {
            a2 a2Var2 = a2VarF2;
            while (true) {
                Intrinsics.m(a2Var2);
                g2 g2VarM = a2Var2.M();
                if (g2VarM != null) {
                    ListIterator<p0> listIterator = list3.listIterator(list3.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            p0VarPrevious2 = listIterator.previous();
                            if (Intrinsics.g(p0VarPrevious2.f(), g2VarM)) {
                                break;
                            }
                        } else {
                            p0VarPrevious2 = null;
                            break;
                        }
                    }
                    p0 p0VarB = p0VarPrevious2;
                    if (p0VarB == null) {
                        bundle2 = bundle;
                        a2VarF = a2VarF2;
                        p0VarB = p0.a.b(p0.f59236j, this.f59176a.N(), g2VarM, bundle2, f0(), this.f59191p, null, null, 96, null);
                    } else {
                        bundle2 = bundle;
                        a2VarF = a2VarF2;
                    }
                    arrayDeque2.addFirst(p0VarB);
                    if (this.f59181f.isEmpty() || this.f59181f.last().f() != g2VarM) {
                        p0Var2 = p0Var;
                        list2 = list;
                        arrayDeque = arrayDeque2;
                    } else {
                        list2 = list;
                        arrayDeque = arrayDeque2;
                        p0Var2 = p0Var;
                        r1(this, this.f59181f.last(), false, null, 6, null);
                    }
                } else {
                    bundle2 = bundle;
                    arrayDeque = arrayDeque2;
                    a2VarF = a2VarF2;
                    list2 = list3;
                    p0Var2 = p0Var;
                }
                if (g2VarM == null || g2VarM == a2Var) {
                    break;
                }
                list3 = list2;
                a2Var2 = g2VarM;
                arrayDeque2 = arrayDeque;
                a2VarF2 = a2VarF;
            }
        } else {
            bundle2 = bundle;
            arrayDeque = arrayDeque2;
            a2VarF = a2VarF2;
            list2 = list3;
            p0Var2 = p0Var;
        }
        a2 a2VarF3 = arrayDeque.isEmpty() ? a2VarF : ((p0) arrayDeque.first()).f();
        while (a2VarF3 != null && J(a2VarF3.E(), a2VarF3) != a2VarF3) {
            g2 g2VarM2 = a2VarF3.M();
            if (g2VarM2 != null) {
                Bundle bundle3 = (bundle2 == null || !bundle2.isEmpty()) ? bundle2 : null;
                ListIterator<p0> listIterator2 = list2.listIterator(list2.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        p0VarPrevious = listIterator2.previous();
                        if (Intrinsics.g(p0VarPrevious.f(), g2VarM2)) {
                            break;
                        }
                    } else {
                        p0VarPrevious = null;
                        break;
                    }
                }
                p0 p0VarB2 = p0VarPrevious;
                if (p0VarB2 == null) {
                    g2Var = g2VarM2;
                    p0VarB2 = p0.a.b(p0.f59236j, this.f59176a.N(), g2Var, g2VarM2.j(bundle3), f0(), this.f59191p, null, null, 96, null);
                } else {
                    g2Var = g2VarM2;
                }
                arrayDeque.addFirst(p0VarB2);
            } else {
                g2Var = g2VarM2;
            }
            a2VarF3 = g2Var;
        }
        if (!arrayDeque.isEmpty()) {
            a2VarF = ((p0) arrayDeque.first()).f();
        }
        while (!this.f59181f.isEmpty() && (this.f59181f.last().f() instanceof g2)) {
            a2 a2VarF4 = this.f59181f.last().f();
            Intrinsics.n(a2VarF4, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((g2) a2VarF4).J0().g(a2VarF.E()) != null) {
                break;
            } else {
                r1(this, this.f59181f.last(), false, null, 6, null);
            }
        }
        p0 p0VarN = this.f59181f.n();
        if (p0VarN == null) {
            p0VarN = (p0) arrayDeque.n();
        }
        if (!Intrinsics.g(p0VarN != null ? p0VarN.f() : null, this.f59178c)) {
            ListIterator<p0> listIterator3 = list2.listIterator(list2.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    break;
                }
                p0 p0VarPrevious3 = listIterator3.previous();
                a2 a2VarF5 = p0VarPrevious3.f();
                g2 g2Var2 = this.f59178c;
                Intrinsics.m(g2Var2);
                if (Intrinsics.g(a2VarF5, g2Var2)) {
                    p0Var3 = p0VarPrevious3;
                    break;
                }
            }
            p0 p0VarB3 = p0Var3;
            if (p0VarB3 == null) {
                p0.a aVar = p0.f59236j;
                h hVarN = this.f59176a.N();
                g2 g2Var3 = this.f59178c;
                Intrinsics.m(g2Var3);
                g2 g2Var4 = this.f59178c;
                Intrinsics.m(g2Var4);
                p0VarB3 = p0.a.b(aVar, hVarN, g2Var3, g2Var4.j(bundle2), f0(), this.f59191p, null, null, 96, null);
            }
            arrayDeque.addFirst(p0VarB3);
        }
        for (p0 p0Var4 : arrayDeque) {
            y0.b bVar = this.f59196u.get(this.f59195t.f(p0Var4.f().J()));
            if (bVar == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + a2Var.J() + " should already be created").toString());
            }
            bVar.q(p0Var4);
        }
        this.f59181f.addAll(arrayDeque);
        this.f59181f.addLast(p0Var2);
        ArrayList arrayList = (ArrayList) CollectionsKt.J4(arrayDeque, p0Var2);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            p0 p0Var5 = (p0) obj;
            g2 g2VarM3 = p0Var5.f().M();
            if (g2VarM3 != null) {
                F0(p0Var5, S(g2VarM3.E()));
            }
        }
    }

    public static /* synthetic */ boolean p1(x xVar, Object obj, boolean z10, boolean z11, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return xVar.l1(obj, z10, z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void q(x xVar, a2 a2Var, Bundle bundle, p0 p0Var, List list, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            list = EmptyList.f107855a;
        }
        xVar.p(a2Var, bundle, p0Var, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void r1(x xVar, p0 p0Var, boolean z10, ArrayDeque arrayDeque, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            arrayDeque = new ArrayDeque();
        }
        xVar.q1(p0Var, z10, arrayDeque);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(c3 navOptions) {
        Intrinsics.p(navOptions, "$this$navOptions");
        navOptions.F(true);
        return Unit.f107790a;
    }

    private final boolean x1(int i10, Bundle bundle, y2 y2Var, t3.a aVar) {
        if (!this.f59188m.containsKey(Integer.valueOf(i10))) {
            return false;
        }
        final String str = this.f59188m.get(Integer.valueOf(i10));
        CollectionsKt.I0(this.f59188m.values(), new Function1() { // from class: androidx.navigation.internal.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Intrinsics.g((String) obj, str));
            }
        });
        return H(B0((ArrayDeque) TypeIntrinsics.k(this.f59189n).remove(str)), bundle, y2Var, aVar);
    }

    private final boolean y1(String str) {
        r0 r0VarN;
        int iHashCode = a2.f58648f.c(str).hashCode();
        if (this.f59188m.containsKey(Integer.valueOf(iHashCode))) {
            return x1(iHashCode, null, null, null);
        }
        a2 a2VarK = K(str);
        if (a2VarK == null) {
            StringBuilder sbA = androidx.appcompat.view.g.a("Restore State failed: route ", str, " cannot be found from the current destination ");
            sbA.append(c0());
            throw new IllegalStateException(sbA.toString().toString());
        }
        final String str2 = this.f59188m.get(Integer.valueOf(a2VarK.E()));
        CollectionsKt.I0(this.f59188m.values(), new Function1() { // from class: androidx.navigation.internal.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Intrinsics.g((String) obj, str2));
            }
        });
        ArrayDeque<r0> arrayDeque = (ArrayDeque) TypeIntrinsics.k(this.f59189n).remove(str2);
        a2.c cVarC0 = a2VarK.c0(str);
        Intrinsics.m(cVarC0);
        if (cVarC0.d((arrayDeque == null || (r0VarN = arrayDeque.n()) == null) ? null : r0VarN.a())) {
            return H(B0(arrayDeque), null, null, null);
        }
        return false;
    }

    private static final boolean z1(String str, String str2) {
        return Intrinsics.g(str2, str);
    }

    public final boolean A() {
        while (!this.f59181f.isEmpty() && (this.f59181f.last().f() instanceof g2)) {
            r1(this, this.f59181f.last(), false, null, 6, null);
        }
        p0 p0VarW = this.f59181f.w();
        if (p0VarW != null) {
            this.f59201z.add(p0VarW);
        }
        this.f59200y++;
        R1();
        int i10 = this.f59200y - 1;
        this.f59200y = i10;
        if (i10 == 0) {
            List listD6 = CollectionsKt.d6(this.f59201z);
            this.f59201z.clear();
            ArrayList arrayList = (ArrayList) listD6;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                p0 p0Var = (p0) obj;
                Iterator it = CollectionsKt.a6(this.f59192q).iterator();
                while (it.hasNext()) {
                    ((y0.c) it.next()).a(this.f59176a, p0Var.f(), p0Var.b());
                }
                this.A.e(p0Var);
            }
            this.f59182g.e(CollectionsKt.d6(this.f59181f));
            this.f59184i.e(s1());
        }
        return p0VarW != null;
    }

    @qd.l
    public final kotlinx.coroutines.flow.i0<List<p0>> A0() {
        return this.f59184i;
    }

    @qd.m
    public final Bundle B1() {
        Bundle bundleB;
        ArrayList arrayList = new ArrayList();
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        Bundle bundleB2 = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        for (Map.Entry<String, t3<? extends a2>> entry : this.f59195t.g().entrySet()) {
            String key = entry.getKey();
            Bundle bundleN = entry.getValue().n();
            if (bundleN != null) {
                arrayList.add(key);
                androidx.savedstate.n.D(bundleB2, key, bundleN);
            }
        }
        if (arrayList.isEmpty()) {
            bundleB = null;
        } else {
            MapsKt.z();
            Pair[] pairArr2 = new Pair[0];
            bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
            androidx.savedstate.n.L(bundleB2, "android-support-nav:controller:navigatorState:names", arrayList);
            androidx.savedstate.n.D(bundleB, "android-support-nav:controller:navigatorState", bundleB2);
        }
        if (!this.f59181f.isEmpty()) {
            if (bundleB == null) {
                MapsKt.z();
                Pair[] pairArr3 = new Pair[0];
                bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr3, pairArr3.length));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator<p0> it = this.f59181f.iterator();
            while (it.hasNext()) {
                arrayList2.add(new r0(it.next()).g());
            }
            androidx.savedstate.n.F(bundleB, "android-support-nav:controller:backStack", arrayList2);
        }
        if (!this.f59188m.isEmpty()) {
            if (bundleB == null) {
                MapsKt.z();
                Pair[] pairArr4 = new Pair[0];
                bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr4, pairArr4.length));
            }
            int[] iArr = new int[this.f59188m.size()];
            ArrayList arrayList3 = new ArrayList();
            int i10 = 0;
            for (Map.Entry<Integer, String> entry2 : this.f59188m.entrySet()) {
                int iIntValue = entry2.getKey().intValue();
                String value = entry2.getValue();
                int i11 = i10 + 1;
                iArr[i10] = iIntValue;
                if (value == null) {
                    value = "";
                }
                arrayList3.add(value);
                i10 = i11;
            }
            androidx.savedstate.n.u(bundleB, "android-support-nav:controller:backStackDestIds", iArr);
            androidx.savedstate.n.L(bundleB, "android-support-nav:controller:backStackIds", arrayList3);
        }
        if (!this.f59189n.isEmpty()) {
            if (bundleB == null) {
                MapsKt.z();
                Pair[] pairArr5 = new Pair[0];
                bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr5, pairArr5.length));
            }
            ArrayList arrayList4 = new ArrayList();
            for (Map.Entry<String, ArrayDeque<r0>> entry3 : this.f59189n.entrySet()) {
                String key2 = entry3.getKey();
                ArrayDeque<r0> value2 = entry3.getValue();
                arrayList4.add(key2);
                ArrayList arrayList5 = new ArrayList();
                Iterator<r0> it2 = value2.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(it2.next().g());
                }
                androidx.savedstate.n.F(bundleB, "android-support-nav:controller:backStackStates:" + key2, arrayList5);
            }
            androidx.savedstate.n.L(bundleB, "android-support-nav:controller:backStackStates", arrayList4);
        }
        return bundleB;
    }

    public final void C1(@qd.m Function1<? super p0, Unit> function1) {
        this.f59197v = function1;
    }

    public final void D1(@qd.m Bundle[] bundleArr) {
        this.f59180e = bundleArr;
    }

    @androidx.annotation.i
    @l0
    public final void E1(@qd.l g2 graph) {
        Intrinsics.p(graph, "graph");
        F1(graph, null);
    }

    public final void F0(@qd.l p0 child, @qd.l p0 parent) {
        Intrinsics.p(child, "child");
        Intrinsics.p(parent, "parent");
        this.f59186k.put(child, parent);
        if (this.f59187l.get(parent) == null) {
            this.f59187l.put(parent, new androidx.navigation.internal.a(0));
        }
        androidx.navigation.internal.a aVar = this.f59187l.get(parent);
        Intrinsics.m(aVar);
        aVar.c();
    }

    public final void F1(@qd.l g2 graph, @qd.m Bundle bundle) {
        x xVar;
        Intrinsics.p(graph, "graph");
        if (!this.f59181f.isEmpty() && f0() == d0.b.DESTROYED) {
            throw new IllegalStateException("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
        }
        int i10 = 0;
        if (!Intrinsics.g(this.f59178c, graph)) {
            g2 g2Var = this.f59178c;
            if (g2Var != null) {
                ArrayList arrayList = new ArrayList(this.f59188m.keySet());
                int size = arrayList.size();
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    Integer num = (Integer) obj;
                    Intrinsics.m(num);
                    x(num.intValue());
                }
                xVar = this;
                o1(xVar, g2Var.E(), true, false, 4, null);
            } else {
                xVar = this;
            }
            xVar.f59178c = graph;
            Y0(bundle);
            return;
        }
        int iX = graph.J0().x();
        while (i10 < iX) {
            a2 a2Var = (a2) graph.J0().y(i10);
            g2 g2Var2 = this.f59178c;
            Intrinsics.m(g2Var2);
            int iM = g2Var2.J0().m(i10);
            g2 g2Var3 = this.f59178c;
            Intrinsics.m(g2Var3);
            g2Var3.J0().u(iM, a2Var);
            i10++;
        }
        for (p0 p0Var : this.f59181f) {
            List<a2> listC1 = CollectionsKt.c1(SequencesKt.I3(a2.f58648f.e(p0Var.f())));
            a2 a2VarA0 = this.f59178c;
            Intrinsics.m(a2VarA0);
            for (a2 a2Var2 : listC1) {
                if (!Intrinsics.g(a2Var2, this.f59178c) || !Intrinsics.g(a2VarA0, graph)) {
                    if (a2VarA0 instanceof g2) {
                        a2VarA0 = ((g2) a2VarA0).A0(a2Var2.E());
                        Intrinsics.m(a2VarA0);
                    }
                }
            }
            p0Var.t(a2VarA0);
        }
    }

    public final boolean G(@qd.l List<? extends t3<?>> popOperations, @qd.l a2 foundDestination, boolean z10, boolean z11) {
        final x xVar;
        final boolean z12;
        Intrinsics.p(popOperations, "popOperations");
        Intrinsics.p(foundDestination, "foundDestination");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final ArrayDeque<r0> arrayDeque = new ArrayDeque<>();
        Iterator<? extends t3<?>> it = popOperations.iterator();
        while (true) {
            if (!it.hasNext()) {
                xVar = this;
                z12 = z11;
                break;
            }
            t3<? extends a2> t3Var = (t3) it.next();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            xVar = this;
            z12 = z11;
            j1(t3Var, this.f59181f.last(), z12, new Function1() { // from class: androidx.navigation.internal.w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return x.B(booleanRef2, booleanRef, xVar, z12, arrayDeque, (p0) obj);
                }
            });
            if (!booleanRef2.f108329a) {
                break;
            }
            z11 = z12;
        }
        if (z12) {
            if (!z10) {
                for (a2 a2Var : (TakeWhileSequence) SequencesKt.F3(SequencesKt.t(foundDestination, new j()), new Function1() { // from class: androidx.navigation.internal.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(x.D(this.f59156a, (a2) obj));
                    }
                })) {
                    Map<Integer, String> map = xVar.f59188m;
                    Integer numValueOf = Integer.valueOf(a2Var.E());
                    r0 r0VarN = arrayDeque.n();
                    map.put(numValueOf, r0VarN != null ? r0VarN.c() : null);
                }
            }
            if (!arrayDeque.isEmpty()) {
                r0 r0VarFirst = arrayDeque.first();
                Iterator it2 = ((TakeWhileSequence) SequencesKt.F3(SequencesKt.t(L(this, r0VarFirst.b(), null, 2, null), new l()), new Function1() { // from class: androidx.navigation.internal.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(x.F(this.f59157a, (a2) obj));
                    }
                })).iterator();
                while (it2.hasNext()) {
                    xVar.f59188m.put(Integer.valueOf(((a2) it2.next()).E()), r0VarFirst.c());
                }
                if (xVar.f59188m.values().contains(r0VarFirst.c())) {
                    xVar.f59189n.put(r0VarFirst.c(), arrayDeque);
                }
            }
        }
        xVar.f59177b.invoke();
        return booleanRef.f108329a;
    }

    public final void G0(@qd.l y0.b state, @qd.l p0 entry, @qd.l Function0<Unit> superCallback) {
        e1 e1Var;
        Intrinsics.p(state, "state");
        Intrinsics.p(entry, "entry");
        Intrinsics.p(superCallback, "superCallback");
        boolean zG = Intrinsics.g(this.f59199x.get(entry), Boolean.TRUE);
        superCallback.invoke();
        this.f59199x.remove(entry);
        if (this.f59181f.contains(entry)) {
            if (state.e()) {
                return;
            }
            R1();
            this.f59182g.e(CollectionsKt.d6(this.f59181f));
            this.f59184i.e(s1());
            return;
        }
        Q1(entry);
        if (entry.getLifecycle().d().c(d0.b.CREATED)) {
            entry.v(d0.b.DESTROYED);
        }
        ArrayDeque<p0> arrayDeque = this.f59181f;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            Iterator<p0> it = arrayDeque.iterator();
            while (it.hasNext()) {
                if (Intrinsics.g(it.next().h(), entry.h())) {
                    break;
                }
            }
            if (!zG && (e1Var = this.f59191p) != null) {
                e1Var.b(entry.h());
            }
        } else if (!zG) {
            e1Var.b(entry.h());
        }
        R1();
        this.f59184i.e(s1());
    }

    public final void G1(@qd.l d0.b bVar) {
        Intrinsics.p(bVar, "<set-?>");
        this.f59193r = bVar;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public final void H1(@qd.l o0 owner) {
        androidx.lifecycle.d0 lifecycle;
        Intrinsics.p(owner, "owner");
        if (owner.equals(this.f59190o)) {
            return;
        }
        o0 o0Var = this.f59190o;
        if (o0Var != null && (lifecycle = o0Var.getLifecycle()) != null) {
            lifecycle.g(this.f59194s);
        }
        this.f59190o = owner;
        owner.getLifecycle().c(this.f59194s);
    }

    public final void I0(@qd.l Uri deepLink) {
        Intrinsics.p(deepLink, "deepLink");
        L0(new y1(deepLink, null, null));
    }

    @c1({c1.a.LIBRARY_GROUP})
    public final void I1(@qd.l u3 navigatorProvider) {
        Intrinsics.p(navigatorProvider, "navigatorProvider");
        if (!this.f59181f.isEmpty()) {
            throw new IllegalStateException("NavigatorProvider must be set before setGraph call");
        }
        this.f59195t = navigatorProvider;
    }

    @qd.m
    public final a2 J(int i10, @qd.m a2 a2Var) {
        a2 a2VarF;
        g2 g2Var = this.f59178c;
        if (g2Var == null) {
            return null;
        }
        Intrinsics.m(g2Var);
        if (g2Var.E() == i10) {
            if (a2Var == null) {
                return this.f59178c;
            }
            if (Intrinsics.g(this.f59178c, a2Var) && a2Var.M() == null) {
                return this.f59178c;
            }
        }
        p0 p0VarW = this.f59181f.w();
        if (p0VarW == null || (a2VarF = p0VarW.f()) == null) {
            a2VarF = this.f59178c;
            Intrinsics.m(a2VarF);
        }
        return M(a2VarF, i10, false, a2Var);
    }

    public final void J0(@qd.l Uri deepLink, @qd.m y2 y2Var) {
        Intrinsics.p(deepLink, "deepLink");
        N0(new y1(deepLink, null, null), y2Var, null);
    }

    public final void J1(@qd.m Bundle bundle) {
        this.f59179d = bundle;
    }

    @qd.m
    public final a2 K(@qd.l String route) {
        Intrinsics.p(route, "route");
        g2 g2Var = this.f59178c;
        if (g2Var == null) {
            return null;
        }
        Intrinsics.m(g2Var);
        if (!Intrinsics.g(g2Var.O(), route)) {
            g2 g2Var2 = this.f59178c;
            Intrinsics.m(g2Var2);
            if (g2Var2.c0(route) == null) {
                return r0().C0(route);
            }
        }
        return this.f59178c;
    }

    public final void K0(@qd.l Uri deepLink, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Intrinsics.p(deepLink, "deepLink");
        N0(new y1(deepLink, null, null), y2Var, aVar);
    }

    public final void K1(@qd.m Function1<? super p0, Unit> function1) {
        this.f59198w = function1;
    }

    public final void L0(@qd.l y1 request) {
        Intrinsics.p(request, "request");
        M0(request, null);
    }

    public final void L1(@qd.l Function0<Unit> function0) {
        Intrinsics.p(function0, "<set-?>");
        this.f59177b = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.navigation.a2, androidx.navigation.g2] */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.navigation.g2, java.lang.Object] */
    @qd.m
    public final a2 M(@qd.l a2 destination, int i10, boolean z10, @qd.m a2 a2Var) {
        Intrinsics.p(destination, "destination");
        if (destination.E() == i10 && (a2Var == null || (destination.equals(a2Var) && Intrinsics.g(destination.M(), a2Var.M())))) {
            return destination;
        }
        ?? M = destination instanceof g2 ? (g2) destination : 0;
        if (M == 0) {
            M = destination.M();
            Intrinsics.m(M);
        }
        return M.F0(i10, M, z10, a2Var);
    }

    public final void M0(@qd.l y1 request, @qd.m y2 y2Var) {
        Intrinsics.p(request, "request");
        N0(request, y2Var, null);
    }

    public final void M1(@qd.m e1 e1Var) {
        this.f59191p = e1Var;
    }

    public final void N0(@qd.l y1 request, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Intrinsics.p(request, "request");
        if (this.f59178c == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + request + ". Navigation graph has not been set for NavController " + this.f59176a + org.apache.commons.io.j.f116242a).toString());
        }
        g2 g2VarR0 = r0();
        a2.c cVarU0 = g2VarR0.U0(request, true, true, g2VarR0);
        if (cVarU0 == null) {
            throw new IllegalArgumentException("Navigation destination that matches request " + request + " cannot be found in the navigation graph " + this.f59178c);
        }
        Bundle bundleJ = cVarU0.b().j(cVarU0.c());
        if (bundleJ == null) {
            MapsKt.z();
            Pair[] pairArr = new Pair[0];
            bundleJ = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        }
        a2 a2VarB = cVarU0.b();
        this.f59176a.g1(request, bundleJ);
        O0(a2VarB, bundleJ, y2Var, aVar);
    }

    public final void N1(@qd.l n2 viewModelStore) {
        Intrinsics.p(viewModelStore, "viewModelStore");
        e1 e1Var = this.f59191p;
        e1.a aVar = e1.f58966b;
        if (Intrinsics.g(e1Var, aVar.a(viewModelStore))) {
            return;
        }
        if (!this.f59181f.isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call");
        }
        this.f59191p = aVar.a(viewModelStore);
    }

    @qd.m
    public final String O(@qd.l int[] deepLink) {
        g2 g2Var;
        Intrinsics.p(deepLink, "deepLink");
        g2 g2Var2 = this.f59178c;
        int length = deepLink.length;
        int i10 = 0;
        while (true) {
            a2 a2VarA0 = null;
            if (i10 >= length) {
                return null;
            }
            int i11 = deepLink[i10];
            if (i10 == 0) {
                g2 g2Var3 = this.f59178c;
                Intrinsics.m(g2Var3);
                if (g2Var3.E() == i11) {
                    a2VarA0 = this.f59178c;
                }
            } else {
                Intrinsics.m(g2Var2);
                a2VarA0 = g2Var2.A0(i11);
            }
            if (a2VarA0 == null) {
                return a2.f58648f.d(this.f59176a.N(), i11);
            }
            if (i10 != deepLink.length - 1 && (a2VarA0 instanceof g2)) {
                while (true) {
                    g2Var = (g2) a2VarA0;
                    Intrinsics.m(g2Var);
                    if (!(g2Var.A0(g2Var.P0()) instanceof g2)) {
                        break;
                    }
                    a2VarA0 = g2Var.A0(g2Var.P0());
                }
                g2Var2 = g2Var;
            }
            i10++;
        }
    }

    public final void O0(@qd.l final a2 node, @qd.m Bundle bundle, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        boolean z10;
        boolean z11;
        boolean zK1;
        Intrinsics.p(node, "node");
        Iterator<T> it = this.f59196u.values().iterator();
        while (it.hasNext()) {
            ((y0.b) it.next()).n(true);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (y2Var == null) {
            z10 = false;
        } else {
            if (y2Var.g() != null) {
                String strG = y2Var.g();
                Intrinsics.m(strG);
                zK1 = m1(strG, y2Var.j(), y2Var.l());
            } else if (y2Var.h() != null) {
                KClass<?> kClassH = y2Var.h();
                Intrinsics.m(kClassH);
                zK1 = k1(androidx.navigation.serialization.p.k(k0.i(kClassH)), y2Var.j(), y2Var.l());
            } else if (y2Var.i() != null) {
                Object objI = y2Var.i();
                Intrinsics.m(objI);
                zK1 = l1(objI, y2Var.j(), y2Var.l());
            } else {
                if (y2Var.f() != -1) {
                    zK1 = k1(y2Var.f(), y2Var.j(), y2Var.l());
                }
                z10 = false;
            }
            z10 = zK1;
        }
        final Bundle bundleJ = node.j(bundle);
        if (y2Var != null && y2Var.m() && this.f59188m.containsKey(Integer.valueOf(node.E()))) {
            booleanRef.f108329a = x1(node.E(), bundleJ, y2Var, aVar);
            z11 = false;
        } else {
            z11 = y2Var != null && y2Var.k() && C0(node, bundle);
            if (!z11) {
                W0(this.f59195t.f(node.J()), CollectionsKt.l(p0.a.b(p0.f59236j, this.f59176a.N(), node, bundleJ, f0(), this.f59191p, null, null, 96, null)), y2Var, aVar, new Function1() { // from class: androidx.navigation.internal.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return x.H0(booleanRef, this, node, bundleJ, (p0) obj);
                    }
                });
            }
        }
        this.f59177b.invoke();
        Iterator<T> it2 = this.f59196u.values().iterator();
        while (it2.hasNext()) {
            ((y0.b) it2.next()).n(false);
        }
        if (z10 || booleanRef.f108329a || z11) {
            A();
        } else {
            R1();
        }
    }

    public final void O1(@qd.m g2 g2Var) {
        this.f59178c = g2Var;
    }

    @qd.l
    public final <T> String P(@qd.l T route) {
        Intrinsics.p(route, "route");
        a2 a2VarM = M(e0(), androidx.navigation.serialization.p.k(k0.i(Reflection.d(route.getClass()))), true, null);
        if (a2VarM == null) {
            throw new IllegalArgumentException(("Destination with route " + ((ClassReference) Reflection.d(route.getClass())).V() + " cannot be found in navigation graph " + this.f59178c).toString());
        }
        Map mapS = a2VarM.s();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.j(mapS.size()));
        for (Map.Entry entry : mapS.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((androidx.navigation.k0) entry.getValue()).b());
        }
        return androidx.navigation.serialization.p.t(route, linkedHashMap);
    }

    public final <T> void P0(@qd.l T route, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Intrinsics.p(route, "route");
        R0(P(route), y2Var, aVar);
    }

    public final void P1(@qd.l u3 u3Var) {
        Intrinsics.p(u3Var, "<set-?>");
        this.f59195t = u3Var;
    }

    @qd.m
    public final Function1<p0, Unit> Q() {
        return this.f59197v;
    }

    public final <T> void Q0(@qd.l T route, @qd.l Function1<? super c3, Unit> builder) {
        Intrinsics.p(route, "route");
        Intrinsics.p(builder, "builder");
        P0(route, d3.a(builder), null);
    }

    @qd.m
    public final p0 Q1(@qd.l p0 child) {
        Intrinsics.p(child, "child");
        p0 p0VarRemove = this.f59186k.remove(child);
        if (p0VarRemove == null) {
            return null;
        }
        androidx.navigation.internal.a aVar = this.f59187l.get(p0VarRemove);
        Integer numValueOf = aVar != null ? Integer.valueOf(aVar.a()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            y0.b bVar = this.f59196u.get(this.f59195t.f(p0VarRemove.f().J()));
            if (bVar != null) {
                bVar.f(p0VarRemove);
            }
            this.f59187l.remove(p0VarRemove);
        }
        return p0VarRemove;
    }

    @qd.l
    public final ArrayDeque<p0> R() {
        return this.f59181f;
    }

    public final void R0(@qd.l String route, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Intrinsics.p(route, "route");
        if (this.f59178c == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + route + ". Navigation graph has not been set for NavController " + this + org.apache.commons.io.j.f116242a).toString());
        }
        g2 g2VarR0 = r0();
        a2.c cVarW0 = g2VarR0.W0(route, true, true, g2VarR0);
        if (cVarW0 == null) {
            StringBuilder sbA = androidx.appcompat.view.g.a("Navigation destination that matches route ", route, " cannot be found in the navigation graph ");
            sbA.append(this.f59178c);
            throw new IllegalArgumentException(sbA.toString());
        }
        a2 a2VarB = cVarW0.b();
        Bundle bundleJ = a2VarB.j(cVarW0.c());
        if (bundleJ == null) {
            MapsKt.z();
            Pair[] pairArr = new Pair[0];
            bundleJ = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        }
        a2 a2VarB2 = cVarW0.b();
        this.f59176a.g1(y1.a.f59414d.c(i3.a(a2.f58648f.c(a2VarB.O()))).a(), bundleJ);
        O0(a2VarB2, bundleJ, y2Var, aVar);
    }

    public final void R1() {
        androidx.navigation.internal.a aVar;
        x0<Set<p0>> x0VarD;
        Set<p0> value;
        List listD6 = CollectionsKt.d6(this.f59181f);
        ArrayList arrayList = (ArrayList) listD6;
        if (arrayList.isEmpty()) {
            return;
        }
        a2 a2VarF = ((p0) CollectionsKt.u3(listD6)).f();
        List listU = CollectionsKt.U(a2VarF);
        if (a2VarF instanceof h4) {
            boolean z10 = a2VarF instanceof androidx.navigation.v;
            Iterator it = CollectionsKt.g2(CollectionsKt.c5(listD6), 1).iterator();
            while (it.hasNext()) {
                a2 a2VarF2 = ((p0) it.next()).f();
                if (z10 && !(a2VarF2 instanceof androidx.navigation.v) && !(a2VarF2 instanceof g2)) {
                    break;
                }
                ((ArrayList) listU).add(a2VarF2);
                if (!(a2VarF2 instanceof h4) && !(a2VarF2 instanceof g2)) {
                    break;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (CollectionsKt.u3(listU) instanceof androidx.navigation.v) {
            Iterator it2 = CollectionsKt.c5(listD6).iterator();
            while (it2.hasNext()) {
                a2 a2VarF3 = ((p0) it2.next()).f();
                arrayList2.add(a2VarF3);
                if (!(a2VarF3 instanceof androidx.navigation.v) && !(a2VarF3 instanceof h4) && !(a2VarF3 instanceof g2)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (p0 p0Var : CollectionsKt.c5(listD6)) {
            d0.b bVarK = p0Var.k();
            a2 a2VarF4 = p0Var.f();
            a2 a2Var = (a2) CollectionsKt.L2(listU);
            if (a2Var != null && a2Var.E() == a2VarF4.E()) {
                d0.b bVar = d0.b.RESUMED;
                if (bVarK != bVar) {
                    y0.b bVar2 = this.f59196u.get(this.f59195t.f(p0Var.f().J()));
                    if (Intrinsics.g((bVar2 == null || (x0VarD = bVar2.d()) == null || (value = x0VarD.getValue()) == null) ? null : Boolean.valueOf(value.contains(p0Var)), Boolean.TRUE) || ((aVar = this.f59187l.get(p0Var)) != null && aVar.b() == 0)) {
                        map.put(p0Var, d0.b.STARTED);
                    } else {
                        map.put(p0Var, bVar);
                    }
                }
                a2 a2Var2 = (a2) CollectionsKt.L2(arrayList2);
                if (a2Var2 != null && a2Var2.E() == a2VarF4.E()) {
                    CollectionsKt.O0(arrayList2);
                }
                CollectionsKt.O0(listU);
                g2 g2VarM = a2VarF4.M();
                if (g2VarM != null) {
                    ((ArrayList) listU).add(g2VarM);
                }
            } else if (arrayList2.isEmpty() || a2VarF4.E() != ((a2) CollectionsKt.G2(arrayList2)).E()) {
                p0Var.v(d0.b.CREATED);
            } else {
                a2 a2Var3 = (a2) CollectionsKt.O0(arrayList2);
                if (bVarK == d0.b.RESUMED) {
                    p0Var.v(d0.b.STARTED);
                } else {
                    d0.b bVar3 = d0.b.STARTED;
                    if (bVarK != bVar3) {
                        map.put(p0Var, bVar3);
                    }
                }
                g2 g2VarM2 = a2Var3.M();
                if (g2VarM2 != null && !arrayList2.contains(g2VarM2)) {
                    arrayList2.add(g2VarM2);
                }
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            p0 p0Var2 = (p0) obj;
            d0.b bVar4 = (d0.b) map.get(p0Var2);
            if (bVar4 != null) {
                p0Var2.v(bVar4);
            } else {
                p0Var2.w();
            }
        }
    }

    @qd.l
    public final p0 S(int i10) {
        p0 p0VarPrevious;
        ArrayDeque<p0> arrayDeque = this.f59181f;
        ListIterator<p0> listIterator = arrayDeque.listIterator(arrayDeque.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                p0VarPrevious = null;
                break;
            }
            p0VarPrevious = listIterator.previous();
            if (p0VarPrevious.f().E() == i10) {
                break;
            }
        }
        p0 p0Var = p0VarPrevious;
        if (p0Var != null) {
            return p0Var;
        }
        StringBuilder sbA = o3.a("No destination with ID ", i10, " is on the NavController's back stack. The current destination is ");
        sbA.append(c0());
        throw new IllegalArgumentException(sbA.toString().toString());
    }

    public final void S0(@qd.l String route, @qd.l Function1<? super c3, Unit> builder) {
        Intrinsics.p(route, "route");
        Intrinsics.p(builder, "builder");
        R0(route, d3.a(builder), null);
    }

    @qd.l
    public final <T> p0 T(@qd.l T route) {
        Intrinsics.p(route, "route");
        return U(P(route));
    }

    @qd.l
    public final p0 U(@qd.l String route) {
        p0 p0VarPrevious;
        Intrinsics.p(route, "route");
        ArrayDeque<p0> arrayDeque = this.f59181f;
        ListIterator<p0> listIterator = arrayDeque.listIterator(arrayDeque.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                p0VarPrevious = null;
                break;
            }
            p0VarPrevious = listIterator.previous();
            p0 p0Var = p0VarPrevious;
            if (p0Var.f().Y(route, p0Var.b())) {
                break;
            }
        }
        p0 p0Var2 = p0VarPrevious;
        if (p0Var2 != null) {
            return p0Var2;
        }
        StringBuilder sbA = androidx.appcompat.view.g.a("No destination with route ", route, " is on the NavController's back stack. The current destination is ");
        sbA.append(c0());
        throw new IllegalArgumentException(sbA.toString().toString());
    }

    @qd.l
    public final <T> p0 V(@qd.l KClass<T> route) {
        Intrinsics.p(route, "route");
        int iK = androidx.navigation.serialization.p.k(k0.i(route));
        p0 p0Var = null;
        if (M(e0(), iK, true, null) == null) {
            throw new IllegalArgumentException(("Destination with route " + route.V() + " cannot be found in navigation graph " + e0()).toString());
        }
        List<p0> value = this.f59183h.getValue();
        ListIterator<p0> listIterator = value.listIterator(value.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            p0 p0VarPrevious = listIterator.previous();
            if (p0VarPrevious.f().E() == iK) {
                p0Var = p0VarPrevious;
                break;
            }
        }
        p0 p0Var2 = p0Var;
        if (p0Var2 != null) {
            return p0Var2;
        }
        throw new IllegalArgumentException(("No destination with route " + route.V() + " is on the NavController's back stack. The current destination is " + c0()).toString());
    }

    @qd.l
    public final Map<Integer, String> W() {
        return this.f59188m;
    }

    public final void W0(@qd.l t3<? extends a2> navigator, @qd.l List<p0> entries, @qd.m y2 y2Var, @qd.m t3.a aVar, @qd.l Function1<? super p0, Unit> handler) {
        Intrinsics.p(navigator, "navigator");
        Intrinsics.p(entries, "entries");
        Intrinsics.p(handler, "handler");
        this.f59197v = handler;
        navigator.h(entries, y2Var, aVar);
        this.f59197v = null;
    }

    @qd.l
    public final Map<String, ArrayDeque<r0>> X() {
        return this.f59189n;
    }

    @qd.m
    public final Bundle[] Y() {
        return this.f59180e;
    }

    public final void Y0(@qd.m Bundle bundle) {
        Bundle bundle2 = this.f59179d;
        if (bundle2 != null && bundle2.containsKey("android-support-nav:controller:navigatorState:names")) {
            for (String str : androidx.savedstate.f.x0(bundle2, "android-support-nav:controller:navigatorState:names")) {
                t3 t3VarF = this.f59195t.f(str);
                if (bundle2.containsKey(str)) {
                    t3VarF.m(androidx.savedstate.f.g0(bundle2, str));
                }
            }
        }
        Bundle[] bundleArr = this.f59180e;
        int i10 = 0;
        if (bundleArr != null) {
            for (Bundle bundle3 : bundleArr) {
                r0 r0Var = new r0(bundle3);
                a2 a2VarL = L(this, r0Var.b(), null, 2, null);
                if (a2VarL == null) {
                    StringBuilder sbA = androidx.appcompat.view.g.a("Restoring the Navigation back stack failed: destination ", a2.f58648f.d(this.f59176a.N(), r0Var.b()), " cannot be found from the current destination ");
                    sbA.append(c0());
                    throw new IllegalStateException(sbA.toString());
                }
                p0 p0VarE = r0Var.e(this.f59176a.N(), a2VarL, f0(), this.f59191p);
                t3<? extends a2> t3VarF2 = this.f59195t.f(a2VarL.J());
                Map<t3<? extends a2>, y0.b> map = this.f59196u;
                y0.b bVarR = map.get(t3VarF2);
                if (bVarR == null) {
                    bVarR = this.f59176a.r(t3VarF2);
                    map.put(t3VarF2, bVarR);
                }
                this.f59181f.addLast(p0VarE);
                bVarR.q(p0VarE);
                g2 g2VarM = p0VarE.f().M();
                if (g2VarM != null) {
                    F0(p0VarE, S(g2VarM.E()));
                }
            }
            this.f59177b.invoke();
            this.f59180e = null;
        }
        Collection<t3<? extends a2>> collectionValues = this.f59195t.g().values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((t3) obj).f()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            t3<? extends a2> t3Var = (t3) obj2;
            Map<t3<? extends a2>, y0.b> map2 = this.f59196u;
            y0.b bVarR2 = map2.get(t3Var);
            if (bVarR2 == null) {
                bVarR2 = this.f59176a.r(t3Var);
                map2.put(t3Var, bVarR2);
            }
            t3Var.j(bVarR2);
        }
        if (this.f59178c == null || !this.f59181f.isEmpty()) {
            A();
        } else {
            if (this.f59176a.k()) {
                return;
            }
            g2 g2Var = this.f59178c;
            Intrinsics.m(g2Var);
            O0(g2Var, bundle, null, null);
        }
    }

    @qd.l
    public final Map<p0, p0> Z() {
        return this.f59186k;
    }

    @qd.l
    @c1({c1.a.LIBRARY_GROUP})
    public final x0<List<p0>> a0() {
        return this.f59183h;
    }

    public final void a1(@qd.l y0.b state, @qd.l p0 popUpTo, boolean z10, @qd.l final Function0<Unit> superCallback) {
        Intrinsics.p(state, "state");
        Intrinsics.p(popUpTo, "popUpTo");
        Intrinsics.p(superCallback, "superCallback");
        t3 t3VarF = this.f59195t.f(popUpTo.f().J());
        this.f59199x.put(popUpTo, Boolean.valueOf(z10));
        if (!t3VarF.equals(state.r())) {
            y0.b bVar = this.f59196u.get(t3VarF);
            Intrinsics.m(bVar);
            bVar.i(popUpTo, z10);
        } else {
            Function1<? super p0, Unit> function1 = this.f59198w;
            if (function1 == null) {
                h1(popUpTo, new Function0() { // from class: androidx.navigation.internal.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        superCallback.invoke();
                        return Unit.f107790a;
                    }
                });
            } else {
                function1.invoke(popUpTo);
                superCallback.invoke();
            }
        }
    }

    @qd.m
    public final p0 b0() {
        return this.f59181f.w();
    }

    public final boolean b1() {
        if (this.f59181f.isEmpty()) {
            return false;
        }
        a2 a2VarC0 = c0();
        Intrinsics.m(a2VarC0);
        return d1(a2VarC0.E(), true, false);
    }

    @qd.m
    public final a2 c0() {
        p0 p0VarB0 = b0();
        if (p0VarB0 != null) {
            return p0VarB0.f();
        }
        return null;
    }

    public final boolean c1(int i10, boolean z10) {
        return d1(i10, z10, false);
    }

    @qd.l
    public final Map<p0, Boolean> d0() {
        return this.f59199x;
    }

    public final boolean d1(int i10, boolean z10, boolean z11) {
        return k1(i10, z10, z11) && A();
    }

    @qd.l
    @l0
    public final g2 e0() {
        g2 g2Var = this.f59178c;
        if (g2Var == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        Intrinsics.n(g2Var, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return g2Var;
    }

    public final <T> boolean e1(@qd.l T route, boolean z10, boolean z11) {
        Intrinsics.p(route, "route");
        return l1(route, z10, z11) && A();
    }

    @qd.l
    public final d0.b f0() {
        return this.f59190o == null ? d0.b.CREATED : this.f59193r;
    }

    public final boolean f1(@qd.l String route, boolean z10, boolean z11) {
        Intrinsics.p(route, "route");
        return m1(route, z10, z11) && A();
    }

    @qd.l
    public final n0 g0() {
        return this.f59194s;
    }

    public final <T> boolean g1(@qd.l KClass<T> route, boolean z10, boolean z11) {
        Intrinsics.p(route, "route");
        int iK = androidx.navigation.serialization.p.k(k0.i(route));
        if (M(e0(), iK, true, null) != null) {
            return d1(iK, z10, z11);
        }
        throw new IllegalArgumentException(("Destination with route " + route.V() + " cannot be found in navigation graph " + e0()).toString());
    }

    @qd.m
    public final o0 h0() {
        return this.f59190o;
    }

    public final void h1(@qd.l p0 popUpTo, @qd.l Function0<Unit> onComplete) {
        Intrinsics.p(popUpTo, "popUpTo");
        Intrinsics.p(onComplete, "onComplete");
        int iIndexOf = this.f59181f.indexOf(popUpTo);
        if (iIndexOf < 0) {
            b.f59112a.a("NavController", "Ignoring pop of " + popUpTo + " as it was not found on the current back stack");
            return;
        }
        int i10 = iIndexOf + 1;
        if (i10 != this.f59181f.b()) {
            k1(this.f59181f.get(i10).f().E(), true, false);
        }
        r1(this, popUpTo, false, null, 6, null);
        onComplete.invoke();
        this.f59177b.invoke();
        A();
    }

    @qd.l
    public final h i0() {
        return this.f59176a.N();
    }

    @qd.l
    public final y0 j0() {
        return this.f59176a;
    }

    public final void j1(@qd.l t3<? extends a2> navigator, @qd.l p0 popUpTo, boolean z10, @qd.l Function1<? super p0, Unit> handler) {
        Intrinsics.p(navigator, "navigator");
        Intrinsics.p(popUpTo, "popUpTo");
        Intrinsics.p(handler, "handler");
        this.f59198w = handler;
        navigator.o(popUpTo, z10);
        this.f59198w = null;
    }

    @qd.l
    public final u3 k0() {
        return this.f59195t;
    }

    public final boolean k1(int i10, boolean z10, boolean z11) {
        a2 a2VarF;
        if (this.f59181f.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.c5(this.f59181f).iterator();
        while (true) {
            if (!it.hasNext()) {
                a2VarF = null;
                break;
            }
            a2VarF = ((p0) it.next()).f();
            t3 t3VarF = this.f59195t.f(a2VarF.J());
            if (z10 || a2VarF.E() != i10) {
                arrayList.add(t3VarF);
            }
            if (a2VarF.E() == i10) {
                break;
            }
        }
        if (a2VarF != null) {
            return G(arrayList, a2VarF, z10, z11);
        }
        String strD = a2.f58648f.d(this.f59176a.N(), i10);
        b.f59112a.a("NavController", "Ignoring popBackStack to destination " + strD + " as it was not found on the current back stack");
        return false;
    }

    @qd.l
    public final Map<t3<? extends a2>, y0.b> l0() {
        return this.f59196u;
    }

    public final <T> boolean l1(@qd.l T route, boolean z10, boolean z11) {
        Intrinsics.p(route, "route");
        return m1(P(route), z10, z11);
    }

    @qd.m
    public final Bundle m0() {
        return this.f59179d;
    }

    public final boolean m1(@qd.l String route, boolean z10, boolean z11) {
        p0 p0VarPrevious;
        Intrinsics.p(route, "route");
        if (this.f59181f.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayDeque<p0> arrayDeque = this.f59181f;
        ListIterator<p0> listIterator = arrayDeque.listIterator(arrayDeque.b());
        while (true) {
            if (!listIterator.hasPrevious()) {
                p0VarPrevious = null;
                break;
            }
            p0VarPrevious = listIterator.previous();
            p0 p0Var = p0VarPrevious;
            boolean zY = p0Var.f().Y(route, p0Var.b());
            if (z10 || !zY) {
                arrayList.add(this.f59195t.f(p0Var.f().J()));
            }
            if (zY) {
                break;
            }
        }
        p0 p0Var2 = p0VarPrevious;
        a2 a2VarF = p0Var2 != null ? p0Var2.f() : null;
        if (a2VarF != null) {
            return G(arrayList, a2VarF, z10, z11);
        }
        b.f59112a.a("NavController", "Ignoring popBackStack to route " + route + " as it was not found on the current back stack");
        return false;
    }

    @qd.l
    public final List<y0.c> n0() {
        return this.f59192q;
    }

    @qd.l
    public final Map<p0, androidx.navigation.internal.a> o0() {
        return this.f59187l;
    }

    @qd.m
    public final Function1<p0, Unit> p0() {
        return this.f59198w;
    }

    @qd.m
    public final p0 q0() {
        Object next;
        Iterator it = CollectionsKt.c5(this.f59181f).iterator();
        if (it.hasNext()) {
            it.next();
        }
        Iterator it2 = SequencesKt.j(it).iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (!(((p0) next).f() instanceof g2)) {
                break;
            }
        }
        return (p0) next;
    }

    public final void q1(@qd.l p0 popUpTo, boolean z10, @qd.l ArrayDeque<r0> savedState) {
        e1 e1Var;
        x0<Set<p0>> x0VarD;
        Set<p0> value;
        Intrinsics.p(popUpTo, "popUpTo");
        Intrinsics.p(savedState, "savedState");
        p0 p0VarLast = this.f59181f.last();
        if (!Intrinsics.g(p0VarLast, popUpTo)) {
            throw new IllegalStateException(("Attempted to pop " + popUpTo.f() + ", which is not the top of the back stack (" + p0VarLast.f() + ')').toString());
        }
        CollectionsKt.Q0(this.f59181f);
        y0.b bVar = this.f59196u.get(this.f59195t.f(p0VarLast.f().J()));
        boolean z11 = true;
        if ((bVar == null || (x0VarD = bVar.d()) == null || (value = x0VarD.getValue()) == null || !value.contains(p0VarLast)) && !this.f59187l.containsKey(p0VarLast)) {
            z11 = false;
        }
        d0.b bVarD = p0VarLast.getLifecycle().d();
        d0.b bVar2 = d0.b.CREATED;
        if (bVarD.c(bVar2)) {
            if (z10) {
                p0VarLast.v(bVar2);
                savedState.addFirst(new r0(p0VarLast));
            }
            if (z11) {
                p0VarLast.v(bVar2);
            } else {
                p0VarLast.v(d0.b.DESTROYED);
                Q1(p0VarLast);
            }
        }
        if (z10 || z11 || (e1Var = this.f59191p) == null) {
            return;
        }
        e1Var.b(p0VarLast.h());
    }

    public final void r(@qd.l y0.c listener) {
        Intrinsics.p(listener, "listener");
        this.f59192q.add(listener);
        if (this.f59181f.isEmpty()) {
            return;
        }
        p0 p0VarLast = this.f59181f.last();
        listener.a(this.f59176a, p0VarLast.f(), p0VarLast.b());
    }

    @qd.l
    public final g2 r0() {
        a2 a2VarF;
        p0 p0VarW = this.f59181f.w();
        if (p0VarW == null || (a2VarF = p0VarW.f()) == null) {
            a2VarF = this.f59178c;
            Intrinsics.m(a2VarF);
        }
        g2 g2Var = a2VarF instanceof g2 ? (g2) a2VarF : null;
        if (g2Var != null) {
            return g2Var;
        }
        g2 g2VarM = a2VarF.M();
        Intrinsics.m(g2VarM);
        return g2VarM;
    }

    public final boolean s(int i10) {
        return x(i10) && A();
    }

    @qd.l
    public final Function0<Unit> s0() {
        return this.f59177b;
    }

    @qd.l
    public final List<p0> s1() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.f59196u.values().iterator();
        while (it.hasNext()) {
            Set<p0> value = ((y0.b) it.next()).d().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : value) {
                p0 p0Var = (p0) obj;
                if (!arrayList.contains(p0Var) && !p0Var.k().c(d0.b.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            CollectionsKt.s0(arrayList, arrayList2);
        }
        ArrayDeque<p0> arrayDeque = this.f59181f;
        ArrayList arrayList3 = new ArrayList();
        for (p0 p0Var2 : arrayDeque) {
            p0 p0Var3 = p0Var2;
            if (!arrayList.contains(p0Var3) && p0Var3.k().c(d0.b.STARTED)) {
                arrayList3.add(p0Var2);
            }
        }
        CollectionsKt.s0(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            if (!(((p0) obj2).f() instanceof g2)) {
                arrayList4.add(obj2);
            }
        }
        return arrayList4;
    }

    public final <T> boolean t(@qd.l T route) {
        Intrinsics.p(route, "route");
        return y(P(route)) && A();
    }

    @qd.m
    public final e1 t0() {
        return this.f59191p;
    }

    public final void t1(@qd.l p0 entry) {
        Intrinsics.p(entry, "entry");
        if (!this.f59181f.contains(entry)) {
            throw new IllegalStateException("Cannot transition entry that is not in the back stack");
        }
        entry.v(d0.b.STARTED);
    }

    public final boolean u(@qd.l String route) {
        Intrinsics.p(route, "route");
        return y(route) && A();
    }

    @qd.l
    public final o2 u0(int i10) {
        if (this.f59191p == null) {
            throw new IllegalStateException("You must call setViewModelStore() before calling getViewModelStoreOwner().");
        }
        p0 p0VarS = S(i10);
        if (p0VarS.f() instanceof g2) {
            return p0VarS;
        }
        throw new IllegalArgumentException(y4.a("No NavGraph with ID ", i10, " is on the NavController's back stack").toString());
    }

    public final void u1(@qd.l y0.b state, @qd.l p0 backStackEntry) {
        Intrinsics.p(state, "state");
        Intrinsics.p(backStackEntry, "backStackEntry");
        t3 t3VarF = this.f59195t.f(backStackEntry.f().J());
        if (!t3VarF.equals(state.r())) {
            y0.b bVar = this.f59196u.get(t3VarF);
            if (bVar != null) {
                bVar.l(backStackEntry);
                return;
            }
            throw new IllegalStateException(("NavigatorBackStack for " + backStackEntry.f().J() + " should already be created").toString());
        }
        Function1<? super p0, Unit> function1 = this.f59197v;
        if (function1 != null) {
            function1.invoke(backStackEntry);
            state.q(backStackEntry);
            return;
        }
        b.f59112a.a("NavController", "Ignoring add of destination " + backStackEntry.f() + " outside of the call to navigate(). ");
    }

    public final <T> boolean v(@qd.l KClass<T> route) {
        Intrinsics.p(route, "route");
        return s(androidx.navigation.serialization.p.k(k0.i(route)));
    }

    @qd.l
    public final x0<List<p0>> v0() {
        return this.f59185j;
    }

    public final void v1(@qd.l y0.c listener) {
        Intrinsics.p(listener, "listener");
        this.f59192q.remove(listener);
    }

    @qd.l
    public final kotlinx.coroutines.flow.i0<List<p0>> w0() {
        return this.f59182g;
    }

    public final void w1(@qd.m Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.f59179d = bundle.containsKey("android-support-nav:controller:navigatorState") ? androidx.savedstate.f.g0(bundle, "android-support-nav:controller:navigatorState") : null;
        int i10 = 0;
        this.f59180e = bundle.containsKey("android-support-nav:controller:backStack") ? (Bundle[]) androidx.savedstate.f.j0(bundle, "android-support-nav:controller:backStack").toArray(new Bundle[0]) : null;
        this.f59189n.clear();
        if (bundle.containsKey("android-support-nav:controller:backStackDestIds") && bundle.containsKey("android-support-nav:controller:backStackIds")) {
            int[] iArrH = androidx.savedstate.f.H(bundle, "android-support-nav:controller:backStackDestIds");
            List<String> listX0 = androidx.savedstate.f.x0(bundle, "android-support-nav:controller:backStackIds");
            int length = iArrH.length;
            int i11 = 0;
            while (i10 < length) {
                int i12 = i11 + 1;
                this.f59188m.put(Integer.valueOf(iArrH[i10]), !Intrinsics.g(listX0.get(i11), "") ? listX0.get(i11) : null);
                i10++;
                i11 = i12;
            }
        }
        if (bundle.containsKey("android-support-nav:controller:backStackStates")) {
            for (String str : androidx.savedstate.f.x0(bundle, "android-support-nav:controller:backStackStates")) {
                if (androidx.savedstate.f.c(bundle, "android-support-nav:controller:backStackStates:" + str)) {
                    List<Bundle> listJ0 = androidx.savedstate.f.j0(bundle, "android-support-nav:controller:backStackStates:" + str);
                    Map<String, ArrayDeque<r0>> map = this.f59189n;
                    ArrayDeque<r0> arrayDeque = new ArrayDeque<>(listJ0.size());
                    Iterator<Bundle> it = listJ0.iterator();
                    while (it.hasNext()) {
                        arrayDeque.addLast(new r0(it.next()));
                    }
                    map.put(str, arrayDeque);
                }
            }
        }
    }

    public final boolean x(int i10) {
        Iterator<T> it = this.f59196u.values().iterator();
        while (it.hasNext()) {
            ((y0.b) it.next()).n(true);
        }
        boolean zX1 = x1(i10, null, d3.a(new s()), null);
        Iterator<T> it2 = this.f59196u.values().iterator();
        while (it2.hasNext()) {
            ((y0.b) it2.next()).n(false);
        }
        return zX1 && k1(i10, true, false);
    }

    @qd.l
    public final kotlinx.coroutines.flow.h0<p0> x0() {
        return this.A;
    }

    public final boolean y(@qd.l String route) {
        Intrinsics.p(route, "route");
        Iterator<T> it = this.f59196u.values().iterator();
        while (it.hasNext()) {
            ((y0.b) it.next()).n(true);
        }
        boolean zY1 = y1(route);
        Iterator<T> it2 = this.f59196u.values().iterator();
        while (it2.hasNext()) {
            ((y0.b) it2.next()).n(false);
        }
        return zY1 && m1(route, true, false);
    }

    @qd.m
    public final g2 y0() {
        return this.f59178c;
    }

    @qd.l
    public final p0 z(@qd.l a2 destination, @qd.m Bundle bundle) {
        Intrinsics.p(destination, "destination");
        return p0.a.b(p0.f59236j, this.f59176a.N(), destination, bundle, f0(), this.f59191p, null, null, 96, null);
    }

    @qd.l
    public final u3 z0() {
        return this.f59195t;
    }
}