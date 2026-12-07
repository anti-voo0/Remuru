package ka;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: KidTestMQTTEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lka/d;", "", "", "msg", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f107715b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final String f107716a;

    public d(@l String msg) {
        Intrinsics.p(msg, "msg");
        this.f107716a = msg;
    }

    @l
    public final String a() {
        return this.f107716a;
    }
}