.class public final Landroidx/constraintlayout/compose/m3;
.super Ljava/lang/Object;
.source "ChainConstrainScope.kt"


# annotations
.annotation runtime Landroidx/compose/foundation/layout/f7;
.end annotation

.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0019\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0011\u001a\u0004\u0008\u0007\u0010\u0013\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/m3;",
        "",
        "id",
        "Landroidx/constraintlayout/core/parser/h;",
        "containerObject",
        "<init>",
        "(Ljava/lang/Object;Landroidx/constraintlayout/core/parser/h;)V",
        "a",
        "Ljava/lang/Object;",
        "b",
        "()Ljava/lang/Object;",
        "Landroidx/constraintlayout/compose/q;",
        "Landroidx/constraintlayout/compose/q;",
        "c",
        "()Landroidx/constraintlayout/compose/q;",
        "parent",
        "Landroidx/constraintlayout/compose/z0;",
        "Landroidx/constraintlayout/compose/z0;",
        "d",
        "()Landroidx/constraintlayout/compose/z0;",
        "top",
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
.field public static final e:I


# instance fields
.field private final a:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/constraintlayout/compose/q;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/constraintlayout/compose/z0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/constraintlayout/compose/z0;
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
    iput-object p1, p0, Landroidx/constraintlayout/compose/m3;->a:Ljava/lang/Object;

    .line 6
    new-instance p1, Landroidx/constraintlayout/compose/q;

    .line 8
    const-string v0, "parent"

    .line 10
    invoke-direct {p1, v0}, Landroidx/constraintlayout/compose/q;-><init>(Ljava/lang/Object;)V

    .line 13
    iput-object p1, p0, Landroidx/constraintlayout/compose/m3;->b:Landroidx/constraintlayout/compose/q;

    .line 15
    new-instance p1, Landroidx/constraintlayout/compose/k;

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-direct {p1, p2, v0}, Landroidx/constraintlayout/compose/d;-><init>(Landroidx/constraintlayout/core/parser/h;I)V

    .line 21
    iput-object p1, p0, Landroidx/constraintlayout/compose/m3;->c:Landroidx/constraintlayout/compose/z0;

    .line 23
    new-instance p1, Landroidx/constraintlayout/compose/k;

    .line 25
    const/4 v0, 0x1

    .line 26
    invoke-direct {p1, p2, v0}, Landroidx/constraintlayout/compose/d;-><init>(Landroidx/constraintlayout/core/parser/h;I)V

    .line 29
    iput-object p1, p0, Landroidx/constraintlayout/compose/m3;->d:Landroidx/constraintlayout/compose/z0;

    .line 31
    return-void
.end method


# virtual methods
.method public final a()Landroidx/constraintlayout/compose/z0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/m3;->d:Landroidx/constraintlayout/compose/z0;

    .line 3
    return-object v0
.end method

.method public final b()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/m3;->a:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final c()Landroidx/constraintlayout/compose/q;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/m3;->b:Landroidx/constraintlayout/compose/q;

    .line 3
    return-object v0
.end method

.method public final d()Landroidx/constraintlayout/compose/z0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/m3;->c:Landroidx/constraintlayout/compose/z0;

    .line 3
    return-object v0
.end method
