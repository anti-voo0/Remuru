.class public final Landroidx/compose/runtime/h1;
.super Landroidx/compose/runtime/g6;
.source "CompositionLocal.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x2
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/compose/runtime/g6<",
        "TT;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0002B \u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003\u00a2\u0006\u0002\u0008\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001d\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\t\u001a\u00028\u0000H\u0010\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR \u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00028\u00000\r8\u0010X\u0090\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/compose/runtime/h1;",
        "T",
        "Landroidx/compose/runtime/g6;",
        "Lkotlin/Function1;",
        "Landroidx/compose/runtime/s0;",
        "Lkotlin/ExtensionFunctionType;",
        "defaultComputation",
        "<init>",
        "(Lkotlin/jvm/functions/Function1;)V",
        "value",
        "Landroidx/compose/runtime/h6;",
        "e",
        "(Ljava/lang/Object;)Landroidx/compose/runtime/h6;",
        "Landroidx/compose/runtime/i1;",
        "d",
        "Landroidx/compose/runtime/i1;",
        "l",
        "()Landroidx/compose/runtime/i1;",
        "defaultValueHolder",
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
.field public static final e:I


# instance fields
.field private final d:Landroidx/compose/runtime/i1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/i1<",
            "TT;>;"
        }
    .end annotation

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

.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/s0;",
            "+TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/g1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {p0, v0, v1}, Landroidx/compose/runtime/r0;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 10
    new-instance v0, Landroidx/compose/runtime/i1;

    .line 12
    invoke-direct {v0, p1}, Landroidx/compose/runtime/i1;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 15
    iput-object v0, p0, Landroidx/compose/runtime/h1;->d:Landroidx/compose/runtime/i1;

    .line 17
    return-void
.end method

.method public static synthetic j()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/h1;->k()Ljava/lang/Object;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method private static final k()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    const-string v0, "Unexpected call to default provider"

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/o0;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 6
    move-result-object v0

    .line 7
    throw v0
.end method


# virtual methods
.method public c()Landroidx/compose/runtime/r9;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/h1;->d:Landroidx/compose/runtime/i1;

    .line 3
    return-object v0
.end method

.method public e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Landroidx/compose/runtime/h6<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/h6;

    .line 3
    if-nez p1, :cond_0

    .line 5
    const/4 v1, 0x1

    .line 6
    :goto_0
    move v3, v1

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    goto :goto_0

    .line 10
    :goto_1
    const/4 v6, 0x0

    .line 11
    const/4 v7, 0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    move-object v1, p0

    .line 15
    move-object v2, p1

    .line 16
    invoke-direct/range {v0 .. v7}, Landroidx/compose/runtime/h6;-><init>(Landroidx/compose/runtime/r0;Ljava/lang/Object;ZLandroidx/compose/runtime/r8;Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function1;Z)V

    .line 19
    return-object v0
.end method

.method public l()Landroidx/compose/runtime/i1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/i1<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/h1;->d:Landroidx/compose/runtime/i1;

    .line 3
    return-object v0
.end method
