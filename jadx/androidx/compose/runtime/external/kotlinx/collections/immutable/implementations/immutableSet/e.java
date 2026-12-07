package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.internal.y0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TrieNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b)\b\u0001\u0018\u0000 K*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001_B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001b\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001b\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 J?\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b%\u0010&J5\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0003H\u0002¢\u0006\u0004\b'\u0010(J=\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010&JG\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00028\u00002\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b.\u0010/J%\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00100\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b1\u00102J-\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00100\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b3\u00104J\u001d\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00105\u001a\u00020\u0003H\u0002¢\u0006\u0004\b6\u0010\u0014J%\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00105\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b9\u0010:J\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b;\u0010<J)\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0015\u001a\u00028\u00002\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=H\u0002¢\u0006\u0004\b?\u0010@J\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\bA\u0010<J)\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0015\u001a\u00028\u00002\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=H\u0002¢\u0006\u0004\bB\u0010@J3\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\bF\u0010GJ/\u0010H\u001a\u0004\u0018\u00010\u00022\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\bH\u0010IJ/\u0010J\u001a\u0004\u0018\u00010\u00022\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\bJ\u0010IJ\u000f\u0010K\u001a\u00020\u0003H\u0002¢\u0006\u0004\bK\u0010LJ\u001d\u0010M\u001a\u00020\r2\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0000¢\u0006\u0004\bO\u0010PJ%\u00105\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0004\b5\u0010RJ=\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010$\u001a\u00020\u00032\u0006\u0010E\u001a\u00020D2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=¢\u0006\u0004\bS\u0010TJ9\u0010U\u001a\u0004\u0018\u00010\u00022\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010$\u001a\u00020\u00032\u0006\u0010E\u001a\u00020D2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=¢\u0006\u0004\bU\u0010VJ9\u0010W\u001a\u0004\u0018\u00010\u00022\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010$\u001a\u00020\u00032\u0006\u0010E\u001a\u00020D2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=¢\u0006\u0004\bW\u0010VJ#\u0010X\u001a\u00020\r2\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0004\bX\u0010YJ+\u0010Z\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0004\bZ\u0010[J7\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u00032\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=¢\u0006\u0004\b\\\u0010]J+\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0004\b^\u0010[J7\u0010\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u00032\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=¢\u0006\u0004\b\u0001\u0010]R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010\u001f\u001a\u0004\b`\u0010L\"\u0004\ba\u0010bR*\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010l¨\u0006m"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "E", "", "", "bitmap", "", "buffer", "Li0/f;", "ownedBy", "<init>", "(I[Ljava/lang/Object;Li0/f;)V", "(I[Ljava/lang/Object;)V", "positionMask", "", "p", "(I)Z", "index", "k", "(I)Ljava/lang/Object;", "J", "(I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "element", "c", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "owner", "w", "(ILjava/lang/Object;Li0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "nodeIndex", "newNode", "P", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "I", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;Li0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "elementIndex", "newElementHash", "newElement", "shift", "s", "(IILjava/lang/Object;ILi0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "t", "(IILjava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "D", "elementHash1", "element1", "elementHash2", "element2", "r", "(ILjava/lang/Object;ILjava/lang/Object;ILi0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "cellIndex", "L", "(II)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "G", "(IILi0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "i", "h", "B", "(ILi0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "f", "(Ljava/lang/Object;)Z", "e", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/b;", "mutator", "x", "(Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/b;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "g", "z", "otherNode", "Li0/b;", "intersectionSizeRef", "y", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;Li0/b;Li0/f;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "C", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;Li0/b;Li0/f;)Ljava/lang/Object;", "A", "d", "()I", "l", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;)Z", "q", "(I)I", "elementHash", "(ILjava/lang/Object;I)Z", "v", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;ILi0/b;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/b;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "H", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;ILi0/b;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/b;)Ljava/lang/Object;", "F", "j", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;I)Z", "b", "(ILjava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "u", "(ILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/b;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "K", "a", "m", "M", "(I)V", "[Ljava/lang/Object;", "n", "()[Ljava/lang/Object;", "N", "([Ljava/lang/Object;)V", "Li0/f;", "o", "()Li0/f;", "O", "(Li0/f;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTrieNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode\n+ 2 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNodeKt\n+ 3 ForEachOneBit.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/ForEachOneBitKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNodeKt$filterTo$1\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,851:1\n54#2,13:852\n50#2,17:865\n50#2,17:882\n50#2,10:918\n60#2,7:929\n50#2,10:945\n60#2,7:956\n10#3,5:899\n15#3,4:905\n10#3,9:909\n10#3,9:936\n10#3,9:965\n1#4:904\n53#5:928\n53#5:955\n12434#6,2:963\n*S KotlinDebug\n*F\n+ 1 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode\n*L\n297#1:852,13\n324#1:865,17\n347#1:882,17\n594#1:918,10\n594#1:929,7\n701#1:945,10\n701#1:956,7\n423#1:899,5\n423#1:905,4\n525#1:909,9\n621#1:936,9\n717#1:965,9\n594#1:928\n701#1:955\n710#1:963,2\n*E\n"})
public final class e<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f30346e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private Object[] f30349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private i0.f f30350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    public static final a f30345d = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private static final e f30347f = new e(0, new Object[0], null);

    /* JADX INFO: compiled from: TrieNode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e$a;", "", "<init>", "()V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "", "EMPTY", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "a", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @l
        public final e a() {
            return e.f30347f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public e(int i10, @l Object[] objArr, @m i0.f fVar) {
        this.f30348a = i10;
        this.f30349b = objArr;
        this.f30350c = fVar;
    }

    private final Object A(e<E> eVar, i0.b bVar, i0.f fVar) {
        if (this == eVar) {
            bVar.e(this.f30349b.length);
            return f30347f;
        }
        Object[] objArr = Intrinsics.g(fVar, this.f30350c) ? this.f30349b : new Object[this.f30349b.length];
        Object[] objArr2 = this.f30349b;
        int i10 = 0;
        for (int i11 = 0; i11 < objArr2.length; i11++) {
            if (!ArraysKt.B8(eVar.f30349b, objArr2[i11])) {
                objArr[i10] = objArr2[i11];
                i10++;
            }
        }
        bVar.e(this.f30349b.length - i10);
        if (i10 == 0) {
            return f30347f;
        }
        if (i10 == 1) {
            return objArr[0];
        }
        if (i10 == this.f30349b.length) {
            return this;
        }
        if (i10 == objArr.length) {
            return new e(0, objArr, fVar);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i10);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        return new e(0, objArrCopyOf, fVar);
    }

    private final e<E> B(int i10, i0.f fVar) {
        if (this.f30350c != fVar) {
            return new e<>(0, g.g(this.f30349b, i10), fVar);
        }
        this.f30349b = g.g(this.f30349b, i10);
        return this;
    }

    private final Object C(e<E> eVar, i0.b bVar, i0.f fVar) {
        if (this == eVar) {
            bVar.e(this.f30349b.length);
            return this;
        }
        Object[] objArr = Intrinsics.g(fVar, this.f30350c) ? this.f30349b : new Object[Math.min(this.f30349b.length, eVar.f30349b.length)];
        Object[] objArr2 = this.f30349b;
        int i10 = 0;
        for (int i11 = 0; i11 < objArr2.length; i11++) {
            if (ArraysKt.B8(eVar.f30349b, objArr2[i11])) {
                objArr[i10] = objArr2[i11];
                i10++;
            }
        }
        bVar.e(i10);
        if (i10 == 0) {
            return f30347f;
        }
        if (i10 == 1) {
            return objArr[0];
        }
        if (i10 == this.f30349b.length) {
            return this;
        }
        if (i10 == eVar.f30349b.length) {
            return eVar;
        }
        if (i10 == objArr.length) {
            return new e(0, objArr, fVar);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i10);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        return new e(0, objArrCopyOf, fVar);
    }

    private final e<E> D(int i10, int i11, E e10, int i12, i0.f fVar) {
        if (this.f30350c == fVar) {
            this.f30349b[i10] = s(i10, i11, e10, i12, fVar);
            return this;
        }
        Object[] objArr = this.f30349b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = s(i10, i11, e10, i12, fVar);
        return new e<>(this.f30348a, objArrCopyOf, fVar);
    }

    private final e<E> G(int i10, int i11, i0.f fVar) {
        if (this.f30350c != fVar) {
            return new e<>(i11 ^ this.f30348a, g.g(this.f30349b, i10), fVar);
        }
        this.f30349b = g.g(this.f30349b, i10);
        this.f30348a ^= i11;
        return this;
    }

    private final e<E> I(int i10, e<E> eVar, i0.f fVar) {
        Object[] objArr = eVar.f30349b;
        if (objArr.length == 1) {
            Object obj = objArr[0];
            if (!(obj instanceof e)) {
                if (this.f30349b.length == 1) {
                    eVar.f30348a = this.f30348a;
                    return eVar;
                }
                eVar = (e<E>) obj;
            }
        }
        if (this.f30350c == fVar) {
            this.f30349b[i10] = eVar;
            return this;
        }
        Object[] objArr2 = this.f30349b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = eVar;
        return new e<>(this.f30348a, objArrCopyOf, fVar);
    }

    private final e<E> J(int i10) {
        Object obj = this.f30349b[i10];
        Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
        return (e) obj;
    }

    private final e<E> L(int i10, int i11) {
        return new e<>(i11 ^ this.f30348a, g.g(this.f30349b, i10), null);
    }

    private final e<E> P(int i10, e<E> eVar) {
        Object[] objArr = eVar.f30349b;
        if (objArr.length == 1) {
            Object obj = objArr[0];
            if (!(obj instanceof e)) {
                if (this.f30349b.length == 1) {
                    eVar.f30348a = this.f30348a;
                    return eVar;
                }
                eVar = (e<E>) obj;
            }
        }
        Object[] objArr2 = this.f30349b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = eVar;
        return new e<>(this.f30348a, objArrCopyOf, null);
    }

    private final e<E> c(int i10, E e10) {
        return new e<>(i10 | this.f30348a, g.c(this.f30349b, q(i10), e10), null);
    }

    private final int d() {
        if (this.f30348a == 0) {
            return this.f30349b.length;
        }
        int iD = 0;
        for (Object obj : this.f30349b) {
            iD += obj instanceof e ? ((e) obj).d() : 1;
        }
        return iD;
    }

    private final e<E> e(E e10) {
        return ArraysKt.B8(this.f30349b, e10) ? this : new e<>(0, g.c(this.f30349b, 0, e10), null);
    }

    private final boolean f(E e10) {
        return ArraysKt.B8(this.f30349b, e10);
    }

    private final e<E> g(E e10) {
        int iAg = ArraysKt.ag(this.f30349b, e10);
        return iAg != -1 ? h(iAg) : this;
    }

    private final e<E> h(int i10) {
        return new e<>(0, g.g(this.f30349b, i10), null);
    }

    private final E k(int i10) {
        return (E) this.f30349b[i10];
    }

    private final boolean l(e<E> eVar) {
        if (this == eVar) {
            return true;
        }
        if (this.f30348a != eVar.f30348a) {
            return false;
        }
        int length = this.f30349b.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f30349b[i10] != eVar.f30349b[i10]) {
                return false;
            }
        }
        return true;
    }

    private final boolean p(int i10) {
        return (i10 & this.f30348a) == 0;
    }

    private final e<E> r(int i10, E e10, int i11, E e11, int i12, i0.f fVar) {
        if (i12 > 30) {
            return new e<>(0, new Object[]{e10, e11}, fVar);
        }
        int iF = g.f(i10, i12);
        int iF2 = g.f(i11, i12);
        if (iF != iF2) {
            return new e<>((1 << iF) | (1 << iF2), iF < iF2 ? new Object[]{e10, e11} : new Object[]{e11, e10}, fVar);
        }
        return new e<>(1 << iF, new Object[]{r(i10, e10, i11, e11, i12 + 5, fVar)}, fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final e<E> s(int i10, int i11, E e10, int i12, i0.f fVar) {
        Object obj = this.f30349b[i10];
        return r(obj != null ? obj.hashCode() : 0, obj, i11, e10, i12 + 5, fVar);
    }

    private final e<E> t(int i10, int i11, E e10, int i12) {
        Object[] objArr = this.f30349b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = s(i10, i11, e10, i12, null);
        return new e<>(this.f30348a, objArrCopyOf, null);
    }

    private final e<E> w(int i10, E e10, i0.f fVar) {
        int iQ = q(i10);
        if (this.f30350c != fVar) {
            return new e<>(i10 | this.f30348a, g.c(this.f30349b, iQ, e10), fVar);
        }
        this.f30349b = g.c(this.f30349b, iQ, e10);
        this.f30348a = i10 | this.f30348a;
        return this;
    }

    private final e<E> x(E e10, b<?> bVar) {
        if (ArraysKt.B8(this.f30349b, e10)) {
            return this;
        }
        bVar.l(bVar.b() + 1);
        if (this.f30350c != bVar.j()) {
            return new e<>(0, g.c(this.f30349b, 0, e10), bVar.j());
        }
        this.f30349b = g.c(this.f30349b, 0, e10);
        return this;
    }

    private final e<E> y(e<E> eVar, i0.b bVar, i0.f fVar) {
        if (this == eVar) {
            bVar.e(this.f30349b.length);
            return this;
        }
        Object[] objArr = this.f30349b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + eVar.f30349b.length);
        Intrinsics.o(objArrCopyOf, "copyOf(...)");
        Object[] objArr2 = eVar.f30349b;
        int length = this.f30349b.length;
        int i10 = 0;
        for (int i11 = 0; i11 < objArr2.length; i11++) {
            if (!ArraysKt.B8(this.f30349b, objArr2[i11])) {
                objArrCopyOf[length + i10] = objArr2[i11];
                i10++;
            }
        }
        int length2 = i10 + this.f30349b.length;
        bVar.e(objArrCopyOf.length - length2);
        if (length2 == this.f30349b.length) {
            return this;
        }
        if (length2 == eVar.f30349b.length) {
            return eVar;
        }
        if (length2 != objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, length2);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
        }
        if (!Intrinsics.g(this.f30350c, fVar)) {
            return new e<>(0, objArrCopyOf, fVar);
        }
        this.f30349b = objArrCopyOf;
        return this;
    }

    private final e<E> z(E e10, b<?> bVar) {
        int iAg = ArraysKt.ag(this.f30349b, e10);
        if (iAg == -1) {
            return this;
        }
        bVar.l(bVar.b() - 1);
        return B(iAg, bVar.j());
    }

    @l
    public final e<E> E(int i10, E e10, int i11, @l b<?> bVar) {
        int iF = 1 << g.f(i10, i11);
        if (!p(iF)) {
            int iQ = q(iF);
            Object obj = this.f30349b[iQ];
            if (obj instanceof e) {
                e<E> eVarJ = J(iQ);
                e<E> eVarZ = i11 == 30 ? eVarJ.z(e10, bVar) : eVarJ.E(i10, e10, i11 + 5, bVar);
                if (this.f30350c == bVar.j() || eVarJ != eVarZ) {
                    return I(iQ, eVarZ, bVar.j());
                }
            } else if (Intrinsics.g(e10, obj)) {
                bVar.l(bVar.b() - 1);
                return G(iQ, iF, bVar.j());
            }
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(@l e<E> eVar, int i10, @l i0.b bVar, @l b<?> bVar2) {
        e<E> eVar2;
        if (this == eVar) {
            bVar.e(d());
            return f30347f;
        }
        if (i10 > 30) {
            return A(eVar, bVar, bVar2.j());
        }
        int i11 = this.f30348a & eVar.f30348a;
        if (i11 != 0) {
            if (Intrinsics.g(this.f30350c, bVar2.j())) {
                eVar2 = this;
            } else {
                int i12 = this.f30348a;
                Object[] objArr = this.f30349b;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                Intrinsics.o(objArrCopyOf, "copyOf(...)");
                eVar2 = new e<>(i12, objArrCopyOf, bVar2.j());
            }
            int i13 = this.f30348a;
            while (i11 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i11);
                int iQ = q(iLowestOneBit);
                int iQ2 = eVar.q(iLowestOneBit);
                Object objF = this.f30349b[iQ];
                Object obj = eVar.f30349b[iQ2];
                boolean z10 = objF instanceof e;
                boolean z11 = obj instanceof e;
                if (z10 && z11) {
                    Intrinsics.n(objF, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                    Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                    objF = ((e) objF).F((e) obj, i10 + 5, bVar, bVar2);
                } else if (z10) {
                    Intrinsics.n(objF, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                    e eVar3 = (e) objF;
                    int iB = bVar2.b();
                    e eVarE = eVar3.E(obj != null ? obj.hashCode() : 0, obj, i10 + 5, bVar2);
                    if (iB != bVar2.b()) {
                        bVar.e(1);
                        Object[] objArr2 = eVarE.f30349b;
                        if (objArr2.length == 1) {
                            objF = objArr2[0];
                            if (objF instanceof e) {
                                objF = eVarE;
                            }
                        }
                    }
                } else if (z11) {
                    Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                    if (((e) obj).i(objF != null ? objF.hashCode() : 0, objF, i10 + 5)) {
                        bVar.e(1);
                        objF = f30347f;
                    }
                } else if (Intrinsics.g(objF, obj)) {
                    bVar.e(1);
                    objF = f30347f;
                }
                if (objF == f30347f) {
                    i13 ^= iLowestOneBit;
                }
                eVar2.f30349b[iQ] = objF;
                i11 ^= iLowestOneBit;
            }
            int i14 = 0;
            int iBitCount = Integer.bitCount(i13);
            if (i13 == 0) {
                return f30347f;
            }
            if (i13 != this.f30348a) {
                if (iBitCount == 1 && i10 != 0) {
                    Object obj2 = eVar2.f30349b[eVar2.q(i13)];
                    return obj2 instanceof e ? new e(i13, new Object[]{obj2}, bVar2.j()) : obj2;
                }
                Object[] objArr3 = new Object[iBitCount];
                Object[] objArr4 = eVar2.f30349b;
                for (int i15 = 0; i15 < objArr4.length; i15++) {
                    Object obj3 = objArr4[i15];
                    f30345d.getClass();
                    if (obj3 != f30347f) {
                        objArr3[i14] = objArr4[i15];
                        i14++;
                    }
                }
                return new e(i13, objArr3, bVar2.j());
            }
            if (!eVar2.l(this)) {
                return eVar2;
            }
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @m
    public final Object H(@l e<E> eVar, int i10, @l i0.b bVar, @l b<?> bVar2) {
        if (this == eVar) {
            bVar.e(d());
            return this;
        }
        if (i10 > 30) {
            return C(eVar, bVar, bVar2.j());
        }
        int i11 = this.f30348a & eVar.f30348a;
        if (i11 == 0) {
            return f30347f;
        }
        e<E> eVar2 = (Intrinsics.g(this.f30350c, bVar2.j()) && i11 == this.f30348a) ? this : new e<>(i11, new Object[Integer.bitCount(i11)], bVar2.j());
        int i12 = i11;
        int i13 = 0;
        int i14 = 0;
        while (i12 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i12);
            int iQ = q(iLowestOneBit);
            int iQ2 = eVar.q(iLowestOneBit);
            Object objH = this.f30349b[iQ];
            Object obj = eVar.f30349b[iQ2];
            boolean z10 = objH instanceof e;
            boolean z11 = obj instanceof e;
            if (z10 && z11) {
                Intrinsics.n(objH, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                objH = ((e) objH).H((e) obj, i10 + 5, bVar, bVar2);
            } else if (z10) {
                Intrinsics.n(objH, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                if (((e) objH).i(obj != null ? obj.hashCode() : 0, obj, i10 + 5)) {
                    bVar.e(1);
                    objH = obj;
                } else {
                    objH = f30347f;
                }
            } else if (z11) {
                Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                if (((e) obj).i(objH != null ? objH.hashCode() : 0, objH, i10 + 5)) {
                    bVar.e(1);
                } else {
                    objH = f30347f;
                }
            } else if (Intrinsics.g(objH, obj)) {
                bVar.e(1);
            } else {
                objH = f30347f;
            }
            if (objH != f30347f) {
                i13 |= iLowestOneBit;
            }
            eVar2.f30349b[i14] = objH;
            i14++;
            i12 ^= iLowestOneBit;
        }
        int iBitCount = Integer.bitCount(i13);
        if (i13 == 0) {
            return f30347f;
        }
        if (i13 == i11) {
            return eVar2.l(this) ? this : eVar2.l(eVar) ? eVar : eVar2;
        }
        if (iBitCount == 1 && i10 != 0) {
            Object obj2 = eVar2.f30349b[eVar2.q(i13)];
            return obj2 instanceof e ? new e(i13, new Object[]{obj2}, bVar2.j()) : obj2;
        }
        Object[] objArr = new Object[iBitCount];
        Object[] objArr2 = eVar2.f30349b;
        int i15 = 0;
        for (int i16 = 0; i16 < objArr2.length; i16++) {
            Object obj3 = objArr2[i16];
            f30345d.getClass();
            if (obj3 != f30347f) {
                objArr[i15] = objArr2[i16];
                i15++;
            }
        }
        return new e(i13, objArr, bVar2.j());
    }

    @l
    public final e<E> K(int i10, E e10, int i11) {
        int iF = 1 << g.f(i10, i11);
        if (!p(iF)) {
            int iQ = q(iF);
            Object obj = this.f30349b[iQ];
            if (obj instanceof e) {
                e<E> eVarJ = J(iQ);
                e<E> eVarG = i11 == 30 ? eVarJ.g(e10) : eVarJ.K(i10, e10, i11 + 5);
                if (eVarJ != eVarG) {
                    return P(iQ, eVarG);
                }
            } else if (Intrinsics.g(e10, obj)) {
                return L(iQ, iF);
            }
        }
        return this;
    }

    public final void M(int i10) {
        this.f30348a = i10;
    }

    public final void N(@l Object[] objArr) {
        this.f30349b = objArr;
    }

    public final void O(@m i0.f fVar) {
        this.f30350c = fVar;
    }

    @l
    public final e<E> b(int i10, E e10, int i11) {
        int iF = 1 << g.f(i10, i11);
        if (p(iF)) {
            return c(iF, e10);
        }
        int iQ = q(iF);
        Object obj = this.f30349b[iQ];
        if (obj instanceof e) {
            e<E> eVarJ = J(iQ);
            e<E> eVarE = i11 == 30 ? eVarJ.e(e10) : eVarJ.b(i10, e10, i11 + 5);
            if (eVarJ != eVarE) {
                return P(iQ, eVarE);
            }
        } else if (!Intrinsics.g(e10, obj)) {
            return t(iQ, i10, e10, i11);
        }
        return this;
    }

    public final boolean i(int i10, E e10, int i11) {
        int iF = 1 << g.f(i10, i11);
        if (p(iF)) {
            return false;
        }
        int iQ = q(iF);
        Object obj = this.f30349b[iQ];
        if (!(obj instanceof e)) {
            return Intrinsics.g(e10, obj);
        }
        e<E> eVarJ = J(iQ);
        return i11 == 30 ? ArraysKt.B8(eVarJ.f30349b, e10) : eVarJ.i(i10, e10, i11 + 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean j(@l e<E> eVar, int i10) {
        if (this == eVar) {
            return true;
        }
        if (i10 > 30) {
            for (Object obj : eVar.f30349b) {
                if (!ArraysKt.B8(this.f30349b, obj)) {
                    return false;
                }
            }
            return true;
        }
        int i11 = this.f30348a;
        int i12 = eVar.f30348a;
        int i13 = i11 & i12;
        if (i13 != i12) {
            return false;
        }
        while (i13 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i13);
            int iQ = q(iLowestOneBit);
            int iQ2 = eVar.q(iLowestOneBit);
            Object obj2 = this.f30349b[iQ];
            Object obj3 = eVar.f30349b[iQ2];
            boolean z10 = obj2 instanceof e;
            boolean z11 = obj3 instanceof e;
            if (z10 && z11) {
                Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                Intrinsics.n(obj3, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                if (!((e) obj2).j((e) obj3, i10 + 5)) {
                    return false;
                }
            } else if (z10) {
                Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                if (!((e) obj2).i(obj3 != null ? obj3.hashCode() : 0, obj3, i10 + 5)) {
                    return false;
                }
            } else if (z11 || !Intrinsics.g(obj2, obj3)) {
                return false;
            }
            i13 ^= iLowestOneBit;
        }
        return true;
    }

    public final int m() {
        return this.f30348a;
    }

    @l
    public final Object[] n() {
        return this.f30349b;
    }

    @m
    public final i0.f o() {
        return this.f30350c;
    }

    public final int q(int i10) {
        return Integer.bitCount((i10 - 1) & this.f30348a);
    }

    @l
    public final e<E> u(int i10, E e10, int i11, @l b<?> bVar) {
        int iF = 1 << g.f(i10, i11);
        if (p(iF)) {
            bVar.l(bVar.b() + 1);
            return w(iF, e10, bVar.j());
        }
        int iQ = q(iF);
        Object obj = this.f30349b[iQ];
        if (obj instanceof e) {
            e<E> eVarJ = J(iQ);
            e<E> eVarX = i11 == 30 ? eVarJ.x(e10, bVar) : eVarJ.u(i10, e10, i11 + 5, bVar);
            if (eVarJ != eVarX) {
                return I(iQ, eVarX, bVar.j());
            }
        } else if (!Intrinsics.g(e10, obj)) {
            bVar.l(bVar.b() + 1);
            return D(iQ, i10, e10, i11, bVar.j());
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @l
    public final e<E> v(@l e<E> eVar, int i10, @l i0.b bVar, @l b<?> bVar2) {
        Object objR;
        Object[] objArr;
        if (this == eVar) {
            bVar.f(bVar.d() + d());
            return this;
        }
        if (i10 > 30) {
            return y(eVar, bVar, bVar2.j());
        }
        int i11 = this.f30348a;
        int i12 = eVar.f30348a | i11;
        e<E> eVar2 = (i12 == i11 && Intrinsics.g(this.f30350c, bVar2.j())) ? this : new e<>(i12, new Object[Integer.bitCount(i12)], bVar2.j());
        int i13 = i12;
        int i14 = 0;
        while (i13 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i13);
            int iQ = q(iLowestOneBit);
            int iQ2 = eVar.q(iLowestOneBit);
            Object[] objArr2 = eVar2.f30349b;
            if (p(iLowestOneBit)) {
                objR = eVar.f30349b[iQ2];
            } else if (eVar.p(iLowestOneBit)) {
                objR = this.f30349b[iQ];
            } else {
                objR = this.f30349b[iQ];
                Object obj = eVar.f30349b[iQ2];
                boolean z10 = objR instanceof e;
                boolean z11 = obj instanceof e;
                if (z10 && z11) {
                    Intrinsics.n(objR, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                    Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                    objR = ((e) objR).v((e) obj, i10 + 5, bVar, bVar2);
                } else if (z10) {
                    Intrinsics.n(objR, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                    e eVar3 = (e) objR;
                    int iB = bVar2.b();
                    objR = eVar3.u(obj != null ? obj.hashCode() : 0, obj, i10 + 5, bVar2);
                    if (bVar2.b() == iB) {
                        bVar.f(bVar.d() + 1);
                    }
                    Unit unit = Unit.f107790a;
                } else if (z11) {
                    Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
                    e eVar4 = (e) obj;
                    int iB2 = bVar2.b();
                    objR = eVar4.u(objR != null ? objR.hashCode() : 0, objR, i10 + 5, bVar2);
                    if (bVar2.b() == iB2) {
                        bVar.f(bVar.d() + 1);
                    }
                    Unit unit2 = Unit.f107790a;
                } else if (Intrinsics.g(objR, obj)) {
                    bVar.f(bVar.d() + 1);
                    Unit unit3 = Unit.f107790a;
                } else {
                    objArr = objArr2;
                    objR = r(objR != null ? objR.hashCode() : 0, objR, obj != null ? obj.hashCode() : 0, obj, i10 + 5, bVar2.j());
                    objArr[i14] = objR;
                    i14++;
                    i13 ^= iLowestOneBit;
                }
            }
            objArr = objArr2;
            objArr[i14] = objR;
            i14++;
            i13 ^= iLowestOneBit;
        }
        return l(eVar2) ? this : eVar.l(eVar2) ? eVar : eVar2;
    }

    public e(int i10, @l Object[] objArr) {
        this(i10, objArr, null);
    }
}