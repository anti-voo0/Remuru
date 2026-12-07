.class public final synthetic Lu/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lu/f;

.field public final synthetic b:Lo0/l;

.field public final synthetic c:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic d:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic e:Landroidx/compose/ui/graphics/d4;

.field public final synthetic f:Landroidx/compose/ui/graphics/x1;


# direct methods
.method public synthetic constructor <init>(Lu/f;Lo0/l;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lu/c;->a:Lu/f;

    .line 6
    iput-object p2, p0, Lu/c;->b:Lo0/l;

    .line 8
    iput-object p3, p0, Lu/c;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 10
    iput-object p4, p0, Lu/c;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 12
    iput-object p5, p0, Lu/c;->e:Landroidx/compose/ui/graphics/d4;

    .line 14
    iput-object p6, p0, Lu/c;->f:Landroidx/compose/ui/graphics/x1;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lu/c;->a:Lu/f;

    .line 3
    iget-object v1, p0, Lu/c;->b:Lo0/l;

    .line 5
    iget-object v2, p0, Lu/c;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 7
    iget-object v3, p0, Lu/c;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 9
    iget-object v4, p0, Lu/c;->e:Landroidx/compose/ui/graphics/d4;

    .line 11
    iget-object v5, p0, Lu/c;->f:Landroidx/compose/ui/graphics/x1;

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/ui/graphics/drawscope/f;

    .line 16
    invoke-static/range {v0 .. v6}, Lu/f;->a(Lu/f;Lo0/l;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
