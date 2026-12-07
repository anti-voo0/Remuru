.class final Landroidx/compose/ui/node/m1$j;
.super Lkotlin/jvm/internal/Lambda;
.source "NodeCoordinator.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/node/m1;->c8(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZFZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$outOfBoundsHit$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1770:1\n83#2:1771\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$outOfBoundsHit$1\n*L\n802#1:1771\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "d",
        "()V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$outOfBoundsHit$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1770:1\n83#2:1771\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$outOfBoundsHit$1\n*L\n802#1:1771\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/node/m1;

.field final synthetic c:Landroidx/compose/ui/g0$d;

.field final synthetic d:Landroidx/compose/ui/node/m1$f;

.field final synthetic e:J

.field final synthetic f:Landroidx/compose/ui/node/w;

.field final synthetic g:I

.field final synthetic h:Z

.field final synthetic i:F

.field final synthetic j:Z


# direct methods
.method constructor <init>(Landroidx/compose/ui/node/m1;Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZFZ)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/m1$j;->b:Landroidx/compose/ui/node/m1;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/node/m1$j;->c:Landroidx/compose/ui/g0$d;

    .line 5
    iput-object p3, p0, Landroidx/compose/ui/node/m1$j;->d:Landroidx/compose/ui/node/m1$f;

    .line 7
    iput-wide p4, p0, Landroidx/compose/ui/node/m1$j;->e:J

    .line 9
    iput-object p6, p0, Landroidx/compose/ui/node/m1$j;->f:Landroidx/compose/ui/node/w;

    .line 11
    iput p7, p0, Landroidx/compose/ui/node/m1$j;->g:I

    .line 13
    iput-boolean p8, p0, Landroidx/compose/ui/node/m1$j;->h:Z

    .line 15
    iput p9, p0, Landroidx/compose/ui/node/m1$j;->i:F

    .line 17
    iput-boolean p10, p0, Landroidx/compose/ui/node/m1$j;->j:Z

    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 23
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1$j;->b:Landroidx/compose/ui/node/m1;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/node/m1$j;->c:Landroidx/compose/ui/g0$d;

    .line 5
    iget-object v2, p0, Landroidx/compose/ui/node/m1$j;->d:Landroidx/compose/ui/node/m1$f;

    .line 7
    invoke-interface {v2}, Landroidx/compose/ui/node/m1$f;->a()I

    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x2

    .line 12
    invoke-static {v1, v2, v3}, Landroidx/compose/ui/node/n1;->b(Landroidx/compose/ui/node/j;II)Landroidx/compose/ui/g0$d;

    .line 15
    move-result-object v1

    .line 16
    iget-object v2, p0, Landroidx/compose/ui/node/m1$j;->d:Landroidx/compose/ui/node/m1$f;

    .line 18
    iget-wide v3, p0, Landroidx/compose/ui/node/m1$j;->e:J

    .line 20
    iget-object v5, p0, Landroidx/compose/ui/node/m1$j;->f:Landroidx/compose/ui/node/w;

    .line 22
    iget v6, p0, Landroidx/compose/ui/node/m1$j;->g:I

    .line 24
    iget-boolean v7, p0, Landroidx/compose/ui/node/m1$j;->h:Z

    .line 26
    iget v8, p0, Landroidx/compose/ui/node/m1$j;->i:F

    .line 28
    iget-boolean v9, p0, Landroidx/compose/ui/node/m1$j;->j:Z

    .line 30
    invoke-static/range {v0 .. v9}, Landroidx/compose/ui/node/m1;->r4(Landroidx/compose/ui/node/m1;Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZFZ)V

    .line 33
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1$j;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
