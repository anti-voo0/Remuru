package androidx.compose.ui.text.style;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.z2;
import androidx.compose.ui.unit.a0;
import androidx.compose.ui.unit.b0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TextIndent.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0013B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/text/style/w;", "", "Landroidx/compose/ui/unit/a0;", "firstLine", "restLine", "<init>", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "(JJ)Landroidx/compose/ui/text/style/w;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "J", "d", "()J", "e", "c", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f37082d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f37084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f37085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f37081c = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final w f37083e = new w(0, 0, 3, null);

    /* JADX INFO: compiled from: TextIndent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/ui/text/style/w$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/w;", "None", "Landroidx/compose/ui/text/style/w;", "a", "()Landroidx/compose/ui/text/style/w;", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @a9
        public static /* synthetic */ void b() {
        }

        @qd.l
        public final w a() {
            return w.f37083e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ w(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    public static w c(w wVar, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = wVar.f37084a;
        }
        if ((i10 & 2) != 0) {
            j11 = wVar.f37085b;
        }
        wVar.getClass();
        return new w(j10, j11);
    }

    @qd.l
    public final w b(long j10, long j11) {
        return new w(j10, j11);
    }

    public final long d() {
        return this.f37084a;
    }

    public final long e() {
        return this.f37085b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return a0.j(this.f37084a, wVar.f37084a) && a0.j(this.f37085b, wVar.f37085b);
    }

    public int hashCode() {
        return Long.hashCode(this.f37085b) + (a0.o(this.f37084a) * 31);
    }

    @qd.l
    public String toString() {
        return "TextIndent(firstLine=" + ((Object) a0.u(this.f37084a)) + ", restLine=" + ((Object) a0.u(this.f37085b)) + ')';
    }

    private w(long j10, long j11) {
        this.f37084a = j10;
        this.f37085b = j11;
    }

    public /* synthetic */ w(long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? b0.m(0) : j10, (i10 & 2) != 0 ? b0.m(0) : j11);
    }
}