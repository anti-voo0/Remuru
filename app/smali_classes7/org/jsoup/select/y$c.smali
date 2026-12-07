.class Lorg/jsoup/select/y$c;
.super Lorg/jsoup/select/y;
.source "StructuralEvaluator.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/jsoup/select/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "c"
.end annotation


# instance fields
.field final d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lorg/jsoup/select/k;",
            ">;"
        }
    .end annotation
.end field

.field e:I


# direct methods
.method public constructor <init>(Lorg/jsoup/select/k;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lorg/jsoup/select/y;-><init>(Lorg/jsoup/select/k;)V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Lorg/jsoup/select/y$c;->d:Ljava/util/ArrayList;

    .line 11
    const/4 v1, 0x2

    .line 12
    iput v1, p0, Lorg/jsoup/select/y$c;->e:I

    .line 14
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    iget v0, p0, Lorg/jsoup/select/y$c;->e:I

    .line 19
    invoke-virtual {p1}, Lorg/jsoup/select/k;->e()I

    .line 22
    move-result p1

    .line 23
    add-int/2addr v0, p1

    .line 24
    iput v0, p0, Lorg/jsoup/select/y$c;->e:I

    .line 26
    return-void
.end method


# virtual methods
.method protected e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lorg/jsoup/select/y$c;->e:I

    .line 3
    return v0
.end method

.method protected i()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/select/y$c;->d:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 16
    check-cast v3, Lorg/jsoup/select/k;

    .line 18
    invoke-virtual {v3}, Lorg/jsoup/select/k;->i()V

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-super {p0}, Lorg/jsoup/select/y;->i()V

    .line 25
    return-void
.end method

.method l(Lorg/jsoup/nodes/o;Lorg/jsoup/nodes/v;)Z
    .locals 3

    .prologue
    .line 1
    if-ne p2, p1, :cond_0

    .line 3
    goto :goto_1

    .line 4
    :cond_0
    iget-object v0, p0, Lorg/jsoup/select/y$c;->d:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x1

    .line 11
    sub-int/2addr v0, v1

    .line 12
    :goto_0
    if-ltz v0, :cond_3

    .line 14
    if-nez p2, :cond_1

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    iget-object v2, p0, Lorg/jsoup/select/y$c;->d:Ljava/util/ArrayList;

    .line 19
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lorg/jsoup/select/k;

    .line 25
    invoke-virtual {v2, p1, p2}, Lorg/jsoup/select/k;->h(Lorg/jsoup/nodes/o;Lorg/jsoup/nodes/v;)Z

    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_2

    .line 31
    :goto_1
    const/4 p1, 0x0

    .line 32
    return p1

    .line 33
    :cond_2
    invoke-virtual {p2}, Lorg/jsoup/nodes/v;->D0()Lorg/jsoup/nodes/v;

    .line 36
    move-result-object p2

    .line 37
    add-int/lit8 v0, v0, -0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    return v1
.end method

.method n(Lorg/jsoup/select/k;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/select/y$c;->d:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    iget v0, p0, Lorg/jsoup/select/y$c;->e:I

    .line 8
    invoke-virtual {p1}, Lorg/jsoup/select/k;->e()I

    .line 11
    move-result v1

    .line 12
    add-int/2addr v0, v1

    .line 13
    iput v0, p0, Lorg/jsoup/select/y$c;->e:I

    .line 15
    iget-boolean v0, p0, Lorg/jsoup/select/y;->b:Z

    .line 17
    invoke-virtual {p1}, Lorg/jsoup/select/k;->j()Z

    .line 20
    move-result p1

    .line 21
    or-int/2addr p1, v0

    .line 22
    iput-boolean p1, p0, Lorg/jsoup/select/y;->b:Z

    .line 24
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/jsoup/select/y$c;->d:Ljava/util/ArrayList;

    .line 3
    const-string v1, " > "

    .line 5
    invoke-static {v0, v1}, Lorg/jsoup/internal/w;->q(Ljava/util/Collection;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
