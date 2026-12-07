.class public final Landroidx/lifecycle/d2$b;
.super Ljava/lang/Object;
.source "Transformations.kt"

# interfaces
.implements Landroidx/lifecycle/c1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/d2;->l(Landroidx/lifecycle/v0;Li/a;)Landroidx/lifecycle/v0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/c1<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R*\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\n\"\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "androidx/lifecycle/d2$b",
        "Landroidx/lifecycle/c1;",
        "value",
        "",
        "onChanged",
        "(Ljava/lang/Object;)V",
        "Landroidx/lifecycle/v0;",
        "a",
        "Landroidx/lifecycle/v0;",
        "b",
        "()Landroidx/lifecycle/v0;",
        "d",
        "(Landroidx/lifecycle/v0;)V",
        "liveData",
        "lifecycle-livedata_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private a:Landroidx/lifecycle/v0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/v0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Li/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li/a<",
            "Ljava/lang/Object;",
            "Landroidx/lifecycle/v0<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/lifecycle/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/z0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Li/a;Landroidx/lifecycle/z0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li/a<",
            "Ljava/lang/Object;",
            "Landroidx/lifecycle/v0<",
            "Ljava/lang/Object;",
            ">;>;",
            "Landroidx/lifecycle/z0<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/lifecycle/d2$b;->b:Li/a;

    .line 3
    iput-object p2, p0, Landroidx/lifecycle/d2$b;->c:Landroidx/lifecycle/z0;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method public static a(Landroidx/lifecycle/z0;Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/lifecycle/b1;->r(Ljava/lang/Object;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final c(Landroidx/lifecycle/z0;Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/lifecycle/b1;->r(Ljava/lang/Object;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method


# virtual methods
.method public final b()Landroidx/lifecycle/v0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/v0<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/d2$b;->a:Landroidx/lifecycle/v0;

    .line 3
    return-object v0
.end method

.method public final d(Landroidx/lifecycle/v0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/v0<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/lifecycle/d2$b;->a:Landroidx/lifecycle/v0;

    .line 3
    return-void
.end method

.method public onChanged(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/d2$b;->b:Li/a;

    .line 3
    invoke-interface {v0, p1}, Li/a;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/lifecycle/v0;

    .line 9
    iget-object v0, p0, Landroidx/lifecycle/d2$b;->a:Landroidx/lifecycle/v0;

    .line 11
    if-ne v0, p1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    if-eqz v0, :cond_1

    .line 16
    iget-object v1, p0, Landroidx/lifecycle/d2$b;->c:Landroidx/lifecycle/z0;

    .line 18
    invoke-virtual {v1, v0}, Landroidx/lifecycle/z0;->t(Landroidx/lifecycle/v0;)V

    .line 21
    :cond_1
    iput-object p1, p0, Landroidx/lifecycle/d2$b;->a:Landroidx/lifecycle/v0;

    .line 23
    if-eqz p1, :cond_2

    .line 25
    iget-object v0, p0, Landroidx/lifecycle/d2$b;->c:Landroidx/lifecycle/z0;

    .line 27
    new-instance v1, Landroidx/lifecycle/e2;

    .line 29
    invoke-direct {v1, v0}, Landroidx/lifecycle/e2;-><init>(Landroidx/lifecycle/z0;)V

    .line 32
    new-instance v2, Landroidx/lifecycle/d2$a;

    .line 34
    invoke-direct {v2, v1}, Landroidx/lifecycle/d2$a;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 37
    invoke-virtual {v0, p1, v2}, Landroidx/lifecycle/z0;->s(Landroidx/lifecycle/v0;Landroidx/lifecycle/c1;)V

    .line 40
    :cond_2
    :goto_0
    return-void
.end method
