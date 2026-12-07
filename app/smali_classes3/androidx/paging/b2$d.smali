.class public final Landroidx/paging/b2$d;
.super Landroidx/paging/b2;
.source "PageEvent.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/paging/b2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/paging/b2<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPageEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageEvent.kt\nandroidx/paging/PageEvent$StaticList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 LogUtil.kt\nandroidx/paging/internal/LogUtilKt\n*L\n1#1,297:1\n1563#2:298\n1634#2,3:299\n1374#2:302\n1460#2,5:303\n774#2:308\n865#2,2:309\n27#3,5:311\n*S KotlinDebug\n*F\n+ 1 PageEvent.kt\nandroidx/paging/PageEvent$StaticList\n*L\n50#1:298\n50#1:299,3\n62#1:302\n62#1:303,5\n72#1:308\n72#1:309,2\n81#1:311,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u001b\u0008\u0086\u0008\u0018\u0000*\u0008\u0008\u0001\u0010\u0002*\u00020\u00012\u0008\u0012\u0004\u0012\u00028\u00010\u0003BA\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0004\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJD\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u0003\"\u0008\u0008\u0002\u0010\u000e*\u00020\u00012\"\u0010\u0011\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0096@\u00a2\u0006\u0004\u0008\u0012\u0010\u0013JJ\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u0003\"\u0008\u0008\u0002\u0010\u000e*\u00020\u00012(\u0010\u0011\u001a$\u0008\u0001\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00020\u00140\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0096@\u00a2\u0006\u0004\u0008\u0015\u0010\u0013J:\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00032\"\u0010\u0017\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00160\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0096@\u00a2\u0006\u0004\u0008\u0018\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u0010\u0010!\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008!\u0010\"J\u0010\u0010#\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008#\u0010\"JR\u0010$\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00042\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00062\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\tH\u00c6\u0001\u00a2\u0006\u0004\u0008$\u0010%J\u0010\u0010&\u001a\u00020\tH\u00d6\u0001\u00a2\u0006\u0004\u0008&\u0010\"J\u001a\u0010(\u001a\u00020\u00162\u0008\u0010\'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008(\u0010)R\u001d\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010*\u001a\u0004\u0008+\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008,\u0010-\u001a\u0004\u0008.\u0010\u001fR\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010-\u001a\u0004\u0008/\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u00080\u00101\u001a\u0004\u00082\u0010\"R\u0017\u0010\u000b\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u00101\u001a\u0004\u00083\u0010\"\u00a8\u00064"
    }
    d2 = {
        "Landroidx/paging/b2$d;",
        "",
        "T",
        "Landroidx/paging/b2;",
        "",
        "data",
        "Landroidx/paging/q1;",
        "sourceLoadStates",
        "mediatorLoadStates",
        "",
        "placeholdersBefore",
        "placeholdersAfter",
        "<init>",
        "(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;II)V",
        "R",
        "Lkotlin/Function2;",
        "Lkotlin/coroutines/Continuation;",
        "transform",
        "e",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "c",
        "",
        "predicate",
        "a",
        "",
        "toString",
        "()Ljava/lang/String;",
        "g",
        "()Ljava/util/List;",
        "h",
        "()Landroidx/paging/q1;",
        "i",
        "j",
        "()I",
        "k",
        "l",
        "(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;II)Landroidx/paging/b2$d;",
        "hashCode",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Ljava/util/List;",
        "n",
        "b",
        "Landroidx/paging/q1;",
        "r",
        "o",
        "d",
        "I",
        "q",
        "p",
        "paging-common"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPageEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageEvent.kt\nandroidx/paging/PageEvent$StaticList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 LogUtil.kt\nandroidx/paging/internal/LogUtilKt\n*L\n1#1,297:1\n1563#2:298\n1634#2,3:299\n1374#2:302\n1460#2,5:303\n774#2:308\n865#2,2:309\n27#3,5:311\n*S KotlinDebug\n*F\n+ 1 PageEvent.kt\nandroidx/paging/PageEvent$StaticList\n*L\n50#1:298\n50#1:299,3\n62#1:302\n62#1:303,5\n72#1:308\n72#1:309,2\n81#1:311,5\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/paging/q1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Landroidx/paging/q1;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:I

.field private final e:I


# direct methods
.method public constructor <init>(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;II)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/q1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/paging/q1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+TT;>;",
            "Landroidx/paging/q1;",
            "Landroidx/paging/q1;",
            "II)V"
        }
    .end annotation

    .prologue
    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Landroidx/paging/b2;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 2
    iput-object p1, p0, Landroidx/paging/b2$d;->a:Ljava/util/List;

    .line 3
    iput-object p2, p0, Landroidx/paging/b2$d;->b:Landroidx/paging/q1;

    .line 4
    iput-object p3, p0, Landroidx/paging/b2$d;->c:Landroidx/paging/q1;

    .line 5
    iput p4, p0, Landroidx/paging/b2$d;->d:I

    .line 6
    iput p5, p0, Landroidx/paging/b2$d;->e:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p7, p6, 0x2

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_1

    move-object p3, v0

    :cond_1
    and-int/lit8 p7, p6, 0x8

    const/4 v0, 0x0

    if-eqz p7, :cond_2

    move p4, v0

    :cond_2
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_3

    move p6, v0

    :goto_0
    move p5, p4

    move-object p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_3
    move p6, p5

    goto :goto_0

    .line 7
    :goto_1
    invoke-direct/range {p1 .. p6}, Landroidx/paging/b2$d;-><init>(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;II)V

    return-void
