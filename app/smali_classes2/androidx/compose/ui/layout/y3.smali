.class final Landroidx/compose/ui/layout/y3;
.super Ljava/lang/Object;
.source "WindowInsetsRulers.kt"

# interfaces
.implements Landroidx/compose/ui/layout/x3;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u000cR\u001a\u0010\u0014\u001a\u00020\u00108\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0011\u001a\u0004\u0008\r\u0010\u0013\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/ui/layout/y3;",
        "Landroidx/compose/ui/layout/x3;",
        "",
        "name",
        "<init>",
        "(Ljava/lang/String;)V",
        "Landroidx/compose/ui/layout/t2$a;",
        "scope",
        "Landroidx/compose/ui/layout/v3;",
        "c",
        "(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/v3;",
        "toString",
        "()Ljava/lang/String;",
        "b",
        "Ljava/lang/String;",
        "d",
        "Landroidx/compose/ui/layout/x2;",
        "Landroidx/compose/ui/layout/x2;",
        "a",
        "()Landroidx/compose/ui/layout/x2;",
        "current",
        "maximum",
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


# instance fields
.field private final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/ui/layout/x2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/layout/x2;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/layout/y3;->b:Ljava/lang/String;

    .line 6
    new-instance v0, Landroidx/compose/ui/layout/y2;

    .line 8
    invoke-direct {v0, p1}, Landroidx/compose/ui/layout/y2;-><init>(Ljava/lang/String;)V

    .line 11
    iput-object v0, p0, Landroidx/compose/ui/layout/y3;->c:Landroidx/compose/ui/layout/x2;

    .line 13
    const-string v0, " maximum"

    .line 15
    invoke-static {p1, v0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    new-instance v0, Landroidx/compose/ui/layout/y2;

    .line 21
    invoke-direct {v0, p1}, Landroidx/compose/ui/layout/y2;-><init>(Ljava/lang/String;)V

    .line 24
    iput-object v0, p0, Landroidx/compose/ui/layout/y3;->d:Landroidx/compose/ui/layout/x2;

    .line 26
    return-void
.end method


# virtual methods
.method public a()Landroidx/compose/ui/layout/x2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y3;->c:Landroidx/compose/ui/layout/x2;

    .line 3
    return-object v0
.end method

.method public b()Landroidx/compose/ui/layout/x2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y3;->d:Landroidx/compose/ui/layout/x2;

    .line 3
    return-object v0
.end method

.method public c(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/v3;
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/t2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p0}, Landroidx/compose/ui/layout/a4;->c(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/x3;)Landroidx/compose/ui/layout/v3;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final d()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y3;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/y3;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method
