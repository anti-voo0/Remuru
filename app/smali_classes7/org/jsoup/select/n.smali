.class public Lorg/jsoup/select/n;
.super Ljava/lang/Object;
.source "NodeTraversor.java"


# static fields
.field static final synthetic a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Lorg/jsoup/select/m;Lorg/jsoup/nodes/v;)Lorg/jsoup/select/m$a;
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move-object v1, p1

    .line 3
    move v2, v0

    .line 4
    :goto_0
    if-eqz v1, :cond_b

    .line 6
    invoke-interface {p0, v1, v2}, Lorg/jsoup/select/m;->c(Lorg/jsoup/nodes/v;I)Lorg/jsoup/select/m$a;

    .line 9
    move-result-object v3

    .line 10
    sget-object v4, Lorg/jsoup/select/m$a;->STOP:Lorg/jsoup/select/m$a;

    .line 12
    if-ne v3, v4, :cond_0

    .line 14
    return-object v3

    .line 15
    :cond_0
    sget-object v4, Lorg/jsoup/select/m$a;->CONTINUE:Lorg/jsoup/select/m$a;

    .line 17
    if-ne v3, v4, :cond_1

    .line 19
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->x()I

    .line 22
    move-result v4

    .line 23
    if-lez v4, :cond_1

    .line 25
    invoke-virtual {v1, v0}, Lorg/jsoup/nodes/v;->w(I)Lorg/jsoup/nodes/v;

    .line 28
    move-result-object v1

    .line 29
    add-int/lit8 v2, v2, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    :goto_1
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->q0()Lorg/jsoup/nodes/v;

    .line 35
    move-result-object v4

    .line 36
    if-nez v4, :cond_6

    .line 38
    if-gtz v2, :cond_2

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    sget-object v4, Lorg/jsoup/select/m$a;->CONTINUE:Lorg/jsoup/select/m$a;

    .line 43
    if-eq v3, v4, :cond_3

    .line 45
    sget-object v5, Lorg/jsoup/select/m$a;->SKIP_CHILDREN:Lorg/jsoup/select/m$a;

    .line 47
    if-ne v3, v5, :cond_4

    .line 49
    :cond_3
    invoke-interface {p0, v1, v2}, Lorg/jsoup/select/m;->a(Lorg/jsoup/nodes/v;I)Lorg/jsoup/select/m$a;

    .line 52
    move-result-object v3

    .line 53
    sget-object v5, Lorg/jsoup/select/m$a;->STOP:Lorg/jsoup/select/m$a;

    .line 55
    if-ne v3, v5, :cond_4

    .line 57
    return-object v3

    .line 58
    :cond_4
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->I0()Lorg/jsoup/nodes/v;

    .line 61
    move-result-object v5

    .line 62
    add-int/lit8 v2, v2, -0x1

    .line 64
    sget-object v6, Lorg/jsoup/select/m$a;->REMOVE:Lorg/jsoup/select/m$a;

    .line 66
    if-ne v3, v6, :cond_5

    .line 68
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->M0()V

    .line 71
    :cond_5
    move-object v3, v4

    .line 72
    move-object v1, v5

    .line 73
    goto :goto_1

    .line 74
    :cond_6
    :goto_2
    sget-object v4, Lorg/jsoup/select/m$a;->CONTINUE:Lorg/jsoup/select/m$a;

    .line 76
    if-eq v3, v4, :cond_7

    .line 78
    sget-object v4, Lorg/jsoup/select/m$a;->SKIP_CHILDREN:Lorg/jsoup/select/m$a;

    .line 80
    if-ne v3, v4, :cond_8

    .line 82
    :cond_7
    invoke-interface {p0, v1, v2}, Lorg/jsoup/select/m;->a(Lorg/jsoup/nodes/v;I)Lorg/jsoup/select/m$a;

    .line 85
    move-result-object v3

    .line 86
    sget-object v4, Lorg/jsoup/select/m$a;->STOP:Lorg/jsoup/select/m$a;

    .line 88
    if-ne v3, v4, :cond_8

    .line 90
    return-object v3

    .line 91
    :cond_8
    if-ne v1, p1, :cond_9

    .line 93
    return-object v3

    .line 94
    :cond_9
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->q0()Lorg/jsoup/nodes/v;

    .line 97
    move-result-object v4

    .line 98
    sget-object v5, Lorg/jsoup/select/m$a;->REMOVE:Lorg/jsoup/select/m$a;

    .line 100
    if-ne v3, v5, :cond_a

    .line 102
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->M0()V

    .line 105
    :cond_a
    move-object v1, v4

    .line 106
    goto :goto_0

    .line 107
    :cond_b
    sget-object p0, Lorg/jsoup/select/m$a;->CONTINUE:Lorg/jsoup/select/m$a;

    .line 109
    return-object p0
.end method

