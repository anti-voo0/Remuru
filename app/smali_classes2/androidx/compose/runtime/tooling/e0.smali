.class public final Landroidx/compose/runtime/tooling/e0;
.super Landroidx/compose/runtime/tooling/b;
.source "ComposeStackTraceBuilder.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/runtime/tooling/e0;",
        "Landroidx/compose/runtime/tooling/b;",
        "Landroidx/compose/runtime/composer/gapbuffer/l;",
        "reader",
        "<init>",
        "(Landroidx/compose/runtime/composer/gapbuffer/l;)V",
        "Landroidx/compose/runtime/g;",
        "anchor",
        "Le0/d;",
        "g",
        "(Landroidx/compose/runtime/g;)Le0/d;",
        "",
        "d",
        "(Landroidx/compose/runtime/g;)I",
        "c",
        "Landroidx/compose/runtime/composer/gapbuffer/l;",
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
.field private final c:Landroidx/compose/runtime/composer/gapbuffer/l;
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

.method public constructor <init>(Landroidx/compose/runtime/composer/gapbuffer/l;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/tooling/b;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/tooling/e0;->c:Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 6
    return-void
.end method


# virtual methods
.method public d(Landroidx/compose/runtime/g;)I
    .locals 2
    .param p1    # Landroidx/compose/runtime/g;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/tooling/e0;->c:Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->E()Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {p1}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v1, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->a0(Landroidx/compose/runtime/composer/gapbuffer/e;)I

    .line 14
    move-result p1

    .line 15
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/l;->J(I)I

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public g(Landroidx/compose/runtime/g;)Le0/d;
    .locals 2
    .param p1    # Landroidx/compose/runtime/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/tooling/e0;->c:Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/gapbuffer/l;->E()Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/runtime/tooling/e0;->c:Landroidx/compose/runtime/composer/gapbuffer/l;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/l;->E()Landroidx/compose/runtime/composer/gapbuffer/n;

    .line 12
    move-result-object v1

    .line 13
    invoke-static {p1}, Landroidx/compose/runtime/composer/gapbuffer/f;->a(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v1, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->a0(Landroidx/compose/runtime/composer/gapbuffer/e;)I

    .line 20
    move-result p1

    .line 21
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/n;->S0(I)Landroidx/compose/runtime/composer/gapbuffer/g;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method
