.class public final Landroidx/constraintlayout/compose/h1;
.super Landroidx/constraintlayout/compose/g;
.source "TransitionScope.kt"


# annotations
.annotation runtime Landroidx/compose/foundation/layout/f7;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation build Landroidx/constraintlayout/compose/s0;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u001d\u0008\u0000\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J0\u0010\u000e\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u0008\u001a\u00020\u00072\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u00a2\u0006\u0002\u0008\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/h1;",
        "Landroidx/constraintlayout/compose/g;",
        "",
        "Landroidx/constraintlayout/compose/q;",
        "targets",
        "<init>",
        "([Landroidx/constraintlayout/compose/q;)V",
        "",
        "frame",
        "Lkotlin/Function1;",
        "Landroidx/constraintlayout/compose/g1;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "keyFrameContent",
        "g",
        "(ILkotlin/jvm/functions/Function1;)V",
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
.field public static final g:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public varargs constructor <init>([Landroidx/constraintlayout/compose/q;)V
    .locals 1
    .param p1    # [Landroidx/constraintlayout/compose/q;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 5
    move-result-object p1

    .line 6
    check-cast p1, [Landroidx/constraintlayout/compose/q;

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/compose/g;-><init>([Landroidx/constraintlayout/compose/q;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    return-void
.end method


# virtual methods
.method public final g(ILkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0x64L
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/constraintlayout/compose/g1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/g1;

    .line 3
    invoke-direct {v0}, Landroidx/constraintlayout/compose/g1;-><init>()V

    .line 6
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/g;->d()Landroidx/constraintlayout/core/parser/a;

    .line 12
    move-result-object p2

    .line 13
    new-instance v1, Landroidx/constraintlayout/core/parser/g;

    .line 15
    int-to-float p1, p1

    .line 16
    invoke-direct {v1, p1}, Landroidx/constraintlayout/core/parser/g;-><init>(F)V

    .line 19
    invoke-virtual {p2, v1}, Landroidx/constraintlayout/core/parser/c;->Q(Landroidx/constraintlayout/core/parser/e;)V

    .line 22
    invoke-virtual {p0}, Landroidx/constraintlayout/compose/g;->e()Landroidx/constraintlayout/core/parser/h;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/compose/e;->f(Landroidx/constraintlayout/core/parser/c;)V

    .line 29
    return-void
.end method
