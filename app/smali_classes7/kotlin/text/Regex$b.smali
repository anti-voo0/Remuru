.class final Lkotlin/text/Regex$b;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "Regex.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlin/text/Regex;->u(Ljava/lang/CharSequence;I)Lkotlin/sequences/Sequence;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlin/sequences/SequenceScope<",
        "-",
        "Ljava/lang/String;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\n"
    }
    d2 = {
        "<anonymous>",
        "",
        "Lkotlin/sequences/SequenceScope;",
        ""
    }
    k = 0x3
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "kotlin.text.Regex$splitToSequence$1"
    f = "Regex.kt"
    i = {
        0x0,
        0x0,
        0x1,
        0x1,
        0x1,
        0x1,
        0x2,
        0x2,
        0x2,
        0x2
    }
    l = {
        0x118,
        0x120,
        0x124
    }
    m = "invokeSuspend"
    n = {
        "$this$sequence",
        "matcher",
        "$this$sequence",
        "matcher",
        "nextStart",
        "splitCount",
        "$this$sequence",
        "matcher",
        "nextStart",
        "splitCount"
    }
    nl = {
        0x119,
        0x121,
        0x125
    }
    s = {
        "L$0",
        "L$1",
        "L$0",
        "L$1",
        "I$0",
        "I$1",
        "L$0",
        "L$1",
        "I$0",
        "I$1"
    }
    v = 0x2
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:I

.field d:I

.field e:I

.field private synthetic f:Ljava/lang/Object;

.field final synthetic g:Lkotlin/text/Regex;

.field final synthetic h:Ljava/lang/CharSequence;

.field final synthetic i:I


