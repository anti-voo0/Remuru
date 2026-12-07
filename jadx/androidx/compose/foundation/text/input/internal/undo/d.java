package androidx.compose.foundation.text.input.internal.undo;

import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.saveable.d0;
import androidx.compose.runtime.saveable.h0;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: TextUndoOperation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001\u0014BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u0014\u0010 R\u0017\u0010%\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b#\u0010$R\u0011\u0010(\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/foundation/text/input/internal/undo/d;", "", "", "index", "", "preText", "postText", "Landroidx/compose/ui/text/t4;", "preSelection", "postSelection", "", "timeInMillis", "", "canMerge", "<init>", "(ILjava/lang/String;Ljava/lang/String;JJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "I", "d", "()I", "b", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "c", "f", "J", "g", "()J", "e", "j", "Z", "()Z", "Landroidx/compose/foundation/text/input/internal/undo/b;", "Landroidx/compose/foundation/text/input/internal/undo/b;", "i", "()Landroidx/compose/foundation/text/input/internal/undo/b;", "textEditType", "Landroidx/compose/foundation/text/input/internal/undo/a;", "()Landroidx/compose/foundation/text/input/internal/undo/a;", "deletionType", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f14500j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final String f14503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final String f14504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f14505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f14506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f14507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f14508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private final androidx.compose.foundation.text.input.internal.undo.b f14509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    public static final b f14499i = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @l
    private static final d0<d, Object> f14501k = new a();

    /* JADX INFO: compiled from: TextUndoOperation.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"androidx/compose/foundation/text/input/internal/undo/d$a", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/text/input/internal/undo/d;", "", "Landroidx/compose/runtime/saveable/h0;", "value", "d", "(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/input/internal/undo/d;)Ljava/lang/Object;", "c", "(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/internal/undo/d;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements d0<d, Object> {
        a() {
        }

        @Override // androidx.compose.runtime.saveable.d0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public d b(Object obj) {
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj2).intValue();
            Object obj3 = list.get(1);
            Intrinsics.n(obj3, "null cannot be cast to non-null type kotlin.String");
            Object obj4 = list.get(2);
            Intrinsics.n(obj4, "null cannot be cast to non-null type kotlin.String");
            Object obj5 = list.get(3);
            Intrinsics.n(obj5, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) obj5).intValue();
            Object obj6 = list.get(4);
            Intrinsics.n(obj6, "null cannot be cast to non-null type kotlin.Int");
            long jB = u4.b(iIntValue2, ((Integer) obj6).intValue());
            Object obj7 = list.get(5);
            Intrinsics.n(obj7, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue3 = ((Integer) obj7).intValue();
            Object obj8 = list.get(6);
            Intrinsics.n(obj8, "null cannot be cast to non-null type kotlin.Int");
            long jB2 = u4.b(iIntValue3, ((Integer) obj8).intValue());
            Object obj9 = list.get(7);
            Intrinsics.n(obj9, "null cannot be cast to non-null type kotlin.Long");
            return new d(iIntValue, (String) obj3, (String) obj4, jB, jB2, ((Long) obj9).longValue(), false, 64, null);
        }

        @Override // androidx.compose.runtime.saveable.d0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Object a(h0 h0Var, d dVar) {
            return CollectionsKt.Q(Integer.valueOf(dVar.d()), dVar.h(), dVar.f(), Integer.valueOf(t4.n(dVar.g())), Integer.valueOf((int) (dVar.g() & 4294967295L)), Integer.valueOf((int) (dVar.e() >> 32)), Integer.valueOf((int) (4294967295L & dVar.e())), Long.valueOf(dVar.j()));
        }
    }

    /* JADX INFO: compiled from: TextUndoOperation.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/text/input/internal/undo/d$b;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/text/input/internal/undo/d;", "Saver", "Landroidx/compose/runtime/saveable/d0;", "a", "()Landroidx/compose/runtime/saveable/d0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @l
        public final d0<d, Object> a() {
            return d.f14501k;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ d(int i10, String str, String str2, long j10, long j11, long j12, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, str2, j10, j11, j12, z10);
    }

    public final boolean b() {
        return this.f14508g;
    }

    @l
    public final androidx.compose.foundation.text.input.internal.undo.a c() {
        if (this.f14509h != androidx.compose.foundation.text.input.internal.undo.b.Delete) {
            return androidx.compose.foundation.text.input.internal.undo.a.NotByUser;
        }
        if (!t4.h(this.f14506e)) {
            return androidx.compose.foundation.text.input.internal.undo.a.NotByUser;
        }
        if (t4.h(this.f14505d)) {
            return ((int) (this.f14505d >> 32)) > ((int) (this.f14506e >> 32)) ? androidx.compose.foundation.text.input.internal.undo.a.Start : androidx.compose.foundation.text.input.internal.undo.a.End;
        }
        long j10 = this.f14505d;
        return (((int) (j10 >> 32)) == ((int) (this.f14506e >> 32)) && ((int) (j10 >> 32)) == this.f14502a) ? androidx.compose.foundation.text.input.internal.undo.a.Inner : androidx.compose.foundation.text.input.internal.undo.a.NotByUser;
    }

    public final int d() {
        return this.f14502a;
    }

    public final long e() {
        return this.f14506e;
    }

    @l
    public final String f() {
        return this.f14504c;
    }

    public final long g() {
        return this.f14505d;
    }

    @l
    public final String h() {
        return this.f14503b;
    }

    @l
    public final androidx.compose.foundation.text.input.internal.undo.b i() {
        return this.f14509h;
    }

    public final long j() {
        return this.f14507f;
    }

    public d(int i10, String str, String str2, long j10, long j11, long j12, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, str2, j10, j11, (i11 & 32) != 0 ? System.currentTimeMillis() : j12, (i11 & 64) != 0 ? true : z10);
    }

    private d(int i10, String str, String str2, long j10, long j11, long j12, boolean z10) {
        androidx.compose.foundation.text.input.internal.undo.b bVar;
        this.f14502a = i10;
        this.f14503b = str;
        this.f14504c = str2;
        this.f14505d = j10;
        this.f14506e = j11;
        this.f14507f = j12;
        this.f14508g = z10;
        if (str.length() == 0 && str2.length() == 0) {
            throw new IllegalArgumentException("Either pre or post text must not be empty");
        }
        if (str.length() != 0 || str2.length() <= 0) {
            bVar = (str.length() <= 0 || str2.length() != 0) ? androidx.compose.foundation.text.input.internal.undo.b.Replace : androidx.compose.foundation.text.input.internal.undo.b.Delete;
        } else {
            bVar = androidx.compose.foundation.text.input.internal.undo.b.Insert;
        }
        this.f14509h = bVar;
    }
}