.end method

.method public static synthetic m(Landroidx/paging/b2$d;Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;IIILjava/lang/Object;)Landroidx/paging/b2$d;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 3
    if-eqz p7, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/paging/b2$d;->a:Ljava/util/List;

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 9
    if-eqz p7, :cond_1

    .line 11
    iget-object p2, p0, Landroidx/paging/b2$d;->b:Landroidx/paging/q1;

    .line 13
    :cond_1
    and-int/lit8 p7, p6, 0x4

    .line 15
    if-eqz p7, :cond_2

    .line 17
    iget-object p3, p0, Landroidx/paging/b2$d;->c:Landroidx/paging/q1;

    .line 19
    :cond_2
    and-int/lit8 p7, p6, 0x8

    .line 21
    if-eqz p7, :cond_3

    .line 23
    iget p4, p0, Landroidx/paging/b2$d;->d:I

    .line 25
    :cond_3
    and-int/lit8 p6, p6, 0x10

    .line 27
    if-eqz p6, :cond_4

    .line 29
    iget p5, p0, Landroidx/paging/b2$d;->e:I

    .line 31
    :cond_4
    move p6, p4

    .line 32
    move p7, p5

    .line 33
    move-object p4, p2

    .line 34
    move-object p5, p3

    .line 35
    move-object p2, p0

    .line 36
    move-object p3, p1

    .line 37
    invoke-virtual/range {p2 .. p7}, Landroidx/paging/b2$d;->l(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;II)Landroidx/paging/b2$d;

    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method


