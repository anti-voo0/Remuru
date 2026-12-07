package androidx.compose.ui.graphics;

import android.graphics.Shader;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Brush.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R.\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d\"\u0004\b\u001b\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/f5;", "Landroidx/compose/ui/graphics/x1;", "<init>", "()V", "Landroidx/compose/ui/graphics/u5;", "f", "()Landroidx/compose/ui/graphics/u5;", "Lo0/n;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "d", "(J)Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/a4;", "p", "", "alpha", "", "a", "(JLandroidx/compose/ui/graphics/a4;F)V", "e", "Landroidx/compose/ui/graphics/u5;", "internalTransformShader", "J", "createdSize", "Landroidx/compose/ui/graphics/v3;", "value", "g", "[F", "()[F", "([F)V", "transform", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/ShaderBrush\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,872:1\n1#2:873\n*E\n"})
public abstract class f5 extends x1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f32478h = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private u5 f32479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f32480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private float[] f32481g;

    public f5() {
        super(null);
        o0.n.f114514b.getClass();
        this.f32480f = o0.n.f114516d;
    }

    private final u5 f() {
        u5 u5Var = this.f32479e;
        if (u5Var != null) {
            return u5Var;
        }
        u5 u5Var2 = new u5();
        this.f32479e = u5Var2;
        return u5Var2;
    }

    @Override // androidx.compose.ui.graphics.x1
    public final void a(long j10, @qd.l a4 a4Var, float f10) {
        u5 u5VarF = this.f32479e;
        if (u5VarF == null || !o0.n.k(this.f32480f, j10)) {
            if (o0.n.v(j10)) {
                this.f32479e = null;
                o0.n.f114514b.getClass();
                this.f32480f = o0.n.f114516d;
                u5VarF = null;
            } else {
                u5VarF = f();
                float[] fArr = this.f32481g;
                if (fArr != null) {
                    u5VarF.d(fArr);
                }
                u5VarF.c(d(j10));
                this.f32479e = u5VarF;
                this.f32480f = j10;
            }
        }
        long jL = a4Var.l();
        h2.f32494b.getClass();
        if (!ULong.o(jL, h2.f32495c)) {
            a4Var.R(h2.f32495c);
        }
        if (!Intrinsics.g(a4Var.n(), u5VarF != null ? u5VarF.a() : null)) {
            a4Var.u(u5VarF != null ? u5VarF.a() : null);
        }
        if (a4Var.getAlpha() == f10) {
            return;
        }
        a4Var.setAlpha(f10);
    }

    @qd.l
    public abstract Shader d(long j10);

    @qd.m
    public final float[] e() {
        return this.f32481g;
    }

    public final void g(@qd.m float[] fArr) {
        this.f32481g = fArr;
        u5 u5Var = this.f32479e;
        if (u5Var != null) {
            u5Var.d(fArr);
        }
    }
}