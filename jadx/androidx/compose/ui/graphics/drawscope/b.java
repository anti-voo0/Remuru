package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.o3;
import androidx.compose.ui.graphics.z1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.o;

/* JADX INFO: compiled from: CanvasDrawScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/d;", "Landroidx/compose/ui/graphics/drawscope/j;", "b", "(Landroidx/compose/ui/graphics/drawscope/d;)Landroidx/compose/ui/graphics/drawscope/j;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: compiled from: CanvasDrawScope.kt */
    @Metadata(d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ7\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#¨\u0006'"}, d2 = {"androidx/compose/ui/graphics/drawscope/b$a", "Landroidx/compose/ui/graphics/drawscope/j;", "", "left", "top", "right", "bottom", "", "i", "(FFFF)V", "Landroidx/compose/ui/graphics/g2;", "clipOp", "b", "(FFFFI)V", "Landroidx/compose/ui/graphics/d4;", "path", "d", "(Landroidx/compose/ui/graphics/d4;I)V", "c", "(FF)V", "degrees", "Lo0/g;", "pivot", "h", "(FJ)V", "scaleX", "scaleY", "g", "(FFJ)V", "Landroidx/compose/ui/graphics/v3;", "matrix", "a", "([F)V", "Lo0/n;", "e", "()J", "size", "d0", "center", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCanvasDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScopeKt$asDrawTransform$1\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,776:1\n57#2:777\n61#2:780\n57#2:786\n61#2:789\n60#3:778\n70#3:781\n53#3,3:783\n60#3:787\n70#3:790\n60#3:796\n70#3:799\n60#3:801\n70#3:804\n60#3:806\n70#3:809\n60#3:811\n70#3:814\n23#4:779\n23#4:788\n23#4:797\n23#4:802\n23#4:807\n23#4:812\n33#5:782\n34#6,4:791\n65#7:795\n69#7:798\n65#7:800\n69#7:803\n65#7:805\n69#7:808\n65#7:810\n69#7:813\n*S KotlinDebug\n*F\n+ 1 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScopeKt$asDrawTransform$1\n*L\n729#1:777\n729#1:780\n730#1:786\n730#1:789\n729#1:778\n729#1:781\n729#1:783,3\n730#1:787\n730#1:790\n758#1:796\n758#1:799\n760#1:801\n760#1:804\n766#1:806\n766#1:809\n768#1:811\n768#1:814\n729#1:779\n730#1:788\n758#1:797\n760#1:802\n766#1:807\n768#1:812\n729#1:782\n730#1:791,4\n758#1:795\n758#1:798\n760#1:800\n760#1:803\n766#1:805\n766#1:808\n768#1:810\n768#1:813\n*E\n"})
    public static final class a implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f32404a;

        a(d dVar) {
            this.f32404a = dVar;
        }

        @Override // androidx.compose.ui.graphics.drawscope.j
        public void a(float[] fArr) {
            this.f32404a.g().J(fArr);
        }

        @Override // androidx.compose.ui.graphics.drawscope.j
        public void b(float f10, float f11, float f12, float f13, int i10) {
            this.f32404a.g().b(f10, f11, f12, f13, i10);
        }

        @Override // androidx.compose.ui.graphics.drawscope.j
        public void c(float f10, float f11) {
            this.f32404a.g().c(f10, f11);
        }

        @Override // androidx.compose.ui.graphics.drawscope.j
        public void d(d4 d4Var, int i10) {
            this.f32404a.g().d(d4Var, i10);
        }

        @Override // androidx.compose.ui.graphics.drawscope.j
        public long d0() {
            return o.b(this.f32404a.e());
        }

        @Override // androidx.compose.ui.graphics.drawscope.j
        public long e() {
            return this.f32404a.e();
        }

        @Override // androidx.compose.ui.graphics.drawscope.j
        public void g(float f10, float f11, long j10) {
            z1 z1VarG = this.f32404a.g();
            int i10 = (int) (j10 >> 32);
            int i11 = (int) (j10 & 4294967295L);
            z1VarG.c(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
            z1VarG.s(f10, f11);
            z1VarG.c(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
        }

        @Override // androidx.compose.ui.graphics.drawscope.j
        public void h(float f10, long j10) {
            z1 z1VarG = this.f32404a.g();
            int i10 = (int) (j10 >> 32);
            int i11 = (int) (j10 & 4294967295L);
            z1VarG.c(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
            z1VarG.F(f10);
            z1VarG.c(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
        }

        @Override // androidx.compose.ui.graphics.drawscope.j
        public void i(float f10, float f11, float f12, float f13) {
            z1 z1VarG = this.f32404a.g();
            d dVar = this.f32404a;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.e() >> 32)) - (f12 + f10);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.f32404a.e() & 4294967295L)) - (f13 + f11))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
            if (!(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) >= 0.0f && Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) >= 0.0f)) {
                o3.b("Width and height must be greater than or equal to zero");
            }
            dVar.h(jFloatToRawIntBits);
            z1VarG.c(f10, f11);
        }
    }

    public static final j a(d dVar) {
        return new a(dVar);
    }

    private static final j b(d dVar) {
        return new a(dVar);
    }
}