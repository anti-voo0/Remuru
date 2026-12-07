.class public final Landroidx/compose/ui/platform/q5;
.super Ljava/lang/Object;
.source "ViewTreeHostDefaultProvider.android.kt"

# interfaces
.implements Landroidx/compose/runtime/u2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J#\u0010\t\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00062\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/ui/platform/q5;",
        "Landroidx/compose/runtime/u2;",
        "Landroid/view/View;",
        "view",
        "<init>",
        "(Landroid/view/View;)V",
        "T",
        "Landroidx/compose/runtime/t2;",
        "key",
        "a",
        "(Landroidx/compose/runtime/t2;)Ljava/lang/Object;",
        "Landroid/view/View;",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final b:I = 0x8


# instance fields
.field private final a:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/q5;->a:Landroid/view/View;

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/runtime/t2;)Ljava/lang/Object;
    .locals 3
    .param p1    # Landroidx/compose/runtime/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/t2<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/runtime/s9;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return-object v1

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/q5;->a:Landroid/view/View;

    .line 9
    :goto_0
    if-eqz v0, :cond_3

    .line 11
    move-object v2, p1

    .line 12
    check-cast v2, Landroidx/compose/runtime/s9;

    .line 14
    invoke-interface {v2}, Landroidx/compose/runtime/s9;->a()I

    .line 17
    move-result v2

    .line 18
    invoke-virtual {v0, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_1

    .line 24
    return-object v2

    .line 25
    :cond_1
    invoke-static {v0}, Lr1/b;->a(Landroid/view/View;)Landroid/view/ViewParent;

    .line 28
    move-result-object v0

    .line 29
    instance-of v2, v0, Landroid/view/View;

    .line 31
    if-eqz v2, :cond_2

    .line 33
    check-cast v0, Landroid/view/View;

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    move-object v0, v1

    .line 37
    goto :goto_0

    .line 38
    :cond_3
    return-object v1
.end method
