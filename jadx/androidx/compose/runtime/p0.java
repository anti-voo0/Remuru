package androidx.compose.runtime;

import android.os.Trace;
import androidx.compose.runtime.m1;
import androidx.compose.runtime.n1;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Composition.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ª\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u001b\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u001a\u001a\u00020\u00172\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0002\b\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ*\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0002\b\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J\"\u0010!\u001a\u00020\u00172\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0002\b\u0018H\u0002¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0017H\u0002¢\u0006\u0004\b&\u0010#J\u000f\u0010'\u001a\u00020\u0017H\u0002¢\u0006\u0004\b'\u0010#J\u000f\u0010(\u001a\u00020\u0017H\u0002¢\u0006\u0004\b(\u0010#J\u001f\u0010,\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u001cH\u0002¢\u0006\u0004\b,\u0010-J%\u00100\u001a\u00020\u00172\f\u0010/\u001a\b\u0012\u0004\u0012\u00020)0.2\u0006\u0010+\u001a\u00020\u001cH\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0017H\u0002¢\u0006\u0004\b2\u0010#J\u0017\u00103\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00172\u0006\u00105\u001a\u00020\u0013H\u0002¢\u0006\u0004\b6\u00107JE\u00108\u001a\u00028\u0000\"\u0004\b\u0000\u001082-\u0010>\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020)0:¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(5\u0012\u0004\u0012\u00028\u000009H\u0082\b¢\u0006\u0004\b8\u0010?J$\u0010@\u001a\u00028\u0000\"\u0004\b\u0000\u001082\f\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0082\b¢\u0006\u0004\b@\u0010AJ!\u0010D\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020;2\b\u0010C\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\bD\u0010EJ)\u0010I\u001a\u00020H2\u0006\u0010B\u001a\u00020;2\u0006\u0010G\u001a\u00020F2\b\u0010C\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\bI\u0010JJ\u001b\u0010K\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020)0:H\u0002¢\u0006\u0004\bK\u0010LJ$\u0010M\u001a\u00028\u0000\"\u0004\b\u0000\u001082\f\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0082\b¢\u0006\u0004\bM\u0010AJ\u0011\u0010O\u001a\u0004\u0018\u00010NH\u0002¢\u0006\u0004\bO\u0010PJ\"\u0010Q\u001a\u00020\u00172\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0002\b\u0018H\u0016¢\u0006\u0004\bQ\u0010\u001bJ\"\u0010R\u001a\u00020\u00172\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0002\b\u0018H\u0016¢\u0006\u0004\bR\u0010\u001bJ\"\u0010S\u001a\u00020\u001e2\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0002\b\u0018H\u0016¢\u0006\u0004\bS\u0010TJ\"\u0010U\u001a\u00020\u001e2\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0002\b\u0018H\u0016¢\u0006\u0004\bU\u0010TJ\u001f\u0010Y\u001a\u00020\u00172\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010VH\u0000¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\\2\u0006\u0010[\u001a\u00020NH\u0016¢\u0006\u0004\b]\u0010^J\u0015\u0010a\u001a\u00020\u00172\u0006\u0010`\u001a\u00020_¢\u0006\u0004\ba\u0010bJ\"\u0010c\u001a\u00020\u00172\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0002\b\u0018H\u0017¢\u0006\u0004\bc\u0010\u001bJ\u000f\u0010d\u001a\u00020\u0017H\u0000¢\u0006\u0004\bd\u0010#J\u000f\u0010e\u001a\u00020\u0017H\u0016¢\u0006\u0004\be\u0010#J\u001d\u0010f\u001a\u00020\u00172\f\u0010/\u001a\b\u0012\u0004\u0012\u00020)0.H\u0016¢\u0006\u0004\bf\u0010gJ\u001d\u0010h\u001a\u00020\u001c2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020)0.H\u0016¢\u0006\u0004\bh\u0010iJ\u001d\u0010j\u001a\u00020\u00172\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\bj\u0010kJ)\u0010n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020)0m0l2\u0006\u0010G\u001a\u00020FH\u0000¢\u0006\u0004\bn\u0010oJ6\u0010q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020)0m0l2\u0012\u0010p\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\u001c09H\u0080\b¢\u0006\u0004\bq\u0010rJ\u0017\u0010s\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\bs\u00104J\u0017\u0010t\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\bt\u00104J\u000f\u0010u\u001a\u00020\u001cH\u0016¢\u0006\u0004\bu\u0010%J+\u0010x\u001a\u00020\u00172\u001a\u0010w\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020v\u0012\u0006\u0012\u0004\u0018\u00010v0m0lH\u0016¢\u0006\u0004\bx\u0010yJ\u0017\u0010|\u001a\u00020\u00172\u0006\u0010{\u001a\u00020zH\u0016¢\u0006\u0004\b|\u0010}J\u000f\u0010~\u001a\u00020\u0017H\u0016¢\u0006\u0004\b~\u0010#J\u000f\u0010\u007f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u007f\u0010#J\u0011\u0010\u0080\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\b\u0080\u0001\u0010#J\u0011\u0010\u0081\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\b\u0081\u0001\u0010#J\u0011\u0010\u0082\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\b\u0082\u0001\u0010#J\u0011\u0010\u0083\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\b\u0083\u0001\u0010#J;\u0010\u0087\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u0084\u00012\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00012\u0007\u0010\u0086\u0001\u001a\u00020_2\f\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J!\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0089\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J$\u0010\u008d\u0001\u001a\u00020H2\u0006\u0010B\u001a\u00020;2\b\u0010C\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001a\u0010\u008f\u0001\u001a\u00020\u00172\u0006\u0010B\u001a\u00020;H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J)\u0010\u0092\u0001\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u001082\r\u0010`\u001a\t\u0012\u0004\u0012\u00028\u00000\u0091\u0001H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\"\u0010\u0094\u0001\u001a\u00020\u00172\u0006\u0010C\u001a\u00020)2\u0006\u0010B\u001a\u00020;H\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u001f\u0010\u0097\u0001\u001a\u00020\u00172\u000b\u0010{\u001a\u0007\u0012\u0002\b\u00030\u0096\u0001H\u0000¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0011\u0010\u0099\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\b\u0099\u0001\u0010#J\u0012\u0010\u009a\u0001\u001a\u00020_H\u0000¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001a\u0010\b\u001a\u00020\u00078\u0007¢\u0006\u000f\n\u0005\bs\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0019\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bS\u0010\u009f\u0001R,\u0010£\u0001\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010)0 \u0001j\u000b\u0012\u0006\u0012\u0004\u0018\u00010)`¡\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bQ\u0010¢\u0001R\u001c\u0010¦\u0001\u001a\u00070)j\u0003`¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010¥\u0001R%\u0010«\u0001\u001a\n\u0012\u0005\u0012\u00030¨\u00010§\u00018\u0002X\u0082\u0004¢\u0006\u000e\n\u0005\bR\u0010©\u0001\u0012\u0005\bª\u0001\u0010#R$\u0010®\u0001\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\u0015\n\u0005\bU\u0010¬\u0001\u0012\u0005\b\u0084\u0001\u0010#\u001a\u0005\b\u00ad\u0001\u0010\u000fR\"\u0010°\u0001\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b]\u0010¯\u0001R\u001e\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00020;0±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010²\u0001R\u001e\u0010´\u0001\u001a\t\u0012\u0004\u0012\u00020;0±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010²\u0001R(\u0010¶\u0001\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u0096\u00010:8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¯\u0001R\u0016\u00105\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u0017\u0010º\u0001\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010¸\u0001R#\u0010¼\u0001\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010¯\u0001R$\u0010½\u0001\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020)0:8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b,\u0010¯\u0001R-\u0010Â\u0001\u001a\u00020\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u001c\n\u0004\b0\u0010Y\u0012\u0005\bÁ\u0001\u0010#\u001a\u0005\b¾\u0001\u0010%\"\u0006\b¿\u0001\u0010À\u0001R\u001b\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b6\u0010Ã\u0001R\u001b\u0010Æ\u0001\u001a\u0005\u0018\u00010Ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b2\u0010Å\u0001R\u001a\u0010È\u0001\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b$\u0010Ç\u0001R\u0018\u0010Ê\u0001\u001a\u00020_8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001a\u0010É\u0001R\u001f\u0010Ï\u0001\u001a\u00030Ë\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u001f\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001R\u0017\u0010Ò\u0001\u001a\u00030Ð\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010Ñ\u0001R\u001e\u0010Ô\u0001\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\u000f\n\u0006\b\u009a\u0001\u0010Ó\u0001\u001a\u0005\bÉ\u0001\u0010\u0012R\u0019\u0010Ö\u0001\u001a\u00020\u001c8\u0006¢\u0006\r\n\u0004\b\u0014\u0010Y\u001a\u0005\bÕ\u0001\u0010%R\u0017\u0010{\u001a\u00020_8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010É\u0001R2\u0010Û\u0001\u001a\r\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0002\b\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u000e\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0005\bÚ\u0001\u0010\u001bR\u0016\u0010Ý\u0001\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÜ\u0001\u0010%R\u001d\u0010à\u0001\u001a\b\u0012\u0004\u0012\u00020)0.8AX\u0080\u0004¢\u0006\b\u001a\u0006\bÞ\u0001\u0010ß\u0001R\u001d\u0010â\u0001\u001a\b\u0012\u0004\u0012\u00020)0.8AX\u0080\u0004¢\u0006\b\u001a\u0006\bá\u0001\u0010ß\u0001R\u001d\u0010å\u0001\u001a\b\u0012\u0004\u0012\u00020;0l8AX\u0080\u0004¢\u0006\b\u001a\u0006\bã\u0001\u0010ä\u0001R\u0016\u0010ç\u0001\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bæ\u0001\u0010%R\u0016\u0010è\u0001\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bè\u0001\u0010%R\u0016\u0010ê\u0001\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bé\u0001\u0010%R\u0016\u0010ë\u0001\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010%¨\u0006ì\u0001"}, d2 = {"Landroidx/compose/runtime/p0;", "Landroidx/compose/runtime/j1;", "Landroidx/compose/runtime/j7;", "Landroidx/compose/runtime/o6;", "Landroidx/compose/runtime/e1;", "Landroidx/compose/runtime/s5;", "Landroidx/compose/runtime/tooling/b0;", "Landroidx/compose/runtime/m0;", "parent", "Landroidx/compose/runtime/h;", "applier", "<init>", "(Landroidx/compose/runtime/m0;Landroidx/compose/runtime/h;)V", "Landroidx/compose/runtime/u7;", "y", "()Landroidx/compose/runtime/u7;", "Landroidx/compose/runtime/e3;", "x", "()Landroidx/compose/runtime/e3;", "Landroidx/compose/runtime/o;", "w", "()Landroidx/compose/runtime/o;", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "s", "(Lkotlin/jvm/functions/Function2;)V", "", "reusable", "Landroidx/compose/runtime/v5;", "t", "(ZLkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/v5;", "u", "C", "()V", "r", "()Z", "z", "A", "B", "", "value", "forgetConditionalScopes", "n", "(Ljava/lang/Object;Z)V", "", "values", "o", "(Ljava/util/Set;Z)V", "q", "W", "(Ljava/lang/Object;)V", "changes", "p", "(Landroidx/compose/runtime/o;)V", "T", "Lkotlin/Function1;", "Landroidx/compose/runtime/collection/i;", "Landroidx/compose/runtime/m6;", "Lkotlin/ParameterName;", "name", "block", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "S", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "scope", "instance", "g0", "(Landroidx/compose/runtime/m6;Ljava/lang/Object;)Z", "Landroidx/compose/runtime/g;", "anchor", "Landroidx/compose/runtime/g3;", "U", "(Landroidx/compose/runtime/m6;Landroidx/compose/runtime/g;Ljava/lang/Object;)Landroidx/compose/runtime/g3;", "e0", "()Landroidx/collection/r2;", "f0", "Landroidx/compose/runtime/tooling/s;", "Y", "()Landroidx/compose/runtime/tooling/s;", "c", "e", "b", "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/v5;", "f", "Landroidx/collection/j3;", "Landroidx/compose/runtime/g7;", "ignoreSet", "Z", "(Landroidx/collection/j3;)V", "observer", "Landroidx/compose/runtime/tooling/t;", "g", "(Landroidx/compose/runtime/tooling/s;)Landroidx/compose/runtime/tooling/t;", "", "key", "V", "(I)V", "u0", "h0", "dispose", "D0", "(Ljava/util/Set;)V", "s0", "(Ljava/util/Set;)Z", "C0", "(Lkotlin/jvm/functions/Function0;)V", "", "Lkotlin/Pair;", "D", "(Landroidx/compose/runtime/g;)Ljava/util/List;", "inGroup", "E", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "a", "G0", "A0", "Landroidx/compose/runtime/v4;", "references", "w0", "(Ljava/util/List;)V", "Landroidx/compose/runtime/u4;", "state", "r0", "(Landroidx/compose/runtime/u4;)V", "E0", "v0", "t0", "H0", "q0", "B0", "R", "to", "groupIndex", "y0", "(Landroidx/compose/runtime/j1;ILkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroidx/compose/runtime/p7;", "shouldPause", "x0", "(Landroidx/compose/runtime/p7;)Landroidx/compose/runtime/p7;", "h", "(Landroidx/compose/runtime/m6;Ljava/lang/Object;)Landroidx/compose/runtime/g3;", "d", "(Landroidx/compose/runtime/m6;)V", "Landroidx/compose/runtime/d1;", "i", "(Landroidx/compose/runtime/d1;)Ljava/lang/Object;", "b0", "(Ljava/lang/Object;Landroidx/compose/runtime/m6;)V", "Landroidx/compose/runtime/n1;", "a0", "(Landroidx/compose/runtime/n1;)V", "deactivate", "v", "()I", "Landroidx/compose/runtime/m0;", "N", "()Landroidx/compose/runtime/m0;", "Landroidx/compose/runtime/h;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/internal/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "pendingModifications", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "lock", "", "Landroidx/compose/runtime/f7;", "Ljava/util/Set;", "F", "abandonSet", "Landroidx/compose/runtime/u7;", "Q", "slotStorage", "Landroidx/collection/r2;", "observations", "Landroidx/collection/s2;", "Landroidx/collection/s2;", "invalidatedScopes", "conditionallyInvalidatedScopes", "j", "derivedStates", "k", "Landroidx/compose/runtime/o;", "l", "lateChanges", "m", "observationsProcessed", "invalidations", "O", "d0", "(Z)V", "P", "pendingInvalidScopes", "Landroidx/compose/runtime/p7;", "Landroidx/compose/runtime/w5;", "Landroidx/compose/runtime/w5;", "pendingPausedComposition", "Landroidx/compose/runtime/p0;", "invalidationDelegate", "I", "invalidationDelegateGroup", "Landroidx/compose/runtime/b1;", "Landroidx/compose/runtime/b1;", "M", "()Landroidx/compose/runtime/b1;", "observerHolder", "Landroidx/compose/runtime/internal/v0;", "Landroidx/compose/runtime/internal/v0;", "rememberManager", "Landroidx/compose/runtime/e3;", "composer", "X", "isRoot", "Lkotlin/jvm/functions/Function2;", "H", "()Lkotlin/jvm/functions/Function2;", "c0", "composable", "G", "areChildrenComposing", "L", "()Ljava/util/Set;", "observedObjects", "K", "derivedStateDependencies", "J", "()Ljava/util/List;", "conditionalScopes", "F0", "isComposing", "isDisposed", "z0", "hasPendingChanges", "hasInvalidations", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 5 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 6 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/RememberEventDispatcher\n+ 7 ScatterSetWrapper.kt\nandroidx/compose/runtime/collection/ScatterSetWrapperKt\n+ 8 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 9 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 12 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 13 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 14 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n+ 15 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n+ 16 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 17 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 18 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n*L\n1#1,1514:1\n1281#1,2:1543\n1447#1,3:1545\n1271#1,6:1549\n1451#1,2:1556\n1454#1:1565\n1283#1,4:1566\n1271#1,6:1571\n1281#1,2:2201\n1447#1,3:2203\n1271#1,6:2206\n1451#1,2:2213\n1454#1:2222\n1283#1,4:2223\n1281#1,2:2239\n1447#1,3:2241\n1451#1,2:2245\n1454#1:2254\n1283#1,4:2255\n1281#1,2:2342\n1447#1,3:2344\n1451#1,2:2348\n1454#1:2357\n1283#1,4:2358\n1281#1,2:2363\n1447#1,3:2365\n1451#1,2:2369\n1454#1:2378\n1283#1,4:2379\n1281#1,2:2384\n1447#1,3:2386\n1451#1,2:2397\n1454#1:2406\n1283#1,4:2407\n1447#1,3:2411\n1451#1,2:2415\n1454#1:2424\n26#2,4:1515\n33#2:1520\n33#2:1533\n33#2:1534\n33#2:1535\n33#2:1548\n33#2:1570\n33#2:1577\n33#2:1589\n33#2:1590\n33#2:2164\n33#2:2200\n33#2:2341\n33#2:2362\n33#2:2383\n33#2:2432\n33#2:2433\n33#2:2434\n33#2:2482\n1#3:1519\n1#3:1555\n1#3:2212\n1#3:2244\n1#3:2347\n1#3:2368\n1#3:2396\n1#3:2414\n49#4,4:1521\n49#4,4:1525\n49#4,4:1529\n49#4,4:1578\n49#4,4:2483\n106#5:1536\n35#5,5:1537\n107#5:1542\n129#5:2227\n35#5,5:2228\n130#5:2233\n92#6,7:1558\n92#6,7:1582\n92#6,7:2215\n92#6,7:2247\n92#6,7:2259\n92#6,7:2350\n92#6,7:2371\n92#6,7:2389\n92#6,7:2399\n92#6,7:2417\n92#6,7:2425\n92#6,7:2475\n92#6,7:2490\n41#7,3:1591\n46#7:1619\n48#7:1622\n41#7,3:1792\n46#7:1854\n48#7:1882\n231#8,3:1594\n200#8,7:1597\n211#8,3:1605\n214#8,9:1609\n234#8:1618\n200#8,16:1646\n217#8,6:1666\n200#8,16:1713\n217#8,6:1733\n231#8,3:1763\n200#8,7:1766\n211#8,3:1774\n214#8,9:1778\n234#8:1787\n231#8,3:1795\n200#8,7:1798\n211#8,3:1806\n214#8,2:1810\n231#8,3:1818\n200#8,7:1821\n211#8,3:1829\n214#8,9:1833\n234#8:1842\n217#8,6:1847\n234#8:1853\n231#8,3:1856\n200#8,7:1859\n211#8,3:1867\n214#8,9:1871\n234#8:1880\n200#8,7:1905\n211#8,3:1913\n214#8,2:1917\n217#8,6:1923\n200#8,7:1969\n211#8,3:1977\n214#8,2:1981\n217#8,6:1987\n200#8,16:2033\n217#8,6:2053\n200#8,7:2079\n211#8,3:2087\n214#8,2:2091\n217#8,6:2097\n231#8,3:2135\n200#8,7:2138\n211#8,3:2146\n214#8,9:2150\n234#8:2159\n231#8,3:2171\n200#8,7:2174\n211#8,3:2182\n214#8,9:2186\n234#8:2195\n200#8,16:2296\n217#8,6:2316\n231#8,3:2442\n200#8,7:2445\n211#8,3:2453\n214#8,9:2457\n234#8:2466\n1399#9:1604\n1270#9:1608\n1399#9:1631\n1270#9:1635\n1399#9:1698\n1270#9:1702\n1399#9:1773\n1270#9:1777\n1399#9:1805\n1270#9:1809\n1399#9:1828\n1270#9:1832\n1399#9:1866\n1270#9:1870\n1399#9:1891\n1270#9:1895\n1399#9:1912\n1270#9:1916\n1399#9:1955\n1270#9:1959\n1399#9:1976\n1270#9:1980\n1399#9:2019\n1270#9:2023\n1399#9:2086\n1270#9:2090\n1399#9:2114\n1270#9:2118\n1399#9:2145\n1270#9:2149\n1399#9:2181\n1270#9:2185\n1399#9:2282\n1270#9:2286\n1399#9:2452\n1270#9:2456\n1869#10,2:1620\n1869#10:1855\n1870#10:1881\n190#11:1623\n191#11,5:1639\n196#11,6:1673\n203#11:1689\n190#11:1690\n191#11,5:1706\n196#11,6:1740\n203#11:1756\n100#11,6:1757\n108#11,4:1788\n100#11,6:1812\n108#11,4:1843\n174#11:1883\n175#11,4:1899\n179#11,6:1930\n186#11:1946\n174#11:1947\n175#11,4:1963\n179#11,6:1994\n186#11:2010\n174#11:2011\n175#11,4:2027\n179#11,6:2060\n186#11:2076\n100#11,6:2129\n108#11,4:2160\n100#11,6:2165\n108#11,4:2196\n174#11:2274\n175#11,4:2290\n179#11,6:2323\n186#11:2339\n114#11:2435\n100#11,6:2436\n108#11,8:2467\n842#12:1624\n844#12:1638\n845#12,3:1679\n848#12:1688\n842#12:1691\n844#12:1705\n845#12,3:1746\n848#12:1755\n842#12:1884\n844#12:1898\n845#12,3:1936\n848#12:1945\n842#12:1948\n844#12:1962\n845#12,3:2000\n848#12:2009\n842#12:2012\n844#12:2026\n845#12,3:2066\n848#12:2075\n842#12:2275\n844#12:2289\n845#12,3:2329\n848#12:2338\n329#13,6:1625\n339#13,3:1632\n342#13,2:1636\n345#13,6:1682\n329#13,6:1692\n339#13,3:1699\n342#13,2:1703\n345#13,6:1749\n329#13,6:1885\n339#13,3:1892\n342#13,2:1896\n345#13,6:1939\n329#13,6:1949\n339#13,3:1956\n342#13,2:1960\n345#13,6:2003\n329#13,6:2013\n339#13,3:2020\n342#13,2:2024\n345#13,6:2069\n329#13,6:2276\n339#13,3:2283\n342#13,2:2287\n345#13,6:2332\n809#14,2:1644\n812#14,4:1662\n816#14:1672\n809#14,2:1711\n812#14,4:1729\n816#14:1739\n809#14,2:1903\n812#14,4:1919\n816#14:1929\n809#14,2:1967\n812#14,4:1983\n816#14:1993\n809#14,2:2031\n812#14,4:2049\n816#14:2059\n809#14,2:2077\n812#14,4:2093\n816#14:2103\n809#14,2:2294\n812#14,4:2312\n816#14:2322\n54#15:2104\n54#15:2121\n403#16,3:2105\n367#16,6:2108\n377#16,3:2115\n380#16,2:2119\n383#16,6:2122\n406#16:2128\n1416#17:2234\n1395#17,4:2235\n45#18,5:2266\n45#18,3:2271\n49#18:2340\n45#18,3:2487\n49#18:2497\n*S KotlinDebug\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl\n*L\n891#1:1543,2\n891#1:1545,3\n894#1:1549,6\n891#1:1556,2\n891#1:1565\n891#1:1566,4\n904#1:1571,6\n1162#1:2201,2\n1162#1:2203,3\n1163#1:2206,6\n1162#1:2213,2\n1162#1:2222\n1162#1:2223,4\n1176#1:2239,2\n1176#1:2241,3\n1176#1:2245,2\n1176#1:2254\n1176#1:2255,4\n1235#1:2342,2\n1235#1:2344,3\n1235#1:2348,2\n1235#1:2357\n1235#1:2358,4\n1244#1:2363,2\n1244#1:2365,3\n1244#1:2369,2\n1244#1:2378\n1244#1:2379,4\n1254#1:2384,2\n1254#1:2386,3\n1254#1:2397,2\n1254#1:2406\n1254#1:2407,4\n1282#1:2411,3\n1282#1:2415,2\n1282#1:2424\n505#1:1515,4\n690#1:1520\n780#1:1533\n790#1:1534\n807#1:1535\n892#1:1548\n902#1:1570\n911#1:1577\n957#1:1589\n980#1:1590\n1140#1:2164\n1149#1:2200\n1234#1:2341\n1243#1:2362\n1253#1:2383\n1303#1:2432\n1345#1:2433\n1379#1:2434\n1460#1:2482\n891#1:1555\n1162#1:2212\n1176#1:2244\n1235#1:2347\n1244#1:2368\n1254#1:2396\n1282#1:2414\n739#1:1521,4\n764#1:1525,4\n774#1:1529,4\n912#1:1578,4\n1461#1:2483,4\n814#1:1536\n814#1:1537,5\n814#1:1542\n1175#1:2227\n1175#1:2228,5\n1175#1:2233\n891#1:1558,7\n939#1:1582,7\n1162#1:2215,7\n1176#1:2247,7\n1180#1:2259,7\n1235#1:2350,7\n1244#1:2371,7\n1260#1:2389,7\n1254#1:2399,7\n1282#1:2417,7\n1294#1:2425,7\n1452#1:2475,7\n1467#1:2490,7\n988#1:1591,3\n988#1:1619\n988#1:1622\n1062#1:1792,3\n1062#1:1854\n1062#1:1882\n988#1:1594,3\n988#1:1597,7\n988#1:1605,3\n988#1:1609,9\n988#1:1618\n1005#1:1646,16\n1005#1:1666,6\n1030#1:1713,16\n1030#1:1733,6\n1047#1:1763,3\n1047#1:1766,7\n1047#1:1774,3\n1047#1:1778,9\n1047#1:1787\n1062#1:1795,3\n1062#1:1798,7\n1062#1:1806,3\n1062#1:1810,2\n1067#1:1818,3\n1067#1:1821,7\n1067#1:1829,3\n1067#1:1833,9\n1067#1:1842\n1062#1:1847,6\n1062#1:1853\n1067#1:1856,3\n1067#1:1859,7\n1067#1:1867,3\n1067#1:1871,9\n1067#1:1880\n1076#1:1905,7\n1076#1:1913,3\n1076#1:1917,2\n1076#1:1923,6\n1082#1:1969,7\n1082#1:1977,3\n1082#1:1981,2\n1082#1:1987,6\n1089#1:2033,16\n1089#1:2053,6\n1091#1:2079,7\n1091#1:2087,3\n1091#1:2091,2\n1091#1:2097,6\n1131#1:2135,3\n1131#1:2138,7\n1131#1:2146,3\n1131#1:2150,9\n1131#1:2159\n1145#1:2171,3\n1145#1:2174,7\n1145#1:2182,3\n1145#1:2186,9\n1145#1:2195\n1215#1:2296,16\n1215#1:2316,6\n1409#1:2442,3\n1409#1:2445,7\n1409#1:2453,3\n1409#1:2457,9\n1409#1:2466\n988#1:1604\n988#1:1608\n1005#1:1631\n1005#1:1635\n1030#1:1698\n1030#1:1702\n1047#1:1773\n1047#1:1777\n1062#1:1805\n1062#1:1809\n1067#1:1828\n1067#1:1832\n1067#1:1866\n1067#1:1870\n1076#1:1891\n1076#1:1895\n1076#1:1912\n1076#1:1916\n1082#1:1955\n1082#1:1959\n1082#1:1976\n1082#1:1980\n1089#1:2019\n1089#1:2023\n1091#1:2086\n1091#1:2090\n1116#1:2114\n1116#1:2118\n1131#1:2145\n1131#1:2149\n1145#1:2181\n1145#1:2185\n1215#1:2282\n1215#1:2286\n1409#1:2452\n1409#1:2456\n988#1:1620,2\n1062#1:1855\n1062#1:1881\n1005#1:1623\n1005#1:1639,5\n1005#1:1673,6\n1005#1:1689\n1030#1:1690\n1030#1:1706,5\n1030#1:1740,6\n1030#1:1756\n1047#1:1757,6\n1047#1:1788,4\n1067#1:1812,6\n1067#1:1843,4\n1076#1:1883\n1076#1:1899,4\n1076#1:1930,6\n1076#1:1946\n1082#1:1947\n1082#1:1963,4\n1082#1:1994,6\n1082#1:2010\n1089#1:2011\n1089#1:2027,4\n1089#1:2060,6\n1089#1:2076\n1131#1:2129,6\n1131#1:2160,4\n1145#1:2165,6\n1145#1:2196,4\n1215#1:2274\n1215#1:2290,4\n1215#1:2323,6\n1215#1:2339\n1409#1:2435\n1409#1:2436,6\n1409#1:2467,8\n1005#1:1624\n1005#1:1638\n1005#1:1679,3\n1005#1:1688\n1030#1:1691\n1030#1:1705\n1030#1:1746,3\n1030#1:1755\n1076#1:1884\n1076#1:1898\n1076#1:1936,3\n1076#1:1945\n1082#1:1948\n1082#1:1962\n1082#1:2000,3\n1082#1:2009\n1089#1:2012\n1089#1:2026\n1089#1:2066,3\n1089#1:2075\n1215#1:2275\n1215#1:2289\n1215#1:2329,3\n1215#1:2338\n1005#1:1625,6\n1005#1:1632,3\n1005#1:1636,2\n1005#1:1682,6\n1030#1:1692,6\n1030#1:1699,3\n1030#1:1703,2\n1030#1:1749,6\n1076#1:1885,6\n1076#1:1892,3\n1076#1:1896,2\n1076#1:1939,6\n1082#1:1949,6\n1082#1:1956,3\n1082#1:1960,2\n1082#1:2003,6\n1089#1:2013,6\n1089#1:2020,3\n1089#1:2024,2\n1089#1:2069,6\n1215#1:2276,6\n1215#1:2283,3\n1215#1:2287,2\n1215#1:2332,6\n1005#1:1644,2\n1005#1:1662,4\n1005#1:1672\n1030#1:1711,2\n1030#1:1729,4\n1030#1:1739\n1076#1:1903,2\n1076#1:1919,4\n1076#1:1929\n1082#1:1967,2\n1082#1:1983,4\n1082#1:1993\n1089#1:2031,2\n1089#1:2049,4\n1089#1:2059\n1091#1:2077,2\n1091#1:2093,4\n1091#1:2103\n1215#1:2294,2\n1215#1:2312,4\n1215#1:2322\n1107#1:2104\n1118#1:2121\n1116#1:2105,3\n1116#1:2108,6\n1116#1:2115,3\n1116#1:2119,2\n1116#1:2122,6\n1116#1:2128\n1175#1:2234\n1175#1:2235,4\n1197#1:2266,5\n1213#1:2271,3\n1213#1:2340\n1466#1:2487,3\n1466#1:2497\n*E\n"})
public final class p0 implements j1, j7, o6, e1, s5, androidx.compose.runtime.tooling.b0 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f30966z = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m0 f30967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final h<?> f30968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final AtomicReference<Object> f30969c = new AtomicReference<>(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Object f30970d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Set<f7> f30971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final u7 f30972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, Object> f30973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.collection.s2<m6> f30974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.collection.s2<m6> f30975i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, Object> f30976j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final o f30977k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final o f30978l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, Object> f30979m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private androidx.collection.r2<Object, Object> f30980n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f30981o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private p7 f30982p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private w5 f30983q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private p0 f30984r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f30985s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final b1 f30986t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.internal.v0 f30987u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final e3 f30988v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f30989w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f30990x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private Function2<? super h0, ? super Integer, Unit> f30991y;

    /* JADX INFO: compiled from: Composition.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/runtime/p0$a", "Landroidx/compose/runtime/tooling/t;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl$setObserver$2\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,1514:1\n33#2:1515\n*S KotlinDebug\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl$setObserver$2\n*L\n796#1:1515\n*E\n"})
    public static final class a implements androidx.compose.runtime.tooling.t {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.tooling.s f30993b;

        a(androidx.compose.runtime.tooling.s sVar) {
            this.f30993b = sVar;
        }

        @Override // androidx.compose.runtime.tooling.t
        public void dispose() {
            Object obj = p0.this.f30970d;
            p0 p0Var = p0.this;
            androidx.compose.runtime.tooling.s sVar = this.f30993b;
            synchronized (obj) {
                try {
                    if (Intrinsics.g(p0Var.M().b(), sVar)) {
                        p0Var.M().d(null);
                        p0Var.M().e(false);
                    }
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public p0(@qd.l m0 m0Var, @qd.l h<?> hVar) {
        this.f30967a = m0Var;
        this.f30968b = hVar;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i10 = 0;
        int i11 = 1;
        this.f30971e = new androidx.collection.s2(i10, i11, defaultConstructorMarker).K();
        androidx.compose.runtime.composer.gapbuffer.n nVar = new androidx.compose.runtime.composer.gapbuffer.n();
        if (m0Var.e()) {
            nVar.t();
        }
        if (m0Var.g()) {
            nVar.w();
        }
        this.f30972f = nVar;
        this.f30973g = androidx.compose.runtime.collection.i.h(null, 1, null);
        this.f30974h = new androidx.collection.s2<>(i10, i11, defaultConstructorMarker);
        this.f30975i = new androidx.collection.s2<>(i10, i11, defaultConstructorMarker);
        this.f30976j = androidx.compose.runtime.collection.i.h(null, 1, null);
        this.f30977k = w();
        this.f30978l = w();
        this.f30979m = androidx.compose.runtime.collection.i.h(null, 1, null);
        this.f30980n = androidx.compose.runtime.collection.i.h(null, 1, null);
        this.f30986t = new b1(null, false, m0Var, 3, null);
        this.f30987u = new androidx.compose.runtime.internal.v0();
        e3 e3VarX = x();
        m0Var.u(e3VarX);
        this.f30988v = e3VarX;
        this.f30989w = m0Var instanceof w6;
        this.f30991y = v.f31476a.d();
    }

    private final void A() {
        Object andSet = this.f30969c.getAndSet(null);
        if (Intrinsics.g(andSet, q0.f31008a)) {
            return;
        }
        if (andSet instanceof Set) {
            o((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set<? extends Object> set : (Set[]) andSet) {
                o(set, false);
            }
            return;
        }
        if (andSet != null) {
            j0.e("corrupt pendingModifications drain: " + this.f30969c);
            throw new KotlinNothingValueException();
        }
        if (this.f30983q == null) {
            j0.d("calling recordModificationsOf and applyChanges concurrently is not supported");
        }
    }

    private final void B() {
        Object andSet = this.f30969c.getAndSet(EmptySet.f107857a);
        if (Intrinsics.g(andSet, q0.f31008a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            o((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            j0.e("corrupt pendingModifications drain: " + this.f30969c);
            throw new KotlinNothingValueException();
        }
        for (Set<? extends Object> set : (Set[]) andSet) {
            o(set, false);
        }
    }

    private final void C() {
        int i10 = this.f30990x;
        if (!(i10 == 0)) {
            z5.e(i10 != 1 ? i10 != 2 ? i10 != 3 ? "" : "The composition is disposed" : "A previous pausable composition for this composition was cancelled. This composition must be disposed." : "The composition should be activated before setting content.");
        }
        if (this.f30983q == null) {
            return;
        }
        z5.e("A pausable composition is in progress");
    }

    private static /* synthetic */ void F() {
    }

    private final boolean G() {
        return this.f30988v.g();
    }

    public static /* synthetic */ void P() {
    }

    public static /* synthetic */ void R() {
    }

    private final <T> T S(Function0<? extends T> function0) {
        try {
            return function0.invoke();
        } catch (Throwable th) {
            try {
                if (!this.f30971e.isEmpty()) {
                    androidx.compose.runtime.internal.v0 v0Var = this.f30987u;
                    try {
                        v0Var.r(this.f30971e, this.f30988v.I0());
                        v0Var.j();
                        v0Var.i();
                    } catch (Throwable th2) {
                        v0Var.i();
                        throw th2;
                    }
                }
                throw th;
            } catch (Throwable th3) {
                H0();
                throw th3;
            }
        }
    }

    private final <T> T T(Function1<? super androidx.compose.runtime.collection.i<m6, Object>, ? extends T> function1) {
        androidx.collection.r2<Object, Object> r2VarE0 = e0();
        try {
            return function1.invoke(androidx.compose.runtime.collection.i.e(r2VarE0));
        } catch (Throwable th) {
            this.f30980n = r2VarE0;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6 A[Catch: all -> 0x001e, EDGE_INSN: B:64:0x00a6->B:49:0x00a6 BREAK  A[LOOP:0: B:31:0x005d->B:45:0x009e], EDGE_INSN: B:65:0x00a6->B:49:0x00a6 BREAK  A[LOOP:0: B:31:0x005d->B:45:0x009e], TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:20:0x002f, B:21:0x0038, B:23:0x003c, B:24:0x0045, B:26:0x004d, B:28:0x0051, B:31:0x005d, B:33:0x006d, B:35:0x0079, B:37:0x0083, B:41:0x0092, B:45:0x009e, B:46:0x00a1, B:49:0x00a6), top: B:62:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final g3 U(m6 m6Var, g gVar, Object obj) {
        int i10;
        synchronized (this.f30970d) {
            try {
                p0 p0Var = this.f30984r;
                p0 p0Var2 = null;
                if (p0Var != null) {
                    if (!this.f30972f.I(this.f30985s, gVar)) {
                        p0Var = null;
                    }
                    p0Var2 = p0Var;
                }
                if (p0Var2 == null) {
                    if (g0(m6Var, obj)) {
                        return g3.IMMINENT;
                    }
                    if (obj != null && (obj instanceof n1)) {
                        Object objP = this.f30980n.p(m6Var);
                        if (objP == null) {
                            androidx.compose.runtime.collection.i.a(this.f30980n, m6Var, obj);
                        } else if (objP instanceof androidx.collection.s2) {
                            androidx.collection.s2 s2Var = (androidx.collection.s2) objP;
                            Object[] objArr = s2Var.f6033b;
                            long[] jArr = s2Var.f6032a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i11 = 0;
                                loop0: while (true) {
                                    long j10 = jArr[i11];
                                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i12 = 8;
                                        int i13 = 8 - ((~(i11 - length)) >>> 31);
                                        int i14 = 0;
                                        while (i14 < i13) {
                                            if ((j10 & 255) < 128) {
                                                i10 = i12;
                                                if (objArr[(i11 << 3) + i14] == n7.f30950a) {
                                                    break loop0;
                                                }
                                            } else {
                                                i10 = i12;
                                            }
                                            j10 >>= i10;
                                            i14++;
                                            i12 = i10;
                                        }
                                        if (i13 != i12) {
                                            break;
                                        }
                                        if (i11 == length) {
                                            break;
                                        }
                                        i11++;
                                    }
                                }
                                androidx.compose.runtime.collection.i.a(this.f30980n, m6Var, obj);
                            }
                        } else if (objP == n7.f30950a) {
                        }
                    } else {
                        this.f30980n.q0(m6Var, n7.f30950a);
                    }
                }
                if (p0Var2 != null) {
                    return p0Var2.U(m6Var, gVar, obj);
                }
                this.f30967a.o(this);
                return this.f30988v.L0() ? g3.DEFERRED : g3.SCHEDULED;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void W(Object obj) {
        Object objP = this.f30973g.p(obj);
        if (objP == null) {
            return;
        }
        if (!(objP instanceof androidx.collection.s2)) {
            m6 m6Var = (m6) objP;
            if (m6Var.z(obj) == g3.IMMINENT) {
                androidx.compose.runtime.collection.i.a(this.f30979m, obj, m6Var);
                return;
            }
            return;
        }
        androidx.collection.s2 s2Var = (androidx.collection.s2) objP;
        Object[] objArr = s2Var.f6033b;
        long[] jArr = s2Var.f6032a;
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
                        m6 m6Var2 = (m6) objArr[(i10 << 3) + i12];
                        if (m6Var2.z(obj) == g3.IMMINENT) {
                            androidx.compose.runtime.collection.i.a(this.f30979m, obj, m6Var2);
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

    private final androidx.compose.runtime.tooling.s Y() {
        return this.f30986t.a();
    }

    private final androidx.collection.r2<Object, Object> e0() {
        androidx.collection.r2<Object, Object> r2Var = this.f30980n;
        this.f30980n = androidx.compose.runtime.collection.i.h(null, 1, null);
        return r2Var;
    }

    private final <T> T f0(Function0<? extends T> function0) {
        try {
            return function0.invoke();
        } catch (Throwable th) {
            if (!this.f30971e.isEmpty()) {
                androidx.compose.runtime.internal.v0 v0Var = this.f30987u;
                try {
                    v0Var.r(this.f30971e, this.f30988v.I0());
                    v0Var.j();
                } finally {
                    v0Var.i();
                }
            }
            throw th;
        }
    }

    private final boolean g0(m6 m6Var, Object obj) {
        return this.f30988v.L0() && this.f30988v.T0(m6Var, obj);
    }

    private final void n(Object obj, boolean z10) {
        Object objP = this.f30973g.p(obj);
        if (objP == null) {
            return;
        }
        if (!(objP instanceof androidx.collection.s2)) {
            m6 m6Var = (m6) objP;
            if (androidx.compose.runtime.collection.i.v(this.f30979m, obj, m6Var) || m6Var.z(obj) == g3.IGNORED) {
                return;
            }
            if (!m6Var.A() || z10) {
                this.f30974h.C(m6Var);
                return;
            } else {
                this.f30975i.C(m6Var);
                return;
            }
        }
        androidx.collection.s2 s2Var = (androidx.collection.s2) objP;
        Object[] objArr = s2Var.f6033b;
        long[] jArr = s2Var.f6032a;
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
                        m6 m6Var2 = (m6) objArr[(i10 << 3) + i12];
                        if (!androidx.compose.runtime.collection.i.v(this.f30979m, obj, m6Var2) && m6Var2.z(obj) != g3.IGNORED) {
                            if (!m6Var2.A() || z10) {
                                this.f30974h.C(m6Var2);
                            } else {
                                this.f30975i.C(m6Var2);
                            }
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

    /* JADX WARN: Removed duplicated region for block: B:109:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void o(Set<? extends Object> set, boolean z10) {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        String str;
        long[] jArr2;
        String str2;
        long j13;
        boolean zE;
        long j14;
        long[] jArr3;
        int i10;
        long[] jArr4;
        int i11;
        int i12;
        long j15;
        boolean zR;
        int i13;
        long j16;
        long j17;
        char c11;
        long j18;
        int i14;
        int i15;
        int i16;
        Object obj = null;
        char c12 = 7;
        long j19 = -9187201950435737472L;
        int i17 = 8;
        if (set instanceof androidx.compose.runtime.collection.g) {
            androidx.collection.j3 j3VarB = ((androidx.compose.runtime.collection.g) set).b();
            Object[] objArr = j3VarB.f6033b;
            long[] jArr5 = j3VarB.f6032a;
            int length = jArr5.length - 2;
            if (length >= 0) {
                int i18 = 0;
                j11 = 128;
                while (true) {
                    long j20 = jArr5[i18];
                    j12 = 255;
                    if ((((~j20) << c12) & j20 & j19) != j19) {
                        int i19 = 8 - ((~(i18 - length)) >>> 31);
                        int i20 = 0;
                        while (i20 < i19) {
                            if ((j20 & 255) < 128) {
                                c11 = c12;
                                Object obj2 = objArr[(i18 << 3) + i20];
                                j18 = j19;
                                if (obj2 instanceof m6) {
                                    ((m6) obj2).z(obj);
                                    j17 = j20;
                                    i14 = length;
                                } else {
                                    n(obj2, z10);
                                    Object objP = this.f30976j.p(obj2);
                                    if (objP == null) {
                                        j17 = j20;
                                        i14 = length;
                                        Unit unit = Unit.f107790a;
                                    } else {
                                        if (objP instanceof androidx.collection.s2) {
                                            androidx.collection.s2 s2Var = (androidx.collection.s2) objP;
                                            Object[] objArr2 = s2Var.f6033b;
                                            long[] jArr6 = s2Var.f6032a;
                                            int length2 = jArr6.length - 2;
                                            if (length2 >= 0) {
                                                j17 = j20;
                                                int i21 = 0;
                                                while (true) {
                                                    long j21 = jArr6[i21];
                                                    int i22 = i17;
                                                    i14 = length;
                                                    if ((((~j21) << c11) & j21 & j18) != j18) {
                                                        int i23 = 8 - ((~(i21 - length2)) >>> 31);
                                                        int i24 = 0;
                                                        while (i24 < i23) {
                                                            if ((j21 & 255) < 128) {
                                                                i16 = i22;
                                                                n((n1) objArr2[(i21 << 3) + i24], z10);
                                                            } else {
                                                                i16 = i22;
                                                            }
                                                            j21 >>= i16;
                                                            i24++;
                                                            i22 = i16;
                                                        }
                                                        if (i23 != i22) {
                                                            break;
                                                        }
                                                        if (i21 == length2) {
                                                            break;
                                                        }
                                                        i21++;
                                                        length = i14;
                                                        i17 = 8;
                                                    }
                                                }
                                            }
                                        } else {
                                            j17 = j20;
                                            i14 = length;
                                            n((n1) objP, z10);
                                        }
                                        Unit unit2 = Unit.f107790a;
                                    }
                                }
                                i15 = 8;
                            } else {
                                j17 = j20;
                                c11 = c12;
                                j18 = j19;
                                i14 = length;
                                i15 = i17;
                            }
                            i20++;
                            length = i14;
                            i17 = i15;
                            c12 = c11;
                            j19 = j18;
                            j20 = j17 >> i15;
                            obj = null;
                        }
                        c10 = c12;
                        j10 = j19;
                        int i25 = length;
                        if (i19 != i17) {
                            break;
                        } else {
                            length = i25;
                        }
                    } else {
                        c10 = c12;
                        j10 = j19;
                    }
                    if (i18 == length) {
                        break;
                    }
                    i18++;
                    c12 = c10;
                    j19 = j10;
                    obj = null;
                    i17 = 8;
                }
            } else {
                c10 = 7;
                j10 = -9187201950435737472L;
                j11 = 128;
                j12 = 255;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
            for (Object obj3 : set) {
                if (obj3 instanceof m6) {
                    ((m6) obj3).z(null);
                } else {
                    n(obj3, z10);
                    Object objP2 = this.f30976j.p(obj3);
                    if (objP2 != null) {
                        if (objP2 instanceof androidx.collection.s2) {
                            androidx.collection.s2 s2Var2 = (androidx.collection.s2) objP2;
                            Object[] objArr3 = s2Var2.f6033b;
                            long[] jArr7 = s2Var2.f6032a;
                            int length3 = jArr7.length - 2;
                            if (length3 >= 0) {
                                int i26 = 0;
                                while (true) {
                                    long j22 = jArr7[i26];
                                    if ((((~j22) << 7) & j22 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i27 = 8 - ((~(i26 - length3)) >>> 31);
                                        for (int i28 = 0; i28 < i27; i28++) {
                                            if ((j22 & 255) < 128) {
                                                n((n1) objArr3[(i26 << 3) + i28], z10);
                                            }
                                            j22 >>= 8;
                                        }
                                        if (i27 != 8) {
                                            break;
                                        } else if (i26 == length3) {
                                            break;
                                        } else {
                                            i26++;
                                        }
                                    }
                                }
                            }
                        } else {
                            n((n1) objP2, z10);
                        }
                    }
                    Unit unit3 = Unit.f107790a;
                }
            }
        }
        androidx.collection.s2<m6> s2Var3 = this.f30975i;
        androidx.collection.s2<m6> s2Var4 = this.f30974h;
        String str3 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>";
        if (!z10 || !s2Var3.s()) {
            if (s2Var4.s()) {
                androidx.collection.r2<Object, Object> r2Var = this.f30973g;
                long[] jArr8 = r2Var.f6000a;
                int length4 = jArr8.length - 2;
                if (length4 >= 0) {
                    int i29 = 0;
                    while (true) {
                        long j23 = jArr8[i29];
                        if ((((~j23) << c10) & j23 & j10) != j10) {
                            int i30 = 8 - ((~(i29 - length4)) >>> 31);
                            int i31 = 0;
                            while (i31 < i30) {
                                if ((j23 & j12) < j11) {
                                    int i32 = (i29 << 3) + i31;
                                    Object obj4 = r2Var.f6001b[i32];
                                    Object obj5 = r2Var.f6002c[i32];
                                    if (obj5 instanceof androidx.collection.s2) {
                                        Intrinsics.n(obj5, str3);
                                        androidx.collection.s2 s2Var5 = (androidx.collection.s2) obj5;
                                        Object[] objArr4 = s2Var5.f6033b;
                                        long[] jArr9 = s2Var5.f6032a;
                                        int length5 = jArr9.length - 2;
                                        jArr2 = jArr8;
                                        str2 = str3;
                                        if (length5 >= 0) {
                                            int i33 = 0;
                                            while (true) {
                                                long j24 = jArr9[i33];
                                                j13 = j23;
                                                if ((((~j24) << c10) & j24 & j10) != j10) {
                                                    int i34 = 8 - ((~(i33 - length5)) >>> 31);
                                                    int i35 = 0;
                                                    while (i35 < i34) {
                                                        if ((j24 & j12) < j11) {
                                                            j14 = j24;
                                                            int i36 = (i33 << 3) + i35;
                                                            if (s2Var4.e((m6) objArr4[i36])) {
                                                                s2Var5.n0(i36);
                                                            }
                                                        } else {
                                                            j14 = j24;
                                                        }
                                                        i35++;
                                                        j24 = j14 >> 8;
                                                    }
                                                    if (i34 != 8) {
                                                        break;
                                                    }
                                                    if (i33 == length5) {
                                                        break;
                                                    }
                                                    i33++;
                                                    j23 = j13;
                                                }
                                            }
                                        } else {
                                            j13 = j23;
                                        }
                                        zE = s2Var5.r();
                                    } else {
                                        jArr2 = jArr8;
                                        str2 = str3;
                                        j13 = j23;
                                        Intrinsics.n(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                        zE = s2Var4.e((m6) obj5);
                                    }
                                    if (zE) {
                                        r2Var.o0(i32);
                                    }
                                } else {
                                    jArr2 = jArr8;
                                    str2 = str3;
                                    j13 = j23;
                                }
                                j23 = j13 >> 8;
                                i31++;
                                jArr8 = jArr2;
                                str3 = str2;
                            }
                            jArr = jArr8;
                            str = str3;
                            if (i30 != 8) {
                                break;
                            }
                        } else {
                            jArr = jArr8;
                            str = str3;
                        }
                        if (i29 == length4) {
                            break;
                        }
                        i29++;
                        jArr8 = jArr;
                        str3 = str;
                    }
                }
                q();
                s2Var4.L();
                return;
            }
            return;
        }
        androidx.collection.r2<Object, Object> r2Var2 = this.f30973g;
        long[] jArr10 = r2Var2.f6000a;
        int length6 = jArr10.length - 2;
        if (length6 >= 0) {
            int i37 = 0;
            while (true) {
                long j25 = jArr10[i37];
                if ((((~j25) << c10) & j25 & j10) != j10) {
                    int i38 = 8 - ((~(i37 - length6)) >>> 31);
                    int i39 = 0;
                    while (i39 < i38) {
                        if ((j25 & j12) < j11) {
                            int i40 = (i37 << 3) + i39;
                            Object obj6 = r2Var2.f6001b[i40];
                            Object obj7 = r2Var2.f6002c[i40];
                            if (obj7 instanceof androidx.collection.s2) {
                                Intrinsics.n(obj7, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                androidx.collection.s2 s2Var6 = (androidx.collection.s2) obj7;
                                Object[] objArr5 = s2Var6.f6033b;
                                long[] jArr11 = s2Var6.f6032a;
                                jArr4 = jArr10;
                                int length7 = jArr11.length - 2;
                                if (length7 >= 0) {
                                    j15 = j25;
                                    int i41 = 0;
                                    while (true) {
                                        long j26 = jArr11[i41];
                                        i11 = length6;
                                        i12 = i37;
                                        if ((((~j26) << c10) & j26 & j10) != j10) {
                                            int i42 = 8 - ((~(i41 - length7)) >>> 31);
                                            for (int i43 = 0; i43 < i42; i43 = i13 + 1) {
                                                if ((j26 & j12) < j11) {
                                                    i13 = i43;
                                                    int i44 = (i41 << 3) + i13;
                                                    j16 = j26;
                                                    m6 m6Var = (m6) objArr5[i44];
                                                    if (s2Var3.e(m6Var) || s2Var4.e(m6Var)) {
                                                        s2Var6.n0(i44);
                                                    }
                                                } else {
                                                    i13 = i43;
                                                    j16 = j26;
                                                }
                                                j26 = j16 >> 8;
                                            }
                                            if (i42 != 8) {
                                                break;
                                            }
                                            if (i41 == length7) {
                                                break;
                                            }
                                            i41++;
                                            length6 = i11;
                                            i37 = i12;
                                        }
                                    }
                                } else {
                                    i11 = length6;
                                    i12 = i37;
                                    j15 = j25;
                                }
                                zR = s2Var6.r();
                            } else {
                                jArr4 = jArr10;
                                i11 = length6;
                                i12 = i37;
                                j15 = j25;
                                Intrinsics.n(obj7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                m6 m6Var2 = (m6) obj7;
                                zR = s2Var3.e(m6Var2) || s2Var4.e(m6Var2);
                            }
                            if (zR) {
                                r2Var2.o0(i40);
                            }
                        } else {
                            jArr4 = jArr10;
                            i11 = length6;
                            i12 = i37;
                            j15 = j25;
                        }
                        j25 = j15 >> 8;
                        i39++;
                        length6 = i11;
                        jArr10 = jArr4;
                        i37 = i12;
                    }
                    jArr3 = jArr10;
                    int i45 = length6;
                    int i46 = i37;
                    if (i38 != 8) {
                        break;
                    }
                    length6 = i45;
                    i10 = i46;
                } else {
                    jArr3 = jArr10;
                    i10 = i37;
                }
                if (i10 == length6) {
                    break;
                }
                i37 = i10 + 1;
                jArr10 = jArr3;
            }
        }
        s2Var3.L();
        q();
    }

    /* JADX WARN: Finally extract failed */
    private final void p(o oVar) {
        h<?> hVarK;
        androidx.compose.runtime.internal.v0 v0VarL;
        long[] jArr;
        long[] jArr2;
        long j10;
        char c10;
        long j11;
        int i10;
        boolean zR;
        androidx.collection.s2 s2Var;
        long[] jArr3;
        int i11;
        androidx.collection.s2 s2Var2;
        this.f30987u.r(this.f30971e, this.f30988v.I0());
        try {
            if (oVar.e()) {
                try {
                    if (this.f30978l.e() && this.f30983q == null) {
                        this.f30987u.j();
                    }
                } finally {
                }
            } else {
                w5 w5Var = this.f30983q;
                if (w5Var == null || (hVarK = w5Var.k()) == null) {
                    hVarK = this.f30968b;
                }
                w5 w5Var2 = this.f30983q;
                String str = Intrinsics.g(hVarK, w5Var2 != null ? w5Var2.k() : null) ? "Compose:recordChanges" : "Compose:applyChanges";
                androidx.compose.runtime.internal.d1.f30517a.getClass();
                Trace.beginSection(str);
                try {
                    w5 w5Var3 = this.f30983q;
                    if (w5Var3 == null || (v0VarL = w5Var3.l()) == null) {
                        v0VarL = this.f30987u;
                    }
                    hVarK.getClass();
                    oVar.d(this.f30972f, hVarK, v0VarL, this.f30988v.I0());
                    hVarK.c();
                    Unit unit = Unit.f107790a;
                    Trace.endSection();
                    this.f30987u.m();
                    this.f30987u.n();
                    if (this.f30981o) {
                        Trace.beginSection("Compose:unobserve");
                        int i12 = 0;
                        try {
                            this.f30981o = false;
                            androidx.collection.r2<Object, Object> r2Var = this.f30973g;
                            long[] jArr4 = r2Var.f6000a;
                            int length = jArr4.length - 2;
                            if (length >= 0) {
                                int i13 = 0;
                                while (true) {
                                    long j12 = jArr4[i13];
                                    char c11 = 7;
                                    long j13 = -9187201950435737472L;
                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i14 = 8;
                                        int i15 = 8 - ((~(i13 - length)) >>> 31);
                                        int i16 = i12;
                                        while (i16 < i15) {
                                            if ((j12 & 255) < 128) {
                                                int i17 = (i13 << 3) + i16;
                                                c10 = c11;
                                                Object obj = r2Var.f6001b[i17];
                                                Object obj2 = r2Var.f6002c[i17];
                                                j11 = j13;
                                                if (obj2 instanceof androidx.collection.s2) {
                                                    Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                                    androidx.collection.s2 s2Var3 = (androidx.collection.s2) obj2;
                                                    Object[] objArr = s2Var3.f6033b;
                                                    long[] jArr5 = s2Var3.f6032a;
                                                    int length2 = jArr5.length - 2;
                                                    if (length2 >= 0) {
                                                        int i18 = i14;
                                                        androidx.collection.s2 s2Var4 = s2Var3;
                                                        int i19 = 0;
                                                        while (true) {
                                                            long j14 = jArr5[i19];
                                                            j10 = j12;
                                                            if ((((~j14) << c10) & j14 & j11) != j11) {
                                                                int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                                                int i21 = 0;
                                                                while (i21 < i20) {
                                                                    if ((j14 & 255) < 128) {
                                                                        jArr3 = jArr4;
                                                                        int i22 = (i19 << 3) + i21;
                                                                        if (!((m6) objArr[i22]).y()) {
                                                                            i11 = i21;
                                                                            s2Var2 = s2Var4;
                                                                            s2Var2.n0(i22);
                                                                        }
                                                                        j14 >>= i18;
                                                                        s2Var4 = s2Var2;
                                                                        i21 = i11 + 1;
                                                                        jArr4 = jArr3;
                                                                    } else {
                                                                        jArr3 = jArr4;
                                                                    }
                                                                    i11 = i21;
                                                                    s2Var2 = s2Var4;
                                                                    j14 >>= i18;
                                                                    s2Var4 = s2Var2;
                                                                    i21 = i11 + 1;
                                                                    jArr4 = jArr3;
                                                                }
                                                                jArr2 = jArr4;
                                                                s2Var = s2Var4;
                                                                if (i20 != i18) {
                                                                    break;
                                                                }
                                                            } else {
                                                                jArr2 = jArr4;
                                                                s2Var = s2Var4;
                                                            }
                                                            if (i19 == length2) {
                                                                break;
                                                            }
                                                            i19++;
                                                            s2Var4 = s2Var;
                                                            j12 = j10;
                                                            jArr4 = jArr2;
                                                            i18 = 8;
                                                        }
                                                    } else {
                                                        jArr2 = jArr4;
                                                        j10 = j12;
                                                        s2Var = s2Var3;
                                                    }
                                                    zR = s2Var.r();
                                                } else {
                                                    jArr2 = jArr4;
                                                    j10 = j12;
                                                    Intrinsics.n(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                                    zR = !((m6) obj2).y();
                                                }
                                                if (zR) {
                                                    r2Var.o0(i17);
                                                }
                                                i10 = 8;
                                            } else {
                                                jArr2 = jArr4;
                                                j10 = j12;
                                                c10 = c11;
                                                j11 = j13;
                                                i10 = i14;
                                            }
                                            j12 = j10 >> i10;
                                            i16++;
                                            i14 = i10;
                                            c11 = c10;
                                            j13 = j11;
                                            jArr4 = jArr2;
                                        }
                                        jArr = jArr4;
                                        if (i15 != i14) {
                                            break;
                                        }
                                    } else {
                                        jArr = jArr4;
                                    }
                                    if (i13 == length) {
                                        break;
                                    }
                                    i13++;
                                    jArr4 = jArr;
                                    i12 = 0;
                                }
                            }
                            q();
                            Unit unit2 = Unit.f107790a;
                            androidx.compose.runtime.internal.d1.f30517a.getClass();
                            Trace.endSection();
                        } finally {
                            androidx.compose.runtime.internal.d1.f30517a.getClass();
                            Trace.endSection();
                        }
                    }
                    try {
                        if (this.f30978l.e() && this.f30983q == null) {
                            this.f30987u.j();
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.f30978l.e() && this.f30983q == null) {
                    this.f30987u.j();
                }
                throw th2;
            } finally {
            }
        }
    }

    private final void q() {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        long[] jArr2;
        long j13;
        int i10;
        char c11;
        long j14;
        long j15;
        int i11;
        boolean zR;
        long[] jArr3;
        int i12;
        int i13;
        androidx.collection.r2<Object, Object> r2Var = this.f30976j;
        long[] jArr4 = r2Var.f6000a;
        int length = jArr4.length - 2;
        char c12 = 7;
        long j16 = -9187201950435737472L;
        int i14 = 8;
        if (length >= 0) {
            int i15 = 0;
            long j17 = 128;
            while (true) {
                long j18 = jArr4[i15];
                j11 = 255;
                if ((((~j18) << c12) & j18 & j16) != j16) {
                    int i16 = 8 - ((~(i15 - length)) >>> 31);
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j18 & 255) < j17) {
                            c11 = c12;
                            int i18 = (i15 << 3) + i17;
                            j14 = j16;
                            Object obj = r2Var.f6001b[i18];
                            Object obj2 = r2Var.f6002c[i18];
                            if (obj2 instanceof androidx.collection.s2) {
                                Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                androidx.collection.s2 s2Var = (androidx.collection.s2) obj2;
                                Object[] objArr = s2Var.f6033b;
                                long[] jArr5 = s2Var.f6032a;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    j15 = j17;
                                    int i19 = 0;
                                    int i20 = i14;
                                    while (true) {
                                        int i21 = length2;
                                        long j19 = jArr5[i19];
                                        j13 = j18;
                                        if ((((~j19) << c11) & j19 & j14) != j14) {
                                            int i22 = 8 - ((~(i19 - i21)) >>> 31);
                                            int i23 = 0;
                                            while (i23 < i22) {
                                                if ((j19 & 255) < j15) {
                                                    jArr3 = jArr4;
                                                    int i24 = (i19 << 3) + i23;
                                                    i12 = i23;
                                                    i13 = i17;
                                                    if (!this.f30973g.g((n1) objArr[i24])) {
                                                        s2Var.n0(i24);
                                                    }
                                                } else {
                                                    jArr3 = jArr4;
                                                    i12 = i23;
                                                    i13 = i17;
                                                }
                                                j19 >>= i20;
                                                i23 = i12 + 1;
                                                i17 = i13;
                                                jArr4 = jArr3;
                                            }
                                            jArr2 = jArr4;
                                            i10 = i17;
                                            if (i22 != i20) {
                                                break;
                                            }
                                        } else {
                                            jArr2 = jArr4;
                                            i10 = i17;
                                        }
                                        length2 = i21;
                                        if (i19 == length2) {
                                            break;
                                        }
                                        i19++;
                                        j18 = j13;
                                        i17 = i10;
                                        jArr4 = jArr2;
                                        i20 = 8;
                                    }
                                } else {
                                    jArr2 = jArr4;
                                    j13 = j18;
                                    i10 = i17;
                                    j15 = j17;
                                }
                                zR = s2Var.r();
                            } else {
                                jArr2 = jArr4;
                                j13 = j18;
                                i10 = i17;
                                j15 = j17;
                                Intrinsics.n(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                zR = !this.f30973g.g((n1) obj2);
                            }
                            if (zR) {
                                r2Var.o0(i18);
                            }
                            i11 = 8;
                        } else {
                            jArr2 = jArr4;
                            j13 = j18;
                            i10 = i17;
                            c11 = c12;
                            j14 = j16;
                            j15 = j17;
                            i11 = i14;
                        }
                        j18 = j13 >> i11;
                        i17 = i10 + 1;
                        i14 = i11;
                        c12 = c11;
                        j16 = j14;
                        j17 = j15;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    c10 = c12;
                    j10 = j16;
                    j12 = j17;
                    if (i16 != i14) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                    c10 = c12;
                    j10 = j16;
                    j12 = j17;
                }
                if (i15 == length) {
                    break;
                }
                i15++;
                c12 = c10;
                j16 = j10;
                j17 = j12;
                jArr4 = jArr;
                i14 = 8;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 255;
            j12 = 128;
        }
        if (!this.f30975i.s()) {
            return;
        }
        androidx.collection.s2<m6> s2Var2 = this.f30975i;
        Object[] objArr2 = s2Var2.f6033b;
        long[] jArr6 = s2Var2.f6032a;
        int length3 = jArr6.length - 2;
        if (length3 < 0) {
            return;
        }
        int i25 = 0;
        while (true) {
            long j20 = jArr6[i25];
            if ((((~j20) << c10) & j20 & j10) != j10) {
                int i26 = 8 - ((~(i25 - length3)) >>> 31);
                for (int i27 = 0; i27 < i26; i27++) {
                    if ((j20 & j11) < j12) {
                        int i28 = (i25 << 3) + i27;
                        if (!((m6) objArr2[i28]).A()) {
                            s2Var2.n0(i28);
                        }
                    }
                    j20 >>= 8;
                }
                if (i26 != 8) {
                    return;
                }
            }
            if (i25 == length3) {
                return;
            } else {
                i25++;
            }
        }
    }

    private final boolean r() {
        boolean z10;
        synchronized (this.f30970d) {
            z10 = true;
            if (this.f30990x != 1) {
                z10 = false;
            }
            if (z10) {
                this.f30990x = 0;
            }
        }
        return z10;
    }

    private final void s(Function2<? super h0, ? super Integer, Unit> function2) {
        this.f30991y = function2;
        this.f30967a.a(this, function2);
    }

    private final v5 t(boolean z10, Function2<? super h0, ? super Integer, Unit> function2) {
        if (!(this.f30983q == null)) {
            z5.e("A pausable composition is in progress");
        }
        w5 w5Var = new w5(this, this.f30967a, this.f30988v, this.f30971e, function2, z10, this.f30968b, this.f30970d);
        this.f30983q = w5Var;
        return w5Var;
    }

    private final void u(Function2<? super h0, ? super Integer, Unit> function2) {
        this.f30988v.S0();
        s(function2);
        this.f30988v.e();
    }

    private final o w() {
        return new androidx.compose.runtime.composer.gapbuffer.changelist.a();
    }

    private final e3 x() {
        return new m2(this.f30968b, this.f30967a, androidx.compose.runtime.composer.gapbuffer.p.z(this.f30972f), this.f30971e, this.f30977k, this.f30978l, this.f30986t, this);
    }

    private final u7 y() {
        return new androidx.compose.runtime.composer.gapbuffer.n();
    }

    private final void z() {
        Object andSet = this.f30969c.getAndSet(q0.f31008a);
        if (andSet != null) {
            if (andSet.equals(q0.f31008a)) {
                throw o0.a("pending composition has not been applied");
            }
            if (andSet instanceof Set) {
                o((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                j0.e("corrupt pendingModifications drain: " + this.f30969c);
                throw new KotlinNothingValueException();
            }
            for (Set<? extends Object> set : (Set[]) andSet) {
                o(set, true);
            }
        }
    }

    @Override // androidx.compose.runtime.j1
    public boolean A0() {
        synchronized (this.f30970d) {
            w5 w5Var = this.f30983q;
            if (w5Var != null && !w5Var.n()) {
                w5Var.p();
                w5Var.k().p();
                return false;
            }
            z();
            try {
                try {
                    boolean zP0 = this.f30988v.P0(e0(), this.f30982p);
                    if (!zP0) {
                        A();
                    }
                    return zP0;
                } finally {
                }
            } catch (Throwable th) {
                try {
                    if (!this.f30971e.isEmpty()) {
                        androidx.compose.runtime.internal.v0 v0Var = this.f30987u;
                        try {
                            v0Var.r(this.f30971e, this.f30988v.I0());
                            v0Var.j();
                            v0Var.i();
                        } catch (Throwable th2) {
                            v0Var.i();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    H0();
                    throw th3;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.j1
    public void B0() {
        synchronized (this.f30970d) {
            try {
                if (!this.f30988v.L0()) {
                    this.f30988v.V0();
                    this.f30972f.U();
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.j1
    public void C0(@qd.l Function0<Unit> function0) {
        this.f30988v.O0(function0);
    }

    @qd.l
    public final List<Pair<m6, Object>> D(@qd.l g gVar) {
        long[] jArr;
        long[] jArr2;
        int i10;
        int i11;
        long j10;
        char c10;
        long j11;
        int i12;
        boolean zR;
        Object[] objArr;
        int i13;
        long j12;
        Object[] objArr2;
        if (this.f30980n.f6004e <= 0) {
            return EmptyList.f107855a;
        }
        ArrayList arrayList = new ArrayList();
        u7 u7Var = this.f30972f;
        androidx.collection.r2<Object, Object> r2Var = this.f30980n;
        long[] jArr3 = r2Var.f6000a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i14 = 0;
            while (true) {
                long j13 = jArr3[i14];
                char c11 = 7;
                long j14 = -9187201950435737472L;
                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i15 = 8;
                    int i16 = 8 - ((~(i14 - length)) >>> 31);
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j13 & 255) < 128) {
                            c10 = c11;
                            int i18 = (i14 << 3) + i17;
                            j11 = j14;
                            Object obj = r2Var.f6001b[i18];
                            Object obj2 = r2Var.f6002c[i18];
                            int i19 = i15;
                            Intrinsics.n(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap");
                            if (obj2 instanceof androidx.collection.s2) {
                                Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                androidx.collection.s2 s2Var = (androidx.collection.s2) obj2;
                                Object[] objArr3 = s2Var.f6033b;
                                long[] jArr4 = s2Var.f6032a;
                                jArr2 = jArr3;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j10 = j13;
                                    int i20 = 0;
                                    while (true) {
                                        long j15 = jArr4[i20];
                                        i10 = length;
                                        i11 = i17;
                                        if ((((~j15) << c10) & j15 & j11) != j11) {
                                            int i21 = 8 - ((~(i20 - length2)) >>> 31);
                                            int i22 = 0;
                                            while (i22 < i21) {
                                                if ((j15 & 255) < 128) {
                                                    i13 = i22;
                                                    int i23 = (i20 << 3) + i13;
                                                    j12 = j15;
                                                    Object obj3 = objArr3[i23];
                                                    m6 m6Var = (m6) obj;
                                                    objArr2 = objArr3;
                                                    g gVarI = m6Var.i();
                                                    if (gVarI != null && u7Var.J(gVar, gVarI)) {
                                                        arrayList.add(new Pair(m6Var, obj3));
                                                        s2Var.n0(i23);
                                                    }
                                                } else {
                                                    i13 = i22;
                                                    j12 = j15;
                                                    objArr2 = objArr3;
                                                }
                                                j15 = j12 >> i19;
                                                i22 = i13 + 1;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            if (i21 != i19) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                        }
                                        if (i20 == length2) {
                                            break;
                                        }
                                        i20++;
                                        length = i10;
                                        i17 = i11;
                                        objArr3 = objArr;
                                        i19 = 8;
                                    }
                                } else {
                                    i10 = length;
                                    i11 = i17;
                                    j10 = j13;
                                }
                                zR = s2Var.r();
                            } else {
                                jArr2 = jArr3;
                                i10 = length;
                                i11 = i17;
                                j10 = j13;
                                Intrinsics.n(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                m6 m6Var2 = (m6) obj;
                                g gVarI2 = m6Var2.i();
                                if (gVarI2 == null || !u7Var.J(gVar, gVarI2)) {
                                    zR = false;
                                } else {
                                    arrayList.add(new Pair(m6Var2, obj2));
                                    zR = true;
                                }
                            }
                            if (zR) {
                                r2Var.o0(i18);
                            }
                            i12 = 8;
                        } else {
                            jArr2 = jArr3;
                            i10 = length;
                            i11 = i17;
                            j10 = j13;
                            c10 = c11;
                            j11 = j14;
                            i12 = i15;
                        }
                        j13 = j10 >> i12;
                        i15 = i12;
                        c11 = c10;
                        j14 = j11;
                        jArr3 = jArr2;
                        length = i10;
                        i17 = i11 + 1;
                    }
                    jArr = jArr3;
                    int i24 = length;
                    if (i16 != i15) {
                        break;
                    }
                    length = i24;
                } else {
                    jArr = jArr3;
                }
                if (i14 == length) {
                    break;
                }
                i14++;
                jArr3 = jArr;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.j1
    public void D0(@qd.l Set<? extends Object> set) {
        Object obj;
        Object objW3;
        do {
            obj = this.f30969c.get();
            if (obj == null || obj.equals(q0.f31008a)) {
                objW3 = set;
            } else if (obj instanceof Set) {
                objW3 = new Set[]{obj, set};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f30969c).toString());
                }
                objW3 = ArraysKt.w3((Set[]) obj, set);
            }
        } while (!androidx.compose.animation.core.a2.a(this.f30969c, obj, objW3));
        if (obj == null) {
            synchronized (this.f30970d) {
                A();
                Unit unit = Unit.f107790a;
            }
        }
    }

    @qd.l
    public final List<Pair<m6, Object>> E(@qd.l Function1<? super g, Boolean> function1) {
        long[] jArr;
        long[] jArr2;
        long j10;
        char c10;
        long j11;
        int i10;
        boolean zR;
        Object[] objArr;
        long j12;
        int i11;
        Object[] objArr2;
        if (this.f30980n.f6004e <= 0) {
            return EmptyList.f107855a;
        }
        ArrayList arrayList = new ArrayList();
        androidx.collection.r2<Object, Object> r2Var = this.f30980n;
        long[] jArr3 = r2Var.f6000a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j13 = jArr3[i12];
                char c11 = 7;
                long j14 = -9187201950435737472L;
                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8;
                    int i14 = 8 - ((~(i12 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j13 & 255) < 128) {
                            int i16 = (i12 << 3) + i15;
                            c10 = c11;
                            Object obj = r2Var.f6001b[i16];
                            j11 = j14;
                            Object obj2 = r2Var.f6002c[i16];
                            Intrinsics.n(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap");
                            if (obj2 instanceof androidx.collection.s2) {
                                Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                androidx.collection.s2 s2Var = (androidx.collection.s2) obj2;
                                Object[] objArr3 = s2Var.f6033b;
                                int i17 = i13;
                                long[] jArr4 = s2Var.f6032a;
                                int length2 = jArr4.length - 2;
                                jArr2 = jArr3;
                                j10 = j13;
                                if (length2 >= 0) {
                                    int i18 = 0;
                                    while (true) {
                                        long j15 = jArr4[i18];
                                        long[] jArr5 = jArr4;
                                        Object obj3 = obj;
                                        if ((((~j15) << c10) & j15 & j11) != j11) {
                                            int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                            int i20 = 0;
                                            while (i20 < i19) {
                                                if ((j15 & 255) < 128) {
                                                    j12 = j15;
                                                    int i21 = (i18 << 3) + i20;
                                                    Object obj4 = objArr3[i21];
                                                    i11 = i20;
                                                    m6 m6Var = (m6) obj3;
                                                    objArr2 = objArr3;
                                                    g gVarI = m6Var.i();
                                                    if (gVarI != null && function1.invoke(gVarI).booleanValue()) {
                                                        arrayList.add(new Pair(m6Var, obj4));
                                                        s2Var.n0(i21);
                                                    }
                                                } else {
                                                    j12 = j15;
                                                    i11 = i20;
                                                    objArr2 = objArr3;
                                                }
                                                j15 = j12 >> i17;
                                                i20 = i11 + 1;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            if (i19 != i17) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                        }
                                        if (i18 == length2) {
                                            break;
                                        }
                                        i18++;
                                        obj = obj3;
                                        jArr4 = jArr5;
                                        objArr3 = objArr;
                                        i17 = 8;
                                    }
                                }
                                zR = s2Var.r();
                            } else {
                                jArr2 = jArr3;
                                j10 = j13;
                                Intrinsics.n(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                m6 m6Var2 = (m6) obj;
                                g gVarI2 = m6Var2.i();
                                if (gVarI2 == null || !function1.invoke(gVarI2).booleanValue()) {
                                    zR = false;
                                } else {
                                    arrayList.add(new Pair(m6Var2, obj2));
                                    zR = true;
                                }
                            }
                            if (zR) {
                                r2Var.o0(i16);
                            }
                            i10 = 8;
                        } else {
                            jArr2 = jArr3;
                            j10 = j13;
                            c10 = c11;
                            j11 = j14;
                            i10 = i13;
                        }
                        i15++;
                        i13 = i10;
                        j13 = j10 >> i10;
                        c11 = c10;
                        j14 = j11;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i14 != i13) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i12 == length) {
                    break;
                }
                i12++;
                jArr3 = jArr;
            }
        }
        return arrayList;
    }

    @Override // androidx.compose.runtime.j1
    public void E0() {
        synchronized (this.f30970d) {
            try {
                p(this.f30977k);
                A();
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                try {
                    if (!this.f30971e.isEmpty()) {
                        androidx.compose.runtime.internal.v0 v0Var = this.f30987u;
                        try {
                            v0Var.r(this.f30971e, this.f30988v.I0());
                            v0Var.j();
                            v0Var.i();
                        } catch (Throwable th2) {
                            v0Var.i();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    H0();
                    throw th3;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.j1
    public boolean F0() {
        return this.f30988v.L0();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    @Override // androidx.compose.runtime.j1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void G0(@qd.l Object obj) {
        synchronized (this.f30970d) {
            try {
                W(obj);
                Object objP = this.f30976j.p(obj);
                if (objP != null) {
                    if (objP instanceof androidx.collection.s2) {
                        androidx.collection.s2 s2Var = (androidx.collection.s2) objP;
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
                                            W((n1) objArr[(i10 << 3) + i12]);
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
                    } else {
                        W((n1) objP);
                    }
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @qd.l
    public final Function2<h0, Integer, Unit> H() {
        return this.f30991y;
    }

    @Override // androidx.compose.runtime.j1
    public void H0() {
        this.f30969c.set(null);
        this.f30977k.c();
        this.f30978l.c();
        if (this.f30971e.isEmpty()) {
            return;
        }
        androidx.compose.runtime.internal.v0 v0Var = this.f30987u;
        try {
            v0Var.r(this.f30971e, this.f30988v.I0());
            v0Var.j();
        } finally {
            v0Var.i();
        }
    }

    @qd.l
    public final e3 I() {
        return this.f30988v;
    }

    @qd.l
    @qd.p
    public final List<m6> J() {
        return CollectionsKt.a6(this.f30975i.d());
    }

    @qd.l
    @qd.p
    public final Set<Object> K() {
        return this.f30976j.e().keySet();
    }

    @qd.l
    @qd.p
    public final Set<Object> L() {
        return this.f30973g.e().keySet();
    }

    @qd.l
    public final b1 M() {
        return this.f30986t;
    }

    @qd.l
    @qd.p
    public final m0 N() {
        return this.f30967a;
    }

    public final boolean O() {
        return this.f30981o;
    }

    @qd.l
    public final u7 Q() {
        return this.f30972f;
    }

    public final void V(int i10) {
        List<m6> listO;
        synchronized (this.f30970d) {
            listO = this.f30972f.O(i10);
        }
        if (listO != null) {
            int size = listO.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (((m6) ((ArrayList) listO).get(i11)).z(null) != g3.IGNORED) {
                }
            }
            return;
        }
        if (this.f30988v.f()) {
            this.f30967a.o(this);
        }
    }

    public final boolean X() {
        return this.f30989w;
    }

    public final void Z(@qd.m androidx.collection.j3<g7> j3Var) {
        this.f30983q = null;
        if (j3Var != null) {
            this.f30987u.q(j3Var);
            this.f30990x = 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    @Override // androidx.compose.runtime.j1, androidx.compose.runtime.o6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(@qd.l Object obj) {
        m6 m6VarH;
        int i10;
        if (this.f30988v.g() || (m6VarH = this.f30988v.h()) == null) {
            return;
        }
        m6VarH.U(true);
        boolean zD = m6VarH.D(obj);
        androidx.compose.runtime.tooling.s sVarA = this.f30986t.a();
        if (sVarA != null) {
            sVarA.d(m6VarH, obj);
        }
        if (zD) {
            return;
        }
        if (obj instanceof androidx.compose.runtime.snapshots.d1) {
            ((androidx.compose.runtime.snapshots.d1) obj).Y(1);
        }
        androidx.compose.runtime.collection.i.a(this.f30973g, obj, m6VarH);
        if (obj instanceof n1) {
            n1<?> n1Var = (n1) obj;
            n1.a<?> aVarW = n1Var.W();
            androidx.compose.runtime.collection.i.x(this.f30976j, obj);
            m1.a aVar = (m1.a) aVarW;
            androidx.collection.x2<androidx.compose.runtime.snapshots.c1> x2VarA = aVar.a();
            Object[] objArr = x2VarA.f6282b;
            long[] jArr = x2VarA.f6281a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j10 = jArr[i11];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8;
                        int i13 = 8 - ((~(i11 - length)) >>> 31);
                        int i14 = 0;
                        while (i14 < i13) {
                            if ((j10 & 255) < 128) {
                                androidx.compose.runtime.snapshots.c1 c1Var = (androidx.compose.runtime.snapshots.c1) objArr[(i11 << 3) + i14];
                                i10 = i12;
                                if (c1Var instanceof androidx.compose.runtime.snapshots.d1) {
                                    ((androidx.compose.runtime.snapshots.d1) c1Var).Y(1);
                                }
                                androidx.compose.runtime.collection.i.a(this.f30976j, c1Var, obj);
                            } else {
                                i10 = i12;
                            }
                            j10 >>= i10;
                            i14++;
                            i12 = i10;
                        }
                        if (i13 != i12) {
                            break;
                        } else if (i11 == length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
            }
            m6VarH.C(n1Var, aVar.d());
        }
    }

    public final void a0(@qd.l n1<?> n1Var) {
        if (this.f30973g.g(n1Var)) {
            return;
        }
        androidx.compose.runtime.collection.i.x(this.f30976j, n1Var);
    }

    @Override // androidx.compose.runtime.s5
    @qd.l
    public v5 b(@qd.l Function2<? super h0, ? super Integer, Unit> function2) {
        return t(r(), function2);
    }

    public final void b0(@qd.l Object obj, @qd.l m6 m6Var) {
        androidx.compose.runtime.collection.i.v(this.f30973g, obj, m6Var);
    }

    @Override // androidx.compose.runtime.l0
    public void c(@qd.l Function2<? super h0, ? super Integer, Unit> function2) {
        boolean zR = r();
        C();
        if (zR) {
            u(function2);
        } else {
            s(function2);
        }
    }

    public final void c0(@qd.l Function2<? super h0, ? super Integer, Unit> function2) {
        this.f30991y = function2;
    }

    @Override // androidx.compose.runtime.o6
    public void d(@qd.l m6 m6Var) {
        this.f30981o = true;
        androidx.compose.runtime.tooling.s sVarA = this.f30986t.a();
        if (sVarA != null) {
            sVarA.f(m6Var);
        }
    }

    public final void d0(boolean z10) {
        this.f30981o = z10;
    }

    @Override // androidx.compose.runtime.j7
    public void deactivate() {
        synchronized (this.f30970d) {
            try {
                if (this.f30983q != null) {
                    z5.e("Deactivate is not supported while pausable composition is in progress");
                }
                boolean zIsEmpty = this.f30972f.isEmpty();
                if (!zIsEmpty || !this.f30971e.isEmpty()) {
                    androidx.compose.runtime.internal.d1.f30517a.getClass();
                    Trace.beginSection("Compose:deactivate");
                    try {
                        androidx.compose.runtime.internal.v0 v0Var = this.f30987u;
                        try {
                            v0Var.r(this.f30971e, this.f30988v.I0());
                            if (!zIsEmpty) {
                                this.f30968b.getClass();
                                this.f30972f.x(this.f30987u);
                                this.f30968b.c();
                                v0Var.m();
                            }
                            v0Var.j();
                            v0Var.i();
                            Unit unit = Unit.f107790a;
                            Trace.endSection();
                        } catch (Throwable th) {
                            v0Var.i();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        androidx.compose.runtime.internal.d1.f30517a.getClass();
                        Trace.endSection();
                        throw th2;
                    }
                }
                this.f30973g.K();
                this.f30976j.K();
                this.f30980n.K();
                this.f30977k.c();
                this.f30978l.c();
                this.f30988v.c();
                this.f30990x = 1;
                Unit unit2 = Unit.f107790a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // androidx.compose.runtime.l0
    public void dispose() {
        synchronized (this.f30970d) {
            try {
                if (this.f30988v.L0()) {
                    z5.e("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.f30990x != 3) {
                    this.f30990x = 3;
                    this.f30991y = v.f31476a.c();
                    o oVarH0 = this.f30988v.H0();
                    if (oVarH0 != null) {
                        p(oVarH0);
                    }
                    boolean zIsEmpty = this.f30972f.isEmpty();
                    if (!zIsEmpty || !this.f30971e.isEmpty()) {
                        androidx.compose.runtime.internal.v0 v0Var = this.f30987u;
                        try {
                            v0Var.r(this.f30971e, this.f30988v.I0());
                            if (!zIsEmpty) {
                                this.f30968b.getClass();
                                this.f30972f.s(this.f30987u);
                                this.f30968b.clear();
                                this.f30968b.c();
                                v0Var.m();
                            }
                            v0Var.j();
                            v0Var.i();
                        } catch (Throwable th) {
                            v0Var.i();
                            throw th;
                        }
                    }
                    this.f30988v.d();
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f30967a.B(this);
    }

    @Override // androidx.compose.runtime.j7
    public void e(@qd.l Function2<? super h0, ? super Integer, Unit> function2) {
        r();
        C();
        u(function2);
    }

    @Override // androidx.compose.runtime.s5
    @qd.l
    public v5 f(@qd.l Function2<? super h0, ? super Integer, Unit> function2) {
        r();
        C();
        return t(true, function2);
    }

    @Override // androidx.compose.runtime.tooling.b0
    @qd.l
    public androidx.compose.runtime.tooling.t g(@qd.l androidx.compose.runtime.tooling.s sVar) {
        synchronized (this.f30970d) {
            this.f30986t.d(sVar);
            this.f30986t.e(true);
            Unit unit = Unit.f107790a;
        }
        return new a(sVar);
    }

    @Override // androidx.compose.runtime.o6
    @qd.l
    public g3 h(@qd.l m6 m6Var, @qd.m Object obj) {
        androidx.compose.runtime.tooling.s sVarA;
        p0 p0Var;
        if (m6Var.k()) {
            m6Var.J(true);
        }
        g gVarI = m6Var.i();
        if (gVarI == null || !gVarI.a()) {
            return g3.IGNORED;
        }
        if (!this.f30972f.Q(m6Var)) {
            synchronized (this.f30970d) {
                p0Var = this.f30984r;
            }
            return (p0Var == null || !p0Var.g0(m6Var, obj)) ? g3.IGNORED : g3.IMMINENT;
        }
        if (!m6Var.j()) {
            return g3.IGNORED;
        }
        g3 g3VarU = U(m6Var, gVarI, obj);
        if (g3VarU != g3.IGNORED && (sVarA = this.f30986t.a()) != null) {
            sVarA.b(m6Var, obj);
        }
        return g3VarU;
    }

    public final void h0() {
        synchronized (this.f30970d) {
            B();
            androidx.collection.r2<Object, Object> r2VarE0 = e0();
            try {
                this.f30988v.U0(r2VarE0);
                Unit unit = Unit.f107790a;
            } finally {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.e1
    @qd.m
    public <T> T i(@qd.l d1<T> d1Var) {
        if (Intrinsics.g(d1Var, q0.f())) {
            return this;
        }
        return null;
    }

    @Override // androidx.compose.runtime.l0
    public boolean isDisposed() {
        return this.f30990x == 3;
    }

    @Override // androidx.compose.runtime.l0
    public boolean j() {
        boolean z10;
        synchronized (this.f30970d) {
            z10 = this.f30980n.f6004e > 0;
        }
        return z10;
    }

    @Override // androidx.compose.runtime.j1
    public void q0() {
        this.f30972f.M();
    }

    @Override // androidx.compose.runtime.j1
    public void r0(@qd.l u4 u4Var) {
        androidx.compose.runtime.internal.v0 v0Var = this.f30987u;
        try {
            v0Var.r(this.f30971e, this.f30988v.I0());
            u4Var.b().E(this.f30987u, u4Var);
            v0Var.m();
        } finally {
            v0Var.i();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    @Override // androidx.compose.runtime.j1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean s0(@qd.l Set<? extends Object> set) {
        if (set instanceof androidx.compose.runtime.collection.g) {
            androidx.collection.j3 j3VarB = ((androidx.compose.runtime.collection.g) set).b();
            Object[] objArr = j3VarB.f6033b;
            long[] jArr = j3VarB.f6032a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                loop0: while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                Object obj = objArr[(i10 << 3) + i12];
                                if (this.f30973g.g(obj) || this.f30976j.g(obj)) {
                                    break loop0;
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
        } else {
            for (Object obj2 : set) {
                if (this.f30973g.g(obj2) || this.f30976j.g(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.runtime.j1
    public void t0() {
        androidx.compose.runtime.internal.v0 v0Var;
        synchronized (this.f30970d) {
            try {
                this.f30988v.a();
                if (!this.f30971e.isEmpty()) {
                    v0Var = this.f30987u;
                    try {
                        v0Var.r(this.f30971e, this.f30988v.I0());
                        v0Var.j();
                        v0Var.i();
                    } finally {
                    }
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                try {
                    if (!this.f30971e.isEmpty()) {
                        v0Var = this.f30987u;
                        try {
                            v0Var.r(this.f30971e, this.f30988v.I0());
                            v0Var.j();
                            v0Var.i();
                        } finally {
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    H0();
                    throw th2;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.j1
    @r(scheme = "[0[0]]")
    public void u0(@qd.l Function2<? super h0, ? super Integer, Unit> function2) {
        try {
            synchronized (this.f30970d) {
                z();
                try {
                    this.f30988v.b(e0(), function2, this.f30982p);
                    Unit unit = Unit.f107790a;
                } finally {
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.f30971e.isEmpty()) {
                    androidx.compose.runtime.internal.v0 v0Var = this.f30987u;
                    try {
                        v0Var.r(this.f30971e, this.f30988v.I0());
                        v0Var.j();
                        v0Var.i();
                    } catch (Throwable th2) {
                        v0Var.i();
                        throw th2;
                    }
                }
                throw th;
            } catch (Throwable th3) {
                H0();
                throw th3;
            }
        }
    }

    public final int v() {
        return this.f30988v.R0();
    }

    @Override // androidx.compose.runtime.j1
    public void v0() {
        synchronized (this.f30970d) {
            try {
                if (this.f30978l.f()) {
                    p(this.f30978l);
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                try {
                    if (!this.f30971e.isEmpty()) {
                        androidx.compose.runtime.internal.v0 v0Var = this.f30987u;
                        try {
                            v0Var.r(this.f30971e, this.f30988v.I0());
                            v0Var.j();
                            v0Var.i();
                        } catch (Throwable th2) {
                            v0Var.i();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    H0();
                    throw th3;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.j1
    public void w0(@qd.l List<Pair<v4, v4>> list) {
        int size = list.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                z10 = true;
                break;
            } else if (!Intrinsics.g(list.get(i10).e().b(), this)) {
                break;
            } else {
                i10++;
            }
        }
        if (!z10) {
            j0.d("Check failed");
        }
        try {
            this.f30988v.o(list);
            Unit unit = Unit.f107790a;
        } catch (Throwable th) {
            try {
                if (!this.f30971e.isEmpty()) {
                    androidx.compose.runtime.internal.v0 v0Var = this.f30987u;
                    try {
                        v0Var.r(this.f30971e, this.f30988v.I0());
                        v0Var.j();
                        v0Var.i();
                    } catch (Throwable th2) {
                        v0Var.i();
                        throw th2;
                    }
                }
                throw th;
            } catch (Throwable th3) {
                H0();
                throw th3;
            }
        }
    }

    @Override // androidx.compose.runtime.j1
    @qd.m
    public p7 x0(@qd.m p7 p7Var) {
        p7 p7Var2 = this.f30982p;
        this.f30982p = p7Var;
        return p7Var2;
    }

    @Override // androidx.compose.runtime.j1
    public <R> R y0(@qd.m j1 j1Var, int i10, @qd.l Function0<? extends R> function0) {
        if (j1Var == null || j1Var.equals(this) || i10 < 0) {
            return function0.invoke();
        }
        this.f30984r = (p0) j1Var;
        this.f30985s = i10;
        try {
            return function0.invoke();
        } finally {
            this.f30984r = null;
            this.f30985s = 0;
        }
    }

    @Override // androidx.compose.runtime.j1
    public boolean z0() {
        boolean zJ0;
        synchronized (this.f30970d) {
            zJ0 = this.f30988v.J0();
        }
        return zJ0;
    }
}