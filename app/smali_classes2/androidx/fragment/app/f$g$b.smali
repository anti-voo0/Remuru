.class final Landroidx/fragment/app/f$g$b;
.super Lkotlin/jvm/internal/Lambda;
.source "DefaultSpecialEffectsController.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/f$g;->f(Landroid/view/ViewGroup;)V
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
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/fragment/app/f$g;

.field final synthetic c:Landroid/view/ViewGroup;

.field final synthetic d:Ljava/lang/Object;

.field final synthetic e:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/fragment/app/f$g;Landroid/view/ViewGroup;Ljava/lang/Object;Lkotlin/jvm/internal/Ref$ObjectRef;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/f$g;",
            "Landroid/view/ViewGroup;",
            "Ljava/lang/Object;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/fragment/app/f$g$b;->b:Landroidx/fragment/app/f$g;

    .line 3
    iput-object p2, p0, Landroidx/fragment/app/f$g$b;->c:Landroid/view/ViewGroup;

    .line 5
    iput-object p3, p0, Landroidx/fragment/app/f$g$b;->d:Ljava/lang/Object;

    .line 7
    iput-object p4, p0, Landroidx/fragment/app/f$g$b;->e:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 13
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 5
    iget-object v1, p0, Landroidx/fragment/app/f$g$b;->b:Landroidx/fragment/app/f$g;

    .line 7
    invoke-virtual {v1}, Landroidx/fragment/app/f$g;->E()Landroidx/fragment/app/a1;

    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Landroidx/fragment/app/f$g$b;->c:Landroid/view/ViewGroup;

    .line 13
    iget-object v4, p0, Landroidx/fragment/app/f$g$b;->d:Ljava/lang/Object;

    .line 15
    invoke-virtual {v2, v3, v4}, Landroidx/fragment/app/a1;->j(Landroid/view/ViewGroup;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Landroidx/fragment/app/f$g;->O(Ljava/lang/Object;)V

    .line 22
    iget-object v1, p0, Landroidx/fragment/app/f$g$b;->b:Landroidx/fragment/app/f$g;

    .line 24
    invoke-virtual {v1}, Landroidx/fragment/app/f$g;->s()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    if-nez v1, :cond_0

    .line 30
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 33
    iget-object v0, p0, Landroidx/fragment/app/f$g$b;->b:Landroidx/fragment/app/f$g;

    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-virtual {v0, v1}, Landroidx/fragment/app/f$g;->P(Z)V

    .line 39
    return-void

    .line 40
    :cond_0
    iget-object v1, p0, Landroidx/fragment/app/f$g$b;->e:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 42
    new-instance v2, Landroidx/fragment/app/f$g$b$a;

    .line 44
    iget-object v3, p0, Landroidx/fragment/app/f$g$b;->b:Landroidx/fragment/app/f$g;

    .line 46
    iget-object v4, p0, Landroidx/fragment/app/f$g$b;->d:Ljava/lang/Object;

    .line 48
    iget-object v5, p0, Landroidx/fragment/app/f$g$b;->c:Landroid/view/ViewGroup;

    .line 50
    invoke-direct {v2, v3, v4, v5}, Landroidx/fragment/app/f$g$b$a;-><init>(Landroidx/fragment/app/f$g;Ljava/lang/Object;Landroid/view/ViewGroup;)V

    .line 53
    iput-object v2, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 55
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_1

    .line 61
    iget-object v0, p0, Landroidx/fragment/app/f$g$b;->b:Landroidx/fragment/app/f$g;

    .line 63
    invoke-virtual {v0}, Landroidx/fragment/app/f$g;->v()Landroidx/fragment/app/i1$d;

    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    iget-object v0, p0, Landroidx/fragment/app/f$g$b;->b:Landroidx/fragment/app/f$g;

    .line 72
    invoke-virtual {v0}, Landroidx/fragment/app/f$g;->x()Landroidx/fragment/app/i1$d;

    .line 75
    move-result-object v0

    .line 76
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 79
    :cond_1
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/f$g$b;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
