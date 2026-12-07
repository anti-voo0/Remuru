package androidx.compose.ui.input.pointer;

import androidx.collection.i1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PointerInputEventProcessor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\u0003R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<init>", "()V", "Landroidx/compose/ui/input/pointer/h0;", "pointerInputEvent", "Landroidx/compose/ui/input/pointer/u0;", "positionCalculator", "Landroidx/compose/ui/input/pointer/h;", "b", "(Landroidx/compose/ui/input/pointer/h0;Landroidx/compose/ui/input/pointer/u0;)Landroidx/compose/ui/input/pointer/h;", "", "a", "Landroidx/collection/i1;", "Landroidx/compose/ui/input/pointer/g0$a;", "Landroidx/collection/i1;", "previousPointerInputData", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPointerInputEventProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInputEventProcessor.kt\nandroidx/compose/ui/input/pointer/PointerInputChangeEventProducer\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,290:1\n35#2,5:291\n*S KotlinDebug\n*F\n+ 1 PointerInputEventProcessor.kt\nandroidx/compose/ui/input/pointer/PointerInputChangeEventProducer\n*L\n192#1:291,5\n*E\n"})
final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final i1<a> f33873a = new i1<>(0, 1, null);

    /* JADX INFO: compiled from: PointerInputEventProcessor.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\n\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/input/pointer/g0$a;", "", "", "uptime", "Lo0/g;", "positionOnScreen", "", "down", "<init>", "(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "c", "()J", "b", "Z", "()Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f33874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f33875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f33876c;

        public /* synthetic */ a(long j10, long j11, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, j11, z10);
        }

        public final boolean a() {
            return this.f33876c;
        }

        public final long b() {
            return this.f33875b;
        }

        public final long c() {
            return this.f33874a;
        }

        private a(long j10, long j11, boolean z10) {
            this.f33874a = j10;
            this.f33875b = j11;
            this.f33876c = z10;
        }
    }

    public final void a() {
        this.f33873a.b();
    }

    @qd.l
    public final h b(@qd.l h0 h0Var, @qd.l u0 u0Var) {
        long jC;
        boolean zA;
        long jO;
        i1 i1Var = new i1(h0Var.b().size());
        List<i0> listB = h0Var.b();
        int size = listB.size();
        for (int i10 = 0; i10 < size; i10++) {
            i0 i0Var = listB.get(i10);
            a aVar = (a) this.f33873a.g(i0Var.s());
            if (aVar == null) {
                zA = false;
                jC = i0Var.B();
                jO = i0Var.v();
            } else {
                jC = aVar.c();
                zA = aVar.a();
                jO = u0Var.o(aVar.b());
            }
            i1Var.m(i0Var.s(), new f0(i0Var.s(), i0Var.B(), i0Var.v(), i0Var.q(), i0Var.x(), jC, jO, zA, false, i0Var.A(), i0Var.r(), i0Var.z(), i0Var.y(), i0Var.u(), i0Var.t(), null));
            if (i0Var.q()) {
                this.f33873a.m(i0Var.s(), new a(i0Var.B(), i0Var.w(), i0Var.q(), null));
            } else {
                this.f33873a.p(i0Var.s());
            }
        }
        return new h(i1Var, h0Var);
    }
}