package androidx.compose.ui.autofill;

import kotlin.Metadata;

/* JADX INFO: compiled from: FillableData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\bf\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/autofill/b0;", "", "", "defaultValue", "a", "(I)I", "", "e", "(J)J", "", "c", "()Ljava/lang/CharSequence;", "textValue", "", "b", "()Ljava/lang/Boolean;", "booleanValue", "d", "()Ljava/lang/Integer;", "listIndexValue", "f", "()Ljava/lang/Long;", "dateMillisValue", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f31705a = a.f31706a;

    /* JADX INFO: compiled from: FillableData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/autofill/b0$a;", "", "<init>", "()V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f31706a = new a();

        private a() {
        }
    }

    default int a(int i10) {
        Integer numD = d();
        return numD != null ? numD.intValue() : i10;
    }

    @qd.m
    default Boolean b() {
        return null;
    }

    @qd.m
    default CharSequence c() {
        return null;
    }

    @qd.m
    default Integer d() {
        return null;
    }

    default long e(long j10) {
        Long lF = f();
        return lF != null ? lF.longValue() : j10;
    }

    @qd.m
    default Long f() {
        return null;
    }
}