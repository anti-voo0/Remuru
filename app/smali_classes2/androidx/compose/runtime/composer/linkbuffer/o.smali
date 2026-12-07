.class public final Landroidx/compose/runtime/composer/linkbuffer/o;
.super Landroidx/compose/runtime/tooling/b;
.source "SlotTableReader.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/o;",
        "Landroidx/compose/runtime/tooling/b;",
        "Landroidx/compose/runtime/composer/linkbuffer/e0;",
        "reader",
        "<init>",
        "(Landroidx/compose/runtime/composer/linkbuffer/e0;)V",
        "Landroidx/compose/runtime/g;",
        "anchor",
        "Le0/d;",
        "g",
        "(Landroidx/compose/runtime/g;)Le0/d;",
        "",
        "d",
        "(Landroidx/compose/runtime/g;)I",
        "c",
        "Landroidx/compose/runtime/composer/linkbuffer/e0;",
        "runtime"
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
.field public static final d:I = 0x8


# instance fields
.field private final c:Landroidx/compose/runtime/composer/linkbuffer/e0;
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

.method public constructor <init>(Landroidx/compose/runtime/composer/linkbuffer/e0;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/e0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/tooling/b;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/o;->c:Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 6
    return-void
.end method


# virtual methods
.method public d(Landroidx/compose/runtime/g;)I
    .locals 1
    .param p1    # Landroidx/compose/runtime/g;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/o;->c:Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 3
    invoke-static {p1}, Landroidx/compose/runtime/composer/linkbuffer/l;->c(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 10
    move-result p1

    .line 11
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/e0;->N(I)I

    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public g(Landroidx/compose/runtime/g;)Le0/d;
    .locals 1
    .param p1    # Landroidx/compose/runtime/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/o;->c:Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/e0;->L()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {p1}, Landroidx/compose/runtime/composer/linkbuffer/l;->c(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 18
    move-result p1

    .line 19
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/t;->R(I)Landroidx/compose/runtime/composer/linkbuffer/m;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
