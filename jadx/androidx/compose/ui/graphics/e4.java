package androidx.compose.ui.graphics;

import kotlin.Metadata;

/* JADX INFO: compiled from: PathEffect.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/graphics/e4;", "", "a", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f32445a = a.f32446a;

    /* JADX INFO: compiled from: PathEffect.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/graphics/e4$a;", "", "<init>", "()V", "", "radius", "Landroidx/compose/ui/graphics/e4;", "b", "(F)Landroidx/compose/ui/graphics/e4;", "", "intervals", "phase", "c", "([FF)Landroidx/compose/ui/graphics/e4;", "outer", "inner", "a", "(Landroidx/compose/ui/graphics/e4;Landroidx/compose/ui/graphics/e4;)Landroidx/compose/ui/graphics/e4;", "Landroidx/compose/ui/graphics/d4;", "shape", "advance", "Landroidx/compose/ui/graphics/m5;", "style", "e", "(Landroidx/compose/ui/graphics/d4;FFI)Landroidx/compose/ui/graphics/e4;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f32446a = new a();

        private a() {
        }

        public static e4 d(a aVar, float[] fArr, float f10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            aVar.getClass();
            return x0.c(fArr, f10);
        }

        @qd.l
        public final e4 a(@qd.l e4 e4Var, @qd.l e4 e4Var2) {
            return x0.a(e4Var, e4Var2);
        }

        @qd.l
        public final e4 b(float f10) {
            return x0.b(f10);
        }

        @qd.l
        public final e4 c(@qd.l float[] fArr, float f10) {
            return x0.c(fArr, f10);
        }

        @qd.l
        public final e4 e(@qd.l d4 d4Var, float f10, float f11, int i10) {
            return x0.d(d4Var, f10, f11, i10);
        }
    }
}