.class public final Landroidx/compose/material/ripple/n;
.super Ljava/lang/Object;
.source "RippleAnimation.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRippleAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RippleAnimation.kt\nandroidx/compose/material/ripple/RippleAnimationKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,182:1\n149#2:183\n*S KotlinDebug\n*F\n+ 1 RippleAnimation.kt\nandroidx/compose/material/ripple/RippleAnimationKt\n*L\n177#1:183\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a#\u0010\u0008\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\"\u0014\u0010\u000c\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u000e\"\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u000e\u00a8\u0006\u0014"
    }
    d2 = {
        "Lo0/n;",
        "size",
        "",
        "b",
        "(J)F",
        "Landroidx/compose/ui/unit/e;",
        "",
        "bounded",
        "a",
        "(Landroidx/compose/ui/unit/e;ZJ)F",
        "Landroidx/compose/ui/unit/i;",
        "F",
        "BoundedRippleExtraRadius",
        "",
        "I",
        "FadeInDuration",
        "c",
        "RadiusDuration",
        "d",
        "FadeOutDuration",
        "material-ripple"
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
        "SMAP\nRippleAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RippleAnimation.kt\nandroidx/compose/material/ripple/RippleAnimationKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,182:1\n149#2:183\n*S KotlinDebug\n*F\n+ 1 RippleAnimation.kt\nandroidx/compose/material/ripple/RippleAnimationKt\n*L\n177#1:183\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:I = 0x4b

.field private static final c:I = 0xe1

.field private static final d:I = 0x96


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material/ripple/n;->a:F

    .line 6
    return-void
.end method

.method public static final a(Landroidx/compose/ui/unit/e;ZJ)F
    .locals 1
    .param p0    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p2, p3}, Lo0/n;->t(J)F

    .line 4
    move-result v0

    .line 5
    invoke-static {p2, p3}, Lo0/n;->m(J)F

    .line 8
    move-result p2

    .line 9
    invoke-static {v0, p2}, Lo0/h;->a(FF)J

    .line 12
    move-result-wide p2

    .line 13
    invoke-static {p2, p3}, Lo0/g;->m(J)F

    .line 16
    move-result p2

    .line 17
    const/high16 p3, 0x40000000    # 2.0f

    .line 19
    div-float/2addr p2, p3

    .line 20
    if-eqz p1, :cond_0

    .line 22
    sget p1, Landroidx/compose/material/ripple/n;->a:F

    .line 24
    invoke-interface {p0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 27
    move-result p0

    .line 28
    add-float/2addr p0, p2

    .line 29
    return p0

    .line 30
    :cond_0
    return p2
.end method

.method public static final b(J)F
    .locals 1

    .prologue
    .line 1
    invoke-static {p0, p1}, Lo0/n;->t(J)F

    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1}, Lo0/n;->m(J)F

    .line 8
    move-result p0

    .line 9
    invoke-static {v0, p0}, Ljava/lang/Math;->max(FF)F

    .line 12
    move-result p0

    .line 13
    const p1, 0x3e99999a    # 0.3f

    .line 16
    mul-float/2addr p0, p1

    .line 17
    return p0
.end method
