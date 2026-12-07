package androidx.compose.ui.input.rotary;

import androidx.collection.j0;
import androidx.compose.animation.v0;
import androidx.compose.foundation.h4;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RotaryScrollEvent.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u0018\u0010\u0010¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/input/rotary/e;", "", "", "verticalScrollPixels", "horizontalScrollPixels", "", "uptimeMillis", "", "inputDeviceId", "<init>", "(FFJI)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "F", "d", "()F", "b", "c", "J", "()J", "I", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nRotaryScrollEvent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RotaryScrollEvent.android.kt\nandroidx/compose/ui/input/rotary/RotaryScrollEvent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f34009e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f34010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f34011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f34012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f34013d;

    public e(float f10, float f11, long j10, int i10) {
        this.f34010a = f10;
        this.f34011b = f11;
        this.f34012c = j10;
        this.f34013d = i10;
    }

    public final float a() {
        return this.f34011b;
    }

    public final int b() {
        return this.f34013d;
    }

    public final long c() {
        return this.f34012c;
    }

    public final float d() {
        return this.f34010a;
    }

    public boolean equals(@m Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return eVar.f34010a == this.f34010a && eVar.f34011b == this.f34011b && eVar.f34012c == this.f34012c && eVar.f34013d == this.f34013d;
    }

    public int hashCode() {
        return Integer.hashCode(this.f34013d) + h4.a(this.f34012c, v0.a(this.f34011b, Float.hashCode(this.f34010a) * 31, 31), 31);
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("RotaryScrollEvent(verticalScrollPixels=");
        sb2.append(this.f34010a);
        sb2.append(",horizontalScrollPixels=");
        sb2.append(this.f34011b);
        sb2.append(",uptimeMillis=");
        sb2.append(this.f34012c);
        sb2.append(",deviceId=");
        return j0.a(sb2, this.f34013d, ')');
    }
}