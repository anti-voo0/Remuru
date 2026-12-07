.class public final Landroidx/constraintlayout/compose/z1$a;
.super Ljava/lang/Object;
.source "MotionDragHandler.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/compose/z1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u0008\u0082\u0002\u0007\n\u0005\u0008\u00a1\u001e0\u0001\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/z1$a;",
        "",
        "<init>",
        "()V",
        "Lo0/g;",
        "dragAmount",
        "Landroidx/constraintlayout/compose/z1;",
        "a",
        "(J)Landroidx/constraintlayout/compose/z1;",
        "Landroidx/compose/ui/unit/d0;",
        "velocity",
        "b",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(J)Landroidx/constraintlayout/compose/z1;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/z1;

    .line 3
    sget-object v1, Landroidx/compose/ui/unit/d0;->b:Landroidx/compose/ui/unit/d0$a;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/unit/d0;->a()J

    .line 11
    move-result-wide v4

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v1, 0x1

    .line 14
    move-wide v2, p1

    .line 15
    invoke-direct/range {v0 .. v6}, Landroidx/constraintlayout/compose/z1;-><init>(ZJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    return-object v0
.end method

.method public final b(J)Landroidx/constraintlayout/compose/z1;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/z1;

    .line 3
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Lo0/g;->b()J

    .line 11
    move-result-wide v2

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    move-wide v4, p1

    .line 15
    invoke-direct/range {v0 .. v6}, Landroidx/constraintlayout/compose/z1;-><init>(ZJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    return-object v0
.end method
