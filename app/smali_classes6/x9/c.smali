.class public final synthetic Lx9/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/bx;

.field public final synthetic b:Landroidx/compose/ui/graphics/h2;

.field public final synthetic c:Ljava/lang/Boolean;

.field public final synthetic d:Landroidx/compose/ui/graphics/h2;

.field public final synthetic e:Ljava/lang/Boolean;

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/bx;Landroidx/compose/ui/graphics/h2;Ljava/lang/Boolean;Landroidx/compose/ui/graphics/h2;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lx9/c;->a:Landroidx/compose/material3/bx;

    .line 6
    iput-object p2, p0, Lx9/c;->b:Landroidx/compose/ui/graphics/h2;

    .line 8
    iput-object p3, p0, Lx9/c;->c:Ljava/lang/Boolean;

    .line 10
    iput-object p4, p0, Lx9/c;->d:Landroidx/compose/ui/graphics/h2;

    .line 12
    iput-object p5, p0, Lx9/c;->e:Ljava/lang/Boolean;

    .line 14
    iput-object p6, p0, Lx9/c;->f:Lkotlin/jvm/functions/Function2;

    .line 16
    iput p7, p0, Lx9/c;->g:I

    .line 18
    iput p8, p0, Lx9/c;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lx9/c;->a:Landroidx/compose/material3/bx;

    .line 3
    iget-object v1, p0, Lx9/c;->b:Landroidx/compose/ui/graphics/h2;

    .line 5
    iget-object v2, p0, Lx9/c;->c:Ljava/lang/Boolean;

    .line 7
    iget-object v3, p0, Lx9/c;->d:Landroidx/compose/ui/graphics/h2;

    .line 9
    iget-object v4, p0, Lx9/c;->e:Ljava/lang/Boolean;

    .line 11
    iget-object v5, p0, Lx9/c;->f:Lkotlin/jvm/functions/Function2;

    .line 13
    iget v6, p0, Lx9/c;->g:I

    .line 15
    iget v7, p0, Lx9/c;->h:I

    .line 17
    move-object v8, p1

    .line 18
    check-cast v8, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v9

    .line 26
    invoke-static/range {v0 .. v9}, Lx9/d;->b(Landroidx/compose/material3/bx;Landroidx/compose/ui/graphics/h2;Ljava/lang/Boolean;Landroidx/compose/ui/graphics/h2;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
