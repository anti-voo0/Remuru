package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ColorFilter.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u0015\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/i2;", "", "Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/NativeColorFilter;", "nativeColorFilter", "<init>", "(Landroid/graphics/ColorFilter;)V", "a", "Landroid/graphics/ColorFilter;", "()Landroid/graphics/ColorFilter;", "b", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class i2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f32542b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f32543c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ColorFilter f32544a;

    /* JADX INFO: compiled from: ColorFilter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/graphics/i2$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/n1;", "blendMode", "Landroidx/compose/ui/graphics/i2;", "c", "(JI)Landroidx/compose/ui/graphics/i2;", "Landroidx/compose/ui/graphics/k2;", "colorMatrix", "a", "([F)Landroidx/compose/ui/graphics/i2;", "multiply", "add", "b", "(JJ)Landroidx/compose/ui/graphics/i2;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static i2 d(a aVar, long j10, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                n1.f32781b.getClass();
                i10 = n1.f32787h;
            }
            return aVar.c(j10, i10);
        }

        @a9
        @qd.l
        public final i2 a(@qd.l float[] fArr) {
            return new l2(fArr, (DefaultConstructorMarker) null);
        }

        @a9
        @qd.l
        public final i2 b(long j10, long j11) {
            return new t3(j10, j11, (DefaultConstructorMarker) null);
        }

        @a9
        @qd.l
        public final i2 c(long j10, int i10) {
            return new o1(j10, i10, (DefaultConstructorMarker) null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public i2(@qd.l ColorFilter colorFilter) {
        this.f32544a = colorFilter;
    }

    @qd.l
    public final ColorFilter a() {
        return this.f32544a;
    }
}