.method public static b(Lorg/jsoup/select/m;Lorg/jsoup/select/h;)V
    .locals 4

    .prologue
    .line 1
    invoke-static {p0}, Lorg/jsoup/helper/k;->q(Ljava/lang/Object;)V

    .line 4
    invoke-static {p1}, Lorg/jsoup/helper/k;->q(Ljava/lang/Object;)V

    .line 7
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    :cond_0
    if-ge v1, v0, :cond_1

    .line 14
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v2

    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 20
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 22
    invoke-static {p0, v2}, Lorg/jsoup/select/n;->a(Lorg/jsoup/select/m;Lorg/jsoup/nodes/v;)Lorg/jsoup/select/m$a;

    .line 25
    move-result-object v2

    .line 26
    sget-object v3, Lorg/jsoup/select/m$a;->STOP:Lorg/jsoup/select/m$a;

    .line 28
    if-ne v2, v3, :cond_0

    .line 30
    :cond_1
    return-void
.end method

.method public static c(Lorg/jsoup/select/o;Lorg/jsoup/nodes/v;)V
    .locals 7

    .prologue
    .line 1
    invoke-static {p0}, Lorg/jsoup/helper/k;->q(Ljava/lang/Object;)V

    .line 4
    invoke-static {p1}, Lorg/jsoup/helper/k;->q(Ljava/lang/Object;)V

    .line 7
    const/4 v0, 0x0

    .line 8
    move-object v1, p1

    .line 9
    move v2, v0

    .line 10
    :goto_0
    if-eqz v1, :cond_8

    .line 12
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->I0()Lorg/jsoup/nodes/v;

    .line 15
    move-result-object v3

    .line 16
    if-eqz v3, :cond_0

    .line 18
    invoke-virtual {v3}, Lorg/jsoup/nodes/v;->x()I

    .line 21
    move-result v4

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    move v4, v0

    .line 24
    :goto_1
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->q0()Lorg/jsoup/nodes/v;

    .line 27
    move-result-object v5

    .line 28
    invoke-interface {p0, v1, v2}, Lorg/jsoup/select/o;->c(Lorg/jsoup/nodes/v;I)V

    .line 31
    if-eqz v3, :cond_3

    .line 33
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->h0()Z

    .line 36
    move-result v6

    .line 37
    if-nez v6, :cond_3

    .line 39
    invoke-virtual {v3}, Lorg/jsoup/nodes/v;->x()I

    .line 42
    move-result v6

    .line 43
    if-ne v4, v6, :cond_1

    .line 45
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->Y0()I

    .line 48
    move-result v1

    .line 49
    invoke-virtual {v3, v1}, Lorg/jsoup/nodes/v;->w(I)Lorg/jsoup/nodes/v;

    .line 52
    move-result-object v1

    .line 53
    goto :goto_2

    .line 54
    :cond_1
    if-nez v5, :cond_2

    .line 56
    add-int/lit8 v2, v2, -0x1

    .line 58
    move-object v1, v3

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    move-object v1, v5

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    :goto_2
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->x()I

    .line 65
    move-result v3

    .line 66
    if-lez v3, :cond_4

    .line 68
    invoke-virtual {v1, v0}, Lorg/jsoup/nodes/v;->w(I)Lorg/jsoup/nodes/v;

    .line 71
    move-result-object v1

    .line 72
    add-int/lit8 v2, v2, 0x1

    .line 74
    goto :goto_0

    .line 75
    :cond_4
    :goto_3
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->q0()Lorg/jsoup/nodes/v;

    .line 78
    move-result-object v3

    .line 79
    if-nez v3, :cond_6

    .line 81
    if-gtz v2, :cond_5

    .line 83
    goto :goto_4

    .line 84
    :cond_5
    invoke-interface {p0, v1, v2}, Lorg/jsoup/select/o;->a(Lorg/jsoup/nodes/v;I)V

    .line 87
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->I0()Lorg/jsoup/nodes/v;

    .line 90
    move-result-object v1

    .line 91
    add-int/lit8 v2, v2, -0x1

    .line 93
    goto :goto_3

    .line 94
    :cond_6
    :goto_4
    invoke-interface {p0, v1, v2}, Lorg/jsoup/select/o;->a(Lorg/jsoup/nodes/v;I)V

    .line 97
    if-ne v1, p1, :cond_7

    .line 99
    goto :goto_5

    .line 100
    :cond_7
    invoke-virtual {v1}, Lorg/jsoup/nodes/v;->q0()Lorg/jsoup/nodes/v;

    .line 103
    move-result-object v1

    .line 104
    goto :goto_0

    .line 105
    :cond_8
    :goto_5
    return-void
.end method

.method public static d(Lorg/jsoup/select/o;Lorg/jsoup/select/h;)V
    .locals 3

    .prologue
    .line 1
    invoke-static {p0}, Lorg/jsoup/helper/k;->q(Ljava/lang/Object;)V

    .line 4
    invoke-static {p1}, Lorg/jsoup/helper/k;->q(Ljava/lang/Object;)V

    .line 7
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-ge v1, v0, :cond_0

    .line 14
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v2

    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 20
    check-cast v2, Lorg/jsoup/nodes/o;

    .line 22
    invoke-static {p0, v2}, Lorg/jsoup/select/n;->c(Lorg/jsoup/select/o;Lorg/jsoup/nodes/v;)V

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method
