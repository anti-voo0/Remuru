.class public final Lorg/jsoup/select/k$g0;
.super Lorg/jsoup/select/k;
.source "Evaluator.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/jsoup/select/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g0"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lorg/jsoup/select/k;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public f(Lorg/jsoup/nodes/o;Lorg/jsoup/nodes/o;)Z
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p2}, Lorg/jsoup/nodes/o;->h3()Lorg/jsoup/nodes/o;

    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_4

    .line 8
    instance-of v1, p1, Lorg/jsoup/nodes/f;

    .line 10
    if-eqz v1, :cond_0

    .line 12
    goto :goto_2

    .line 13
    :cond_0
    invoke-virtual {p1}, Lorg/jsoup/nodes/o;->i2()Lorg/jsoup/nodes/o;

    .line 16
    move-result-object p1

    .line 17
    move v1, v0

    .line 18
    :goto_0
    const/4 v2, 0x1

    .line 19
    if-eqz p1, :cond_3

    .line 21
    invoke-virtual {p1}, Lorg/jsoup/nodes/o;->w0()Ljava/lang/String;

    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {p2}, Lorg/jsoup/nodes/o;->w0()Ljava/lang/String;

    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_1

    .line 35
    add-int/lit8 v1, v1, 0x1

    .line 37
    :cond_1
    if-le v1, v2, :cond_2

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    invoke-virtual {p1}, Lorg/jsoup/nodes/v;->p0()Lorg/jsoup/nodes/o;

    .line 43
    move-result-object p1

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    :goto_1
    if-ne v1, v2, :cond_4

    .line 47
    return v2

    .line 48
    :cond_4
    :goto_2
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, ":only-of-type"

    .line 3
    return-object v0
.end method
