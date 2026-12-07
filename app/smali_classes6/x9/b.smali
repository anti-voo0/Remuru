.class public final synthetic Lx9/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Landroidx/compose/ui/graphics/h2;

.field public final synthetic c:Ljava/lang/Boolean;

.field public final synthetic d:Landroidx/compose/ui/graphics/h2;

.field public final synthetic e:Ljava/lang/Boolean;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Landroidx/compose/ui/graphics/h2;Ljava/lang/Boolean;Landroidx/compose/ui/graphics/h2;Ljava/lang/Boolean;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lx9/b;->a:Landroid/view/View;

    .line 6
    iput-object p2, p0, Lx9/b;->b:Landroidx/compose/ui/graphics/h2;

    .line 8
    iput-object p3, p0, Lx9/b;->c:Ljava/lang/Boolean;

    .line 10
    iput-object p4, p0, Lx9/b;->d:Landroidx/compose/ui/graphics/h2;

    .line 12
    iput-object p5, p0, Lx9/b;->e:Ljava/lang/Boolean;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lx9/b;->a:Landroid/view/View;

    .line 3
    iget-object v1, p0, Lx9/b;->b:Landroidx/compose/ui/graphics/h2;

    .line 5
    iget-object v2, p0, Lx9/b;->c:Ljava/lang/Boolean;

    .line 7
    iget-object v3, p0, Lx9/b;->d:Landroidx/compose/ui/graphics/h2;

    .line 9
    iget-object v4, p0, Lx9/b;->e:Ljava/lang/Boolean;

    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Lx9/d;->a(Landroid/view/View;Landroidx/compose/ui/graphics/h2;Ljava/lang/Boolean;Landroidx/compose/ui/graphics/h2;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method
