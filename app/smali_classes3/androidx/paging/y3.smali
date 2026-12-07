.class public final Landroidx/paging/y3;
.super Ljava/lang/Object;
.source "PagingState.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPagingState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingState.kt\nandroidx/paging/PagingState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,267:1\n257#1,8:271\n257#1,8:290\n257#1,8:315\n1740#2,3:268\n230#2,2:279\n461#2,6:281\n1740#2,3:287\n360#2,7:298\n388#2,7:305\n1740#2,3:312\n1740#2,3:323\n295#2,2:326\n543#2,6:328\n*S KotlinDebug\n*F\n+ 1 PagingState.kt\nandroidx/paging/PagingState\n*L\n73#1:271,8\n118#1:290,8\n218#1:315,8\n71#1:268,3\n74#1:279,2\n75#1:281,6\n116#1:287,3\n119#1:298,7\n120#1:305,7\n216#1:312,3\n230#1:323,3\n237#1:326,2\n245#1:328,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u0001*\u0008\u0008\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B=\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0004\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0001\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J:\u0010\u001b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0008\u001a\u00020\u00072!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u00118\u0001\u00a2\u0006\u000c\u0008\u0017\u0012\u0008\u0008\u0018\u0012\u0004\u0008\u0008(\u0019\u0012\u0004\u0012\u00020\u000f0\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ#\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00052\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00018\u0001\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010#\u001a\u0004\u0018\u00018\u0001\u00a2\u0006\u0004\u0008#\u0010\"J\u000f\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008%\u0010&JY\u0010,\u001a\u00028\u0002\"\u0004\u0008\u0002\u0010\'2\u0006\u0010\u0008\u001a\u00020\u000726\u0010+\u001a2\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\u000c\u0008\u0017\u0012\u0008\u0008\u0018\u0012\u0004\u0008\u0008()\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\u000c\u0008\u0017\u0012\u0008\u0008\u0018\u0012\u0004\u0008\u0008(*\u0012\u0004\u0012\u00028\u00020(H\u0080\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008,\u0010-R)\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u0010/\u001a\u0004\u00080\u00101R\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008,\u00102\u001a\u0004\u00083\u00104R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u00105\u001a\u0004\u00086\u00107R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u00108\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u00069"
    }
    d2 = {
        "Landroidx/paging/y3;",
        "",
        "Key",
        "Value",
        "",
        "Landroidx/paging/w3$b$c;",
        "pages",
        "",
        "anchorPosition",
        "Landroidx/paging/c3;",
        "config",
        "leadingPlaceholderCount",
        "<init>",
        "(Ljava/util/List;Ljava/lang/Integer;Landroidx/paging/c3;I)V",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "d",
        "(I)Ljava/lang/Object;",
        "Lkotlin/Function1;",
        "Lkotlin/ParameterName;",
        "name",
        "value",
        "predicate",
        "c",
        "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "e",
        "(I)Landroidx/paging/w3$b$c;",
        "j",
        "()Z",
        "f",
        "()Ljava/lang/Object;",
        "k",
        "",
        "toString",
        "()Ljava/lang/String;",
        "T",
        "Lkotlin/Function2;",
        "pageIndex",
        "index",
        "block",
        "b",
        "(ILkotlin/jvm/functions/Function2;)Ljava/lang/Object;",
        "a",
        "Ljava/util/List;",
        "i",
        "()Ljava/util/List;",
        "Ljava/lang/Integer;",
        "g",
        "()Ljava/lang/Integer;",
        "Landroidx/paging/c3;",
        "h",
        "()Landroidx/paging/c3;",
        "I",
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
        "SMAP\nPagingState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingState.kt\nandroidx/paging/PagingState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,267:1\n257#1,8:271\n257#1,8:290\n257#1,8:315\n1740#2,3:268\n230#2,2:279\n461#2,6:281\n1740#2,3:287\n360#2,7:298\n388#2,7:305\n1740#2,3:312\n1740#2,3:323\n295#2,2:326\n543#2,6:328\n*S KotlinDebug\n*F\n+ 1 PagingState.kt\nandroidx/paging/PagingState\n*L\n73#1:271,8\n118#1:290,8\n218#1:315,8\n71#1:268,3\n74#1:279,2\n75#1:281,6\n116#1:287,3\n119#1:298,7\n120#1:305,7\n216#1:312,3\n230#1:323,3\n237#1:326,2\n245#1:328,6\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/paging/w3$b$c<",
            "TKey;TValue;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/lang/Integer;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Landroidx/paging/c3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:I


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/lang/Integer;Landroidx/paging/c3;I)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Integer;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/paging/c3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/paging/w3$b$c<",
            "TKey;TValue;>;>;",
            "Ljava/lang/Integer;",
            "Landroidx/paging/c3;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "pages"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "config"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 16
    iput-object p2, p0, Landroidx/paging/y3;->b:Ljava/lang/Integer;

    .line 18
    iput-object p3, p0, Landroidx/paging/y3;->c:Landroidx/paging/c3;

    .line 20
    iput p4, p0, Landroidx/paging/y3;->d:I

    .line 22
    return-void
