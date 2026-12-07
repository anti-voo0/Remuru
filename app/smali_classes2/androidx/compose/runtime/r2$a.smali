.class final Landroidx/compose/runtime/r2$a;
.super Ljava/lang/Object;
.source "GapComposer.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/runtime/r2;-><init>(Ljava/util/List;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function0<",
        "Landroidx/compose/runtime/collection/c<",
        "Ljava/lang/Object;",
        "Landroidx/compose/runtime/composer/gapbuffer/i;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/runtime/r2;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/r2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/r2$a;->a:Landroidx/compose/runtime/r2;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d()Landroidx/collection/r2;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/r2$a;->a:Landroidx/compose/runtime/r2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/r2;->b()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    move-result v0

    .line 11
    new-instance v1, Landroidx/collection/r2;

    .line 13
    invoke-direct {v1, v0}, Landroidx/collection/r2;-><init>(I)V

    .line 16
    iget-object v0, p0, Landroidx/compose/runtime/r2$a;->a:Landroidx/compose/runtime/r2;

    .line 18
    invoke-virtual {v0}, Landroidx/compose/runtime/r2;->b()Ljava/util/List;

    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x0

    .line 27
    :goto_0
    if-ge v3, v2, :cond_0

    .line 29
    invoke-virtual {v0}, Landroidx/compose/runtime/r2;->b()Ljava/util/List;

    .line 32
    move-result-object v4

    .line 33
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object v4

    .line 37
    check-cast v4, Landroidx/compose/runtime/composer/gapbuffer/i;

    .line 39
    invoke-static {v4}, Landroidx/compose/runtime/p2;->j(Landroidx/compose/runtime/composer/gapbuffer/i;)Ljava/lang/Object;

    .line 42
    move-result-object v5

    .line 43
    invoke-static {v1, v5, v4}, Landroidx/compose/runtime/collection/c;->a(Landroidx/collection/r2;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 46
    add-int/lit8 v3, v3, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    return-object v1
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/r2$a;->d()Landroidx/collection/r2;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/compose/runtime/collection/c;->b(Landroidx/collection/r2;)Landroidx/compose/runtime/collection/c;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
