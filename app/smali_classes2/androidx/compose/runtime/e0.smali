.class final Landroidx/compose/runtime/e0;
.super Ljava/lang/RuntimeException;
.source "PausableComposition.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0003\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000f\u0008\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002BA\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0014R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001f"
    }
    d2 = {
        "Landroidx/compose/runtime/e0;",
        "Ljava/lang/RuntimeException;",
        "Lkotlin/RuntimeException;",
        "Landroidx/collection/z2;",
        "",
        "instances",
        "reused",
        "Landroidx/collection/m0;",
        "operations",
        "",
        "lastOperation",
        "",
        "cause",
        "<init>",
        "(Landroidx/collection/z2;Landroidx/collection/z2;Landroidx/collection/m0;ILjava/lang/Throwable;)V",
        "Lkotlin/sequences/Sequence;",
        "",
        "f",
        "()Lkotlin/sequences/Sequence;",
        "a",
        "Landroidx/collection/z2;",
        "b",
        "c",
        "Landroidx/collection/m0;",
        "d",
        "I",
        "getMessage",
        "()Ljava/lang/String;",
        "e",
        "()V",
        "message",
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


# instance fields
.field private final a:Landroidx/collection/z2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/z2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/collection/z2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/z2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/collection/m0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:I


# direct methods
.method public constructor <init>(Landroidx/collection/z2;Landroidx/collection/z2;Landroidx/collection/m0;ILjava/lang/Throwable;)V
    .locals 0
    .param p1    # Landroidx/collection/z2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/collection/z2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/collection/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Ljava/lang/Throwable;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/z2<",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/collection/z2<",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/collection/m0;",
            "I",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/e0;->a:Landroidx/collection/z2;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/e0;->b:Landroidx/collection/z2;

    .line 8
    iput-object p3, p0, Landroidx/compose/runtime/e0;->c:Landroidx/collection/m0;

    .line 10
    iput p4, p0, Landroidx/compose/runtime/e0;->d:I

    .line 12
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/runtime/e0;)Landroidx/collection/z2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/e0;->a:Landroidx/collection/z2;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/runtime/e0;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/runtime/e0;->d:I

    .line 3
    return p0
.end method

.method public static final synthetic c(Landroidx/compose/runtime/e0;)Landroidx/collection/m0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/e0;->c:Landroidx/collection/m0;

    .line 3
    return-object p0
.end method

.method public static final synthetic d(Landroidx/compose/runtime/e0;)Landroidx/collection/z2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/e0;->b:Landroidx/collection/z2;

    .line 3
    return-object p0
.end method

.method public static synthetic e()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final f()Lkotlin/sequences/Sequence;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/sequences/Sequence<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/e0$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/compose/runtime/e0$a;-><init>(Landroidx/compose/runtime/e0;Lkotlin/coroutines/Continuation;)V

    .line 7
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->b(Lkotlin/jvm/functions/Function2;)Lkotlin/sequences/Sequence;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method


# virtual methods
.method public getMessage()Ljava/lang/String;
    .locals 11
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "\n            |Failed to execute op number "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/compose/runtime/e0;->d:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ":\n            |"

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-direct {p0}, Landroidx/compose/runtime/e0;->f()Lkotlin/sequences/Sequence;

    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lkotlin/sequences/SequencesKt;->I3(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 25
    move-result-object v1

    .line 26
    const/16 v2, 0x32

    .line 28
    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->P5(Ljava/util/List;I)Ljava/util/List;

    .line 31
    move-result-object v1

    .line 32
    move-object v2, v1

    .line 33
    check-cast v2, Ljava/lang/Iterable;

    .line 35
    const/16 v9, 0x3e

    .line 37
    const/4 v10, 0x0

    .line 38
    const-string v3, "\n"

    .line 40
    const/4 v4, 0x0

    .line 41
    const/4 v5, 0x0

    .line 42
    const/4 v6, 0x0

    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v8, 0x0

    .line 45
    invoke-static/range {v2 .. v10}, Lkotlin/collections/CollectionsKt;->r3(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 48
    move-result-object v1

    .line 49
    const-string v2, "\n            "

    .line 51
    invoke-static {v0, v1, v2}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    move-result-object v0

    .line 55
    const/4 v1, 0x0

    .line 56
    const/4 v2, 0x1

    .line 57
    invoke-static {v0, v1, v2, v1}, Lkotlin/text/StringsKt;->x(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 60
    move-result-object v0

    .line 61
    return-object v0
.end method