# direct methods
.method constructor <init>(Lkotlin/text/Regex;Ljava/lang/CharSequence;ILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/text/Regex;",
            "Ljava/lang/CharSequence;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/text/Regex$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lkotlin/text/Regex$b;->g:Lkotlin/text/Regex;

    .line 3
    iput-object p2, p0, Lkotlin/text/Regex$b;->h:Ljava/lang/CharSequence;

    .line 5
    iput p3, p0, Lkotlin/text/Regex$b;->i:I

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Lkotlin/text/Regex$b;

    .line 3
    iget-object v1, p0, Lkotlin/text/Regex$b;->g:Lkotlin/text/Regex;

    .line 5
    iget-object v2, p0, Lkotlin/text/Regex$b;->h:Ljava/lang/CharSequence;

    .line 7
    iget v3, p0, Lkotlin/text/Regex$b;->i:I

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Lkotlin/text/Regex$b;-><init>(Lkotlin/text/Regex;Ljava/lang/CharSequence;ILkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Lkotlin/text/Regex$b;->f:Ljava/lang/Object;

    .line 14
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/sequences/SequenceScope;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Lkotlin/text/Regex$b;->j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lkotlin/text/Regex$b;->f:Ljava/lang/Object;

    .line 3
    check-cast v0, Lkotlin/sequences/SequenceScope;

    .line 5
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 7
    iget v2, p0, Lkotlin/text/Regex$b;->e:I

    .line 9
    const/4 v3, 0x3

    .line 10
    const/4 v4, 0x2

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x1

    .line 13
    if-eqz v2, :cond_3

    .line 15
    if-eq v2, v6, :cond_2

    .line 17
    if-eq v2, v4, :cond_1

    .line 19
    if-ne v2, v3, :cond_0

    .line 21
    iget-object v0, p0, Lkotlin/text/Regex$b;->b:Ljava/lang/Object;

    .line 23
    check-cast v0, Ljava/util/regex/Matcher;

    .line 25
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 28
    goto/16 :goto_3

    .line 30
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 32
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 34
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    throw p1

    .line 38
    :cond_1
    iget v2, p0, Lkotlin/text/Regex$b;->d:I

    .line 40
    iget-object v7, p0, Lkotlin/text/Regex$b;->b:Ljava/lang/Object;

    .line 42
    check-cast v7, Ljava/util/regex/Matcher;

    .line 44
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget-object v0, p0, Lkotlin/text/Regex$b;->b:Ljava/lang/Object;

    .line 50
    check-cast v0, Ljava/util/regex/Matcher;

    .line 52
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    goto/16 :goto_6

    .line 57
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 60
    iget-object p1, p0, Lkotlin/text/Regex$b;->g:Lkotlin/text/Regex;

    .line 62
    invoke-static {p1}, Lkotlin/text/Regex;->b(Lkotlin/text/Regex;)Ljava/util/regex/Pattern;

    .line 65
    move-result-object p1

    .line 66
    iget-object v2, p0, Lkotlin/text/Regex$b;->h:Ljava/lang/CharSequence;

    .line 68
    invoke-virtual {p1, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 71
    move-result-object p1

    .line 72
    iget v2, p0, Lkotlin/text/Regex$b;->i:I

    .line 74
    if-eq v2, v6, :cond_9

    .line 76
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->find()Z

    .line 79
    move-result v2

    .line 80
    if-nez v2, :cond_4

    .line 82
    goto :goto_4

    .line 83
    :cond_4
    const/4 v2, 0x0

    .line 84
    move-object v7, p1

    .line 85
    move p1, v2

    .line 86
    :goto_0
    iget-object v8, p0, Lkotlin/text/Regex$b;->h:Ljava/lang/CharSequence;

    .line 88
    invoke-virtual {v7}, Ljava/util/regex/Matcher;->start()I

    .line 91
    move-result v9

    .line 92
    invoke-interface {v8, v2, v9}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 95
    move-result-object v8

    .line 96
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 99
    move-result-object v8

    .line 100
    iput-object v0, p0, Lkotlin/text/Regex$b;->f:Ljava/lang/Object;

    .line 102
    iput-object v7, p0, Lkotlin/text/Regex$b;->b:Ljava/lang/Object;

    .line 104
    iput v2, p0, Lkotlin/text/Regex$b;->c:I

    .line 106
    iput p1, p0, Lkotlin/text/Regex$b;->d:I

    .line 108
    iput v4, p0, Lkotlin/text/Regex$b;->e:I

    .line 110
    invoke-virtual {v0, v8, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 113
    move-result-object v2

    .line 114
    if-ne v2, v1, :cond_5

    .line 116
    goto :goto_5

    .line 117
    :cond_5
    move v2, p1

    .line 118
    :goto_1
    invoke-virtual {v7}, Ljava/util/regex/Matcher;->end()I

    .line 121
    move-result p1

    .line 122
    add-int/2addr v2, v6

    .line 123
    iget v8, p0, Lkotlin/text/Regex$b;->i:I

    .line 125
    sub-int/2addr v8, v6

    .line 126
    if-eq v2, v8, :cond_7

    .line 128
    invoke-virtual {v7}, Ljava/util/regex/Matcher;->find()Z

    .line 131
    move-result v8

    .line 132
    if-nez v8, :cond_6

    .line 134
    goto :goto_2

    .line 135
    :cond_6
    move v10, v2

    .line 136
    move v2, p1

    .line 137
    move p1, v10

    .line 138
    goto :goto_0

    .line 139
    :cond_7
    :goto_2
    iget-object v4, p0, Lkotlin/text/Regex$b;->h:Ljava/lang/CharSequence;

    .line 141
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 144
    move-result v6

    .line 145
    invoke-interface {v4, p1, v6}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 148
    move-result-object v4

    .line 149
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 152
    move-result-object v4

    .line 153
    iput-object v5, p0, Lkotlin/text/Regex$b;->f:Ljava/lang/Object;

    .line 155
    iput-object v5, p0, Lkotlin/text/Regex$b;->b:Ljava/lang/Object;

    .line 157
    iput p1, p0, Lkotlin/text/Regex$b;->c:I

    .line 159
    iput v2, p0, Lkotlin/text/Regex$b;->d:I

    .line 161
    iput v3, p0, Lkotlin/text/Regex$b;->e:I

    .line 163
    invoke-virtual {v0, v4, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 166
    move-result-object p1

    .line 167
    if-ne p1, v1, :cond_8

    .line 169
    goto :goto_5

    .line 170
    :cond_8
    :goto_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 172
    return-object p1

    .line 173
    :cond_9
    :goto_4
    iget-object p1, p0, Lkotlin/text/Regex$b;->h:Ljava/lang/CharSequence;

    .line 175
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 178
    move-result-object p1

    .line 179
    iput-object v5, p0, Lkotlin/text/Regex$b;->f:Ljava/lang/Object;

    .line 181
    iput-object v5, p0, Lkotlin/text/Regex$b;->b:Ljava/lang/Object;

    .line 183
    iput v6, p0, Lkotlin/text/Regex$b;->e:I

    .line 185
    invoke-virtual {v0, p1, p0}, Lkotlin/sequences/SequenceScope;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 188
    move-result-object p1

    .line 189
    if-ne p1, v1, :cond_a

    .line 191
    :goto_5
    return-object v1

    .line 192
    :cond_a
    :goto_6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    return-object p1
.end method

.method public final j(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/sequences/SequenceScope<",
            "-",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lkotlin/text/Regex$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lkotlin/text/Regex$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Lkotlin/text/Regex$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
