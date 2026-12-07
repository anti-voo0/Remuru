package androidx.compose.runtime.snapshots;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.a9;
import java.util.Collection;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: compiled from: SnapshotStateSet.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0007\u0018\u0000 9*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00060\u0005j\u0002`\u0006:\u00019B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\u0014J\u001d\u0010\"\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b\"\u0010\u0018J\u000f\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010\bJ\u0017\u0010$\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b$\u0010\u0014J\u001d\u0010%\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b%\u0010\u0018J\u001d\u0010&\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b&\u0010\u0018J\u001f\u0010+\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020)H\u0016¢\u0006\u0004\b-\u0010.R$\u00103\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R \u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8AX\u0080\u0004¢\u0006\f\u0012\u0004\b5\u0010\b\u001a\u0004\b4\u0010\u0010R\u0014\u00108\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010.¨\u0006:"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "T", "Landroid/os/Parcelable;", "Landroidx/compose/runtime/snapshots/c1;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "<init>", "()V", "Landroidx/compose/runtime/snapshots/e1;", "value", "", "c", "(Landroidx/compose/runtime/snapshots/e1;)V", "", "m", "()Ljava/util/Set;", "element", "", "contains", "(Ljava/lang/Object;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "", "toString", "()Ljava/lang/String;", "add", "addAll", "clear", "remove", "removeAll", "retainAll", "Landroid/os/Parcel;", "parcel", "", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "Landroidx/compose/runtime/snapshots/e1;", "M", "()Landroidx/compose/runtime/snapshots/e1;", "firstStateRecord", "e", "i", "debuggerDisplayValue", "j", "size", "b", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"BanParcelableUsage"})
@SourceDebugExtension({"SMAP\nSnapshotStateSet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateSet.android.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSet\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 SnapshotStateSet.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSetKt\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n2529#2:143\n2529#2:153\n2415#2,2:164\n1941#2:166\n2417#2,4:167\n2529#2:187\n2415#2,2:198\n1941#2:200\n2417#2,4:201\n2415#2,2:214\n1941#2:216\n2417#2,2:218\n2420#2:224\n2529#2:236\n2415#2,2:247\n1941#2:249\n2417#2,4:250\n2529#2:270\n2415#2,2:281\n1941#2:283\n2417#2,4:284\n2529#2:296\n139#3,6:144\n145#3:151\n114#3:152\n146#3,9:154\n110#3:163\n155#3,6:172\n139#3,6:178\n145#3:185\n114#3:186\n146#3,9:188\n110#3:197\n155#3,6:206\n164#3:212\n110#3:213\n165#3,4:220\n170#3:226\n139#3,6:227\n145#3:234\n114#3:235\n146#3,9:237\n110#3:246\n155#3,6:255\n139#3,6:261\n145#3:268\n114#3:269\n146#3,9:271\n110#3:280\n155#3,6:289\n114#3:295\n33#4:150\n33#4:184\n33#4:217\n33#4:233\n33#4:267\n1#5:171\n1#5:205\n1#5:225\n1#5:254\n1#5:288\n*S KotlinDebug\n*F\n+ 1 SnapshotStateSet.android.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSet\n*L\n77#1:143\n81#1:153\n81#1:164,2\n81#1:166\n81#1:167,4\n83#1:187\n83#1:198,2\n83#1:200\n83#1:201,4\n87#1:214,2\n87#1:216\n87#1:218,2\n87#1:224\n89#1:236\n89#1:247,2\n89#1:249\n89#1:250,4\n91#1:270\n91#1:281,2\n91#1:283\n91#1:284,4\n105#1:296\n81#1:144,6\n81#1:151\n81#1:152\n81#1:154,9\n81#1:163\n81#1:172,6\n83#1:178,6\n83#1:185\n83#1:186\n83#1:188,9\n83#1:197\n83#1:206,6\n87#1:212\n87#1:213\n87#1:220,4\n87#1:226\n89#1:227,6\n89#1:234\n89#1:235\n89#1:237,9\n89#1:246\n89#1:255,6\n91#1:261,6\n91#1:268\n91#1:269\n91#1:271,9\n91#1:280\n91#1:289,6\n105#1:295\n81#1:150\n83#1:184\n87#1:217\n89#1:233\n91#1:267\n81#1:171\n83#1:205\n87#1:225\n89#1:254\n91#1:288\n*E\n"})
public final class SnapshotStateSet<T> implements Parcelable, c1, Set<T>, RandomAccess, KMutableSet {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f31166c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private e1 f31167a = s0.j(this, androidx.compose.runtime.external.kotlinx.collections.immutable.a.K());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final b f31165b = new b();

    @qd.l
    @JvmField
    public static final Parcelable.Creator<SnapshotStateSet<Object>> CREATOR = new a();

    /* JADX INFO: compiled from: SnapshotStateSet.android.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001J)\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"androidx/compose/runtime/snapshots/SnapshotStateSet$a", "Landroid/os/Parcelable$ClassLoaderCreator;", "Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "", "Landroid/os/Parcel;", "parcel", "Ljava/lang/ClassLoader;", "loader", "b", "(Landroid/os/Parcel;Ljava/lang/ClassLoader;)Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "a", "(Landroid/os/Parcel;)Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "", "size", "", "c", "(I)[Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnapshotStateSet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateSet.android.kt\nandroidx/compose/runtime/snapshots/SnapshotStateSet$Companion$CREATOR$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
    public static final class a implements Parcelable.ClassLoaderCreator<SnapshotStateSet<Object>> {
        a() {
        }

        public SnapshotStateSet<Object> a(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SnapshotStateSet<Object> createFromParcel(Parcel parcel, ClassLoader classLoader) {
            SnapshotStateSet<Object> snapshotStateSet = new SnapshotStateSet<>();
            if (classLoader == null) {
                classLoader = SnapshotStateSet.class.getClassLoader();
            }
            int i10 = parcel.readInt();
            for (int i11 = 0; i11 < i10; i11++) {
                snapshotStateSet.add(parcel.readValue(classLoader));
            }
            return snapshotStateSet;
        }

        public SnapshotStateSet<Object>[] c(int i10) {
            return new SnapshotStateSet[i10];
        }

        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i10) {
            return new SnapshotStateSet[i10];
        }

        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }
    }

    /* JADX INFO: compiled from: SnapshotStateSet.android.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateSet$b;", "", "<init>", "()V", "Landroid/os/Parcelable$Creator;", "Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "CREATOR", "Landroid/os/Parcelable$Creator;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static /* synthetic */ void i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(Collection collection, Set set) {
        return set.retainAll(CollectionsKt.f6(collection));
    }

    @Override // androidx.compose.runtime.snapshots.c1
    @qd.l
    public e1 M() {
        return this.f31167a;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(T t10) {
        int iK;
        androidx.compose.runtime.external.kotlinx.collections.immutable.i<T> iVarL;
        m mVarL;
        boolean zB;
        do {
            synchronized (s0.f31314a) {
                e1 e1Var = this.f31167a;
                Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>");
                g1 g1Var = (g1) a0.J((g1) e1Var);
                iK = g1Var.k();
                iVarL = g1Var.l();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(iVarL);
            androidx.compose.runtime.external.kotlinx.collections.immutable.i iVarAdd = iVarL.add((Object) t10);
            if (iVarAdd.equals(iVarL)) {
                return false;
            }
            e1 e1Var2 = this.f31167a;
            Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>");
            g1 g1Var2 = (g1) e1Var2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zB = s0.b((g1) a0.y0(g1Var2, this, mVarL), iK, iVarAdd);
            }
            a0.a0(mVarL, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(@qd.l Collection<? extends T> collection) {
        int iK;
        androidx.compose.runtime.external.kotlinx.collections.immutable.i<T> iVarL;
        m mVarL;
        boolean zB;
        do {
            synchronized (s0.f31314a) {
                e1 e1Var = this.f31167a;
                Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>");
                g1 g1Var = (g1) a0.J((g1) e1Var);
                iK = g1Var.k();
                iVarL = g1Var.l();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(iVarL);
            androidx.compose.runtime.external.kotlinx.collections.immutable.i iVarAddAll = iVarL.addAll((Collection) collection);
            if (Intrinsics.g(iVarAddAll, iVarL)) {
                return false;
            }
            e1 e1Var2 = this.f31167a;
            Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>");
            g1 g1Var2 = (g1) e1Var2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zB = s0.b((g1) a0.y0(g1Var2, this, mVarL), iK, iVarAddAll);
            }
            a0.a0(mVarL, this);
        } while (!zB);
        return true;
    }

    @Override // androidx.compose.runtime.snapshots.c1
    public void c(@qd.l e1 e1Var) {
        e1Var.i(this.f31167a);
        this.f31167a = (g1) e1Var;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        m mVarL;
        e1 e1Var = this.f31167a;
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>");
        g1 g1Var = (g1) e1Var;
        synchronized (a0.O()) {
            m.f31262e.getClass();
            mVarL = a0.L();
            g1 g1Var2 = (g1) a0.y0(g1Var, this, mVarL);
            synchronized (s0.f31314a) {
                g1Var2.n(androidx.compose.runtime.external.kotlinx.collections.immutable.a.K());
                g1Var2.m(g1Var2.k() + 1);
            }
        }
        a0.a0(mVarL, this);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return s0.f(this).l().contains(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(@qd.l Collection<?> collection) {
        return s0.f(this).l().containsAll(collection);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @qd.l
    @JvmName(name = "getDebuggerDisplayValue")
    public final Set<T> e() {
        e1 e1Var = this.f31167a;
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>");
        return ((g1) a0.J((g1) e1Var)).l();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return s0.f(this).l().isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    @qd.l
    public Iterator<T> iterator() {
        return new f1(this, s0.f(this).l().iterator());
    }

    public int j() {
        return s0.f(this).l().size();
    }

    @qd.l
    public final Set<T> m() {
        return s0.f(this).l();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        int iK;
        androidx.compose.runtime.external.kotlinx.collections.immutable.i<T> iVarL;
        m mVarL;
        boolean zB;
        do {
            synchronized (s0.f31314a) {
                e1 e1Var = this.f31167a;
                Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>");
                g1 g1Var = (g1) a0.J((g1) e1Var);
                iK = g1Var.k();
                iVarL = g1Var.l();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(iVarL);
            androidx.compose.runtime.external.kotlinx.collections.immutable.i iVarRemove = iVarL.remove(obj);
            if (iVarRemove.equals(iVarL)) {
                return false;
            }
            e1 e1Var2 = this.f31167a;
            Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>");
            g1 g1Var2 = (g1) e1Var2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zB = s0.b((g1) a0.y0(g1Var2, this, mVarL), iK, iVarRemove);
            }
            a0.a0(mVarL, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(@qd.l Collection<?> collection) {
        int iK;
        androidx.compose.runtime.external.kotlinx.collections.immutable.i<T> iVarL;
        m mVarL;
        boolean zB;
        do {
            synchronized (s0.f31314a) {
                e1 e1Var = this.f31167a;
                Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.withCurrent>");
                g1 g1Var = (g1) a0.J((g1) e1Var);
                iK = g1Var.k();
                iVarL = g1Var.l();
                Unit unit = Unit.f107790a;
            }
            Intrinsics.m(iVarL);
            androidx.compose.runtime.external.kotlinx.collections.immutable.i iVarRemoveAll = iVarL.removeAll((Collection) collection);
            if (Intrinsics.g(iVarRemoveAll, iVarL)) {
                return false;
            }
            e1 e1Var2 = this.f31167a;
            Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSetKt.writable>");
            g1 g1Var2 = (g1) e1Var2;
            synchronized (a0.O()) {
                m.f31262e.getClass();
                mVarL = a0.L();
                zB = s0.b((g1) a0.y0(g1Var2, this, mVarL), iK, iVarRemoveAll);
            }
            a0.a0(mVarL, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(@qd.l final Collection<?> collection) {
        return s0.i(this, new Function1() { // from class: androidx.compose.runtime.snapshots.r0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SnapshotStateSet.l(collection, (Set) obj));
            }
        });
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return j();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.a(this);
    }

    @qd.l
    public String toString() {
        e1 e1Var = this.f31167a;
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateSetStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateSet>");
        return "SnapshotStateSet(value=" + ((g1) a0.J((g1) e1Var)).l() + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@qd.l Parcel parcel, int i10) {
        Set<T> setM = m();
        parcel.writeInt(j());
        Iterator<T> it = setM.iterator();
        if (it.hasNext()) {
            parcel.writeValue(it.next());
        }
    }

    @Override // java.util.Set, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.b(this, tArr);
    }
}