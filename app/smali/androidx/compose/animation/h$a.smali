.class final Landroidx/compose/animation/h$a;
.super Lkotlin/jvm/internal/Lambda;
.source "AnimateBoundsModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/h;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/g0;Landroidx/compose/animation/y;Z)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/ui/unit/v;",
        "Landroidx/compose/ui/unit/c;",
        "Landroidx/compose/ui/unit/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Landroidx/compose/ui/unit/v;",
        "<unused var>",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "d",
        "(JJ)J"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# static fields
.field public static final b:Landroidx/compose/animation/h$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/h$a;

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    sput-object v0, Landroidx/compose/animation/h$a;->b:Landroidx/compose/animation/h$a;

    .line 9
    return-void
.end method

.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    return-void
.end method


# virtual methods
.method public final d(JJ)J
    .locals 0

    .prologue
    .line 1
    return-wide p3
.end method

.method public invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/unit/v;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/unit/v;->q()J

    .line 6
    check-cast p2, Landroidx/compose/ui/unit/c;

    .line 8
    invoke-virtual {p2}, Landroidx/compose/ui/unit/c;->x()J

    .line 11
    move-result-wide p1

    .line 12
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->a(J)Landroidx/compose/ui/unit/c;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
