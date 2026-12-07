.class public final Landroidx/compose/ui/graphics/x0;
.super Ljava/lang/Object;
.source "AndroidPathEffect.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidPathEffect.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPathEffect.android.kt\nandroidx/compose/ui/graphics/AndroidPathEffect_androidKt\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,65:1\n36#2,5:66\n*S KotlinDebug\n*F\n+ 1 AndroidPathEffect.android.kt\nandroidx/compose/ui/graphics/AndroidPathEffect_androidKt\n*L\n51#1:66,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u0014\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u0017\u0010\u0008\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a/\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0000\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0016H\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/e4;",
        "Landroid/graphics/PathEffect;",
        "e",
        "(Landroidx/compose/ui/graphics/e4;)Landroid/graphics/PathEffect;",
        "g",
        "(Landroid/graphics/PathEffect;)Landroidx/compose/ui/graphics/e4;",
        "",
        "radius",
        "b",
        "(F)Landroidx/compose/ui/graphics/e4;",
        "",
        "intervals",
        "phase",
        "c",
        "([FF)Landroidx/compose/ui/graphics/e4;",
        "outer",
        "inner",
        "a",
        "(Landroidx/compose/ui/graphics/e4;Landroidx/compose/ui/graphics/e4;)Landroidx/compose/ui/graphics/e4;",
        "Landroidx/compose/ui/graphics/d4;",
        "shape",
        "advance",
        "Landroidx/compose/ui/graphics/m5;",
        "style",
        "d",
        "(Landroidx/compose/ui/graphics/d4;FFI)Landroidx/compose/ui/graphics/e4;",
        "Landroid/graphics/PathDashPathEffect$Style;",
        "f",
        "(I)Landroid/graphics/PathDashPathEffect$Style;",
        "ui-graphics"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidPathEffect.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPathEffect.android.kt\nandroidx/compose/ui/graphics/AndroidPathEffect_androidKt\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,65:1\n36#2,5:66\n*S KotlinDebug\n*F\n+ 1 AndroidPathEffect.android.kt\nandroidx/compose/ui/graphics/AndroidPathEffect_androidKt\n*L\n51#1:66,5\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/graphics/e4;Landroidx/compose/ui/graphics/e4;)Landroidx/compose/ui/graphics/e4;
    .locals 3
    .param p0    # Landroidx/compose/ui/graphics/e4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/e4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/w0;

    .line 3
    new-instance v1, Landroid/graphics/ComposePathEffect;

    .line 5
    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect"

    .line 7
    invoke-static {p0, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    check-cast p0, Landroidx/compose/ui/graphics/w0;

    .line 12
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/w0;->a()Landroid/graphics/PathEffect;

    .line 15
    move-result-object p0

    .line 16
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    check-cast p1, Landroidx/compose/ui/graphics/w0;

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/w0;->a()Landroid/graphics/PathEffect;

    .line 24
    move-result-object p1

    .line 25
    invoke-direct {v1, p0, p1}, Landroid/graphics/ComposePathEffect;-><init>(Landroid/graphics/PathEffect;Landroid/graphics/PathEffect;)V

    .line 28
    invoke-direct {v0, v1}, Landroidx/compose/ui/graphics/w0;-><init>(Landroid/graphics/PathEffect;)V

    .line 31
    return-object v0
.end method

.method public static final b(F)Landroidx/compose/ui/graphics/e4;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/w0;

    .line 3
    new-instance v1, Landroid/graphics/CornerPathEffect;

    .line 5
    invoke-direct {v1, p0}, Landroid/graphics/CornerPathEffect;-><init>(F)V

    .line 8
    invoke-direct {v0, v1}, Landroidx/compose/ui/graphics/w0;-><init>(Landroid/graphics/PathEffect;)V

    .line 11
    return-object v0
.end method

.method public static final c([FF)Landroidx/compose/ui/graphics/e4;
    .locals 2
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/w0;

    .line 3
    new-instance v1, Landroid/graphics/DashPathEffect;

    .line 5
    invoke-direct {v1, p0, p1}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 8
    invoke-direct {v0, v1}, Landroidx/compose/ui/graphics/w0;-><init>(Landroid/graphics/PathEffect;)V

    .line 11
    return-object v0
.end method

.method public static final d(Landroidx/compose/ui/graphics/d4;FFI)Landroidx/compose/ui/graphics/e4;
    .locals 3
    .param p0    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/w0;

    .line 3
    new-instance v1, Landroid/graphics/PathDashPathEffect;

    .line 5
    instance-of v2, p0, Landroidx/compose/ui/graphics/v0;

    .line 7
    if-eqz v2, :cond_0

    .line 9
    check-cast p0, Landroidx/compose/ui/graphics/v0;

    .line 11
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/v0;->Y()Landroid/graphics/Path;

    .line 14
    move-result-object p0

    .line 15
    invoke-static {p3}, Landroidx/compose/ui/graphics/x0;->f(I)Landroid/graphics/PathDashPathEffect$Style;

    .line 18
    move-result-object p3

    .line 19
    invoke-direct {v1, p0, p1, p2, p3}, Landroid/graphics/PathDashPathEffect;-><init>(Landroid/graphics/Path;FFLandroid/graphics/PathDashPathEffect$Style;)V

    .line 22
    invoke-direct {v0, v1}, Landroidx/compose/ui/graphics/w0;-><init>(Landroid/graphics/PathEffect;)V

    .line 25
    return-object v0

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 28
    const-string p1, "Unable to obtain android.graphics.Path"

    .line 30
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 33
    throw p0
.end method

.method public static final e(Landroidx/compose/ui/graphics/e4;)Landroid/graphics/PathEffect;
    .locals 1
    .param p0    # Landroidx/compose/ui/graphics/e4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p0, Landroidx/compose/ui/graphics/w0;

    .line 8
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/w0;->a()Landroid/graphics/PathEffect;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final f(I)Landroid/graphics/PathDashPathEffect$Style;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/m5;->b:Landroidx/compose/ui/graphics/m5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/m5;->a()I

    .line 9
    move-result v1

    .line 10
    if-ne p0, v1, :cond_0

    .line 12
    sget-object p0, Landroid/graphics/PathDashPathEffect$Style;->MORPH:Landroid/graphics/PathDashPathEffect$Style;

    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/graphics/m5;->b()I

    .line 21
    move-result v1

    .line 22
    if-ne p0, v1, :cond_1

    .line 24
    sget-object p0, Landroid/graphics/PathDashPathEffect$Style;->ROTATE:Landroid/graphics/PathDashPathEffect$Style;

    .line 26
    return-object p0

    .line 27
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/graphics/m5;->c()I

    .line 33
    move-result v0

    .line 34
    if-ne p0, v0, :cond_2

    .line 36
    sget-object p0, Landroid/graphics/PathDashPathEffect$Style;->TRANSLATE:Landroid/graphics/PathDashPathEffect$Style;

    .line 38
    return-object p0

    .line 39
    :cond_2
    sget-object p0, Landroid/graphics/PathDashPathEffect$Style;->TRANSLATE:Landroid/graphics/PathDashPathEffect$Style;

    .line 41
    return-object p0
.end method

.method public static final g(Landroid/graphics/PathEffect;)Landroidx/compose/ui/graphics/e4;
    .locals 1
    .param p0    # Landroid/graphics/PathEffect;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/w0;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/graphics/w0;-><init>(Landroid/graphics/PathEffect;)V

    .line 6
    return-object v0
.end method
