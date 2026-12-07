package g0;

import androidx.compose.runtime.external.kotlinx.collections.immutable.g;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.z5;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PersistentVectorBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010(\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010*\n\u0002\b\u0012\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B?\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\u0001\u0010 JA\u0010%\u001a\u00020$2\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b%\u0010&JA\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010*J?\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010+\u001a\u00020\n2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070,H\u0002¢\u0006\u0004\b.\u0010/JG\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00100\u001a\u00020\n2\u0014\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0006H\u0002¢\u0006\u0004\b2\u00103JO\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00100\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0014\u00104\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060,H\u0002¢\u0006\u0004\b5\u00106J1\u00108\u001a\u00020$2\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00107\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0002¢\u0006\u0004\b8\u00109JI\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\n2\u0006\u00107\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J]\u0010C\u001a\u00020$2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>2\u0006\u00107\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n2\u0016\u00101\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010A\u001a\u00020\n2\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bC\u0010DJW\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010E\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n2\u0016\u00101\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010A\u001a\u00020\n2\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bF\u0010GJm\u0010J\u001a\u00020$2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>2\u0006\u00107\u001a\u00020\n2\u000e\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010I\u001a\u00020\n2\u0016\u00101\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010A\u001a\u00020\n2\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\bL\u0010MJ;\u0010N\u001a\u0004\u0018\u00010\u00072\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00100\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\bN\u0010OJ?\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\n2\u0006\u00107\u001a\u00020\n2\u0006\u0010P\u001a\u00020:H\u0002¢\u0006\u0004\bQ\u0010RJ1\u0010S\u001a\u00020$2\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00100\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\bS\u0010TJA\u0010U\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0006\u0010P\u001a\u00020:H\u0002¢\u0006\u0004\bU\u0010RJ#\u0010X\u001a\u00020\u00152\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150VH\u0002¢\u0006\u0004\bX\u0010YJ1\u0010Z\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\bZ\u0010\u001cJ7\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u00107\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b[\u0010\\J3\u0010_\u001a\u00020\n2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V2\u0006\u0010]\u001a\u00020\n2\u0006\u0010^\u001a\u00020:H\u0002¢\u0006\u0004\b_\u0010`JC\u0010b\u001a\u00020\n2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010a\u001a\u00020\n2\u0006\u0010^\u001a\u00020:H\u0002¢\u0006\u0004\bb\u0010cJw\u0010g\u001a\u00020\n2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010a\u001a\u00020\n2\u0006\u0010d\u001a\u00020\n2\u0006\u0010^\u001a\u00020:2\u0014\u0010f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060e2\u0014\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060eH\u0002¢\u0006\u0004\bg\u0010hJG\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010(\u001a\u00020\n2\u0006\u00107\u001a\u00020\n2\u0006\u0010i\u001a\u00028\u00002\u0006\u0010j\u001a\u00020:H\u0002¢\u0006\u0004\bk\u0010=J%\u0010m\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060l2\u0006\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\nH\u0000¢\u0006\u0004\bo\u0010\u000fJ\u0015\u0010p\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\br\u0010sJ\u001d\u0010t\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>H\u0016¢\u0006\u0004\bt\u0010uJ\u001f\u0010r\u001a\u00020$2\u0006\u00107\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\br\u0010vJ%\u0010t\u001a\u00020\u00152\u0006\u00107\u001a\u00020\n2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>H\u0016¢\u0006\u0004\bt\u0010wJ\u0018\u0010x\u001a\u00028\u00002\u0006\u00107\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\bx\u0010yJ\u0017\u0010z\u001a\u00028\u00002\u0006\u00107\u001a\u00020\nH\u0016¢\u0006\u0004\bz\u0010yJ\u001d\u0010{\u001a\u00020\u00152\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>H\u0016¢\u0006\u0004\b{\u0010uJ!\u0010|\u001a\u00020\u00152\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150V¢\u0006\u0004\b|\u0010YJ \u0010}\u001a\u00028\u00002\u0006\u00107\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b}\u0010~J\u0019\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u007fH\u0096\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0019\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u0001H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J \u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u00012\u0006\u00107\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0083\u0001\u0010nR\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\"\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bz\u0010\u0088\u0001R&\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0089\u0001\u0010U\u001a\u0005\b\u008a\u0001\u0010\u000f\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0019\u0010\u008f\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bi\u0010\u008e\u0001R<\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0011\u0010\u0090\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0006\b\u0091\u0001\u0010\u0088\u0001\u001a\u0005\b\u0092\u0001\u0010 R8\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000f\u0010\u0090\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0006\b\u0093\u0001\u0010\u0088\u0001\u001a\u0005\b\u0094\u0001\u0010 R'\u0010\u0010\u001a\u00020\n2\u0007\u0010\u0090\u0001\u001a\u00020\n8\u0016@RX\u0096\u000e¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010U\u001a\u0005\b\u0087\u0001\u0010\u000f¨\u0006\u0096\u0001"}, d2 = {"Lg0/i;", "E", "Lkotlin/collections/AbstractMutableList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g$a;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "vector", "", "", "vectorRoot", "vectorTail", "", "rootShift", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;[Ljava/lang/Object;[Ljava/lang/Object;I)V", "l0", "()I", "size", "r0", "(I)I", "q0", "buffer", "", "w", "([Ljava/lang/Object;)Z", "z", "([Ljava/lang/Object;)[Ljava/lang/Object;", "distance", "B", "([Ljava/lang/Object;I)[Ljava/lang/Object;", "element", "F", "(Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "root", "filledTail", "newTail", "", "Q", "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)V", "tail", "shift", "S", "([Ljava/lang/Object;[Ljava/lang/Object;I)[Ljava/lang/Object;", "bufferIndex", "", "sourceIterator", "j", "([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;", "rootSize", "buffers", "O", "([Ljava/lang/Object;I[[Ljava/lang/Object;)[Ljava/lang/Object;", "buffersIterator", "M", "([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;", "index", "t", "([Ljava/lang/Object;ILjava/lang/Object;)V", "Lg0/f;", "elementCarry", "s", "([Ljava/lang/Object;IILjava/lang/Object;Lg0/f;)[Ljava/lang/Object;", "", "elements", "rightShift", "nullBuffers", "nextBuffer", "q", "(Ljava/util/Collection;II[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "startLeafIndex", "o0", "(II[[Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;", "startBuffer", "startBufferSize", "p0", "(Ljava/util/Collection;I[Ljava/lang/Object;I[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "i", "(I)[Ljava/lang/Object;", "i0", "([Ljava/lang/Object;III)Ljava/lang/Object;", "tailCarry", "h0", "([Ljava/lang/Object;IILg0/f;)[Ljava/lang/Object;", "J", "([Ljava/lang/Object;II)V", "I", "Lkotlin/Function1;", "predicate", "Y", "(Lkotlin/jvm/functions/Function1;)Z", "j0", "G", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "tailSize", "bufferRef", "c0", "(Lkotlin/jvm/functions/Function1;ILg0/f;)I", "bufferSize", "X", "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;ILg0/f;)I", "toBufferSize", "", "recyclableBuffers", "U", "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;IILg0/f;Ljava/util/List;Ljava/util/List;)I", "e", "oldElementCarry", "m0", "", "x", "(I)Ljava/util/ListIterator;", "l", "build", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "add", "(Ljava/lang/Object;)Z", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/lang/Object;)V", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "c", "removeAll", "e0", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "a", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "b", "[Ljava/lang/Object;", "d", "n", "n0", "(I)V", "Li0/f;", "Li0/f;", "ownership", "value", "f", "m", "g", "o", "h", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPersistentVectorBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentVectorBuilder.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,995:1\n34#2,4:996\n34#2,4:1000\n34#2,4:1005\n34#2,4:1009\n34#2,4:1013\n1#3:1004\n*S KotlinDebug\n*F\n+ 1 PersistentVectorBuilder.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder\n*L\n242#1:996,4\n243#1:1000,4\n480#1:1005,4\n746#1:1009,4\n769#1:1013,4\n*E\n"})
public final class i<E> extends AbstractMutableList<E> implements g.a<E> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f96754i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.external.kotlinx.collections.immutable.g<? extends E> f96755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Object[] f96756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private Object[] f96757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f96758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private i0.f f96759e = new i0.f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private Object[] f96760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private Object[] f96761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f96762h;

    public i(@qd.l androidx.compose.runtime.external.kotlinx.collections.immutable.g<? extends E> gVar, @qd.m Object[] objArr, @qd.l Object[] objArr2, int i10) {
        this.f96755a = gVar;
        this.f96756b = objArr;
        this.f96757c = objArr2;
        this.f96758d = i10;
        this.f96760f = objArr;
        this.f96761g = objArr2;
        this.f96762h = gVar.size();
    }

    private final Object[] B(Object[] objArr, int i10) {
        if (w(objArr)) {
            ArraysKt.B0(objArr, objArr, i10, 0, 32 - i10);
            return objArr;
        }
        Object[] objArrE = E();
        ArraysKt.B0(objArr, objArrE, i10, 0, 32 - i10);
        return objArrE;
    }

    private final Object[] E() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f96759e;
        return objArr;
    }

    private final Object[] F(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f96759e;
        return objArr;
    }

    private final Object[] G(Object[] objArr, int i10, int i11) {
        if (!(i11 >= 0)) {
            z5.d("shift should be positive");
        }
        if (i11 == 0) {
            return objArr;
        }
        int iA = o.a(i10, i11);
        Object obj = objArr[iA];
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objG = G((Object[]) obj, i10, i11 - 5);
        if (iA < 31) {
            int i12 = iA + 1;
            if (objArr[i12] != null) {
                if (w(objArr)) {
                    ArraysKt.M1(objArr, null, i12, 32);
                }
                Object[] objArrE = E();
                ArraysKt.B0(objArr, objArrE, 0, 0, i12);
                objArr = objArrE;
            }
        }
        if (objG == objArr[iA]) {
            return objArr;
        }
        Object[] objArrZ = z(objArr);
        objArrZ[iA] = objG;
        return objArrZ;
    }

    private final Object[] I(Object[] objArr, int i10, int i11, f fVar) {
        Object[] objArrI;
        int iA = o.a(i11 - 1, i10);
        if (i10 == 5) {
            fVar.b(objArr[iA]);
            objArrI = null;
        } else {
            Object obj = objArr[iA];
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrI = I((Object[]) obj, i10 - 5, i11, fVar);
        }
        if (objArrI == null && iA == 0) {
            return null;
        }
        Object[] objArrZ = z(objArr);
        objArrZ[iA] = objArrI;
        return objArrZ;
    }

    private final void J(Object[] objArr, int i10, int i11) {
        if (i11 == 0) {
            this.f96760f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f96761g = objArr;
            this.f96762h = i10;
            this.f96758d = i11;
            return;
        }
        f fVar = new f(null);
        Intrinsics.m(objArr);
        Object[] objArrI = I(objArr, i11, i10, fVar);
        Intrinsics.m(objArrI);
        Object objA = fVar.a();
        Intrinsics.n(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f96761g = (Object[]) objA;
        this.f96762h = i10;
        if (objArrI[1] == null) {
            this.f96760f = (Object[]) objArrI[0];
            this.f96758d = i11 - 5;
        } else {
            this.f96760f = objArrI;
            this.f96758d = i11;
        }
    }

    private final Object[] M(Object[] objArr, int i10, int i11, Iterator<Object[]> it) {
        if (!it.hasNext()) {
            z5.d("invalid buffersIterator");
        }
        if (!(i11 >= 0)) {
            z5.d("negative shift");
        }
        if (i11 == 0) {
            return it.next();
        }
        Object[] objArrZ = z(objArr);
        int iA = o.a(i10, i11);
        int i12 = i11 - 5;
        objArrZ[iA] = M((Object[]) objArrZ[iA], i10, i12, it);
        while (true) {
            iA++;
            if (iA >= 32 || !it.hasNext()) {
                break;
            }
            objArrZ[iA] = M((Object[]) objArrZ[iA], 0, i12, it);
        }
        return objArrZ;
    }

    private final Object[] O(Object[] objArr, int i10, Object[][] objArr2) {
        Iterator<Object[]> itA = ArrayIteratorKt.a(objArr2);
        int i11 = i10 >> 5;
        int i12 = this.f96758d;
        Object[] objArrM = i11 < (1 << i12) ? M(objArr, i10, i12, itA) : z(objArr);
        while (itA.hasNext()) {
            this.f96758d += 5;
            objArrM = F(objArrM);
            int i13 = this.f96758d;
            M(objArrM, 1 << i13, i13, itA);
        }
        return objArrM;
    }

    private final void Q(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int iB = b() >> 5;
        int i10 = this.f96758d;
        if (iB > (1 << i10)) {
            this.f96760f = S(F(objArr), objArr2, this.f96758d + 5);
            this.f96761g = objArr3;
            this.f96758d += 5;
            this.f96762h = b() + 1;
            return;
        }
        if (objArr == null) {
            this.f96760f = objArr2;
            this.f96761g = objArr3;
            this.f96762h = b() + 1;
        } else {
            this.f96760f = S(objArr, objArr2, i10);
            this.f96761g = objArr3;
            this.f96762h = b() + 1;
        }
    }

    private final Object[] S(Object[] objArr, Object[] objArr2, int i10) {
        int iA = o.a(b() - 1, i10);
        Object[] objArrZ = z(objArr);
        if (i10 == 5) {
            objArrZ[iA] = objArr2;
            return objArrZ;
        }
        objArrZ[iA] = S((Object[]) objArrZ[iA], objArr2, i10 - 5);
        return objArrZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int U(Function1<? super E, Boolean> function1, Object[] objArr, int i10, int i11, f fVar, List<Object[]> list, List<Object[]> list2) {
        if (w(objArr)) {
            list.add(objArr);
        }
        Object objA = fVar.a();
        Intrinsics.n(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) objA;
        Object[] objArrRemove = objArr2;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (!function1.invoke(obj).booleanValue()) {
                if (i11 == 32) {
                    objArrRemove = !list.isEmpty() ? list.remove(list.size() - 1) : E();
                    i11 = 0;
                }
                objArrRemove[i11] = obj;
                i11++;
            }
        }
        fVar.b(objArrRemove);
        if (objArr2 != fVar.a()) {
            list2.add(objArr2);
        }
        return i11;
    }

    private final int X(Function1<? super E, Boolean> function1, Object[] objArr, int i10, f fVar) {
        Object[] objArrZ = objArr;
        int i11 = i10;
        boolean z10 = false;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (function1.invoke(obj).booleanValue()) {
                if (!z10) {
                    objArrZ = z(objArr);
                    z10 = true;
                    i11 = i12;
                }
            } else if (z10) {
                objArrZ[i11] = obj;
                i11++;
            }
        }
        fVar.b(objArrZ);
        return i11;
    }

    private final boolean Y(Function1<? super E, Boolean> function1) {
        Object[] objArrM;
        int iQ0 = q0();
        f fVar = new f(null);
        if (this.f96760f == null) {
            return c0(function1, iQ0, fVar) != iQ0;
        }
        ListIterator<Object[]> listIteratorX = x(0);
        int iX = 32;
        while (iX == 32 && listIteratorX.hasNext()) {
            iX = X(function1, listIteratorX.next(), 32, fVar);
        }
        if (iX == 32) {
            listIteratorX.hasNext();
            int iC0 = c0(function1, iQ0, fVar);
            if (iC0 == 0) {
                J(this.f96760f, b(), this.f96758d);
            }
            return iC0 != iQ0;
        }
        int iPreviousIndex = listIteratorX.previousIndex() << 5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iU = iX;
        while (listIteratorX.hasNext()) {
            iU = U(function1, listIteratorX.next(), 32, iU, fVar, arrayList2, arrayList);
        }
        int iU2 = U(function1, this.f96761g, iQ0, iU, fVar, arrayList2, arrayList);
        Object objA = fVar.a();
        Intrinsics.n(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) objA;
        ArraysKt.M1(objArr, null, iU2, 32);
        if (arrayList.isEmpty()) {
            objArrM = this.f96760f;
            Intrinsics.m(objArrM);
        } else {
            objArrM = M(this.f96760f, iPreviousIndex, this.f96758d, arrayList.iterator());
        }
        int size = iPreviousIndex + (arrayList.size() << 5);
        this.f96760f = j0(objArrM, size);
        this.f96761g = objArr;
        this.f96762h = size + iU2;
        return true;
    }

    private static final boolean a0(Collection collection, Object obj) {
        return collection.contains(obj);
    }

    private final int c0(Function1<? super E, Boolean> function1, int i10, f fVar) {
        int iX = X(function1, this.f96761g, i10, fVar);
        if (iX == i10) {
            return i10;
        }
        Object objA = fVar.a();
        Intrinsics.n(objA, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) objA;
        ArraysKt.M1(objArr, null, iX, i10);
        this.f96761g = objArr;
        this.f96762h = b() - (i10 - iX);
        return iX;
    }

    public static boolean e(Collection collection, Object obj) {
        return collection.contains(obj);
    }

    private final Object[] h0(Object[] objArr, int i10, int i11, f fVar) {
        int iA = o.a(i11, i10);
        if (i10 == 0) {
            Object obj = objArr[iA];
            Object[] objArrZ = z(objArr);
            ArraysKt.B0(objArr, objArrZ, iA, iA + 1, 32);
            objArrZ[31] = fVar.a();
            fVar.b(obj);
            return objArrZ;
        }
        int iA2 = objArr[31] == null ? o.a(l0() - 1, i10) : 31;
        Object[] objArrZ2 = z(objArr);
        int i12 = i10 - 5;
        int i13 = iA + 1;
        if (i13 <= iA2) {
            while (true) {
                Object obj2 = objArrZ2[iA2];
                Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrZ2[iA2] = h0((Object[]) obj2, i12, 0, fVar);
                if (iA2 == i13) {
                    break;
                }
                iA2--;
            }
        }
        Object obj3 = objArrZ2[iA];
        Intrinsics.n(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrZ2[iA] = h0((Object[]) obj3, i12, i11, fVar);
        return objArrZ2;
    }

    private final Object[] i(int i10) {
        if (l0() <= i10) {
            return this.f96761g;
        }
        Object[] objArr = this.f96760f;
        Intrinsics.m(objArr);
        for (int i11 = this.f96758d; i11 > 0; i11 -= 5) {
            Object[] objArr2 = objArr[o.a(i10, i11)];
            Intrinsics.n(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object i0(Object[] objArr, int i10, int i11, int i12) {
        int iB = b() - i10;
        if (iB == 1) {
            Object obj = this.f96761g[0];
            J(objArr, i10, i11);
            return obj;
        }
        Object[] objArr2 = this.f96761g;
        Object obj2 = objArr2[i12];
        Object[] objArrZ = z(objArr2);
        ArraysKt.B0(objArr2, objArrZ, i12, i12 + 1, iB);
        objArrZ[iB - 1] = null;
        this.f96760f = objArr;
        this.f96761g = objArrZ;
        this.f96762h = (i10 + iB) - 1;
        this.f96758d = i11;
        return obj2;
    }

    private final Object[] j(Object[] objArr, int i10, Iterator<? extends Object> it) {
        while (i10 < 32 && it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return objArr;
    }

    private final Object[] j0(Object[] objArr, int i10) {
        if (!((i10 & 31) == 0)) {
            z5.d("invalid size");
        }
        if (i10 == 0) {
            this.f96758d = 0;
            return null;
        }
        int i11 = i10 - 1;
        while (true) {
            int i12 = this.f96758d;
            if ((i11 >> i12) != 0) {
                return G(objArr, i11, i12);
            }
            this.f96758d = i12 - 5;
            Object[] objArr2 = objArr[0];
            Intrinsics.n(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
    }

    private final int l0() {
        if (b() <= 32) {
            return 0;
        }
        return o.d(b());
    }

    private final Object[] m0(Object[] objArr, int i10, int i11, E e10, f fVar) {
        int iA = o.a(i11, i10);
        Object[] objArrZ = z(objArr);
        if (i10 != 0) {
            Object obj = objArrZ[iA];
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrZ[iA] = m0((Object[]) obj, i10 - 5, i11, e10, fVar);
            return objArrZ;
        }
        if (objArrZ != objArr) {
            ((AbstractList) this).modCount++;
        }
        fVar.b(objArrZ[iA]);
        objArrZ[iA] = e10;
        return objArrZ;
    }

    private final Object[] o0(int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        if (this.f96760f == null) {
            throw new IllegalStateException("root is null");
        }
        ListIterator<Object[]> listIteratorX = x(l0() >> 5);
        while (listIteratorX.previousIndex() != i10) {
            Object[] objArrPrevious = listIteratorX.previous();
            ArraysKt.B0(objArrPrevious, objArr2, 0, 32 - i11, 32);
            objArr2 = B(objArrPrevious, i11);
            i12--;
            objArr[i12] = objArr2;
        }
        return listIteratorX.previous();
    }

    private final void p0(Collection<? extends E> collection, int i10, Object[] objArr, int i11, Object[][] objArr2, int i12, Object[] objArr3) {
        Object[] objArrE;
        if (!(i12 >= 1)) {
            z5.d("requires at least one nullBuffer");
        }
        Object[] objArrZ = z(objArr);
        objArr2[0] = objArrZ;
        int i13 = i10 & 31;
        int size = ((collection.size() + i10) - 1) & 31;
        int i14 = (i11 - i13) + size;
        if (i14 < 32) {
            ArraysKt.B0(objArrZ, objArr3, size + 1, i13, i11);
        } else {
            int i15 = i14 - 31;
            if (i12 == 1) {
                objArrE = objArrZ;
            } else {
                objArrE = E();
                i12--;
                objArr2[i12] = objArrE;
            }
            int i16 = i11 - i15;
            ArraysKt.B0(objArrZ, objArr3, 0, i16, i11);
            ArraysKt.B0(objArrZ, objArrE, size + 1, i13, i16);
            objArr3 = objArrE;
        }
        Iterator<? extends E> it = collection.iterator();
        j(objArrZ, i13, it);
        for (int i17 = 1; i17 < i12; i17++) {
            Object[] objArrE2 = E();
            j(objArrE2, 0, it);
            objArr2[i17] = objArrE2;
        }
        j(objArr3, 0, it);
    }

    private final void q(Collection<? extends E> collection, int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        Object[] objArr3;
        if (this.f96760f == null) {
            throw new IllegalStateException("root is null");
        }
        int i13 = i10 >> 5;
        Object[] objArrO0 = o0(i13, i11, objArr, i12, objArr2);
        int iL0 = i12 - (((l0() >> 5) - 1) - i13);
        if (iL0 < i12) {
            Object[] objArr4 = objArr[iL0];
            Intrinsics.m(objArr4);
            objArr3 = objArr4;
        } else {
            objArr3 = objArr2;
        }
        p0(collection, i10, objArrO0, 32, objArr, iL0, objArr3);
    }

    private final int q0() {
        return r0(b());
    }

    private final int r0(int i10) {
        return i10 <= 32 ? i10 : i10 - o.d(i10);
    }

    private final Object[] s(Object[] objArr, int i10, int i11, Object obj, f fVar) {
        Object obj2;
        int iA = o.a(i11, i10);
        if (i10 == 0) {
            fVar.b(objArr[31]);
            Object[] objArrZ = z(objArr);
            ArraysKt.B0(objArr, objArrZ, iA + 1, iA, 31);
            objArrZ[iA] = obj;
            return objArrZ;
        }
        Object[] objArrZ2 = z(objArr);
        int i12 = i10 - 5;
        Object obj3 = objArrZ2[iA];
        Intrinsics.n(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrZ2[iA] = s((Object[]) obj3, i12, i11, obj, fVar);
        while (true) {
            iA++;
            if (iA >= 32 || (obj2 = objArrZ2[iA]) == null) {
                break;
            }
            Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrZ2[iA] = s((Object[]) obj2, i12, 0, fVar.a(), fVar);
        }
        return objArrZ2;
    }

    private final void t(Object[] objArr, int i10, E e10) {
        int iQ0 = q0();
        Object[] objArrZ = z(this.f96761g);
        if (iQ0 < 32) {
            ArraysKt.B0(this.f96761g, objArrZ, i10 + 1, i10, iQ0);
            objArrZ[i10] = e10;
            this.f96760f = objArr;
            this.f96761g = objArrZ;
            this.f96762h = b() + 1;
            return;
        }
        Object[] objArr2 = this.f96761g;
        Object obj = objArr2[31];
        ArraysKt.B0(objArr2, objArrZ, i10 + 1, i10, 31);
        objArrZ[i10] = e10;
        Q(objArr, objArrZ, F(obj));
    }

    private final boolean w(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f96759e;
    }

    private final ListIterator<Object[]> x(int i10) {
        Object[] objArr = this.f96760f;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iL0 = l0() >> 5;
        i0.e.b(i10, iL0);
        int i11 = this.f96758d;
        return i11 == 0 ? new l(objArr, i10) : new n(objArr, i10, iL0, i11 / 5);
    }

    private final Object[] z(Object[] objArr) {
        if (objArr == null) {
            return E();
        }
        if (w(objArr)) {
            return objArr;
        }
        Object[] objArrE = E();
        int length = objArr.length;
        ArraysKt.K0(objArr, objArrE, 0, 0, length > 32 ? 32 : length, 6, null);
        return objArrE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        i0.e.b(i10, b());
        if (i10 == b()) {
            add(e10);
            return;
        }
        ((AbstractList) this).modCount++;
        int iL0 = l0();
        if (i10 >= iL0) {
            t(this.f96760f, i10 - iL0, e10);
            return;
        }
        f fVar = new f(null);
        Object[] objArr = this.f96760f;
        Intrinsics.m(objArr);
        t(s(objArr, this.f96758d, i10, e10, fVar), 0, fVar.a());
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, @qd.l Collection<? extends E> collection) {
        i<E> iVar;
        Collection<? extends E> collection2;
        Object[] objArrE;
        i0.e.b(i10, b());
        if (i10 == b()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i11 = (i10 >> 5) << 5;
        int size = ((collection.size() + (b() - i11)) - 1) / 32;
        if (size == 0) {
            int i12 = i10 & 31;
            int size2 = ((collection.size() + i10) - 1) & 31;
            Object[] objArr = this.f96761g;
            Object[] objArrZ = z(objArr);
            ArraysKt.B0(objArr, objArrZ, size2 + 1, i12, q0());
            j(objArrZ, i12, collection.iterator());
            this.f96761g = objArrZ;
            this.f96762h = collection.size() + b();
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iQ0 = q0();
        int iR0 = r0(collection.size() + b());
        if (i10 >= l0()) {
            objArrE = E();
            iVar = this;
            collection2 = collection;
            iVar.p0(collection2, i10, this.f96761g, iQ0, objArr2, size, objArrE);
            objArr2 = objArr2;
        } else {
            iVar = this;
            collection2 = collection;
            if (iR0 > iQ0) {
                int i13 = iR0 - iQ0;
                Object[] objArrB = B(iVar.f96761g, i13);
                iVar.q(collection2, i10, i13, objArr2, size, objArrB);
                objArr2 = objArr2;
                objArrE = objArrB;
            } else {
                Object[] objArr3 = iVar.f96761g;
                objArrE = E();
                int i14 = iQ0 - iR0;
                ArraysKt.B0(objArr3, objArrE, 0, i14, iQ0);
                int i15 = 32 - i14;
                Object[] objArrB2 = B(iVar.f96761g, i15);
                int i16 = size - 1;
                objArr2[i16] = objArrB2;
                iVar.q(collection2, i10, i15, objArr2, i16, objArrB2);
                iVar = iVar;
                collection2 = collection2;
            }
        }
        iVar.f96760f = O(iVar.f96760f, i11, objArr2);
        iVar.f96761g = objArrE;
        iVar.f96762h = collection2.size() + b();
        return true;
    }

    @Override // kotlin.collections.AbstractMutableList
    public int b() {
        return this.f96762h;
    }

    @Override // kotlin.collections.AbstractMutableList
    public E c(int i10) {
        i0.e.a(i10, b());
        ((AbstractList) this).modCount++;
        int iL0 = l0();
        if (i10 >= iL0) {
            return (E) i0(this.f96760f, iL0, this.f96758d, i10 - iL0);
        }
        f fVar = new f(this.f96761g[0]);
        Object[] objArr = this.f96760f;
        Intrinsics.m(objArr);
        i0(h0(objArr, this.f96758d, i10, fVar), iL0, this.f96758d, 0);
        return (E) fVar.a();
    }

    public final boolean e0(@qd.l Function1<? super E, Boolean> function1) {
        boolean zY = Y(function1);
        if (zY) {
            ((AbstractList) this).modCount++;
        }
        return zY;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        i0.e.a(i10, b());
        return (E) i(i10)[i10 & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @qd.l
    public Iterator<E> iterator() {
        return listIterator(0);
    }

    public final int l() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    @qd.l
    public ListIterator<E> listIterator(int i10) {
        i0.e.b(i10, b());
        return new k(this, i10);
    }

    @qd.m
    public final Object[] m() {
        return this.f96760f;
    }

    public final int n() {
        return this.f96758d;
    }

    public final void n0(int i10) {
        this.f96758d = i10;
    }

    @qd.l
    public final Object[] o() {
        return this.f96761g;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@qd.l final Collection<?> collection) {
        return e0(new Function1() { // from class: g0.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(i.e(collection, obj));
            }
        });
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        i0.e.a(i10, b());
        if (l0() > i10) {
            f fVar = new f(null);
            Object[] objArr = this.f96760f;
            Intrinsics.m(objArr);
            this.f96760f = m0(objArr, this.f96758d, i10, e10, fVar);
            return (E) fVar.a();
        }
        Object[] objArrZ = z(this.f96761g);
        if (objArrZ != this.f96761g) {
            ((AbstractList) this).modCount++;
        }
        int i11 = i10 & 31;
        E e11 = (E) objArrZ[i11];
        objArrZ[i11] = e10;
        this.f96761g = objArrZ;
        return e11;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.f.a
    @qd.l
    public androidx.compose.runtime.external.kotlinx.collections.immutable.g<E> build() {
        g gVar;
        Object[] objArr = this.f96760f;
        if (objArr == this.f96756b && this.f96761g == this.f96757c) {
            gVar = this.f96755a;
        } else {
            this.f96759e = new i0.f();
            this.f96756b = objArr;
            Object[] objArr2 = this.f96761g;
            this.f96757c = objArr2;
            if (objArr != null) {
                Object[] objArr3 = this.f96760f;
                Intrinsics.m(objArr3);
                gVar = new g(objArr3, this.f96761g, b(), this.f96758d);
            } else if (objArr2.length == 0) {
                gVar = o.b();
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.f96761g, b());
                Intrinsics.o(objArrCopyOf, "copyOf(...)");
                gVar = new m(objArrCopyOf);
            }
        }
        this.f96755a = gVar;
        return (androidx.compose.runtime.external.kotlinx.collections.immutable.g<E>) gVar;
    }

    @Override // java.util.AbstractList, java.util.List
    @qd.l
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        ((AbstractList) this).modCount++;
        int iQ0 = q0();
        if (iQ0 < 32) {
            Object[] objArrZ = z(this.f96761g);
            objArrZ[iQ0] = e10;
            this.f96761g = objArrZ;
            this.f96762h = b() + 1;
        } else {
            Q(this.f96760f, this.f96761g, F(e10));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@qd.l Collection<? extends E> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iQ0 = q0();
        Iterator<? extends E> it = collection.iterator();
        if (32 - iQ0 >= collection.size()) {
            Object[] objArrZ = z(this.f96761g);
            j(objArrZ, iQ0, it);
            this.f96761g = objArrZ;
            this.f96762h = collection.size() + b();
        } else {
            int size = ((collection.size() + iQ0) - 1) / 32;
            Object[][] objArr = new Object[size][];
            Object[] objArrZ2 = z(this.f96761g);
            j(objArrZ2, iQ0, it);
            objArr[0] = objArrZ2;
            for (int i10 = 1; i10 < size; i10++) {
                Object[] objArrE = E();
                j(objArrE, 0, it);
                objArr[i10] = objArrE;
            }
            this.f96760f = O(this.f96760f, l0(), objArr);
            Object[] objArrE2 = E();
            j(objArrE2, 0, it);
            this.f96761g = objArrE2;
            this.f96762h = collection.size() + b();
        }
        return true;
    }
}