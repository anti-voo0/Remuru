.class final Landroidx/compose/ui/text/font/m0$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "FontListFontFamilyTypefaceAdapter.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/text/font/m0;->f(Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/d1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/r0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter$preload$3\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,444:1\n483#2,3:445\n35#2,3:448\n486#2,3:451\n39#2:454\n489#2:455\n151#2,2:456\n35#2,5:458\n153#2:463\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter$preload$3\n*L\n106#1:445,3\n106#1:448,3\n106#1:451,3\n106#1:454\n106#1:455\n107#1:456,2\n107#1:458,5\n107#1:463\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3"
    f = "FontListFontFamilyTypefaceAdapter.kt"
    i = {}
    l = {
        0x78
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter$preload$3\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,444:1\n483#2,3:445\n35#2,3:448\n486#2,3:451\n39#2:454\n489#2:455\n151#2,2:456\n35#2,5:458\n153#2:463\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter$preload$3\n*L\n106#1:445,3\n106#1:448,3\n106#1:451,3\n106#1:454\n106#1:455\n107#1:456,2\n107#1:458,5\n107#1:463\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/font/x;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/ui/text/font/m0;

.field final synthetic e:Landroidx/compose/ui/text/font/d1;


# direct methods
.method constructor <init>(Ljava/util/List;Landroidx/compose/ui/text/font/m0;Landroidx/compose/ui/text/font/d1;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/font/x;",
            ">;",
            "Landroidx/compose/ui/text/font/m0;",
            "Landroidx/compose/ui/text/font/d1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/text/font/m0$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/text/font/m0$b;->c:Ljava/util/List;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/text/font/m0$b;->d:Landroidx/compose/ui/text/font/m0;

    .line 5
    iput-object p3, p0, Landroidx/compose/ui/text/font/m0$b;->e:Landroidx/compose/ui/text/font/d1;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/font/m0$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/text/font/m0$b;->c:Ljava/util/List;

    .line 5
    iget-object v2, p0, Landroidx/compose/ui/text/font/m0$b;->d:Landroidx/compose/ui/text/font/m0;

    .line 7
    iget-object v3, p0, Landroidx/compose/ui/text/font/m0$b;->e:Landroidx/compose/ui/text/font/d1;

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/compose/ui/text/font/m0$b;-><init>(Ljava/util/List;Landroidx/compose/ui/text/font/m0;Landroidx/compose/ui/text/font/d1;Lkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/compose/ui/text/font/m0$b;->b:Ljava/lang/Object;

    .line 14
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/text/font/m0$b;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/ui/text/font/m0$b;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    goto/16 :goto_2

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    throw p1

    .line 23
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 26
    iget-object p1, p0, Landroidx/compose/ui/text/font/m0$b;->b:Ljava/lang/Object;

    .line 28
    move-object v3, p1

    .line 29
    check-cast v3, Lkotlinx/coroutines/r0;

    .line 31
    iget-object p1, p0, Landroidx/compose/ui/text/font/m0$b;->c:Ljava/util/List;

    .line 33
    new-instance v1, Landroidx/collection/s2;

    .line 35
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 38
    move-result v4

    .line 39
    invoke-direct {v1, v4}, Landroidx/collection/s2;-><init>(I)V

    .line 42
    new-instance v9, Ljava/util/ArrayList;

    .line 44
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 47
    move-result v4

    .line 48
    invoke-direct {v9, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 51
    move-object v4, p1

    .line 52
    check-cast v4, Ljava/util/Collection;

    .line 54
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 57
    move-result v4

    .line 58
    const/4 v5, 0x0

    .line 59
    move v6, v5

    .line 60
    :goto_0
    if-ge v6, v4, :cond_3

    .line 62
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    move-result-object v7

    .line 66
    move-object v8, v7

    .line 67
    check-cast v8, Landroidx/compose/ui/text/font/x;

    .line 69
    invoke-virtual {v1, v8}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    .line 72
    move-result v8

    .line 73
    if-eqz v8, :cond_2

    .line 75
    invoke-interface {v9, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 78
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    iget-object p1, p0, Landroidx/compose/ui/text/font/m0$b;->d:Landroidx/compose/ui/text/font/m0;

    .line 83
    iget-object v1, p0, Landroidx/compose/ui/text/font/m0$b;->e:Landroidx/compose/ui/text/font/d1;

    .line 85
    new-instance v10, Ljava/util/ArrayList;

    .line 87
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 90
    move-result v4

    .line 91
    invoke-direct {v10, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 94
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 97
    move-result v11

    .line 98
    move v12, v5

    .line 99
    :goto_1
    if-ge v12, v11, :cond_4

    .line 101
    invoke-interface {v9, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 104
    move-result-object v4

    .line 105
    check-cast v4, Landroidx/compose/ui/text/font/x;

    .line 107
    new-instance v6, Landroidx/compose/ui/text/font/m0$b$a;

    .line 109
    const/4 v5, 0x0

    .line 110
    invoke-direct {v6, p1, v4, v1, v5}, Landroidx/compose/ui/text/font/m0$b$a;-><init>(Landroidx/compose/ui/text/font/m0;Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;Lkotlin/coroutines/Continuation;)V

    .line 113
    const/4 v7, 0x3

    .line 114
    const/4 v8, 0x0

    .line 115
    const/4 v4, 0x0

    .line 116
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->b(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/z0;

    .line 119
    move-result-object v4

    .line 120
    invoke-interface {v10, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 123
    add-int/lit8 v12, v12, 0x1

    .line 125
    goto :goto_1

    .line 126
    :cond_4
    iput v2, p0, Landroidx/compose/ui/text/font/m0$b;->a:I

    .line 128
    invoke-static {v10, p0}, Lkotlinx/coroutines/f;->c(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 131
    move-result-object p1

    .line 132
    if-ne p1, v0, :cond_5

    .line 134
    return-object v0

    .line 135
    :cond_5
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 137
    return-object p1
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/text/font/m0$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/ui/text/font/m0$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/ui/text/font/m0$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
