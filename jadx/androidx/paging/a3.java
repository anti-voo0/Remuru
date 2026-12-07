package androidx.paging;

import androidx.annotation.c1;
import androidx.paging.g1;
import androidx.paging.r2;
import androidx.paging.w3;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PagedStorage.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\"\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00020\u00010\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005:\u0001BB\t\b\u0016¢\u0006\u0004\b\u0006\u0010\u0007B+\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\rB\u0017\b\u0012\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u0006\u0010\u000fJA\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0010\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015Jb\u0010\u0002\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00162\u0006\u0010\u0017\u001a\u00020\b2B\b\u0004\u0010\u001c\u001a<\u0012\u001d\u0012\u001b\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\n¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00028\u00010\u0018H\u0082\b¢\u0006\u0004\b\u0002\u0010\u001dJ'\u0010!\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b#\u0010$JK\u0010'\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0010\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00028\u00002\u0006\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010+J!\u0010/\u001a\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0000\u0018\u00010.2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b/\u00100J\u001a\u00101\u001a\u0004\u0018\u00018\u00002\u0006\u0010)\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b1\u0010+J\u001d\u00102\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b4\u00103J%\u00106\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u00105\u001a\u00020\b¢\u0006\u0004\b6\u0010\"J/\u00108\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b8\u00109J/\u0010:\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b:\u00109J-\u0010;\u001a\u00020\u00132\u0010\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0000¢\u0006\u0004\b;\u0010<J-\u0010=\u001a\u00020\u00132\u0010\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0000¢\u0006\u0004\b=\u0010<J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@R$\u0010D\u001a\u0012\u0012\u000e\u0012\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\n0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR$\u0010I\u001a\u00020\b2\u0006\u0010E\u001a\u00020\b8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bF\u0010;\u001a\u0004\bG\u0010HR$\u0010K\u001a\u00020\b2\u0006\u0010E\u001a\u00020\b8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bG\u0010;\u001a\u0004\bJ\u0010HR$\u0010\u0010\u001a\u00020\b2\u0006\u0010E\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010;\u001a\u0004\bM\u0010HR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010NR$\u0010P\u001a\u00020\b2\u0006\u0010E\u001a\u00020\b8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bO\u0010;\u001a\u0004\bF\u0010HR\u0016\u0010R\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010;R\u0014\u0010U\u001a\u00028\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010W\u001a\u00028\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bV\u0010TR$\u0010[\u001a\u00020\b2\u0006\u0010E\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u0010H\"\u0004\bY\u0010ZR\u0011\u0010]\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\\\u0010HR\u0016\u0010_\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010TR\u0016\u0010`\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010TR\u0014\u0010b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010H¨\u0006c"}, d2 = {"Landroidx/paging/a3;", "", "T", "Ljava/util/AbstractList;", "Landroidx/paging/g1$a;", "Landroidx/paging/a4;", "<init>", "()V", "", "leadingNulls", "Landroidx/paging/w3$b$c;", "page", "trailingNulls", "(ILandroidx/paging/w3$b$c;I)V", "other", "(Landroidx/paging/a3;)V", "positionOffset", "", "counted", "", "z", "(ILandroidx/paging/w3$b$c;IIZ)V", "V", "localIndex", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "pageInternalIndex", "onLastPage", "(ILkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "maxSize", "requiredRemaining", "localPageIndex", "E", "(III)Z", "S", "()Landroidx/paging/a3;", "Landroidx/paging/a3$a;", "callback", "x", "(ILandroidx/paging/w3$b$c;IILandroidx/paging/a3$a;Z)V", "index", "getItem", "(I)Ljava/lang/Object;", "Landroidx/paging/r2$e;", "config", "Landroidx/paging/y3;", "w", "(Landroidx/paging/r2$e;)Landroidx/paging/y3;", "get", "G", "(II)Z", "F", "countToBeAdded", "Q", "insertNulls", "X", "(ZIILandroidx/paging/a3$a;)Z", "U", "I", "(Landroidx/paging/w3$b$c;Landroidx/paging/a3$a;)V", "j", "", "toString", "()Ljava/lang/String;", "", "a", "Ljava/util/List;", "pages", "value", "b", "c", "()I", "placeholdersBefore", "e", "placeholdersAfter", "d", "t", "Z", "f", "dataCount", "g", "lastLoadAroundLocalIndex", "n", "()Ljava/lang/Object;", "firstLoadedItem", "q", "lastLoadedItem", "o", "O", "(I)V", "lastLoadAroundIndex", "s", "middleOfLoadedRange", "i", "prevKey", "nextKey", "m", "size", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagedStorage.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagedStorage.jvmAndAndroid.kt\nandroidx/paging/PagedStorage\n*L\n1#1,343:1\n142#1,15:344\n*S KotlinDebug\n*F\n+ 1 PagedStorage.jvmAndAndroid.kt\nandroidx/paging/PagedStorage\n*L\n161#1:344,15\n*E\n"})
public final class a3<T> extends AbstractList<T> implements g1.a<Object>, a4<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<w3.b.c<?, T>> f59596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f59597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f59598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f59599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f59600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f59601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f59602g;

    /* JADX INFO: compiled from: PagedStorage.jvmAndAndroid.kt */
    @androidx.annotation.c1({c1.a.LIBRARY})
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Landroidx/paging/a3$a;", "", "", "count", "", "e", "(I)V", "leadingNulls", "changed", "added", "b", "(III)V", "endPosition", "l", "startOfDrops", "j", "(II)V", "i", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        void b(int i10, int i11, int i12);

        void e(int i10);

        void i(int i10, int i11);

        void j(int i10, int i11);

        void l(int i10, int i11, int i12);
    }

    public a3() {
        this.f59596a = new ArrayList();
        this.f59600e = true;
    }

    public static /* synthetic */ void B(a3 a3Var, int i10, w3.b.c cVar, int i11, int i12, a aVar, boolean z10, int i13, Object obj) {
        if ((i13 & 32) != 0) {
            z10 = true;
        }
        a3Var.x(i10, cVar, i11, i12, aVar, z10);
    }

    private final boolean E(int i10, int i11, int i12) {
        return this.f59601f > i10 && this.f59596a.size() > 2 && this.f59601f - this.f59596a.get(i12).o().size() >= i11;
    }

    public static /* synthetic */ void J(a3 a3Var, w3.b.c cVar, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        a3Var.I(cVar, aVar);
    }

    private final <V> V T(int i10, Function2<? super w3.b.c<?, T>, ? super Integer, ? extends V> function2) {
        int size = this.f59596a.size();
        int i11 = 0;
        while (i11 < size) {
            int size2 = this.f59596a.get(i11).o().size();
            if (size2 > i10) {
                break;
            }
            i10 -= size2;
            i11++;
        }
        return function2.invoke(this.f59596a.get(i11), Integer.valueOf(i10));
    }

    public static /* synthetic */ void l(a3 a3Var, w3.b.c cVar, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        a3Var.j(cVar, aVar);
    }

    private final void z(int i10, w3.b.c<?, T> cVar, int i11, int i12, boolean z10) {
        this.f59597b = i10;
        this.f59596a.clear();
        this.f59596a.add(cVar);
        this.f59598c = i11;
        this.f59599d = i12;
        this.f59601f = cVar.o().size();
        this.f59600e = z10;
        this.f59602g = cVar.o().size() / 2;
    }

    public final boolean F(int i10, int i11) {
        return E(i10, i11, this.f59596a.size() - 1);
    }

    public final boolean G(int i10, int i11) {
        return E(i10, i11, 0);
    }

    public final void I(@qd.l w3.b.c<?, T> page, @qd.m a aVar) {
        Intrinsics.p(page, "page");
        int size = page.o().size();
        if (size == 0) {
            return;
        }
        this.f59596a.add(0, page);
        this.f59601f += size;
        int iMin = Math.min(this.f59597b, size);
        int i10 = size - iMin;
        if (iMin != 0) {
            this.f59597b -= iMin;
        }
        this.f59599d -= i10;
        if (aVar != null) {
            aVar.b(this.f59597b, iMin, i10);
        }
    }

    public /* bridge */ Object M(int i10) {
        return super.remove(i10);
    }

    public final void O(int i10) {
        this.f59602g = RangesKt.I(i10 - this.f59597b, 0, this.f59601f - 1);
    }

    public final boolean Q(int i10, int i11, int i12) {
        return this.f59601f + i12 > i10 && this.f59596a.size() > 1 && this.f59601f >= i11;
    }

    @qd.l
    public final a3<T> S() {
        return new a3<>(this);
    }

    public final boolean U(boolean z10, int i10, int i11, @qd.l a callback) {
        Intrinsics.p(callback, "callback");
        int i12 = 0;
        while (F(i10, i11)) {
            List<w3.b.c<?, T>> list = this.f59596a;
            int size = list.remove(list.size() - 1).o().size();
            i12 += size;
            this.f59601f -= size;
        }
        int i13 = this.f59602g;
        int i14 = this.f59601f;
        int i15 = i14 - 1;
        if (i13 > i15) {
            i13 = i15;
        }
        this.f59602g = i13;
        if (i12 > 0) {
            int i16 = this.f59597b + i14;
            if (z10) {
                this.f59598c += i12;
                callback.i(i16, i12);
            } else {
                callback.j(i16, i12);
            }
        }
        return i12 > 0;
    }

    public final boolean X(boolean z10, int i10, int i11, @qd.l a callback) {
        Intrinsics.p(callback, "callback");
        int i12 = 0;
        while (E(i10, i11, 0)) {
            int size = this.f59596a.remove(0).o().size();
            i12 += size;
            this.f59601f -= size;
        }
        int i13 = this.f59602g - i12;
        if (i13 < 0) {
            i13 = 0;
        }
        this.f59602g = i13;
        if (i12 > 0) {
            if (z10) {
                int i14 = this.f59597b;
                this.f59597b = i14 + i12;
                callback.i(i14, i12);
            } else {
                this.f59599d += i12;
                callback.j(this.f59597b, i12);
            }
        }
        return i12 > 0;
    }

    @Override // androidx.paging.a4
    public int b() {
        return this.f59601f;
    }

    @Override // androidx.paging.a4
    public int c() {
        return this.f59597b;
    }

    @Override // androidx.paging.a4
    public int e() {
        return this.f59598c;
    }

    @Override // androidx.paging.g1.a
    @qd.m
    public Object f() {
        if (!this.f59600e || this.f59598c > 0) {
            return ((w3.b.c) CollectionsKt.u3(this.f59596a)).t();
        }
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    @qd.m
    public T get(int i10) {
        int i11 = i10 - this.f59597b;
        if (i10 < 0 || i10 >= m()) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index: ", i10, ", Size: ");
            sbA.append(m());
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        if (i11 < 0 || i11 >= this.f59601f) {
            return null;
        }
        return getItem(i11);
    }

    @Override // androidx.paging.a4
    @qd.l
    public T getItem(int i10) {
        int size = this.f59596a.size();
        int i11 = 0;
        while (i11 < size) {
            int size2 = this.f59596a.get(i11).o().size();
            if (size2 > i10) {
                break;
            }
            i10 -= size2;
            i11++;
        }
        return this.f59596a.get(i11).o().get(i10);
    }

    @Override // androidx.paging.g1.a
    @qd.m
    public Object i() {
        if (!this.f59600e || this.f59597b + this.f59599d > 0) {
            return ((w3.b.c) CollectionsKt.G2(this.f59596a)).w();
        }
        return null;
    }

    public final void j(@qd.l w3.b.c<?, T> page, @qd.m a aVar) {
        Intrinsics.p(page, "page");
        int size = page.o().size();
        if (size == 0) {
            return;
        }
        this.f59596a.add(page);
        this.f59601f += size;
        int iMin = Math.min(this.f59598c, size);
        int i10 = size - iMin;
        if (iMin != 0) {
            this.f59598c -= iMin;
        }
        if (aVar != null) {
            aVar.l((this.f59597b + this.f59601f) - size, iMin, i10);
        }
    }

    @Override // androidx.paging.a4
    public int m() {
        return this.f59597b + this.f59601f + this.f59598c;
    }

    @qd.l
    public final T n() {
        return (T) CollectionsKt.G2(((w3.b.c) CollectionsKt.G2(this.f59596a)).o());
    }

    public final int o() {
        return this.f59597b + this.f59602g;
    }

    @qd.l
    public final T q() {
        return (T) CollectionsKt.u3(((w3.b.c) CollectionsKt.u3(this.f59596a)).o());
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ T remove(int i10) {
        return (T) super.remove(i10);
    }

    public final int s() {
        return (this.f59601f / 2) + this.f59597b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return m();
    }

    public final int t() {
        return this.f59599d;
    }

    @Override // java.util.AbstractCollection
    @qd.l
    public String toString() {
        return "leading " + this.f59597b + ", dataCount " + this.f59601f + ", trailing " + this.f59598c + StringUtil.SPACE + CollectionsKt.r3(this.f59596a, " ", null, null, 0, null, null, 62, null);
    }

    @qd.m
    public final y3<?, T> w(@qd.l r2.e config) {
        Intrinsics.p(config, "config");
        if (this.f59596a.isEmpty()) {
            return null;
        }
        List listA6 = CollectionsKt.a6(this.f59596a);
        Intrinsics.n(listA6, "null cannot be cast to non-null type kotlin.collections.List<androidx.paging.PagingSource.LoadResult.Page<kotlin.Any, T of androidx.paging.PagedStorage>>");
        return new y3<>(listA6, Integer.valueOf(o()), new c3(config.f60674a, config.f60675b, config.f60676c, config.f60677d, config.f60678e, 0, 32, null), this.f59597b);
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public final void x(int i10, @qd.l w3.b.c<?, T> page, int i11, int i12, @qd.l a callback, boolean z10) {
        Intrinsics.p(page, "page");
        Intrinsics.p(callback, "callback");
        z(i10, page, i11, i12, z10);
        callback.e(m());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a3(int i10, @qd.l w3.b.c<?, T> page, int i11) {
        this();
        Intrinsics.p(page, "page");
        z(i10, page, i11, 0, true);
    }

    private a3(a3<T> a3Var) {
        ArrayList arrayList = new ArrayList();
        this.f59596a = arrayList;
        this.f59600e = true;
        arrayList.addAll(a3Var.f59596a);
        this.f59597b = a3Var.f59597b;
        this.f59598c = a3Var.f59598c;
        this.f59599d = a3Var.f59599d;
        this.f59600e = a3Var.f59600e;
        this.f59601f = a3Var.f59601f;
        this.f59602g = a3Var.f59602g;
    }
}