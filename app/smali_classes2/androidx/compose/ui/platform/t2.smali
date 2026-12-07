.class public final Landroidx/compose/ui/platform/t2;
.super Ljava/lang/Object;
.source "LifecycleRetainedValuesStoreOwner.android.kt"

# interfaces
.implements Landroidx/compose/runtime/retain/z;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0000\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\u0008J\r\u0010\n\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\n\u0010\u0008J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u0008J\u000f\u0010\u000c\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u0008J$\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0096\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\"\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0096\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u00188F\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/compose/ui/platform/t2;",
        "Landroidx/compose/runtime/retain/z;",
        "Landroidx/compose/runtime/retain/f;",
        "delegate",
        "<init>",
        "(Landroidx/compose/runtime/retain/f;)V",
        "",
        "i",
        "()V",
        "f",
        "e",
        "b",
        "a",
        "",
        "key",
        "defaultValue",
        "c",
        "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;",
        "value",
        "d",
        "(Ljava/lang/Object;Ljava/lang/Object;)V",
        "Landroidx/compose/runtime/retain/f;",
        "g",
        "()Landroidx/compose/runtime/retain/f;",
        "",
        "h",
        "()Z",
        "isRetainingExitedValues",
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
.field public static final b:I


# instance fields
.field private final a:Landroidx/compose/runtime/retain/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/runtime/retain/f;->e:I

    .line 3
    sput v0, Landroidx/compose/ui/platform/t2;->b:I

    .line 5
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Landroidx/compose/ui/platform/t2;-><init>(Landroidx/compose/runtime/retain/f;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/retain/f;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/retain/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/ui/platform/t2;->a:Landroidx/compose/runtime/retain/f;

    .line 4
    invoke-virtual {p1}, Landroidx/compose/runtime/retain/f;->b()V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/runtime/retain/f;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 5
    new-instance p1, Landroidx/compose/runtime/retain/f;

    invoke-direct {p1}, Landroidx/compose/runtime/retain/f;-><init>()V

    .line 6
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/t2;-><init>(Landroidx/compose/runtime/retain/f;)V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public b()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public c(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/t2;->a:Landroidx/compose/runtime/retain/f;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/retain/f;->c(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/t2;->a:Landroidx/compose/runtime/retain/f;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/runtime/retain/f;->d(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final e()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/t2;->a:Landroidx/compose/runtime/retain/f;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/retain/f;->f()V

    .line 6
    return-void
.end method

.method public final f()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/t2;->a:Landroidx/compose/runtime/retain/f;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/retain/f;->b()V

    .line 6
    return-void
.end method

.method public final g()Landroidx/compose/runtime/retain/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/t2;->a:Landroidx/compose/runtime/retain/f;

    .line 3
    return-object v0
.end method

.method public final h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/t2;->a:Landroidx/compose/runtime/retain/f;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/retain/f;->h()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final i()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/t2;->a:Landroidx/compose/runtime/retain/f;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/retain/f;->a()V

    .line 6
    return-void
.end method
