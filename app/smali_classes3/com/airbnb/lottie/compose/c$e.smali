.class final Lcom/airbnb/lottie/compose/c$e;
.super Lkotlin/jvm/internal/Lambda;
.source "LottieAnimatable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/airbnb/lottie/compose/c;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Ljava/lang/Float;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0007\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "d",
        "()Ljava/lang/Float;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Lcom/airbnb/lottie/compose/c;


# direct methods
.method constructor <init>(Lcom/airbnb/lottie/compose/c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/airbnb/lottie/compose/c$e;->b:Lcom/airbnb/lottie/compose/c;

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d()Ljava/lang/Float;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/airbnb/lottie/compose/c$e;->b:Lcom/airbnb/lottie/compose/c;

    .line 3
    invoke-virtual {v0}, Lcom/airbnb/lottie/compose/c;->N()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/airbnb/lottie/compose/c$e;->b:Lcom/airbnb/lottie/compose/c;

    .line 11
    invoke-virtual {v0}, Lcom/airbnb/lottie/compose/c;->R()I

    .line 14
    move-result v0

    .line 15
    rem-int/lit8 v0, v0, 0x2

    .line 17
    if-nez v0, :cond_0

    .line 19
    iget-object v0, p0, Lcom/airbnb/lottie/compose/c$e;->b:Lcom/airbnb/lottie/compose/c;

    .line 21
    invoke-virtual {v0}, Lcom/airbnb/lottie/compose/c;->y()F

    .line 24
    move-result v0

    .line 25
    neg-float v0, v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/airbnb/lottie/compose/c$e;->b:Lcom/airbnb/lottie/compose/c;

    .line 29
    invoke-virtual {v0}, Lcom/airbnb/lottie/compose/c;->y()F

    .line 32
    move-result v0

    .line 33
    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/airbnb/lottie/compose/c$e;->d()Ljava/lang/Float;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
