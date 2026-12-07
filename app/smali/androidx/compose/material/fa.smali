.class public final Landroidx/compose/material/fa;
.super Ljava/lang/Object;
.source "ElevationOverlay.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nElevationOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/ElevationOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,101:1\n113#2:102\n*S KotlinDebug\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/ElevationOverlayKt\n*L\n100#1:102\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\"\u001f\u0010\u000c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000b\"\u001d\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\t\u001a\u0004\u0008\u000e\u0010\u000b\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/h2;",
        "backgroundColor",
        "Landroidx/compose/ui/unit/i;",
        "elevation",
        "f",
        "(JFLandroidx/compose/runtime/h0;I)J",
        "Landroidx/compose/runtime/g6;",
        "Landroidx/compose/material/ca;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "h",
        "()Landroidx/compose/runtime/g6;",
        "LocalElevationOverlay",
        "b",
        "g",
        "LocalAbsoluteElevation",
        "material"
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
        "SMAP\nElevationOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/ElevationOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,101:1\n113#2:102\n*S KotlinDebug\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/ElevationOverlayKt\n*L\n100#1:102\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material/ca;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/ui/unit/i;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/da;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/runtime/e9;

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v0, v2}, Landroidx/compose/runtime/r0;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    sput-object v1, Landroidx/compose/material/fa;->a:Landroidx/compose/runtime/g6;

    .line 14
    new-instance v0, Landroidx/compose/material/ea;

    .line 16
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-static {v2, v0, v1, v2}, Landroidx/compose/runtime/y0;->l(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/runtime/g6;

    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Landroidx/compose/material/fa;->b:Landroidx/compose/runtime/g6;

    .line 26
    return-void
.end method

.method public static a()Landroidx/compose/ui/unit/i;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    int-to-float v0, v0

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static b()Landroidx/compose/material/ca;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/i7;->a:Landroidx/compose/material/i7;

    .line 3
    return-object v0
.end method

.method private static final c()Landroidx/compose/ui/unit/i;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    int-to-float v0, v0

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private static final d()Landroidx/compose/material/ca;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/i7;->a:Landroidx/compose/material/i7;

    .line 3
    return-object v0
.end method

.method public static final synthetic e(JFLandroidx/compose/runtime/h0;I)J
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material/fa;->f(JFLandroidx/compose/runtime/h0;I)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private static final f(JFLandroidx/compose/runtime/h0;I)J
    .locals 9
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xdd3
        key = 0x6029a0db
        startOffset = 0xcd4
    .end annotation

    .annotation build Landroidx/compose/runtime/j6;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material.calculateForegroundColor (ElevationOverlay.kt:85)"

    .line 10
    const v2, 0x6029a0db

    .line 13
    invoke-static {v2, p4, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    int-to-float v0, v0

    .line 18
    add-float/2addr p2, v0

    .line 19
    float-to-double v0, p2

    .line 20
    invoke-static {v0, v1}, Ljava/lang/Math;->log(D)D

    .line 23
    move-result-wide v0

    .line 24
    double-to-float p2, v0

    .line 25
    const/high16 v0, 0x40900000    # 4.5f

    .line 27
    mul-float/2addr p2, v0

    .line 28
    const/high16 v0, 0x40000000    # 2.0f

    .line 30
    add-float/2addr p2, v0

    .line 31
    const/high16 v0, 0x42c80000    # 100.0f

    .line 33
    div-float v3, p2, v0

    .line 35
    and-int/lit8 p2, p4, 0xe

    .line 37
    invoke-static {p0, p1, p3, p2}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 40
    move-result-wide v1

    .line 41
    const/16 v7, 0xe

    .line 43
    const/4 v8, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v6, 0x0

    .line 47
    invoke-static/range {v1 .. v8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 50
    move-result-wide p0

    .line 51
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 54
    move-result p2

    .line 55
    if-eqz p2, :cond_1

    .line 57
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 60
    :cond_1
    return-wide p0
.end method

.method public static final g()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/ui/unit/i;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/fa;->b:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static final h()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material/ca;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/fa;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method
