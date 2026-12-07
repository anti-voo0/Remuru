package androidx.compose.material3;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\tB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001d\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\t\u0010\u001cR\u0017\u0010\u001f\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR$\u0010\"\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b!\u0010\u0017R$\u0010$\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0015\"\u0004\b#\u0010\u0017¨\u0006%"}, d2 = {"Landroidx/compose/material3/l80;", "Landroidx/compose/material3/i80;", "", "initialHour", "initialMinute", "", "is24Hour", "<init>", "(IIZ)V", "a", "Z", "h", "()Z", "i", "(Z)V", "is24hour", "Landroidx/compose/material3/h80;", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "e", "()I", "d", "(I)V", "selection", "Landroidx/compose/runtime/c5;", "c", "Landroidx/compose/runtime/c5;", "()Landroidx/compose/runtime/c5;", "hourState", "j", "minuteState", "value", "g", "minute", "f", "hour", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerStateImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2144:1\n1#2:2145\n85#3:2146\n117#3,2:2147\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerStateImpl\n*L\n696#1:2146\n696#1:2147,2\n*E\n"})
final class l80 implements i80 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f24545e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f24546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f24547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f24548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f24549d;

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/material3/l80$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/l80;", "c", "()Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List d(androidx.compose.runtime.saveable.h0 h0Var, l80 l80Var) {
            return CollectionsKt.Q(Integer.valueOf(l80Var.b()), Integer.valueOf(l80Var.c()), Boolean.valueOf(l80Var.h()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l80 e(List list) {
            Object obj = list.get(0);
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = list.get(1);
            Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) obj2).intValue();
            Object obj3 = list.get(2);
            Intrinsics.n(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            return new l80(iIntValue, iIntValue2, ((Boolean) obj3).booleanValue());
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<l80, ?> c() {
            return androidx.compose.runtime.saveable.g0.e(new j80(), new k80());
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public l80(int i10, int i11, boolean z10) {
        if (i10 < 0 || i10 >= 24) {
            throw new IllegalArgumentException("initialHour should in [0..23] range");
        }
        if (i11 < 0 || i11 >= 60) {
            throw new IllegalArgumentException("initialMinute should be in [0..59] range");
        }
        this.f24546a = z10;
        h80.f22464b.getClass();
        this.f24547b = androidx.compose.runtime.y8.g(h80.c(h80.a()), null, 2, null);
        this.f24548c = androidx.compose.runtime.b8.b(i10);
        this.f24549d = androidx.compose.runtime.b8.b(i11);
    }

    @qd.l
    public final androidx.compose.runtime.c5 a() {
        return this.f24548c;
    }

    @Override // androidx.compose.material3.i80
    public int b() {
        return this.f24548c.h();
    }

    @Override // androidx.compose.material3.i80
    public int c() {
        return this.f24549d.h();
    }

    @Override // androidx.compose.material3.i80
    public void d(int i10) {
        this.f24547b.setValue(h80.c(i10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.material3.i80
    public int e() {
        return ((h80) this.f24547b.getValue()).j();
    }

    @Override // androidx.compose.material3.i80
    public void f(int i10) {
        this.f24548c.o(i10);
    }

    @Override // androidx.compose.material3.i80
    public void g(int i10) {
        this.f24549d.o(i10);
    }

    @Override // androidx.compose.material3.i80
    public boolean h() {
        return this.f24546a;
    }

    @Override // androidx.compose.material3.i80
    public void i(boolean z10) {
        this.f24546a = z10;
    }

    @qd.l
    public final androidx.compose.runtime.c5 j() {
        return this.f24549d;
    }
}