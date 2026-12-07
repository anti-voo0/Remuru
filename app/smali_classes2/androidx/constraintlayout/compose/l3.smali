.class public final Landroidx/constraintlayout/compose/l3;
.super Landroidx/constraintlayout/compose/p1;
.source "ConstraintLayoutBaseScope.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R \u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010\u0008\u0012\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\t\u0010\nR \u0010\u0010\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u0008\u0012\u0004\u0008\u000f\u0010\u000c\u001a\u0004\u0008\u000e\u0010\n\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/l3;",
        "Landroidx/constraintlayout/compose/p1;",
        "",
        "id",
        "<init>",
        "(Ljava/lang/Object;)V",
        "Landroidx/constraintlayout/compose/t$b;",
        "d",
        "Landroidx/constraintlayout/compose/t$b;",
        "g",
        "()Landroidx/constraintlayout/compose/t$b;",
        "h",
        "()V",
        "top",
        "e",
        "f",
        "bottom",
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


# static fields
.field public static final f:I


# instance fields
.field private final d:Landroidx/constraintlayout/compose/t$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/constraintlayout/compose/t$b;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/compose/p1;-><init>(Ljava/lang/Object;)V

    .line 4
    new-instance v0, Landroidx/constraintlayout/compose/t$b;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p1, v1, p0}, Landroidx/constraintlayout/compose/t$b;-><init>(Ljava/lang/Object;ILandroidx/constraintlayout/compose/p1;)V

    .line 10
    iput-object v0, p0, Landroidx/constraintlayout/compose/l3;->d:Landroidx/constraintlayout/compose/t$b;

    .line 12
    new-instance v0, Landroidx/constraintlayout/compose/t$b;

    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-direct {v0, p1, v1, p0}, Landroidx/constraintlayout/compose/t$b;-><init>(Ljava/lang/Object;ILandroidx/constraintlayout/compose/p1;)V

    .line 18
    iput-object v0, p0, Landroidx/constraintlayout/compose/l3;->e:Landroidx/constraintlayout/compose/t$b;

    .line 20
    return-void
.end method

.method public static synthetic f()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic h()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final e()Landroidx/constraintlayout/compose/t$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/l3;->e:Landroidx/constraintlayout/compose/t$b;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/constraintlayout/compose/t$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/l3;->d:Landroidx/constraintlayout/compose/t$b;

    .line 3
    return-object v0
.end method
