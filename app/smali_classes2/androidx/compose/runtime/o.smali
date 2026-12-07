.class public abstract Landroidx/compose/runtime/o;
.super Le0/a;
.source "Composition.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008!\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J5\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\t\u001a\u0006\u0012\u0002\u0008\u00030\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000cH&\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/compose/runtime/o;",
        "Le0/a;",
        "<init>",
        "()V",
        "",
        "c",
        "Landroidx/compose/runtime/u7;",
        "slotStorage",
        "Landroidx/compose/runtime/h;",
        "applier",
        "Le0/e;",
        "rememberManager",
        "Landroidx/compose/runtime/tooling/n;",
        "errorContext",
        "d",
        "(Landroidx/compose/runtime/u7;Landroidx/compose/runtime/h;Le0/e;Landroidx/compose/runtime/tooling/n;)V",
        "",
        "e",
        "()Z",
        "f",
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
.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Le0/a;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public abstract c()V
.end method

.method public abstract d(Landroidx/compose/runtime/u7;Landroidx/compose/runtime/h;Le0/e;Landroidx/compose/runtime/tooling/n;)V
    .param p1    # Landroidx/compose/runtime/u7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Le0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/tooling/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/u7;",
            "Landroidx/compose/runtime/h<",
            "*>;",
            "Le0/e;",
            "Landroidx/compose/runtime/tooling/n;",
            ")V"
        }
    .end annotation
.end method

.method public abstract e()Z
.end method

.method public final f()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/o;->e()Z

    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 7
    return v0
.end method