# virtual methods
.method public a(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-TT;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/b2<",
            "TT;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/paging/b2$d$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/paging/b2$d$a;

    .line 8
    iget v1, v0, Landroidx/paging/b2$d$a;->g:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/b2$d$a;->g:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/b2$d$a;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/paging/b2$d$a;-><init>(Landroidx/paging/b2$d;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/paging/b2$d$a;->e:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/paging/b2$d$a;->g:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object p1, v0, Landroidx/paging/b2$d$a;->d:Ljava/lang/Object;

    .line 38
    iget-object v2, v0, Landroidx/paging/b2$d$a;->c:Ljava/lang/Object;

    .line 40
    check-cast v2, Ljava/util/Iterator;

    .line 42
    iget-object v4, v0, Landroidx/paging/b2$d$a;->b:Ljava/lang/Object;

    .line 44
    check-cast v4, Ljava/util/Collection;

    .line 46
    iget-object v5, v0, Landroidx/paging/b2$d$a;->a:Ljava/lang/Object;

    .line 48
    check-cast v5, Lkotlin/jvm/functions/Function2;

    .line 50
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 53
    goto :goto_2

    .line 54
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 56
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p1

    .line 62
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 65
    iget-object p2, p0, Landroidx/paging/b2$d;->a:Ljava/util/List;

    .line 67
    check-cast p2, Ljava/lang/Iterable;

    .line 69
    new-instance v2, Ljava/util/ArrayList;

    .line 71
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 74
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 77
    move-result-object p2

    .line 78
    move-object v4, v2

    .line 79
    move-object v2, p2

    .line 80
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    move-result p2

    .line 84
    if-eqz p2, :cond_5

    .line 86
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    move-result-object p2

    .line 90
    iput-object p1, v0, Landroidx/paging/b2$d$a;->a:Ljava/lang/Object;

    .line 92
    iput-object v4, v0, Landroidx/paging/b2$d$a;->b:Ljava/lang/Object;

    .line 94
    iput-object v2, v0, Landroidx/paging/b2$d$a;->c:Ljava/lang/Object;

    .line 96
    iput-object p2, v0, Landroidx/paging/b2$d$a;->d:Ljava/lang/Object;

    .line 98
    iput v3, v0, Landroidx/paging/b2$d$a;->g:I

    .line 100
    invoke-interface {p1, p2, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    move-result-object v5

    .line 104
    if-ne v5, v1, :cond_3

    .line 106
    return-object v1

    .line 107
    :cond_3
    move-object v12, v5

    .line 108
    move-object v5, p1

    .line 109
    move-object p1, p2

    .line 110
    move-object p2, v12

    .line 111
    :goto_2
    check-cast p2, Ljava/lang/Boolean;

    .line 113
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 116
    move-result p2

    .line 117
    if-eqz p2, :cond_4

    .line 119
    invoke-interface {v4, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 122
    :cond_4
    move-object p1, v5

    .line 123
    goto :goto_1

    .line 124
    :cond_5
    move-object v7, v4

    .line 125
    check-cast v7, Ljava/util/List;

    .line 127
    iget-object v8, p0, Landroidx/paging/b2$d;->b:Landroidx/paging/q1;

    .line 129
    iget-object v9, p0, Landroidx/paging/b2$d;->c:Landroidx/paging/q1;

    .line 131
    iget v10, p0, Landroidx/paging/b2$d;->d:I

    .line 133
    iget v11, p0, Landroidx/paging/b2$d;->e:I

    .line 135
    new-instance v6, Landroidx/paging/b2$d;

    .line 137
    invoke-direct/range {v6 .. v11}, Landroidx/paging/b2$d;-><init>(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;II)V

    .line 140
    return-object v6
.end method

.method public c(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function2<",
            "-TT;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Iterable<",
            "+TR;>;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/b2<",
            "TR;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/paging/b2$d$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/paging/b2$d$b;

    .line 8
    iget v1, v0, Landroidx/paging/b2$d$b;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/b2$d$b;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/b2$d$b;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/paging/b2$d$b;-><init>(Landroidx/paging/b2$d;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/paging/b2$d$b;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/paging/b2$d$b;->f:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object p1, v0, Landroidx/paging/b2$d$b;->c:Ljava/lang/Object;

    .line 38
    check-cast p1, Ljava/util/Iterator;

    .line 40
    iget-object v2, v0, Landroidx/paging/b2$d$b;->b:Ljava/lang/Object;

    .line 42
    check-cast v2, Ljava/util/Collection;

    .line 44
    iget-object v4, v0, Landroidx/paging/b2$d$b;->a:Ljava/lang/Object;

    .line 46
    check-cast v4, Lkotlin/jvm/functions/Function2;

    .line 48
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    goto :goto_2

    .line 52
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 54
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    throw p1

    .line 60
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 63
    iget-object p2, p0, Landroidx/paging/b2$d;->a:Ljava/util/List;

    .line 65
    check-cast p2, Ljava/lang/Iterable;

    .line 67
    new-instance v2, Ljava/util/ArrayList;

    .line 69
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 72
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 75
    move-result-object p2

    .line 76
    move-object v11, p2

    .line 77
    move-object p2, p1

    .line 78
    move-object p1, v11

    .line 79
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    move-result v4

    .line 83
    if-eqz v4, :cond_4

    .line 85
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    move-result-object v4

    .line 89
    iput-object p2, v0, Landroidx/paging/b2$d$b;->a:Ljava/lang/Object;

    .line 91
    iput-object v2, v0, Landroidx/paging/b2$d$b;->b:Ljava/lang/Object;

    .line 93
    iput-object p1, v0, Landroidx/paging/b2$d$b;->c:Ljava/lang/Object;

    .line 95
    iput v3, v0, Landroidx/paging/b2$d$b;->f:I

    .line 97
    invoke-interface {p2, v4, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    move-result-object v4

    .line 101
    if-ne v4, v1, :cond_3

    .line 103
    return-object v1

    .line 104
    :cond_3
    move-object v11, v4

    .line 105
    move-object v4, p2

    .line 106
    move-object p2, v11

    .line 107
    :goto_2
    check-cast p2, Ljava/lang/Iterable;

    .line 109
    invoke-static {v2, p2}, Lkotlin/collections/CollectionsKt;->s0(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 112
    move-object p2, v4

    .line 113
    goto :goto_1

    .line 114
    :cond_4
    move-object v6, v2

    .line 115
    check-cast v6, Ljava/util/List;

    .line 117
    iget-object v7, p0, Landroidx/paging/b2$d;->b:Landroidx/paging/q1;

    .line 119
    iget-object v8, p0, Landroidx/paging/b2$d;->c:Landroidx/paging/q1;

    .line 121
    iget v9, p0, Landroidx/paging/b2$d;->d:I

    .line 123
    iget v10, p0, Landroidx/paging/b2$d;->e:I

    .line 125
    new-instance v5, Landroidx/paging/b2$d;

    .line 127
    invoke-direct/range {v5 .. v10}, Landroidx/paging/b2$d;-><init>(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;II)V

    .line 130
    return-object v5
.end method

.method public e(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function2<",
            "-TT;-",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/b2<",
            "TR;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/paging/b2$d$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/paging/b2$d$c;

    .line 8
    iget v1, v0, Landroidx/paging/b2$d$c;->g:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/b2$d$c;->g:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/b2$d$c;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/paging/b2$d$c;-><init>(Landroidx/paging/b2$d;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/paging/b2$d$c;->e:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/paging/b2$d$c;->g:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object p1, v0, Landroidx/paging/b2$d$c;->d:Ljava/lang/Object;

    .line 38
    check-cast p1, Ljava/util/Collection;

    .line 40
    iget-object v2, v0, Landroidx/paging/b2$d$c;->c:Ljava/lang/Object;

    .line 42
    check-cast v2, Ljava/util/Iterator;

    .line 44
    iget-object v4, v0, Landroidx/paging/b2$d$c;->b:Ljava/lang/Object;

    .line 46
    check-cast v4, Ljava/util/Collection;

    .line 48
    iget-object v5, v0, Landroidx/paging/b2$d$c;->a:Ljava/lang/Object;

    .line 50
    check-cast v5, Lkotlin/jvm/functions/Function2;

    .line 52
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    goto :goto_2

    .line 56
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 58
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p1

    .line 64
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 67
    iget-object p2, p0, Landroidx/paging/b2$d;->a:Ljava/util/List;

    .line 69
    check-cast p2, Ljava/lang/Iterable;

    .line 71
    new-instance v2, Ljava/util/ArrayList;

    .line 73
    const/16 v4, 0xa

    .line 75
    invoke-static {p2, v4}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 78
    move-result v4

    .line 79
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 82
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 85
    move-result-object p2

    .line 86
    move-object v12, p2

    .line 87
    move-object p2, p1

    .line 88
    move-object p1, v2

    .line 89
    move-object v2, v12

    .line 90
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 93
    move-result v4

    .line 94
    if-eqz v4, :cond_4

    .line 96
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    move-result-object v4

    .line 100
    iput-object p2, v0, Landroidx/paging/b2$d$c;->a:Ljava/lang/Object;

    .line 102
    iput-object p1, v0, Landroidx/paging/b2$d$c;->b:Ljava/lang/Object;

    .line 104
    iput-object v2, v0, Landroidx/paging/b2$d$c;->c:Ljava/lang/Object;

    .line 106
    iput-object p1, v0, Landroidx/paging/b2$d$c;->d:Ljava/lang/Object;

    .line 108
    iput v3, v0, Landroidx/paging/b2$d$c;->g:I

    .line 110
    invoke-interface {p2, v4, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    move-result-object v4

    .line 114
    if-ne v4, v1, :cond_3

    .line 116
    return-object v1

    .line 117
    :cond_3
    move-object v5, p2

    .line 118
    move-object p2, v4

    .line 119
    move-object v4, p1

    .line 120
    :goto_2
    invoke-interface {p1, p2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 123
    move-object p1, v4

    .line 124
    move-object p2, v5

    .line 125
    goto :goto_1

    .line 126
    :cond_4
    move-object v7, p1

    .line 127
    check-cast v7, Ljava/util/List;

    .line 129
    iget-object v8, p0, Landroidx/paging/b2$d;->b:Landroidx/paging/q1;

    .line 131
    iget-object v9, p0, Landroidx/paging/b2$d;->c:Landroidx/paging/q1;

    .line 133
    iget v10, p0, Landroidx/paging/b2$d;->d:I

    .line 135
    iget v11, p0, Landroidx/paging/b2$d;->e:I

    .line 137
    new-instance v6, Landroidx/paging/b2$d;

    .line 139
    invoke-direct/range {v6 .. v11}, Landroidx/paging/b2$d;-><init>(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;II)V

    .line 142
    return-object v6
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/paging/b2$d;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/paging/b2$d;

    .line 13
    iget-object v1, p0, Landroidx/paging/b2$d;->a:Ljava/util/List;

    .line 15
    iget-object v3, p1, Landroidx/paging/b2$d;->a:Ljava/util/List;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Landroidx/paging/b2$d;->b:Landroidx/paging/q1;

    .line 26
    iget-object v3, p1, Landroidx/paging/b2$d;->b:Landroidx/paging/q1;

    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Landroidx/paging/b2$d;->c:Landroidx/paging/q1;

    .line 37
    iget-object v3, p1, Landroidx/paging/b2$d;->c:Landroidx/paging/q1;

    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 45
    return v2

    .line 46
    :cond_4
    iget v1, p0, Landroidx/paging/b2$d;->d:I

    .line 48
    iget v3, p1, Landroidx/paging/b2$d;->d:I

    .line 50
    if-eq v1, v3, :cond_5

    .line 52
    return v2

    .line 53
    :cond_5
    iget v1, p0, Landroidx/paging/b2$d;->e:I

    .line 55
    iget p1, p1, Landroidx/paging/b2$d;->e:I

    .line 57
    if-eq v1, p1, :cond_6

    .line 59
    return v2

    .line 60
    :cond_6
    return v0
.end method

.method public final g()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/b2$d;->a:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/paging/q1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/b2$d;->b:Landroidx/paging/q1;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/b2$d;->a:Ljava/util/List;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/paging/b2$d;->b:Landroidx/paging/q1;

    .line 12
    const/4 v3, 0x0

    .line 13
    if-nez v2, :cond_0

    .line 15
    move v2, v3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v2}, Landroidx/paging/q1;->hashCode()I

    .line 20
    move-result v2

    .line 21
    :goto_0
    add-int/2addr v0, v2

    .line 22
    mul-int/2addr v0, v1

    .line 23
    iget-object v2, p0, Landroidx/paging/b2$d;->c:Landroidx/paging/q1;

    .line 25
    if-nez v2, :cond_1

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-virtual {v2}, Landroidx/paging/q1;->hashCode()I

    .line 31
    move-result v3

    .line 32
    :goto_1
    add-int/2addr v0, v3

    .line 33
    mul-int/2addr v0, v1

    .line 34
    iget v2, p0, Landroidx/paging/b2$d;->d:I

    .line 36
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 39
    move-result v0

    .line 40
    iget v1, p0, Landroidx/paging/b2$d;->e:I

    .line 42
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 45
    move-result v1

    .line 46
    add-int/2addr v1, v0

    .line 47
    return v1
.end method

.method public final i()Landroidx/paging/q1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/b2$d;->c:Landroidx/paging/q1;

    .line 3
    return-object v0
.end method

.method public final j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/b2$d;->d:I

    .line 3
    return v0
.end method

.method public final k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/b2$d;->e:I

    .line 3
    return v0
.end method

.method public final l(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;II)Landroidx/paging/b2$d;
    .locals 7
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/q1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/paging/q1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+TT;>;",
            "Landroidx/paging/q1;",
            "Landroidx/paging/q1;",
            "II)",
            "Landroidx/paging/b2$d<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "data"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v1, Landroidx/paging/b2$d;

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move v5, p4

    .line 12
    move v6, p5

    .line 13
    invoke-direct/range {v1 .. v6}, Landroidx/paging/b2$d;-><init>(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;II)V

    .line 16
    return-object v1
.end method

.method public final n()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/b2$d;->a:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final o()Landroidx/paging/q1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/b2$d;->c:Landroidx/paging/q1;

    .line 3
    return-object v0
.end method

.method public final p()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/b2$d;->e:I

    .line 3
    return v0
.end method

.method public final q()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/b2$d;->d:I

    .line 3
    return v0
.end method

.method public final r()Landroidx/paging/q1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/b2$d;->b:Landroidx/paging/q1;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/b2$d;->c:Landroidx/paging/q1;

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    const-string v2, "PageEvent.StaticList with "

    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    iget-object v2, p0, Landroidx/paging/b2$d;->a:Ljava/util/List;

    .line 12
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 15
    move-result v2

    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    const-string v2, " items (\n                    |   first item: "

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    iget-object v2, p0, Landroidx/paging/b2$d;->a:Ljava/util/List;

    .line 26
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    const-string v2, "\n                    |   last item: "

    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-object v2, p0, Landroidx/paging/b2$d;->a:Ljava/util/List;

    .line 40
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    const-string v2, "\n                    |   sourceLoadStates: "

    .line 49
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    iget-object v2, p0, Landroidx/paging/b2$d;->b:Landroidx/paging/q1;

    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    const-string v2, ",\n                    |   placeholdersBefore: "

    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    iget v2, p0, Landroidx/paging/b2$d;->d:I

    .line 64
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    const-string v2, ",\n                    |   placeholdersAfter: "

    .line 69
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    iget v2, p0, Landroidx/paging/b2$d;->e:I

    .line 74
    const-string v3, ",\n                    "

    .line 76
    invoke-static {v1, v2, v3}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 79
    move-result-object v1

    .line 80
    if-eqz v0, :cond_0

    .line 82
    new-instance v2, Ljava/lang/StringBuilder;

    .line 84
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    const-string v1, "|   mediatorLoadStates: "

    .line 92
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    const/16 v0, 0xa

    .line 100
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 103
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    move-result-object v1

    .line 107
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 109
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 112
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    const-string v1, "|)"

    .line 117
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    move-result-object v0

    .line 124
    const/4 v1, 0x1

    .line 125
    const/4 v2, 0x0

    .line 126
    invoke-static {v0, v2, v1, v2}, Lkotlin/text/StringsKt;->x(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 129
    move-result-object v0

    .line 130
    return-object v0
.end method
