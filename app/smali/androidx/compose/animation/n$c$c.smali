.class final Landroidx/compose/animation/n$c$c;
.super Lkotlin/jvm/internal/Lambda;
.source "AnimatedContent.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/n$c;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "TS;",
        "Landroidx/compose/ui/unit/v;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "S",
        "it",
        "Landroidx/compose/ui/unit/v;",
        "d",
        "(Ljava/lang/Object;)J"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/animation/n$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/n$c<",
            "TS;>;"
        }
    .end annotation
.end field

.field final synthetic c:J


# direct methods
.method constructor <init>(Landroidx/compose/animation/n$c;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/n$c<",
            "TS;>;J)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/n$c$c;->b:Landroidx/compose/animation/n$c;

    .line 3
    iput-wide p2, p0, Landroidx/compose/animation/n$c$c;->c:J

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)J"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n$c$c;->b:Landroidx/compose/animation/n$c;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/n$c;->hc()Landroidx/compose/animation/n;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/n;->l()Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object p1, p0, Landroidx/compose/animation/n$c$c;->b:Landroidx/compose/animation/n$c;

    .line 19
    iget-wide v0, p0, Landroidx/compose/animation/n$c$c;->c:J

    .line 21
    invoke-static {p1, v0, v1}, Landroidx/compose/animation/n$c;->gc(Landroidx/compose/animation/n$c;J)J

    .line 24
    move-result-wide v0

    .line 25
    return-wide v0

    .line 26
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/n$c$c;->b:Landroidx/compose/animation/n$c;

    .line 28
    invoke-virtual {v0}, Landroidx/compose/animation/n$c;->hc()Landroidx/compose/animation/n;

    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Landroidx/compose/animation/n;->w()Landroidx/collection/r2;

    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Landroidx/compose/runtime/d9;

    .line 42
    if-eqz p1, :cond_1

    .line 44
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroidx/compose/ui/unit/v;

    .line 50
    invoke-virtual {p1}, Landroidx/compose/ui/unit/v;->q()J

    .line 53
    move-result-wide v0

    .line 54
    return-wide v0

    .line 55
    :cond_1
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 57
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 63
    move-result-wide v0

    .line 64
    return-wide v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/animation/n$c$c;->d(Ljava/lang/Object;)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
