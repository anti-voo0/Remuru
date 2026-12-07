package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AndroidTextStyle.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0016B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006B\u001d\b\u0016\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\tB\u0013\b\u0016\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\nJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0010¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/text/y0;", "", "", "includeFontPadding", "<init>", "(Z)V", "()V", "Landroidx/compose/ui/text/w;", "emojiSupportMatch", "(IZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "e", "(Landroidx/compose/ui/text/y0;)Landroidx/compose/ui/text/y0;", "a", "Z", "c", "()Z", "d", "b", "I", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class y0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f37160d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f37162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f37159c = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final y0 f37161e = new y0();

    /* JADX INFO: compiled from: AndroidTextStyle.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/y0$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/y0;", "Default", "Landroidx/compose/ui/text/y0;", "a", "()Landroidx/compose/ui/text/y0;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final y0 a() {
            return y0.f37161e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ y0(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public static /* synthetic */ void d() {
    }

    public final int b() {
        return this.f37163b;
    }

    public final boolean c() {
        return this.f37162a;
    }

    @qd.l
    public final y0 e(@qd.m y0 y0Var) {
        return y0Var == null ? this : y0Var;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f37162a == y0Var.f37162a && this.f37163b == y0Var.f37163b;
    }

    public int hashCode() {
        return Integer.hashCode(this.f37163b) + (Boolean.hashCode(this.f37162a) * 31);
    }

    @qd.l
    public String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f37162a + ", emojiSupportMatch=" + ((Object) w.i(this.f37163b)) + ')';
    }

    public /* synthetic */ y0(int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z10);
    }

    public y0(boolean z10) {
        this.f37162a = z10;
        w.f37133b.getClass();
        this.f37163b = w.f37134c;
    }

    public /* synthetic */ y0(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public y0(int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 1) != 0) {
            w.f37133b.getClass();
            i10 = w.f37134c;
        }
        this(i10, (i11 & 2) != 0 ? false : z10);
    }

    private y0(int i10, boolean z10) {
        this.f37162a = z10;
        this.f37163b = i10;
    }

    private y0(int i10) {
        this.f37162a = false;
        this.f37163b = i10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public y0(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 1) != 0) {
            w.f37133b.getClass();
            i10 = w.f37134c;
        }
        this(i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y0() {
        this(w.f37134c, false);
        w.f37133b.getClass();
    }
}