.class public final Landroidx/compose/ui/text/input/d0;
.super Ljava/lang/Object;
.source "EditCommand.kt"

# interfaces
.implements Landroidx/compose/ui/text/input/j;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0096\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0011\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/ui/text/input/d0;",
        "Landroidx/compose/ui/text/input/j;",
        "",
        "amount",
        "<init>",
        "(I)V",
        "Landroidx/compose/ui/text/input/n;",
        "buffer",
        "",
        "a",
        "(Landroidx/compose/ui/text/input/n;)V",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "I",
        "b",
        "ui-text"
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
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/ui/text/input/d0;->a:I

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/text/input/n;)V
    .locals 6
    .param p1    # Landroidx/compose/ui/text/input/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/n;->h()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/n;->l()I

    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1, v0, v0}, Landroidx/compose/ui/text/input/n;->r(II)V

    .line 15
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/n;->l()I

    .line 18
    move-result v0

    .line 19
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/n;->toString()Ljava/lang/String;

    .line 22
    move-result-object v2

    .line 23
    iget v3, p0, Landroidx/compose/ui/text/input/d0;->a:I

    .line 25
    const/4 v4, 0x0

    .line 26
    if-lez v3, :cond_1

    .line 28
    :goto_0
    if-ge v4, v3, :cond_2

    .line 30
    invoke-static {v2, v0}, Landroidx/compose/ui/text/s;->a(Ljava/lang/String;I)I

    .line 33
    move-result v5

    .line 34
    if-eq v5, v1, :cond_2

    .line 36
    add-int/lit8 v4, v4, 0x1

    .line 38
    move v0, v5

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    neg-int v3, v3

    .line 41
    :goto_1
    if-ge v4, v3, :cond_2

    .line 43
    invoke-static {v2, v0}, Landroidx/compose/ui/text/s;->b(Ljava/lang/String;I)I

    .line 46
    move-result v5

    .line 47
    if-eq v5, v1, :cond_2

    .line 49
    add-int/lit8 v4, v4, 0x1

    .line 51
    move v0, v5

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    invoke-virtual {p1, v0, v0}, Landroidx/compose/ui/text/input/n;->r(II)V

    .line 56
    return-void
.end method

.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/input/d0;->a:I

    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/ui/text/input/d0;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget v1, p0, Landroidx/compose/ui/text/input/d0;->a:I

    .line 13
    check-cast p1, Landroidx/compose/ui/text/input/d0;

    .line 15
    iget p1, p1, Landroidx/compose/ui/text/input/d0;->a:I

    .line 17
    if-eq v1, p1, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    return v0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/text/input/d0;->a:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "MoveCursorCommand(amount="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/compose/ui/text/input/d0;->a:I

    .line 10
    const/16 v2, 0x29

    .line 12
    invoke-static {v0, v1, v2}, Landroidx/collection/j0;->a(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method
