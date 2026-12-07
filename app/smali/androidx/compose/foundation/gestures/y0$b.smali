.class public final Landroidx/compose/foundation/gestures/y0$b;
.super Ljava/lang/Object;
.source "TransformableState.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/u5;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/y0;-><init>(Lkotlin/jvm/functions/Function4;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\'\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ/\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "androidx/compose/foundation/gestures/y0$b",
        "Landroidx/compose/foundation/gestures/u5;",
        "",
        "zoomChange",
        "Lo0/g;",
        "panChange",
        "rotationChange",
        "",
        "a",
        "(FJF)V",
        "centroid",
        "b",
        "(JFJF)V",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/gestures/y0;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/y0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/y0$b;->a:Landroidx/compose/foundation/gestures/y0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(FJF)V
    .locals 8

    .prologue
    .line 1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/g;->b()J

    .line 9
    move-result-wide v2

    .line 10
    move-object v1, p0

    .line 11
    move v4, p1

    .line 12
    move-wide v5, p2

    .line 13
    move v7, p4

    .line 14
    invoke-virtual/range {v1 .. v7}, Landroidx/compose/foundation/gestures/y0$b;->b(JFJF)V

    .line 17
    return-void
.end method

.method public b(JFJF)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y0$b;->a:Landroidx/compose/foundation/gestures/y0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y0;->g()Lkotlin/jvm/functions/Function4;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1, p2}, Lo0/g;->d(J)Lo0/g;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 14
    move-result-object p2

    .line 15
    invoke-static {p4, p5}, Lo0/g;->d(J)Lo0/g;

    .line 18
    move-result-object p3

    .line 19
    invoke-static {p6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 22
    move-result-object p4

    .line 23
    invoke-interface {v0, p1, p2, p3, p4}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    return-void
.end method
