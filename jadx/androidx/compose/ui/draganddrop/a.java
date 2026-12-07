package androidx.compose.ui.draganddrop;

import android.view.DragEvent;
import android.view.View;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.n;

/* JADX INFO: compiled from: AndroidDragAndDropManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002Be\u0012\\\u0010\u0010\u001aX\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$Rj\u0010\u0010\u001aX\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001f0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00102\u001a\u00020.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b'\u00101R\u0014\u00105\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Landroidx/compose/ui/draganddrop/a;", "Landroid/view/View$OnDragListener;", "Landroidx/compose/ui/draganddrop/d;", "Lkotlin/Function3;", "Landroidx/compose/ui/draganddrop/l;", "Lkotlin/ParameterName;", "name", "transferData", "Lo0/n;", "decorationSize", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "", "startDrag", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "Landroidx/compose/ui/draganddrop/f;", "node", "Lo0/g;", "offset", "n0", "(Landroidx/compose/ui/draganddrop/f;J)V", "Landroid/view/View;", "view", "Landroid/view/DragEvent;", "event", "onDrag", "(Landroid/view/View;Landroid/view/DragEvent;)Z", "Landroidx/compose/ui/draganddrop/j;", "target", "m0", "(Landroidx/compose/ui/draganddrop/j;)V", "o0", "(Landroidx/compose/ui/draganddrop/j;)Z", "a", "Lkotlin/jvm/functions/Function3;", "b", "Landroidx/compose/ui/draganddrop/f;", "rootDragAndDropNode", "Landroidx/collection/d;", "c", "Landroidx/collection/d;", "interestedTargets", "Landroidx/compose/ui/g0;", "d", "Landroidx/compose/ui/g0;", "()Landroidx/compose/ui/g0;", "modifier", "l0", "()Z", "isRequestDragAndDropTransferRequired", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidDragAndDropManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDragAndDropManager.android.kt\nandroidx/compose/ui/draganddrop/AndroidDragAndDropManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1#2:122\n1869#3,2:123\n*S KotlinDebug\n*F\n+ 1 AndroidDragAndDropManager.android.kt\nandroidx/compose/ui/draganddrop/AndroidDragAndDropManager\n*L\n86#1:123,2\n*E\n"})
public final class a implements View.OnDragListener, d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31836e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function3<l, n, Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit>, Boolean> f31837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final f f31838b = new f(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.collection.d<j> f31839c = new androidx.collection.d<>(0, 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final g0 f31840d = new C0227a();

    /* JADX INFO: renamed from: androidx.compose.ui.draganddrop.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidDragAndDropManager.android.kt */
    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\u0006*\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"androidx/compose/ui/draganddrop/a$a", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/draganddrop/f;", "e", "()Landroidx/compose/ui/draganddrop/f;", "node", "", "f", "(Landroidx/compose/ui/draganddrop/f;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0227a extends g1<f> {
        C0227a() {
        }

        @Override // androidx.compose.ui.node.g1
        public g0.d a() {
            return a.this.f31838b;
        }

        @Override // androidx.compose.ui.node.g1
        public void c(n2 n2Var) {
            n2Var.d("RootDragAndDropNode");
        }

        @Override // androidx.compose.ui.node.g1
        public /* bridge */ /* synthetic */ void d(g0.d dVar) {
        }

        public f e() {
            return a.this.f31838b;
        }

        @Override // androidx.compose.ui.node.g1
        public boolean equals(Object obj) {
            return obj == this;
        }

        public void f(f fVar) {
        }

        @Override // androidx.compose.ui.node.g1
        public int hashCode() {
            return a.this.f31838b.hashCode();
        }
    }

    /* JADX INFO: compiled from: AndroidDragAndDropManager.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f31842b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.BooleanRef booleanRef) {
            super(0);
            this.f31842b = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(this.f31842b.f108329a);
        }
    }

    /* JADX INFO: compiled from: AndroidDragAndDropManager.android.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J8\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/ui/draganddrop/a$c", "Landroidx/compose/ui/draganddrop/i;", "Landroidx/compose/ui/draganddrop/l;", "transferData", "Lo0/n;", "decorationSize", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "", "a", "(Landroidx/compose/ui/draganddrop/l;JLkotlin/jvm/functions/Function1;)Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f31843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f31844b;

        c(Ref.BooleanRef booleanRef, a aVar) {
            this.f31843a = booleanRef;
            this.f31844b = aVar;
        }

        @Override // androidx.compose.ui.draganddrop.i
        public boolean a(l lVar, long j10, Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
            this.f31843a.f108329a = ((Boolean) this.f31844b.f31837a.r(lVar, n.c(j10), function1)).booleanValue();
            return this.f31843a.f108329a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(@qd.l Function3<? super l, ? super n, ? super Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit>, Boolean> function3) {
        this.f31837a = function3;
    }

    @Override // androidx.compose.ui.draganddrop.d
    @qd.l
    public g0 b() {
        return this.f31840d;
    }

    @Override // androidx.compose.ui.draganddrop.d
    public boolean l0() {
        return true;
    }

    @Override // androidx.compose.ui.draganddrop.d
    public void m0(@qd.l j jVar) {
        this.f31839c.add(jVar);
    }

    @Override // androidx.compose.ui.draganddrop.d
    public void n0(@qd.l f fVar, long j10) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        fVar.qc(new c(booleanRef, this), j10, new b(booleanRef));
    }

    @Override // androidx.compose.ui.draganddrop.d
    public boolean o0(@qd.l j jVar) {
        return this.f31839c.contains(jVar);
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(@qd.l View view, @qd.l DragEvent dragEvent) {
        androidx.compose.ui.draganddrop.c cVar = new androidx.compose.ui.draganddrop.c(dragEvent);
        switch (dragEvent.getAction()) {
            case 1:
                boolean zG8 = this.f31838b.G8(cVar);
                Iterator<j> it = this.f31839c.iterator();
                while (it.hasNext()) {
                    it.next().F0(cVar);
                }
                break;
            case 2:
                this.f31838b.u6(cVar);
                break;
            case 4:
                this.f31838b.g6(cVar);
                this.f31839c.clear();
                break;
            case 5:
                this.f31838b.Y7(cVar);
                break;
            case 6:
                this.f31838b.w1(cVar);
                break;
        }
        return false;
    }
}