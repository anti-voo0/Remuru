.class final Landroidx/compose/ui/draw/j$a;
.super Lkotlin/jvm/internal/Lambda;
.source "DrawModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/draw/j;-><init>(Landroidx/compose/ui/draw/k;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Landroidx/compose/ui/graphics/f3;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/f3;",
        "d",
        "()Landroidx/compose/ui/graphics/f3;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/draw/j;


# direct methods
.method constructor <init>(Landroidx/compose/ui/draw/j;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/draw/j$a;->b:Landroidx/compose/ui/draw/j;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d()Landroidx/compose/ui/graphics/f3;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/j$a;->b:Landroidx/compose/ui/draw/j;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/draw/j;->hc()Landroidx/compose/ui/graphics/f3;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/j$a;->b:Landroidx/compose/ui/draw/j;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/draw/j;->hc()Landroidx/compose/ui/graphics/f3;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
