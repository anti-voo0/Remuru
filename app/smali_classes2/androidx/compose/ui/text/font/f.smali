.class public final Landroidx/compose/ui/text/font/f;
.super Ljava/lang/Object;
.source "AndroidFontLoader.android.kt"

# interfaces
.implements Landroidx/compose/ui/text/font/d1;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidFontLoader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFontLoader.android.kt\nandroidx/compose/ui/text/font/AndroidFontLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0000\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u001c\u0010\u0003\u001a\n \r*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u0011\u001a\u0004\u0008\u000e\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/compose/ui/text/font/f;",
        "Landroidx/compose/ui/text/font/d1;",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "Landroidx/compose/ui/text/font/x;",
        "font",
        "Landroid/graphics/Typeface;",
        "d",
        "(Landroidx/compose/ui/text/font/x;)Landroid/graphics/Typeface;",
        "b",
        "(Landroidx/compose/ui/text/font/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "kotlin.jvm.PlatformType",
        "a",
        "Landroid/content/Context;",
        "",
        "Ljava/lang/Object;",
        "()Ljava/lang/Object;",
        "cacheKey",
        "ui-text"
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
        "SMAP\nAndroidFontLoader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFontLoader.android.kt\nandroidx/compose/ui/text/font/AndroidFontLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/compose/ui/text/font/f;->a:Landroid/content/Context;

    .line 10
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/font/f;->b:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public b(Landroidx/compose/ui/text/font/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .param p1    # Landroidx/compose/ui/text/font/x;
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
            "Landroidx/compose/ui/text/font/x;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroid/graphics/Typeface;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/ui/text/font/f$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/ui/text/font/f$a;

    .line 8
    iget v1, v0, Landroidx/compose/ui/text/font/f$a;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/ui/text/font/f$a;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/ui/text/font/f$a;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/compose/ui/text/font/f$a;-><init>(Landroidx/compose/ui/text/font/f;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/compose/ui/text/font/f$a;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/ui/text/font/f$a;->d:I

    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 35
    if-eq v2, v4, :cond_2

    .line 37
    if-ne v2, v3, :cond_1

    .line 39
    iget-object p1, v0, Landroidx/compose/ui/text/font/f$a;->a:Ljava/lang/Object;

    .line 41
    check-cast p1, Landroidx/compose/ui/text/font/x;

    .line 43
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 49
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    throw p1

    .line 55
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 58
    return-object p2

    .line 59
    :cond_3
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 62
    instance-of p2, p1, Landroidx/compose/ui/text/font/d;

    .line 64
    if-nez p2, :cond_6

    .line 66
    instance-of p2, p1, Landroidx/compose/ui/text/font/m1;

    .line 68
    if-eqz p2, :cond_5

    .line 70
    move-object p2, p1

    .line 71
    check-cast p2, Landroidx/compose/ui/text/font/m1;

    .line 73
    iget-object v2, p0, Landroidx/compose/ui/text/font/f;->a:Landroid/content/Context;

    .line 75
    iput-object p1, v0, Landroidx/compose/ui/text/font/f$a;->a:Ljava/lang/Object;

    .line 77
    iput v3, v0, Landroidx/compose/ui/text/font/f$a;->d:I

    .line 79
    invoke-static {p2, v2, v0}, Landroidx/compose/ui/text/font/g;->b(Landroidx/compose/ui/text/font/m1;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 82
    move-result-object p2

    .line 83
    if-ne p2, v1, :cond_4

    .line 85
    return-object v1

    .line 86
    :cond_4
    :goto_1
    check-cast p2, Landroid/graphics/Typeface;

    .line 88
    check-cast p1, Landroidx/compose/ui/text/font/m1;

    .line 90
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/m1;->j()Landroidx/compose/ui/text/font/u0$e;

    .line 93
    move-result-object p1

    .line 94
    iget-object v0, p0, Landroidx/compose/ui/text/font/f;->a:Landroid/content/Context;

    .line 96
    sget-object v1, Landroidx/compose/ui/text/font/q1;->a:Landroidx/compose/ui/text/font/q1;

    .line 98
    invoke-virtual {v1, p2, p1, v0}, Landroidx/compose/ui/text/font/q1;->a(Landroid/graphics/Typeface;Landroidx/compose/ui/text/font/u0$e;Landroid/content/Context;)Landroid/graphics/Typeface;

    .line 101
    move-result-object p1

    .line 102
    return-object p1

    .line 103
    :cond_5
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 105
    new-instance v0, Ljava/lang/StringBuilder;

    .line 107
    const-string v1, "Unknown font type: "

    .line 109
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    move-result-object p1

    .line 119
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 122
    throw p2

    .line 123
    :cond_6
    check-cast p1, Landroidx/compose/ui/text/font/d;

    .line 125
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/d;->a()Landroidx/compose/ui/text/font/d$a;

    .line 128
    move-result-object p2

    .line 129
    iget-object v1, p0, Landroidx/compose/ui/text/font/f;->a:Landroid/content/Context;

    .line 131
    iput v4, v0, Landroidx/compose/ui/text/font/f$a;->d:I

    .line 133
    invoke-interface {p2, v1, p1, v0}, Landroidx/compose/ui/text/font/d$a;->b(Landroid/content/Context;Landroidx/compose/ui/text/font/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 136
    const/4 p1, 0x0

    .line 137
    throw p1
.end method

.method public bridge synthetic c(Landroidx/compose/ui/text/font/x;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/font/f;->d(Landroidx/compose/ui/text/font/x;)Landroid/graphics/Typeface;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d(Landroidx/compose/ui/text/font/x;)Landroid/graphics/Typeface;
    .locals 5
    .param p1    # Landroidx/compose/ui/text/font/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/text/font/d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/ui/text/font/d;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/d;->a()Landroidx/compose/ui/text/font/d$a;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Landroidx/compose/ui/text/font/f;->a:Landroid/content/Context;

    .line 13
    invoke-interface {v0, v1, p1}, Landroidx/compose/ui/text/font/d$a;->a(Landroid/content/Context;Landroidx/compose/ui/text/font/d;)Landroid/graphics/Typeface;

    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    instance-of v0, p1, Landroidx/compose/ui/text/font/m1;

    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz v0, :cond_5

    .line 23
    move-object v0, p1

    .line 24
    check-cast v0, Landroidx/compose/ui/text/font/m1;

    .line 26
    invoke-virtual {v0}, Landroidx/compose/ui/text/font/m1;->c()I

    .line 29
    move-result v2

    .line 30
    sget-object v3, Landroidx/compose/ui/text/font/o0;->b:Landroidx/compose/ui/text/font/o0$a;

    .line 32
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {}, Landroidx/compose/ui/text/font/o0;->b()I

    .line 38
    move-result v4

    .line 39
    if-ne v2, v4, :cond_1

    .line 41
    iget-object p1, p0, Landroidx/compose/ui/text/font/f;->a:Landroid/content/Context;

    .line 43
    invoke-static {v0, p1}, Landroidx/compose/ui/text/font/g;->a(Landroidx/compose/ui/text/font/m1;Landroid/content/Context;)Landroid/graphics/Typeface;

    .line 46
    move-result-object p1

    .line 47
    goto :goto_2

    .line 48
    :cond_1
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    invoke-static {}, Landroidx/compose/ui/text/font/o0;->c()I

    .line 54
    move-result v4

    .line 55
    if-ne v2, v4, :cond_3

    .line 57
    :try_start_0
    sget-object v2, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 59
    check-cast p1, Landroidx/compose/ui/text/font/m1;

    .line 61
    iget-object v2, p0, Landroidx/compose/ui/text/font/f;->a:Landroid/content/Context;

    .line 63
    invoke-static {p1, v2}, Landroidx/compose/ui/text/font/g;->a(Landroidx/compose/ui/text/font/m1;Landroid/content/Context;)Landroid/graphics/Typeface;

    .line 66
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    goto :goto_0

    .line 68
    :catchall_0
    move-exception p1

    .line 69
    sget-object v2, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 71
    invoke-static {p1}, Lkotlin/ResultKt;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 74
    move-result-object p1

    .line 75
    :goto_0
    invoke-static {p1}, Lkotlin/Result;->i(Ljava/lang/Object;)Z

    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_2

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    move-object v1, p1

    .line 83
    :goto_1
    move-object p1, v1

    .line 84
    check-cast p1, Landroid/graphics/Typeface;

    .line 86
    :goto_2
    invoke-virtual {v0}, Landroidx/compose/ui/text/font/m1;->j()Landroidx/compose/ui/text/font/u0$e;

    .line 89
    move-result-object v0

    .line 90
    iget-object v1, p0, Landroidx/compose/ui/text/font/f;->a:Landroid/content/Context;

    .line 92
    sget-object v2, Landroidx/compose/ui/text/font/q1;->a:Landroidx/compose/ui/text/font/q1;

    .line 94
    invoke-virtual {v2, p1, v0, v1}, Landroidx/compose/ui/text/font/q1;->a(Landroid/graphics/Typeface;Landroidx/compose/ui/text/font/u0$e;Landroid/content/Context;)Landroid/graphics/Typeface;

    .line 97
    move-result-object p1

    .line 98
    return-object p1

    .line 99
    :cond_3
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    invoke-static {}, Landroidx/compose/ui/text/font/o0;->a()I

    .line 105
    move-result p1

    .line 106
    if-ne v2, p1, :cond_4

    .line 108
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 110
    const-string v0, "Unsupported Async font load path"

    .line 112
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 115
    throw p1

    .line 116
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 118
    new-instance v1, Ljava/lang/StringBuilder;

    .line 120
    const-string v2, "Unknown loading type "

    .line 122
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 125
    invoke-virtual {v0}, Landroidx/compose/ui/text/font/m1;->c()I

    .line 128
    move-result v0

    .line 129
    invoke-static {v0}, Landroidx/compose/ui/text/font/o0;->j(I)Ljava/lang/String;

    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 136
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    move-result-object v0

    .line 140
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 143
    throw p1

    .line 144
    :cond_5
    return-object v1
.end method
