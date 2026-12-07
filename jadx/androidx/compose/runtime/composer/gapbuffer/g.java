package androidx.compose.runtime.composer.gapbuffer;

import androidx.compose.runtime.internal.y0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010\"\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b$\u0010\u0018J\u0015\u0010%\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b%\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010'\u001a\u0004\b1\u0010)R6\u00108\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u000102j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`38\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b1\u00104\u001a\u0004\b&\u00105\"\u0004\b6\u00107R\"\u0010=\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u00109\u001a\u0004\b0\u0010:\"\u0004\b;\u0010<R\"\u0010?\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010'\u001a\u0004\b*\u0010)\"\u0004\b>\u0010\u0018¨\u0006@"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/g;", "Le0/d;", "", "key", "", "sourceInformation", "dataStartOffset", "<init>", "(ILjava/lang/String;I)V", "k", "()Landroidx/compose/runtime/composer/gapbuffer/g;", "", "group", "", "f", "(Ljava/lang/Object;)V", "Landroidx/compose/runtime/composer/gapbuffer/e;", "anchor", "", "j", "(Landroidx/compose/runtime/composer/gapbuffer/e;)Z", "dataOffset", "s", "i", "(I)V", "Landroidx/compose/runtime/composer/gapbuffer/q;", "writer", "n", "(Landroidx/compose/runtime/composer/gapbuffer/q;I)V", "Landroidx/compose/runtime/composer/gapbuffer/n;", "table", "m", "(Landroidx/compose/runtime/composer/gapbuffer/n;I)V", "predecessor", "g", "(Landroidx/compose/runtime/composer/gapbuffer/q;II)V", "h", "l", "a", "I", "getKey", "()I", "b", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "r", "(Ljava/lang/String;)V", "c", "d", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "q", "(Ljava/util/ArrayList;)V", "groups", "Z", "()Z", "o", "(Z)V", "closed", "p", "dataEndOffset", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/GapGroupSourceInformation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4244:1\n1#2:4245\n926#3,8:4246\n916#3,7:4254\n106#4:4261\n35#4,5:4262\n107#4:4267\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/GapGroupSourceInformation\n*L\n860#1:4246,8\n876#1:4254,7\n887#1:4261\n887#1:4262,5\n887#1:4267\n*E\n"})
public final class g implements e0.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f29744g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private String f29746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private ArrayList<Object> f29748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f29749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f29750f;

    public g(int i10, @qd.m String str, int i11) {
        this.f29745a = i10;
        this.f29746b = str;
        this.f29747c = i11;
    }

    private final void f(Object obj) {
        ArrayList<Object> arrayList = this.f29748d;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.f29748d = arrayList;
        arrayList.add(obj);
    }

    private final boolean j(e eVar) {
        ArrayList<Object> arrayList = this.f29748d;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = arrayList.get(i10);
                if (Intrinsics.g(obj, eVar)) {
                    return true;
                }
                if ((obj instanceof g) && ((g) obj).j(eVar)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final g k() {
        Object obj;
        g gVarK;
        ArrayList<Object> arrayList = this.f29748d;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                obj = arrayList.get(size);
                if ((obj instanceof g) && !((g) obj).f29749e) {
                    break;
                }
            }
            obj = null;
        } else {
            obj = null;
        }
        g gVar = obj instanceof g ? (g) obj : null;
        return (gVar == null || (gVarK = gVar.k()) == null) ? this : gVarK;
    }

    @Override // e0.d
    @qd.m
    public ArrayList<Object> a() {
        return this.f29748d;
    }

    @Override // e0.d
    public int b() {
        return this.f29750f;
    }

    @Override // e0.d
    public boolean c() {
        return this.f29749e;
    }

    @Override // e0.d
    public int d() {
        return this.f29747c;
    }

    @Override // e0.d
    @qd.m
    public String e() {
        return this.f29746b;
    }

    public final void g(@qd.l q qVar, int i10, int i11) {
        e eVarQ1;
        ArrayList<Object> arrayList = this.f29748d;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f29748d = arrayList;
        }
        int i12 = 0;
        if (i10 >= 0 && (eVarQ1 = qVar.Q1(i10)) != null) {
            int size = arrayList.size();
            while (true) {
                if (i12 >= size) {
                    i12 = -1;
                    break;
                }
                Object obj = arrayList.get(i12);
                if (Intrinsics.g(obj, eVarQ1) || ((obj instanceof g) && ((g) obj).j(eVarQ1))) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        arrayList.add(i12, qVar.C(i11));
    }

    @Override // e0.d
    public int getKey() {
        return this.f29745a;
    }

    public final void h(int i10) {
        this.f29749e = true;
        this.f29750f = i10;
    }

    public final void i(int i10) {
        k().h(i10);
    }

    public final boolean l(@qd.l e eVar) {
        ArrayList<Object> arrayList = this.f29748d;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof e) {
                    if (Intrinsics.g(obj, eVar)) {
                        arrayList.remove(size);
                    }
                } else if ((obj instanceof g) && !((g) obj).l(eVar)) {
                    arrayList.remove(size);
                }
            }
            if (arrayList.isEmpty()) {
                this.f29748d = null;
                return false;
            }
        }
        return true;
    }

    public final void m(@qd.l n nVar, int i10) {
        k().f(nVar.Y(i10));
    }

    public final void n(@qd.l q qVar, int i10) {
        k().f(qVar.C(i10));
    }

    public void o(boolean z10) {
        this.f29749e = z10;
    }

    public void p(int i10) {
        this.f29750f = i10;
    }

    public void q(@qd.m ArrayList<Object> arrayList) {
        this.f29748d = arrayList;
    }

    public void r(@qd.m String str) {
        this.f29746b = str;
    }

    public final void s(int i10, @qd.l String str, int i11) {
        k().f(new g(i10, str, i11));
    }
}