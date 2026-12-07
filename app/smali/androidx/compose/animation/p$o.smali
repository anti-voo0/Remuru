.class final Landroidx/compose/animation/p$o;
.super Lkotlin/jvm/internal/Lambda;
.source "AnimatedVisibility.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/p;->d(Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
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
.field final synthetic b:Landroidx/compose/animation/core/y1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/y1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/ui/g0;

.field final synthetic d:Landroidx/compose/animation/n0;

.field final synthetic e:Landroidx/compose/animation/p0;

.field final synthetic f:Ljava/lang/String;

.field final synthetic g:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/animation/q;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic h:I

.field final synthetic i:I


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/y1<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/animation/q;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;II)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/p$o;->b:Landroidx/compose/animation/core/y1;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/p$o;->c:Landroidx/compose/ui/g0;

    .line 5
    iput-object p3, p0, Landroidx/compose/animation/p$o;->d:Landroidx/compose/animation/n0;

    .line 7
    iput-object p4, p0, Landroidx/compose/animation/p$o;->e:Landroidx/compose/animation/p0;

    .line 9
    iput-object p5, p0, Landroidx/compose/animation/p$o;->f:Ljava/lang/String;

    .line 11
    iput-object p6, p0, Landroidx/compose/animation/p$o;->g:Lkotlin/jvm/functions/Function3;

    .line 13
    iput p7, p0, Landroidx/compose/animation/p$o;->h:I

    .line 15
    iput p8, p0, Landroidx/compose/animation/p$o;->i:I

    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 21
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/p$o;->b:Landroidx/compose/animation/core/y1;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/p$o;->c:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, p0, Landroidx/compose/animation/p$o;->d:Landroidx/compose/animation/n0;

    .line 7
    iget-object v3, p0, Landroidx/compose/animation/p$o;->e:Landroidx/compose/animation/p0;

    .line 9
    iget-object v4, p0, Landroidx/compose/animation/p$o;->f:Ljava/lang/String;

    .line 11
    iget-object v5, p0, Landroidx/compose/animation/p$o;->g:Lkotlin/jvm/functions/Function3;

    .line 13
    iget p2, p0, Landroidx/compose/animation/p$o;->h:I

    .line 15
    or-int/lit8 p2, p2, 0x1

    .line 17
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 20
    move-result v7

    .line 21
    iget v8, p0, Landroidx/compose/animation/p$o;->i:I

    .line 23
    move-object v6, p1

    .line 24
    invoke-static/range {v0 .. v8}, Landroidx/compose/animation/p;->d(Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 27
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/animation/p$o;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
