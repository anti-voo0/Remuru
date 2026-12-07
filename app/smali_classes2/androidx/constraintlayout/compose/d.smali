.class public abstract Landroidx/constraintlayout/compose/d;
.super Ljava/lang/Object;
.source "ConstraintScopeCommon.kt"

# interfaces
.implements Landroidx/constraintlayout/compose/z0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008 \u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J(\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\n\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ(\u0010\u0011\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\n\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0015\u0082\u0002\u0007\n\u0005\u0008\u00a1\u001e0\u0001\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/d;",
        "Landroidx/constraintlayout/compose/z0;",
        "Landroidx/constraintlayout/core/parser/h;",
        "containerObject",
        "",
        "index",
        "<init>",
        "(Landroidx/constraintlayout/core/parser/h;I)V",
        "Landroidx/constraintlayout/compose/t$b;",
        "anchor",
        "Landroidx/compose/ui/unit/i;",
        "margin",
        "goneMargin",
        "",
        "b",
        "(Landroidx/constraintlayout/compose/t$b;FF)V",
        "Landroidx/constraintlayout/compose/t$a;",
        "a",
        "(Landroidx/constraintlayout/compose/t$a;FF)V",
        "Landroidx/constraintlayout/core/parser/h;",
        "",
        "Ljava/lang/String;",
        "anchorName",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private final a:Landroidx/constraintlayout/core/parser/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/lang/String;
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

.method public constructor <init>(Landroidx/constraintlayout/core/parser/h;I)V
    .locals 0
    .param p1    # Landroidx/constraintlayout/core/parser/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/compose/d;->a:Landroidx/constraintlayout/core/parser/h;

    .line 6
    sget-object p1, Landroidx/constraintlayout/compose/a;->a:Landroidx/constraintlayout/compose/a;

    .line 8
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/compose/a;->a(I)Ljava/lang/String;

    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Landroidx/constraintlayout/compose/d;->b:Ljava/lang/String;

    .line 14
    return-void
.end method


# virtual methods
.method public final a(Landroidx/constraintlayout/compose/t$a;FF)V
    .locals 2
    .param p1    # Landroidx/constraintlayout/compose/t$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/parser/a;

    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [C

    .line 6
    invoke-direct {v0, v1}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 9
    invoke-virtual {p1}, Landroidx/constraintlayout/compose/t$a;->e()Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Landroidx/constraintlayout/core/parser/j;->S(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/j;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/parser/c;->Q(Landroidx/constraintlayout/core/parser/e;)V

    .line 24
    const-string p1, "baseline"

    .line 26
    invoke-static {p1}, Landroidx/constraintlayout/core/parser/j;->S(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/j;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/parser/c;->Q(Landroidx/constraintlayout/core/parser/e;)V

    .line 33
    new-instance p1, Landroidx/constraintlayout/core/parser/g;

    .line 35
    invoke-direct {p1, p2}, Landroidx/constraintlayout/core/parser/g;-><init>(F)V

    .line 38
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/parser/c;->Q(Landroidx/constraintlayout/core/parser/e;)V

    .line 41
    new-instance p1, Landroidx/constraintlayout/core/parser/g;

    .line 43
    invoke-direct {p1, p3}, Landroidx/constraintlayout/core/parser/g;-><init>(F)V

    .line 46
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/parser/c;->Q(Landroidx/constraintlayout/core/parser/e;)V

    .line 49
    iget-object p1, p0, Landroidx/constraintlayout/compose/d;->a:Landroidx/constraintlayout/core/parser/h;

    .line 51
    iget-object p2, p0, Landroidx/constraintlayout/compose/d;->b:Ljava/lang/String;

    .line 53
    invoke-virtual {p1, p2, v0}, Landroidx/constraintlayout/core/parser/c;->x0(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 56
    return-void
.end method

.method public final b(Landroidx/constraintlayout/compose/t$b;FF)V
    .locals 3
    .param p1    # Landroidx/constraintlayout/compose/t$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/compose/a;->a:Landroidx/constraintlayout/compose/a;

    .line 3
    invoke-virtual {p1}, Landroidx/constraintlayout/compose/t$b;->g()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/compose/a;->a(I)Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Landroidx/constraintlayout/core/parser/a;

    .line 13
    const/4 v2, 0x0

    .line 14
    new-array v2, v2, [C

    .line 16
    invoke-direct {v1, v2}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 19
    invoke-virtual {p1}, Landroidx/constraintlayout/compose/t$b;->f()Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1}, Landroidx/constraintlayout/core/parser/j;->S(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/j;

    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v1, p1}, Landroidx/constraintlayout/core/parser/c;->Q(Landroidx/constraintlayout/core/parser/e;)V

    .line 34
    invoke-static {v0}, Landroidx/constraintlayout/core/parser/j;->S(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/j;

    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {v1, p1}, Landroidx/constraintlayout/core/parser/c;->Q(Landroidx/constraintlayout/core/parser/e;)V

    .line 41
    new-instance p1, Landroidx/constraintlayout/core/parser/g;

    .line 43
    invoke-direct {p1, p2}, Landroidx/constraintlayout/core/parser/g;-><init>(F)V

    .line 46
    invoke-virtual {v1, p1}, Landroidx/constraintlayout/core/parser/c;->Q(Landroidx/constraintlayout/core/parser/e;)V

    .line 49
    new-instance p1, Landroidx/constraintlayout/core/parser/g;

    .line 51
    invoke-direct {p1, p3}, Landroidx/constraintlayout/core/parser/g;-><init>(F)V

    .line 54
    invoke-virtual {v1, p1}, Landroidx/constraintlayout/core/parser/c;->Q(Landroidx/constraintlayout/core/parser/e;)V

    .line 57
    iget-object p1, p0, Landroidx/constraintlayout/compose/d;->a:Landroidx/constraintlayout/core/parser/h;

    .line 59
    iget-object p2, p0, Landroidx/constraintlayout/compose/d;->b:Ljava/lang/String;

    .line 61
    invoke-virtual {p1, p2, v1}, Landroidx/constraintlayout/core/parser/c;->x0(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 64
    return-void
.end method