.end method

.method public static final synthetic a(Landroidx/paging/y3;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/paging/y3;->d:I

    .line 3
    return p0
.end method


# virtual methods
.method public final b(ILkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 2
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "block"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget v0, p0, Landroidx/paging/y3;->d:I

    .line 8
    sub-int/2addr p1, v0

    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 12
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 15
    move-result v1

    .line 16
    if-ge v0, v1, :cond_0

    .line 18
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 20
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroidx/paging/w3$b$c;

    .line 26
    invoke-virtual {v1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 33
    move-result v1

    .line 34
    if-le p1, v1, :cond_0

    .line 36
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 38
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroidx/paging/w3$b$c;

    .line 44
    invoke-virtual {v1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 47
    move-result-object v1

    .line 48
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 51
    move-result v1

    .line 52
    sub-int/2addr p1, v1

    .line 53
    add-int/lit8 v0, v0, 0x1

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    move-result-object v0

    .line 60
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    move-result-object p1

    .line 64
    invoke-interface {p2, v0, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    move-result-object p1

    .line 68
    return-object p1
.end method

.method public final c(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 12
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1<",
            "-TValue;",
            "Ljava/lang/Boolean;",
            ">;)TValue;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "predicate"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 8
    check-cast v0, Ljava/lang/Iterable;

    .line 10
    instance-of v1, v0, Ljava/util/Collection;

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 15
    move-object v1, v0

    .line 16
    check-cast v1, Ljava/util/Collection;

    .line 18
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 24
    goto/16 :goto_9

    .line 26
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 29
    move-result-object v0

    .line 30
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_14

    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroidx/paging/w3$b$c;

    .line 42
    invoke-virtual {v1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_1

    .line 52
    iget v0, p0, Landroidx/paging/y3;->d:I

    .line 54
    sub-int/2addr p1, v0

    .line 55
    const/4 v1, 0x0

    .line 56
    move v0, v1

    .line 57
    :goto_0
    iget-object v3, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 59
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 62
    move-result v3

    .line 63
    if-ge v0, v3, :cond_2

    .line 65
    iget-object v3, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 67
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    move-result-object v3

    .line 71
    check-cast v3, Landroidx/paging/w3$b$c;

    .line 73
    invoke-virtual {v3}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 76
    move-result-object v3

    .line 77
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 80
    move-result v3

    .line 81
    if-le p1, v3, :cond_2

    .line 83
    iget-object v3, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 85
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 88
    move-result-object v3

    .line 89
    check-cast v3, Landroidx/paging/w3$b$c;

    .line 91
    invoke-virtual {v3}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 94
    move-result-object v3

    .line 95
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 98
    move-result v3

    .line 99
    sub-int/2addr p1, v3

    .line 100
    add-int/lit8 v0, v0, 0x1

    .line 102
    goto :goto_0

    .line 103
    :cond_2
    iget-object v3, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 105
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 108
    move-result-object v3

    .line 109
    move v4, v1

    .line 110
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    move-result v5

    .line 114
    const/4 v6, -0x1

    .line 115
    if-eqz v5, :cond_4

    .line 117
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 120
    move-result-object v5

    .line 121
    check-cast v5, Landroidx/paging/w3$b$c;

    .line 123
    invoke-virtual {v5}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 126
    move-result-object v5

    .line 127
    check-cast v5, Ljava/util/Collection;

    .line 129
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 132
    move-result v5

    .line 133
    if-nez v5, :cond_3

    .line 135
    goto :goto_2

    .line 136
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 138
    goto :goto_1

    .line 139
    :cond_4
    move v4, v6

    .line 140
    :goto_2
    iget-object v3, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 142
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 145
    move-result v5

    .line 146
    invoke-interface {v3, v5}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 149
    move-result-object v3

    .line 150
    :cond_5
    invoke-interface {v3}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 153
    move-result v5

    .line 154
    if-eqz v5, :cond_6

    .line 156
    invoke-interface {v3}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 159
    move-result-object v5

    .line 160
    check-cast v5, Landroidx/paging/w3$b$c;

    .line 162
    invoke-virtual {v5}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 165
    move-result-object v5

    .line 166
    check-cast v5, Ljava/util/Collection;

    .line 168
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 171
    move-result v5

    .line 172
    if-nez v5, :cond_5

    .line 174
    invoke-interface {v3}, Ljava/util/ListIterator;->nextIndex()I

    .line 177
    move-result v3

    .line 178
    goto :goto_3

    .line 179
    :cond_6
    move v3, v6

    .line 180
    :goto_3
    const/4 v5, 0x1

    .line 181
    if-gez p1, :cond_7

    .line 183
    iget-object p1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 185
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 188
    move-result-object p1

    .line 189
    check-cast p1, Landroidx/paging/w3$b$c;

    .line 191
    move v9, v1

    .line 192
    move-object v3, v2

    .line 193
    move v7, v4

    .line 194
    move v8, v5

    .line 195
    move v0, v6

    .line 196
    move-object v4, p1

    .line 197
    move v6, v9

    .line 198
    move p1, v0

    .line 199
    goto :goto_4

    .line 200
    :cond_7
    iget-object v4, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 202
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 205
    move-result v4

    .line 206
    if-ne v0, v4, :cond_8

    .line 208
    iget-object v4, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 210
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 213
    move-result-object v4

    .line 214
    check-cast v4, Landroidx/paging/w3$b$c;

    .line 216
    invoke-virtual {v4}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 219
    move-result-object v4

    .line 220
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 223
    move-result v4

    .line 224
    if-le p1, v4, :cond_8

    .line 226
    iget-object p1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 228
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 231
    move-result-object p1

    .line 232
    check-cast p1, Landroidx/paging/w3$b$c;

    .line 234
    invoke-virtual {p1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 237
    move-result-object v0

    .line 238
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 241
    move-result v0

    .line 242
    move v4, v3

    .line 243
    move-object v3, p1

    .line 244
    move p1, v0

    .line 245
    move v0, v4

    .line 246
    move v8, v1

    .line 247
    move-object v4, v2

    .line 248
    move v9, v5

    .line 249
    move v7, v6

    .line 250
    goto :goto_4

    .line 251
    :cond_8
    iget-object v3, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 253
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 256
    move-result-object v3

    .line 257
    check-cast v3, Landroidx/paging/w3$b$c;

    .line 259
    iget-object v4, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 261
    invoke-interface {v4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 264
    move-result-object v4

    .line 265
    check-cast v4, Landroidx/paging/w3$b$c;

    .line 267
    move v6, p1

    .line 268
    move v7, v0

    .line 269
    move v8, v1

    .line 270
    move v9, v8

    .line 271
    :cond_9
    :goto_4
    if-eqz v8, :cond_b

    .line 273
    if-nez v9, :cond_a

    .line 275
    goto :goto_5

    .line 276
    :cond_a
    return-object v2

    .line 277
    :cond_b
    :goto_5
    if-nez v8, :cond_f

    .line 279
    :goto_6
    if-gez p1, :cond_c

    .line 281
    add-int/lit8 v0, v0, -0x1

    .line 283
    if-ltz v0, :cond_c

    .line 285
    iget-object p1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 287
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 290
    move-result-object p1

    .line 291
    move-object v3, p1

    .line 292
    check-cast v3, Landroidx/paging/w3$b$c;

    .line 294
    invoke-virtual {v3}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 297
    move-result-object p1

    .line 298
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 301
    move-result p1

    .line 302
    goto :goto_6

    .line 303
    :cond_c
    if-gez v0, :cond_d

    .line 305
    move v8, v5

    .line 306
    goto :goto_7

    .line 307
    :cond_d
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 310
    invoke-virtual {v3}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 313
    move-result-object v10

    .line 314
    invoke-interface {v10, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 317
    move-result-object v10

    .line 318
    invoke-interface {p2, v10}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    move-result-object v11

    .line 322
    check-cast v11, Ljava/lang/Boolean;

    .line 324
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 327
    move-result v11

    .line 328
    if-eqz v11, :cond_e

    .line 330
    return-object v10

    .line 331
    :cond_e
    add-int/lit8 p1, p1, -0x1

    .line 333
    :cond_f
    :goto_7
    if-nez v9, :cond_9

    .line 335
    :goto_8
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 338
    invoke-virtual {v4}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 341
    move-result-object v10

    .line 342
    invoke-static {v10}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 345
    move-result v10

    .line 346
    if-le v6, v10, :cond_11

    .line 348
    add-int/lit8 v7, v7, 0x1

    .line 350
    iget-object v10, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 352
    invoke-static {v10}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 355
    move-result v10

    .line 356
    if-gt v7, v10, :cond_11

    .line 358
    iget-object v4, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 360
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 363
    move-result-object v4

    .line 364
    check-cast v4, Landroidx/paging/w3$b$c;

    .line 366
    invoke-virtual {v4}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 369
    move-result-object v6

    .line 370
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 373
    move-result v6

    .line 374
    if-eqz v6, :cond_10

    .line 376
    const v6, 0x7fffffff

    .line 379
    goto :goto_8

    .line 380
    :cond_10
    move v6, v1

    .line 381
    goto :goto_8

    .line 382
    :cond_11
    iget-object v10, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 384
    invoke-static {v10}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 387
    move-result v10

    .line 388
    if-le v7, v10, :cond_12

    .line 390
    move v9, v5

    .line 391
    goto :goto_4

    .line 392
    :cond_12
    invoke-virtual {v4}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 395
    move-result-object v10

    .line 396
    invoke-interface {v10, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 399
    move-result-object v10

    .line 400
    invoke-interface {p2, v10}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 403
    move-result-object v11

    .line 404
    check-cast v11, Ljava/lang/Boolean;

    .line 406
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 409
    move-result v11

    .line 410
    if-eqz v11, :cond_13

    .line 412
    return-object v10

    .line 413
    :cond_13
    add-int/lit8 v6, v6, 0x1

    .line 415
    goto/16 :goto_4

    .line 417
    :cond_14
    :goto_9
    return-object v2
.end method

.method public final d(I)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TValue;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 3
    check-cast v0, Ljava/lang/Iterable;

    .line 5
    instance-of v1, v0, Ljava/util/Collection;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Ljava/util/Collection;

    .line 12
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    goto/16 :goto_1

    .line 20
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    move-result-object v0

    .line 24
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_9

    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroidx/paging/w3$b$c;

    .line 36
    invoke-virtual {v1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 39
    move-result-object v1

    .line 40
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_1

    .line 46
    iget v0, p0, Landroidx/paging/y3;->d:I

    .line 48
    sub-int/2addr p1, v0

    .line 49
    const/4 v0, 0x0

    .line 50
    :goto_0
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 52
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 55
    move-result v1

    .line 56
    if-ge v0, v1, :cond_2

    .line 58
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 60
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Landroidx/paging/w3$b$c;

    .line 66
    invoke-virtual {v1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 69
    move-result-object v1

    .line 70
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 73
    move-result v1

    .line 74
    if-le p1, v1, :cond_2

    .line 76
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 78
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Landroidx/paging/w3$b$c;

    .line 84
    invoke-virtual {v1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 87
    move-result-object v1

    .line 88
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 91
    move-result v1

    .line 92
    sub-int/2addr p1, v1

    .line 93
    add-int/lit8 v0, v0, 0x1

    .line 95
    goto :goto_0

    .line 96
    :cond_2
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 98
    check-cast v1, Ljava/lang/Iterable;

    .line 100
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 103
    move-result-object v1

    .line 104
    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 107
    move-result v2

    .line 108
    if-eqz v2, :cond_8

    .line 110
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 113
    move-result-object v2

    .line 114
    check-cast v2, Landroidx/paging/w3$b$c;

    .line 116
    invoke-virtual {v2}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 119
    move-result-object v3

    .line 120
    check-cast v3, Ljava/util/Collection;

    .line 122
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 125
    move-result v3

    .line 126
    if-nez v3, :cond_3

    .line 128
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 130
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 133
    move-result v3

    .line 134
    invoke-interface {v1, v3}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 137
    move-result-object v1

    .line 138
    :cond_4
    invoke-interface {v1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 141
    move-result v3

    .line 142
    if-eqz v3, :cond_7

    .line 144
    invoke-interface {v1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 147
    move-result-object v3

    .line 148
    check-cast v3, Landroidx/paging/w3$b$c;

    .line 150
    invoke-virtual {v3}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 153
    move-result-object v4

    .line 154
    check-cast v4, Ljava/util/Collection;

    .line 156
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 159
    move-result v4

    .line 160
    if-nez v4, :cond_4

    .line 162
    if-gez p1, :cond_5

    .line 164
    invoke-virtual {v2}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 167
    move-result-object p1

    .line 168
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 171
    move-result-object p1

    .line 172
    return-object p1

    .line 173
    :cond_5
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 175
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 178
    move-result v1

    .line 179
    if-ne v0, v1, :cond_6

    .line 181
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 183
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 186
    move-result-object v1

    .line 187
    check-cast v1, Landroidx/paging/w3$b$c;

    .line 189
    invoke-virtual {v1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 192
    move-result-object v1

    .line 193
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 196
    move-result v1

    .line 197
    if-le p1, v1, :cond_6

    .line 199
    invoke-virtual {v3}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 202
    move-result-object p1

    .line 203
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 206
    move-result-object p1

    .line 207
    return-object p1

    .line 208
    :cond_6
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 210
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 213
    move-result-object v0

    .line 214
    check-cast v0, Landroidx/paging/w3$b$c;

    .line 216
    invoke-virtual {v0}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 219
    move-result-object v0

    .line 220
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 223
    move-result-object p1

    .line 224
    return-object p1

    .line 225
    :cond_7
    new-instance p1, Ljava/util/NoSuchElementException;

    .line 227
    const-string v0, "List contains no element matching the predicate."

    .line 229
    invoke-direct {p1, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 232
    throw p1

    .line 233
    :cond_8
    new-instance p1, Ljava/util/NoSuchElementException;

    .line 235
    const-string v0, "Collection contains no element matching the predicate."

    .line 237
    invoke-direct {p1, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 240
    throw p1

    .line 241
    :cond_9
    :goto_1
    const/4 p1, 0x0

    .line 242
    return-object p1
.end method

.method public final e(I)Landroidx/paging/w3$b$c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Landroidx/paging/w3$b$c<",
            "TKey;TValue;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 3
    check-cast v0, Ljava/lang/Iterable;

    .line 5
    instance-of v1, v0, Ljava/util/Collection;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Ljava/util/Collection;

    .line 12
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object v0

    .line 23
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_4

    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroidx/paging/w3$b$c;

    .line 35
    invoke-virtual {v1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_1

    .line 45
    iget v0, p0, Landroidx/paging/y3;->d:I

    .line 47
    sub-int/2addr p1, v0

    .line 48
    const/4 v0, 0x0

    .line 49
    :goto_0
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 51
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 54
    move-result v1

    .line 55
    if-ge v0, v1, :cond_2

    .line 57
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 59
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Landroidx/paging/w3$b$c;

    .line 65
    invoke-virtual {v1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 68
    move-result-object v1

    .line 69
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 72
    move-result v1

    .line 73
    if-le p1, v1, :cond_2

    .line 75
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 77
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Landroidx/paging/w3$b$c;

    .line 83
    invoke-virtual {v1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 86
    move-result-object v1

    .line 87
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 90
    move-result v1

    .line 91
    sub-int/2addr p1, v1

    .line 92
    add-int/lit8 v0, v0, 0x1

    .line 94
    goto :goto_0

    .line 95
    :cond_2
    if-gez p1, :cond_3

    .line 97
    iget-object p1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 99
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 102
    move-result-object p1

    .line 103
    check-cast p1, Landroidx/paging/w3$b$c;

    .line 105
    return-object p1

    .line 106
    :cond_3
    iget-object p1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 108
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Landroidx/paging/w3$b$c;

    .line 114
    return-object p1

    .line 115
    :cond_4
    :goto_1
    const/4 p1, 0x0

    .line 116
    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/paging/y3;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 7
    check-cast p1, Landroidx/paging/y3;

    .line 9
    iget-object v1, p1, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/paging/y3;->b:Ljava/lang/Integer;

    .line 19
    iget-object v1, p1, Landroidx/paging/y3;->b:Ljava/lang/Integer;

    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    iget-object v0, p0, Landroidx/paging/y3;->c:Landroidx/paging/c3;

    .line 29
    iget-object v1, p1, Landroidx/paging/y3;->c:Landroidx/paging/c3;

    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 37
    iget v0, p0, Landroidx/paging/y3;->d:I

    .line 39
    iget p1, p1, Landroidx/paging/y3;->d:I

    .line 41
    if-ne v0, p1, :cond_0

    .line 43
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_0
    const/4 p1, 0x0

    .line 46
    return p1
.end method

.method public final f()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TValue;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 3
    check-cast v0, Ljava/lang/Iterable;

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_1

    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    move-object v3, v1

    .line 21
    check-cast v3, Landroidx/paging/w3$b$c;

    .line 23
    invoke-virtual {v3}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Ljava/util/Collection;

    .line 29
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move-object v1, v2

    .line 37
    :goto_0
    check-cast v1, Landroidx/paging/w3$b$c;

    .line 39
    if-eqz v1, :cond_2

    .line 41
    invoke-virtual {v1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_2

    .line 47
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 50
    move-result-object v0

    .line 51
    return-object v0

    .line 52
    :cond_2
    return-object v2
.end method

.method public final g()Ljava/lang/Integer;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/y3;->b:Ljava/lang/Integer;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/paging/c3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/y3;->c:Landroidx/paging/c3;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/paging/y3;->b:Ljava/lang/Integer;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 14
    move-result v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    add-int/2addr v0, v1

    .line 18
    iget-object v1, p0, Landroidx/paging/y3;->c:Landroidx/paging/c3;

    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 23
    move-result v1

    .line 24
    add-int/2addr v1, v0

    .line 25
    iget v0, p0, Landroidx/paging/y3;->d:I

    .line 27
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 30
    move-result v0

    .line 31
    add-int/2addr v0, v1

    .line 32
    return v0
.end method

.method public final i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/paging/w3$b$c<",
            "TKey;TValue;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final j()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 3
    check-cast v0, Ljava/lang/Iterable;

    .line 5
    instance-of v1, v0, Ljava/util/Collection;

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_0

    .line 10
    move-object v1, v0

    .line 11
    check-cast v1, Ljava/util/Collection;

    .line 13
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    return v2

    .line 20
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    move-result-object v0

    .line 24
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroidx/paging/w3$b$c;

    .line 36
    invoke-virtual {v1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 39
    move-result-object v1

    .line 40
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_1

    .line 46
    const/4 v0, 0x0

    .line 47
    return v0

    .line 48
    :cond_2
    return v2
.end method

.method public final k()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TValue;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_1

    .line 18
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    move-object v3, v1

    .line 23
    check-cast v3, Landroidx/paging/w3$b$c;

    .line 25
    invoke-virtual {v3}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Ljava/util/Collection;

    .line 31
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    move-object v1, v2

    .line 39
    :goto_0
    check-cast v1, Landroidx/paging/w3$b$c;

    .line 41
    if-eqz v1, :cond_2

    .line 43
    invoke-virtual {v1}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_2

    .line 49
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    .line 52
    move-result-object v0

    .line 53
    return-object v0

    .line 54
    :cond_2
    return-object v2
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "PagingState(pages="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/paging/y3;->a:Ljava/util/List;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", anchorPosition="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/paging/y3;->b:Ljava/lang/Integer;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", config="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Landroidx/paging/y3;->c:Landroidx/paging/c3;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", leadingPlaceholderCount="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget v1, p0, Landroidx/paging/y3;->d:I

    .line 40
    const/16 v2, 0x29

    .line 42
    invoke-static {v0, v1, v2}, Landroidx/collection/j0;->a(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method
