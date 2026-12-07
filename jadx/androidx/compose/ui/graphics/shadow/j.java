package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.unit.x;
import kotlin.Metadata;

/* JADX INFO: compiled from: InnerShadowPainter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bà\u0080\u0001\u0018\u0000 \r2\u00020\u0001:\u0001\u000fJ7\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/graphics/shadow/j;", "", "Landroidx/compose/ui/graphics/j5;", "shape", "Lo0/n;", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/shadow/l;", "shadow", "Landroidx/compose/ui/graphics/shadow/i;", "b", "(Landroidx/compose/ui/graphics/j5;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/i;", "a", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f32943b = a.f32944a;

    /* JADX INFO: compiled from: InnerShadowPainter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/ui/graphics/shadow/j$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/shadow/j;", "b", "Landroidx/compose/ui/graphics/shadow/j;", "a", "()Landroidx/compose/ui/graphics/shadow/j;", "Default", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f32944a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final j f32945b = C0238a.f32946c;

        /* JADX INFO: renamed from: androidx.compose.ui.graphics.shadow.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: InnerShadowPainter.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\n¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/graphics/j5;", "shape", "Lo0/n;", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/shadow/l;", "innerShadow", "Landroidx/compose/ui/graphics/shadow/i;", "b", "(Landroidx/compose/ui/graphics/j5;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/i;"}, k = 3, mv = {2, 1, 0})
        static final class C0238a implements j {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final C0238a f32946c = new C0238a();

            C0238a() {
            }

            @Override // androidx.compose.ui.graphics.shadow.j
            public final i b(j5 j5Var, long j10, x xVar, androidx.compose.ui.unit.e eVar, l lVar) {
                return new i(lVar, j5Var.a(j10, xVar, eVar));
            }
        }

        private a() {
        }

        @qd.l
        public final j a() {
            return f32945b;
        }
    }

    @qd.l
    i b(@qd.l j5 j5Var, long j10, @qd.l x xVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l l lVar);
}