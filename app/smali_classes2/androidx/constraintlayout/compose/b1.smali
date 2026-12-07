.class public final Landroidx/constraintlayout/compose/b1;
.super Ljava/lang/Object;
.source "ChainConstrainScope.kt"


# annotations
.annotation runtime Landroidx/compose/foundation/layout/f7;
.end annotation

.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u00002\u00020\u0001B\u0019\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0013\u001a\u0004\u0008\u0007\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0013\u001a\u0004\u0008\u0012\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0013\u001a\u0004\u0008\u000c\u0010\u0015\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/b1;",
        "",
        "id",
        "Landroidx/constraintlayout/core/parser/h;",
        "containerObject",
        "<init>",
        "(Ljava/lang/Object;Landroidx/constraintlayout/core/parser/h;)V",
        "a",
        "Ljava/lang/Object;",
        "d",
        "()Ljava/lang/Object;",
        "Landroidx/constraintlayout/compose/q;",
        "b",
        "Landroidx/constraintlayout/compose/q;",
        "e",
        "()Landroidx/constraintlayout/compose/q;",
        "parent",
        "Landroidx/constraintlayout/compose/k3;",
        "c",
        "Landroidx/constraintlayout/compose/k3;",
        "f",
        "()Landroidx/constraintlayout/compose/k3;",
        "start",
        "absoluteLeft",
        "end",
        "absoluteRight",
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
.field public static final g:I


# instance fields
.field private final a:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/constraintlayout/compose/q;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/constraintlayout/compose/k3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/constraintlayout/compose/k3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/constraintlayout/compose/k3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/constraintlayout/compose/k3;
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

.method public constructor <init>(Ljava/lang/Object;Landroidx/constraintlayout/core/parser/h;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/constraintlayout/core/parser/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/compose/b1;->a:Ljava/lang/Object;

    .line 6
    new-instance p1, Landroidx/constraintlayout/compose/q;

    .line 8
    const-string v0, "parent"

    .line 10
    invoke-direct {p1, v0}, Landroidx/constraintlayout/compose/q;-><init>(Ljava/lang/Object;)V

    .line 13
    iput-object p1, p0, Landroidx/constraintlayout/compose/b1;->b:Landroidx/constraintlayout/compose/q;

    .line 15
    new-instance p1, Landroidx/constraintlayout/compose/n;

    .line 17
    const/4 v0, -0x2

    .line 18
    invoke-direct {p1, p2, v0}, Landroidx/constraintlayout/compose/h;-><init>(Landroidx/constraintlayout/core/parser/h;I)V

    .line 21
    iput-object p1, p0, Landroidx/constraintlayout/compose/b1;->c:Landroidx/constraintlayout/compose/k3;

    .line 23
    new-instance p1, Landroidx/constraintlayout/compose/n;

    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-direct {p1, p2, v0}, Landroidx/constraintlayout/compose/h;-><init>(Landroidx/constraintlayout/core/parser/h;I)V

    .line 29
    iput-object p1, p0, Landroidx/constraintlayout/compose/b1;->d:Landroidx/constraintlayout/compose/k3;

    .line 31
    new-instance p1, Landroidx/constraintlayout/compose/n;

    .line 33
    const/4 v0, -0x1

    .line 34
    invoke-direct {p1, p2, v0}, Landroidx/constraintlayout/compose/h;-><init>(Landroidx/constraintlayout/core/parser/h;I)V

    .line 37
    iput-object p1, p0, Landroidx/constraintlayout/compose/b1;->e:Landroidx/constraintlayout/compose/k3;

    .line 39
    new-instance p1, Landroidx/constraintlayout/compose/n;

    .line 41
    const/4 v0, 0x1

    .line 42
    invoke-direct {p1, p2, v0}, Landroidx/constraintlayout/compose/h;-><init>(Landroidx/constraintlayout/core/parser/h;I)V

    .line 45
    iput-object p1, p0, Landroidx/constraintlayout/compose/b1;->f:Landroidx/constraintlayout/compose/k3;

    .line 47
    return-void
.end method


# virtual methods
.method public final a()Landroidx/constraintlayout/compose/k3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/b1;->d:Landroidx/constraintlayout/compose/k3;

    .line 3
    return-object v0
.end method

.method public final b()Landroidx/constraintlayout/compose/k3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/b1;->f:Landroidx/constraintlayout/compose/k3;

    .line 3
    return-object v0
.end method

.method public final c()Landroidx/constraintlayout/compose/k3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/b1;->e:Landroidx/constraintlayout/compose/k3;

    .line 3
    return-object v0
.end method

.method public final d()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/b1;->a:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final e()Landroidx/constraintlayout/compose/q;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/b1;->b:Landroidx/constraintlayout/compose/q;

    .line 3
    return-object v0
.end method

.method public final f()Landroidx/constraintlayout/compose/k3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/b1;->c:Landroidx/constraintlayout/compose/k3;

    .line 3
    return-object v0
.end method
