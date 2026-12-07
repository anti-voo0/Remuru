package androidx.compose.runtime.composer.linkbuffer;

import androidx.compose.runtime.internal.y0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LinkGroupSourceInformation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u0018J\u0015\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b+\u0010#RL\u00101\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010,j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`-2\u001a\u0010.\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010,j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`-8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b+\u0010/\u001a\u0004\b \u00100R\"\u00106\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b&\u00102\u001a\u0004\b*\u00103\"\u0004\b4\u00105R\"\u00108\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010!\u001a\u0004\b$\u0010#\"\u0004\b7\u0010\u0018¨\u00069"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/m;", "Le0/d;", "", "key", "", "sourceInformation", "dataStartOffset", "<init>", "(ILjava/lang/String;I)V", "k", "()Landroidx/compose/runtime/composer/linkbuffer/m;", "", "group", "", "f", "(Ljava/lang/Object;)V", "Landroidx/compose/runtime/composer/linkbuffer/k;", "anchor", "", "j", "(Landroidx/compose/runtime/composer/linkbuffer/k;)Z", "dataOffset", "q", "i", "(I)V", "m", "(Landroidx/compose/runtime/composer/linkbuffer/k;)V", "predecessor", "g", "(Landroidx/compose/runtime/composer/linkbuffer/k;Landroidx/compose/runtime/composer/linkbuffer/k;)V", "h", "l", "a", "I", "getKey", "()I", "b", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "p", "(Ljava/lang/String;)V", "c", "d", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "value", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "groups", "Z", "()Z", "n", "(Z)V", "closed", "o", "dataEndOffset", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLinkGroupSourceInformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkGroupSourceInformation.kt\nandroidx/compose/runtime/composer/linkbuffer/LinkGroupSourceInformation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LinkGroupSourceInformation.kt\nandroidx/compose/runtime/composer/linkbuffer/LinkGroupSourceInformationKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,123:1\n1#2:124\n114#3,8:125\n104#3,7:133\n106#4:140\n35#4,5:141\n107#4:146\n*S KotlinDebug\n*F\n+ 1 LinkGroupSourceInformation.kt\nandroidx/compose/runtime/composer/linkbuffer/LinkGroupSourceInformation\n*L\n49#1:125,8\n65#1:133,7\n75#1:140\n75#1:141,5\n75#1:146\n*E\n"})
public final class m implements e0.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f30094g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private String f30096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private ArrayList<Object> f30098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f30099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30100f;

    public m(int i10, @qd.m String str, int i11) {
        this.f30095a = i10;
        this.f30096b = str;
        this.f30097c = i11;
    }

    private final void f(Object obj) {
        ArrayList<Object> arrayList = this.f30098d;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f30098d = arrayList;
        }
        arrayList.add(obj);
    }

    private final boolean j(k kVar) {
        ArrayList<Object> arrayList = this.f30098d;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = arrayList.get(i10);
                if (Intrinsics.g(obj, kVar)) {
                    return true;
                }
                if ((obj instanceof m) && ((m) obj).j(kVar)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final m k() {
        m mVarK;
        ArrayList<Object> arrayList = this.f30098d;
        Object obj = null;
        if (arrayList != null) {
            int size = arrayList.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                Object obj2 = arrayList.get(size);
                if ((obj2 instanceof m) && !((m) obj2).f30099e) {
                    obj = obj2;
                    break;
                }
                size--;
            }
        }
        m mVar = (m) obj;
        return (mVar == null || (mVarK = mVar.k()) == null) ? this : mVarK;
    }

    @Override // e0.d
    @qd.m
    public ArrayList<Object> a() {
        return this.f30098d;
    }

    @Override // e0.d
    public int b() {
        return this.f30100f;
    }

    @Override // e0.d
    public boolean c() {
        return this.f30099e;
    }

    @Override // e0.d
    public int d() {
        return this.f30097c;
    }

    @Override // e0.d
    @qd.m
    public String e() {
        return this.f30096b;
    }

    public final void g(@qd.m k kVar, @qd.l k kVar2) {
        ArrayList<Object> arrayList = this.f30098d;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f30098d = arrayList;
        }
        int i10 = 0;
        if (kVar != null) {
            int size = arrayList.size();
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                }
                Object obj = arrayList.get(i10);
                if (Intrinsics.g(obj, kVar) || ((obj instanceof m) && ((m) obj).j(kVar))) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        arrayList.add(i10, kVar2);
    }

    @Override // e0.d
    public int getKey() {
        return this.f30095a;
    }

    public final void h(int i10) {
        this.f30099e = true;
        this.f30100f = i10;
    }

    public final void i(int i10) {
        k().h(i10);
    }

    public final boolean l(@qd.l k kVar) {
        ArrayList<Object> arrayList = this.f30098d;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof k) {
                    if (Intrinsics.g(obj, kVar)) {
                        arrayList.remove(size);
                    }
                } else if ((obj instanceof m) && !((m) obj).l(kVar)) {
                    arrayList.remove(size);
                }
            }
            if (arrayList.isEmpty()) {
                this.f30098d = null;
                return false;
            }
        }
        return true;
    }

    public final void m(@qd.l k kVar) {
        k().f(kVar);
    }

    public void n(boolean z10) {
        this.f30099e = z10;
    }

    public void o(int i10) {
        this.f30100f = i10;
    }

    public void p(@qd.m String str) {
        this.f30096b = str;
    }

    public final void q(int i10, @qd.l String str, int i11) {
        k().f(new m(i10, str, i11));
    }
}