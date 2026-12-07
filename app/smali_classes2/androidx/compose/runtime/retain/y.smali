.class public final Landroidx/compose/runtime/retain/y;
.super Ljava/lang/Object;
.source "RetainedValueHolder.kt"

# interfaces
.implements Landroidx/compose/runtime/f7;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/compose/runtime/f7;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u000f\u0008\u0001\u0018\u0000*\u0006\u0008\u0000\u0010\u0001 \u00012\u00020\u0002B)\u0008\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00028\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0015\u001a\u0004\u0008\u0018\u0010\u0016R\u0016\u0010\t\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u001a\u001a\u0004\u0008\u0017\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/compose/runtime/retain/y;",
        "T",
        "Landroidx/compose/runtime/f7;",
        "",
        "key",
        "value",
        "Landroidx/compose/runtime/retain/z;",
        "owner",
        "",
        "isNewlyRetained",
        "<init>",
        "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/retain/z;Z)V",
        "newStore",
        "",
        "d",
        "(Landroidx/compose/runtime/retain/z;)V",
        "j",
        "()V",
        "w",
        "q",
        "a",
        "Ljava/lang/Object;",
        "()Ljava/lang/Object;",
        "b",
        "c",
        "Z",
        "Landroidx/compose/runtime/retain/z;",
        "()Landroidx/compose/runtime/retain/z;",
        "runtime-retain"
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
.field public static final e:I = 0x8


# instance fields
.field private final a:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private c:Z

.field private d:Landroidx/compose/runtime/retain/z;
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

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/retain/z;Z)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/retain/z;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "TT;",
            "Landroidx/compose/runtime/retain/z;",
            "Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/retain/y;->a:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/retain/y;->b:Ljava/lang/Object;

    .line 8
    iput-boolean p4, p0, Landroidx/compose/runtime/retain/y;->c:Z

    .line 10
    iput-object p3, p0, Landroidx/compose/runtime/retain/y;->d:Landroidx/compose/runtime/retain/z;

    .line 12
    instance-of p1, p2, Landroidx/compose/runtime/f7;

    .line 14
    if-eqz p1, :cond_1

    .line 16
    instance-of p1, p2, Landroidx/compose/runtime/retain/p;

    .line 18
    if-eqz p1, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 23
    new-instance p3, Ljava/lang/StringBuilder;

    .line 25
    const-string p4, "Retained a value that implements RememberObserver but not RetainObserver. To receive the correct callbacks, the retained value \'"

    .line 27
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    const-string p2, "\' must also implement RetainObserver."

    .line 35
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    move-result-object p2

    .line 42
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    throw p1

    .line 46
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/y;->a:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final b()Landroidx/compose/runtime/retain/z;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/y;->d:Landroidx/compose/runtime/retain/z;

    .line 3
    return-object v0
.end method

.method public final c()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/y;->b:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final d(Landroidx/compose/runtime/retain/z;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/retain/z;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/retain/y;->d:Landroidx/compose/runtime/retain/z;

    .line 3
    return-void
.end method

.method public j()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/y;->b:Ljava/lang/Object;

    .line 3
    instance-of v1, v0, Landroidx/compose/runtime/retain/p;

    .line 5
    if-eqz v1, :cond_1

    .line 7
    iget-boolean v1, p0, Landroidx/compose/runtime/retain/y;->c:Z

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, p0, Landroidx/compose/runtime/retain/y;->c:Z

    .line 14
    check-cast v0, Landroidx/compose/runtime/retain/p;

    .line 16
    invoke-interface {v0}, Landroidx/compose/runtime/retain/p;->c()V

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/retain/y;->b:Ljava/lang/Object;

    .line 21
    check-cast v0, Landroidx/compose/runtime/retain/p;

    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    :cond_1
    return-void
.end method

.method public q()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/y;->b:Ljava/lang/Object;

    .line 3
    instance-of v1, v0, Landroidx/compose/runtime/retain/p;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast v0, Landroidx/compose/runtime/retain/p;

    .line 9
    invoke-interface {v0}, Landroidx/compose/runtime/retain/p;->e()V

    .line 12
    :cond_0
    return-void
.end method

.method public w()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/y;->b:Ljava/lang/Object;

    .line 3
    instance-of v1, v0, Landroidx/compose/runtime/retain/p;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    check-cast v0, Landroidx/compose/runtime/retain/p;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/retain/y;->d:Landroidx/compose/runtime/retain/z;

    .line 14
    iget-object v1, p0, Landroidx/compose/runtime/retain/y;->a:Ljava/lang/Object;

    .line 16
    iget-object v2, p0, Landroidx/compose/runtime/retain/y;->b:Ljava/lang/Object;

    .line 18
    invoke-interface {v0, v1, v2}, Landroidx/compose/runtime/retain/z;->d(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 21
    return-void
.end method
