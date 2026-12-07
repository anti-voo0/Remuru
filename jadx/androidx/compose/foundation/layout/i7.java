package androidx.compose.foundation.layout;

import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FlowLayoutOverflow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0002\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/layout/i7;", "Lkotlin/Lazy;", "", "Lkotlin/Function0;", "initializer", "", "errorMessage", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "", "b0", "()Z", "toString", "()Ljava/lang/String;", "a", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "Ljava/lang/String;", "c", "I", "_value", "()Ljava/lang/Integer;", "value", "d", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class i7 implements Lazy<Integer> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f10059d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10060e = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<Integer> f10061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f10062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10063c = -1;

    /* JADX INFO: compiled from: FlowLayoutOverflow.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/layout/i7$a;", "", "<init>", "()V", "", "UNINITIALIZED_VALUE", "I", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public i7(@qd.l Function0<Integer> function0, @qd.l String str) {
        this.f10061a = function0;
        this.f10062b = str;
    }

    @qd.l
    public final String a() {
        return this.f10062b;
    }

    @qd.l
    public final Function0<Integer> b() {
        return this.f10061a;
    }

    @Override // kotlin.Lazy
    public boolean b0() {
        return this.f10063c != -1;
    }

    @Override // kotlin.Lazy
    @qd.l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        if (this.f10063c == -1) {
            this.f10063c = this.f10061a.invoke().intValue();
        }
        int i10 = this.f10063c;
        if (i10 != -1) {
            return Integer.valueOf(i10);
        }
        throw new IllegalStateException(this.f10062b);
    }

    @qd.l
    public String toString() {
        return b0() ? String.valueOf(getValue().intValue()) : this.f10062b;
    }
}