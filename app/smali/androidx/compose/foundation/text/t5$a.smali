.class final Landroidx/compose/foundation/text/t5$a;
.super Ljava/lang/Object;
.source "LinkStateInteractionSourceObserver.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/t5;->e(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/j;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLinkStateInteractionSourceObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkStateInteractionSourceObserver.kt\nandroidx/compose/foundation/text/LinkStateInteractionSourceObserver$collectInteractionsForLinks$2\n+ 2 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,70:1\n287#2,6:71\n*S KotlinDebug\n*F\n+ 1 LinkStateInteractionSourceObserver.kt\nandroidx/compose/foundation/text/LinkStateInteractionSourceObserver$collectInteractionsForLinks$2\n*L\n50#1:71,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLinkStateInteractionSourceObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkStateInteractionSourceObserver.kt\nandroidx/compose/foundation/text/LinkStateInteractionSourceObserver$collectInteractionsForLinks$2\n+ 2 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,70:1\n287#2,6:71\n*S KotlinDebug\n*F\n+ 1 LinkStateInteractionSourceObserver.kt\nandroidx/compose/foundation/text/LinkStateInteractionSourceObserver$collectInteractionsForLinks$2\n*L\n50#1:71,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/n2<",
            "Landroidx/compose/foundation/interaction/g;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/foundation/text/t5;


# direct methods
.method constructor <init>(Landroidx/collection/n2;Landroidx/compose/foundation/text/t5;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/n2<",
            "Landroidx/compose/foundation/interaction/g;",
            ">;",
            "Landroidx/compose/foundation/text/t5;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/t5$a;->a:Landroidx/collection/n2;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/t5$a;->b:Landroidx/compose/foundation/text/t5;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of p2, p1, Landroidx/compose/foundation/interaction/e$a;

    .line 3
    if-nez p2, :cond_4

    .line 5
    instance-of p2, p1, Landroidx/compose/foundation/interaction/c$a;

    .line 7
    if-nez p2, :cond_4

    .line 9
    instance-of p2, p1, Landroidx/compose/foundation/interaction/l$b;

    .line 11
    if-eqz p2, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    instance-of p2, p1, Landroidx/compose/foundation/interaction/e$b;

    .line 16
    if-eqz p2, :cond_1

    .line 18
    iget-object p2, p0, Landroidx/compose/foundation/text/t5$a;->a:Landroidx/collection/n2;

    .line 20
    check-cast p1, Landroidx/compose/foundation/interaction/e$b;

    .line 22
    invoke-virtual {p1}, Landroidx/compose/foundation/interaction/e$b;->a()Landroidx/compose/foundation/interaction/e$a;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p2, p1}, Landroidx/collection/n2;->C0(Ljava/lang/Object;)Z

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    instance-of p2, p1, Landroidx/compose/foundation/interaction/c$b;

    .line 32
    if-eqz p2, :cond_2

    .line 34
    iget-object p2, p0, Landroidx/compose/foundation/text/t5$a;->a:Landroidx/collection/n2;

    .line 36
    check-cast p1, Landroidx/compose/foundation/interaction/c$b;

    .line 38
    invoke-virtual {p1}, Landroidx/compose/foundation/interaction/c$b;->a()Landroidx/compose/foundation/interaction/c$a;

    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p2, p1}, Landroidx/collection/n2;->C0(Ljava/lang/Object;)Z

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    instance-of p2, p1, Landroidx/compose/foundation/interaction/l$c;

    .line 48
    if-eqz p2, :cond_3

    .line 50
    iget-object p2, p0, Landroidx/compose/foundation/text/t5$a;->a:Landroidx/collection/n2;

    .line 52
    check-cast p1, Landroidx/compose/foundation/interaction/l$c;

    .line 54
    invoke-virtual {p1}, Landroidx/compose/foundation/interaction/l$c;->a()Landroidx/compose/foundation/interaction/l$b;

    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p2, p1}, Landroidx/collection/n2;->C0(Ljava/lang/Object;)Z

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    instance-of p2, p1, Landroidx/compose/foundation/interaction/l$a;

    .line 64
    if-eqz p2, :cond_5

    .line 66
    iget-object p2, p0, Landroidx/compose/foundation/text/t5$a;->a:Landroidx/collection/n2;

    .line 68
    check-cast p1, Landroidx/compose/foundation/interaction/l$a;

    .line 70
    invoke-virtual {p1}, Landroidx/compose/foundation/interaction/l$a;->a()Landroidx/compose/foundation/interaction/l$b;

    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p2, p1}, Landroidx/collection/n2;->C0(Ljava/lang/Object;)Z

    .line 77
    goto :goto_1

    .line 78
    :cond_4
    :goto_0
    iget-object p2, p0, Landroidx/compose/foundation/text/t5$a;->a:Landroidx/collection/n2;

    .line 80
    invoke-virtual {p2, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 83
    :cond_5
    :goto_1
    iget-object p1, p0, Landroidx/compose/foundation/text/t5$a;->a:Landroidx/collection/n2;

    .line 85
    iget-object p2, p0, Landroidx/compose/foundation/text/t5$a;->b:Landroidx/compose/foundation/text/t5;

    .line 87
    iget-object v0, p1, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 89
    iget p1, p1, Landroidx/collection/z2;->b:I

    .line 91
    const/4 v1, 0x0

    .line 92
    move v2, v1

    .line 93
    :goto_2
    if-ge v1, p1, :cond_9

    .line 95
    aget-object v3, v0, v1

    .line 97
    check-cast v3, Landroidx/compose/foundation/interaction/g;

    .line 99
    instance-of v4, v3, Landroidx/compose/foundation/interaction/e$a;

    .line 101
    if-eqz v4, :cond_6

    .line 103
    invoke-static {p2}, Landroidx/compose/foundation/text/t5;->b(Landroidx/compose/foundation/text/t5;)I

    .line 106
    move-result v3

    .line 107
    :goto_3
    or-int/2addr v2, v3

    .line 108
    goto :goto_4

    .line 109
    :cond_6
    instance-of v4, v3, Landroidx/compose/foundation/interaction/c$a;

    .line 111
    if-eqz v4, :cond_7

    .line 113
    invoke-static {p2}, Landroidx/compose/foundation/text/t5;->a(Landroidx/compose/foundation/text/t5;)I

    .line 116
    move-result v3

    .line 117
    goto :goto_3

    .line 118
    :cond_7
    instance-of v3, v3, Landroidx/compose/foundation/interaction/l$b;

    .line 120
    if-eqz v3, :cond_8

    .line 122
    invoke-static {p2}, Landroidx/compose/foundation/text/t5;->d(Landroidx/compose/foundation/text/t5;)I

    .line 125
    move-result v3

    .line 126
    goto :goto_3

    .line 127
    :cond_8
    :goto_4
    add-int/lit8 v1, v1, 0x1

    .line 129
    goto :goto_2

    .line 130
    :cond_9
    iget-object p1, p0, Landroidx/compose/foundation/text/t5$a;->b:Landroidx/compose/foundation/text/t5;

    .line 132
    invoke-static {p1}, Landroidx/compose/foundation/text/t5;->c(Landroidx/compose/foundation/text/t5;)Landroidx/compose/runtime/c5;

    .line 135
    move-result-object p1

    .line 136
    invoke-interface {p1, v2}, Landroidx/compose/runtime/c5;->o(I)V

    .line 139
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/interaction/g;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/t5$a;->a(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
