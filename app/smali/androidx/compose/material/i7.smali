.class final Landroidx/compose/material/i7;
.super Ljava/lang/Object;
.source "ElevationOverlay.kt"

# interfaces
.implements Landroidx/compose/material/ca;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nElevationOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/DefaultElevationOverlay\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,101:1\n113#2:102\n*S KotlinDebug\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/DefaultElevationOverlay\n*L\n70#1:102\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c2\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/material/i7;",
        "Landroidx/compose/material/ca;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "Landroidx/compose/ui/unit/i;",
        "elevation",
        "a",
        "(JFLandroidx/compose/runtime/h0;I)J",
        "material"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nElevationOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/DefaultElevationOverlay\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,101:1\n113#2:102\n*S KotlinDebug\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/DefaultElevationOverlay\n*L\n70#1:102\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/i7;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/i7;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/i7;->a:Landroidx/compose/material/i7;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(JFLandroidx/compose/runtime/h0;I)J
    .locals 3
    .param p4    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xbab
        key = -0x648f4fbd
        startOffset = 0xa67
    .end annotation

    .annotation build Landroidx/compose/runtime/j6;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const v0, -0x648f4fbd

    .line 4
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.material.DefaultElevationOverlay.apply (ElevationOverlay.kt:67)"

    .line 16
    invoke-static {v0, p5, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    sget-object v0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 21
    const/4 v1, 0x6

    .line 22
    invoke-virtual {v0, p4, v1}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 25
    move-result-object v0

    .line 26
    const/4 v1, 0x0

    .line 27
    int-to-float v1, v1

    .line 28
    invoke-static {p3, v1}, Landroidx/compose/ui/unit/i;->f(FF)I

    .line 31
    move-result v1

    .line 32
    if-lez v1, :cond_1

    .line 34
    invoke-virtual {v0}, Landroidx/compose/material/a6;->o()Z

    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_1

    .line 40
    const v0, -0x414df4ca

    .line 43
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 46
    and-int/lit8 p5, p5, 0x7e

    .line 48
    invoke-static {p1, p2, p3, p4, p5}, Landroidx/compose/material/fa;->e(JFLandroidx/compose/runtime/h0;I)J

    .line 51
    move-result-wide v0

    .line 52
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/graphics/j2;->j(JJ)J

    .line 55
    move-result-wide p1

    .line 56
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->J()V

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    const p3, -0x414bd7be

    .line 63
    invoke-interface {p4, p3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 66
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->J()V

    .line 69
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 72
    move-result p3

    .line 73
    if-eqz p3, :cond_2

    .line 75
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 78
    :cond_2
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->J()V

    .line 81
    return-wide p1
.end method
