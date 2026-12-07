.class public final Landroidx/compose/ui/graphics/drawscope/a$b;
.super Ljava/lang/Object;
.source "CanvasDrawScope.kt"

# interfaces
.implements Landroidx/compose/ui/graphics/drawscope/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/graphics/drawscope/a;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0004\u001a\u0004\u0008\u0005\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\u00088\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000c\"\u0004\u0008\r\u0010\u000eR$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015R$\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00178V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001bR$\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u001d8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001e\u0010\u001f\"\u0004\u0008 \u0010!R$\u0010\'\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020#8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0003\u0010$\"\u0004\u0008%\u0010&\u00a8\u0006("
    }
    d2 = {
        "androidx/compose/ui/graphics/drawscope/a$b",
        "Landroidx/compose/ui/graphics/drawscope/d;",
        "Landroidx/compose/ui/graphics/drawscope/j;",
        "a",
        "Landroidx/compose/ui/graphics/drawscope/j;",
        "j",
        "()Landroidx/compose/ui/graphics/drawscope/j;",
        "transform",
        "Landroidx/compose/ui/graphics/layer/c;",
        "b",
        "Landroidx/compose/ui/graphics/layer/c;",
        "i",
        "()Landroidx/compose/ui/graphics/layer/c;",
        "k",
        "(Landroidx/compose/ui/graphics/layer/c;)V",
        "graphicsLayer",
        "Landroidx/compose/ui/graphics/z1;",
        "value",
        "g",
        "()Landroidx/compose/ui/graphics/z1;",
        "l",
        "(Landroidx/compose/ui/graphics/z1;)V",
        "canvas",
        "Lo0/n;",
        "e",
        "()J",
        "h",
        "(J)V",
        "size",
        "Landroidx/compose/ui/unit/x;",
        "getLayoutDirection",
        "()Landroidx/compose/ui/unit/x;",
        "d",
        "(Landroidx/compose/ui/unit/x;)V",
        "layoutDirection",
        "Landroidx/compose/ui/unit/e;",
        "()Landroidx/compose/ui/unit/e;",
        "f",
        "(Landroidx/compose/ui/unit/e;)V",
        "density",
        "ui-graphics"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Landroidx/compose/ui/graphics/drawscope/j;

.field private b:Landroidx/compose/ui/graphics/layer/c;

.field final synthetic c:Landroidx/compose/ui/graphics/drawscope/a;


# direct methods
.method constructor <init>(Landroidx/compose/ui/graphics/drawscope/a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/drawscope/a$b;->c:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, Landroidx/compose/ui/graphics/drawscope/b$a;

    .line 8
    invoke-direct {p1, p0}, Landroidx/compose/ui/graphics/drawscope/b$a;-><init>(Landroidx/compose/ui/graphics/drawscope/d;)V

    .line 11
    iput-object p1, p0, Landroidx/compose/ui/graphics/drawscope/a$b;->a:Landroidx/compose/ui/graphics/drawscope/j;

    .line 13
    return-void
.end method


# virtual methods
.method public a()Landroidx/compose/ui/unit/e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/a$b;->c:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a$a;->h()Landroidx/compose/ui/unit/e;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public d(Landroidx/compose/ui/unit/x;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/a$b;->c:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/compose/ui/graphics/drawscope/a$a;->m(Landroidx/compose/ui/unit/x;)V

    .line 10
    return-void
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/a$b;->c:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a$a;->j()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public f(Landroidx/compose/ui/unit/e;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/a$b;->c:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/compose/ui/graphics/drawscope/a$a;->l(Landroidx/compose/ui/unit/e;)V

    .line 10
    return-void
.end method

.method public g()Landroidx/compose/ui/graphics/z1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/a$b;->c:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a$a;->g()Landroidx/compose/ui/graphics/z1;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public getLayoutDirection()Landroidx/compose/ui/unit/x;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/a$b;->c:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a$a;->i()Landroidx/compose/ui/unit/x;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public h(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/a$b;->c:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/graphics/drawscope/a$a;->n(J)V

    .line 10
    return-void
.end method

.method public i()Landroidx/compose/ui/graphics/layer/c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/a$b;->b:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    return-object v0
.end method

.method public j()Landroidx/compose/ui/graphics/drawscope/j;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/a$b;->a:Landroidx/compose/ui/graphics/drawscope/j;

    .line 3
    return-object v0
.end method

.method public k(Landroidx/compose/ui/graphics/layer/c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/graphics/drawscope/a$b;->b:Landroidx/compose/ui/graphics/layer/c;

    .line 3
    return-void
.end method

.method public l(Landroidx/compose/ui/graphics/z1;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/drawscope/a$b;->c:Landroidx/compose/ui/graphics/drawscope/a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/compose/ui/graphics/drawscope/a$a;->k(Landroidx/compose/ui/graphics/z1;)V

    .line 10
    return-void
.end method
