.class public final Landroidx/constraintlayout/compose/carousel/a$d;
.super Lkotlin/jvm/internal/Lambda;
.source "InspectableValue.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/carousel/a;->d(Landroidx/compose/ui/g0;Landroidx/constraintlayout/compose/carousel/b;Ljava/util/Map;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/constraintlayout/compose/carousel/e;F)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/platform/n2;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt\n*L\n1#1,178:1\n556#2,11:179\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Landroidx/compose/ui/platform/n2;",
        "",
        "d",
        "(Landroidx/compose/ui/platform/n2;)V",
        "androidx/compose/ui/platform/l2$b"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableKt\n*L\n1#1,178:1\n556#2,11:179\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/constraintlayout/compose/carousel/b;

.field final synthetic c:Ljava/util/Map;

.field final synthetic d:Landroidx/compose/foundation/gestures/u3;

.field final synthetic e:Z

.field final synthetic f:Z

.field final synthetic g:Landroidx/compose/foundation/interaction/j;

.field final synthetic h:Lkotlin/jvm/functions/Function2;

.field final synthetic i:Landroidx/constraintlayout/compose/carousel/e;

.field final synthetic j:F


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/compose/carousel/b;Ljava/util/Map;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/constraintlayout/compose/carousel/e;F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/carousel/a$d;->b:Landroidx/constraintlayout/compose/carousel/b;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/carousel/a$d;->c:Ljava/util/Map;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/carousel/a$d;->d:Landroidx/compose/foundation/gestures/u3;

    .line 7
    iput-boolean p4, p0, Landroidx/constraintlayout/compose/carousel/a$d;->e:Z

    .line 9
    iput-boolean p5, p0, Landroidx/constraintlayout/compose/carousel/a$d;->f:Z

    .line 11
    iput-object p6, p0, Landroidx/constraintlayout/compose/carousel/a$d;->g:Landroidx/compose/foundation/interaction/j;

    .line 13
    iput-object p7, p0, Landroidx/constraintlayout/compose/carousel/a$d;->h:Lkotlin/jvm/functions/Function2;

    .line 15
    iput-object p8, p0, Landroidx/constraintlayout/compose/carousel/a$d;->i:Landroidx/constraintlayout/compose/carousel/e;

    .line 17
    iput p9, p0, Landroidx/constraintlayout/compose/carousel/a$d;->j:F

    .line 19
    const/4 p1, 0x1

    .line 20
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 23
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/platform/n2;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/platform/n2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "swipeable"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "state"

    .line 12
    iget-object v2, p0, Landroidx/constraintlayout/compose/carousel/a$d;->b:Landroidx/constraintlayout/compose/carousel/b;

    .line 14
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 20
    move-result-object v0

    .line 21
    const-string v1, "anchors"

    .line 23
    iget-object v2, p0, Landroidx/constraintlayout/compose/carousel/a$d;->c:Ljava/util/Map;

    .line 25
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 31
    move-result-object v0

    .line 32
    const-string v1, "orientation"

    .line 34
    iget-object v2, p0, Landroidx/constraintlayout/compose/carousel/a$d;->d:Landroidx/compose/foundation/gestures/u3;

    .line 36
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 39
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 42
    move-result-object v0

    .line 43
    iget-boolean v1, p0, Landroidx/constraintlayout/compose/carousel/a$d;->e:Z

    .line 45
    const-string v2, "enabled"

    .line 47
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/s1;->a(ZLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 50
    move-result-object v0

    .line 51
    iget-boolean v1, p0, Landroidx/constraintlayout/compose/carousel/a$d;->f:Z

    .line 53
    const-string v2, "reverseDirection"

    .line 55
    invoke-static {v1, v0, v2, p1}, Landroidx/compose/foundation/s1;->a(ZLandroidx/compose/ui/platform/g5;Ljava/lang/String;Landroidx/compose/ui/platform/n2;)Landroidx/compose/ui/platform/g5;

    .line 58
    move-result-object v0

    .line 59
    const-string v1, "interactionSource"

    .line 61
    iget-object v2, p0, Landroidx/constraintlayout/compose/carousel/a$d;->g:Landroidx/compose/foundation/interaction/j;

    .line 63
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 66
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 69
    move-result-object v0

    .line 70
    const-string v1, "thresholds"

    .line 72
    iget-object v2, p0, Landroidx/constraintlayout/compose/carousel/a$d;->h:Lkotlin/jvm/functions/Function2;

    .line 74
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 77
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 80
    move-result-object v0

    .line 81
    const-string v1, "resistance"

    .line 83
    iget-object v2, p0, Landroidx/constraintlayout/compose/carousel/a$d;->i:Landroidx/constraintlayout/compose/carousel/e;

    .line 85
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 88
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 91
    move-result-object p1

    .line 92
    iget v0, p0, Landroidx/constraintlayout/compose/carousel/a$d;->j:F

    .line 94
    invoke-static {v0}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 97
    move-result-object v0

    .line 98
    const-string v1, "velocityThreshold"

    .line 100
    invoke-virtual {p1, v1, v0}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 103
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/platform/n2;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/compose/carousel/a$d;->d(Landroidx/compose/ui/platform/n2;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
