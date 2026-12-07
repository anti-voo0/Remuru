.class final Landroidx/datastore/preferences/protobuf/w1$b;
.super Landroidx/datastore/preferences/protobuf/w1;
.source "ListFieldSchema.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/datastore/preferences/protobuf/w1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# static fields
.field private static final c:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 3
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Landroidx/datastore/preferences/protobuf/w1$b;->c:Ljava/lang/Class;

    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method constructor <init>(Landroidx/datastore/preferences/protobuf/w1$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static f(Ljava/lang/Object;J)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "J)",
            "Ljava/util/List<",
            "TE;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/util/List;

    .line 7
    return-object p0
.end method

.method private static g(Ljava/lang/Object;JI)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<",
            "L:Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "JI)",
            "Ljava/util/List<",
            "T",
            "L;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/util/List;

    .line 7
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_2

    .line 13
    instance-of v1, v0, Landroidx/datastore/preferences/protobuf/v1;

    .line 15
    if-eqz v1, :cond_0

    .line 17
    new-instance v0, Landroidx/datastore/preferences/protobuf/u1;

    .line 19
    invoke-direct {v0, p3}, Landroidx/datastore/preferences/protobuf/u1;-><init>(I)V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    instance-of v1, v0, Landroidx/datastore/preferences/protobuf/e3;

    .line 25
    if-eqz v1, :cond_1

    .line 27
    instance-of v1, v0, Landroidx/datastore/preferences/protobuf/p1$k;

    .line 29
    if-eqz v1, :cond_1

    .line 31
    check-cast v0, Landroidx/datastore/preferences/protobuf/p1$k;

    .line 33
    invoke-interface {v0, p3}, Landroidx/datastore/preferences/protobuf/p1$k;->a(I)Landroidx/datastore/preferences/protobuf/p1$k;

    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 40
    invoke-direct {v0, p3}, Ljava/util/ArrayList;-><init>(I)V

    .line 43
    :goto_0
    invoke-static {p0, p1, p2, v0}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 46
    return-object v0

    .line 47
    :cond_2
    sget-object v1, Landroidx/datastore/preferences/protobuf/w1$b;->c:Ljava/lang/Class;

    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_3

    .line 59
    new-instance v1, Ljava/util/ArrayList;

    .line 61
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 64
    move-result v2

    .line 65
    add-int/2addr v2, p3

    .line 66
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 69
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 72
    invoke-static {p0, p1, p2, v1}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 75
    return-object v1

    .line 76
    :cond_3
    instance-of v1, v0, Landroidx/datastore/preferences/protobuf/p4;

    .line 78
    if-eqz v1, :cond_4

    .line 80
    new-instance v1, Landroidx/datastore/preferences/protobuf/u1;

    .line 82
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 85
    move-result v2

    .line 86
    add-int/2addr v2, p3

    .line 87
    invoke-direct {v1, v2}, Landroidx/datastore/preferences/protobuf/u1;-><init>(I)V

    .line 90
    check-cast v0, Landroidx/datastore/preferences/protobuf/p4;

    .line 92
    invoke-virtual {v1, v0}, Landroidx/datastore/preferences/protobuf/u1;->addAll(Ljava/util/Collection;)Z

    .line 95
    invoke-static {p0, p1, p2, v1}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 98
    return-object v1

    .line 99
    :cond_4
    instance-of v1, v0, Landroidx/datastore/preferences/protobuf/e3;

    .line 101
    if-eqz v1, :cond_5

    .line 103
    instance-of v1, v0, Landroidx/datastore/preferences/protobuf/p1$k;

    .line 105
    if-eqz v1, :cond_5

    .line 107
    move-object v1, v0

    .line 108
    check-cast v1, Landroidx/datastore/preferences/protobuf/p1$k;

    .line 110
    invoke-interface {v1}, Landroidx/datastore/preferences/protobuf/p1$k;->b0()Z

    .line 113
    move-result v2

    .line 114
    if-nez v2, :cond_5

    .line 116
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 119
    move-result v0

    .line 120
    add-int/2addr v0, p3

    .line 121
    invoke-interface {v1, v0}, Landroidx/datastore/preferences/protobuf/p1$k;->a(I)Landroidx/datastore/preferences/protobuf/p1$k;

    .line 124
    move-result-object p3

    .line 125
    invoke-static {p0, p1, p2, p3}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 128
    return-object p3

    .line 129
    :cond_5
    return-object v0
.end method


# virtual methods
.method c(Ljava/lang/Object;J)V
    .locals 3

    .prologue
    .line 1
    invoke-static {p1, p2, p3}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/util/List;

    .line 7
    instance-of v1, v0, Landroidx/datastore/preferences/protobuf/v1;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    check-cast v0, Landroidx/datastore/preferences/protobuf/v1;

    .line 13
    invoke-interface {v0}, Landroidx/datastore/preferences/protobuf/v1;->N()Landroidx/datastore/preferences/protobuf/v1;

    .line 16
    move-result-object v0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    sget-object v1, Landroidx/datastore/preferences/protobuf/w1$b;->c:Ljava/lang/Class;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    instance-of v1, v0, Landroidx/datastore/preferences/protobuf/e3;

    .line 33
    if-eqz v1, :cond_3

    .line 35
    instance-of v1, v0, Landroidx/datastore/preferences/protobuf/p1$k;

    .line 37
    if-eqz v1, :cond_3

    .line 39
    check-cast v0, Landroidx/datastore/preferences/protobuf/p1$k;

    .line 41
    invoke-interface {v0}, Landroidx/datastore/preferences/protobuf/p1$k;->b0()Z

    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 47
    invoke-interface {v0}, Landroidx/datastore/preferences/protobuf/p1$k;->R()V

    .line 50
    :cond_2
    :goto_0
    return-void

    .line 51
    :cond_3
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 54
    move-result-object v0

    .line 55
    :goto_1
    invoke-static {p1, p2, p3, v0}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 58
    return-void
.end method

.method d(Ljava/lang/Object;Ljava/lang/Object;J)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "J)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2, p3, p4}, Landroidx/datastore/preferences/protobuf/q4;->O(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 4
    move-result-object p2

    .line 5
    check-cast p2, Ljava/util/List;

    .line 7
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 10
    move-result v0

    .line 11
    invoke-static {p1, p3, p4, v0}, Landroidx/datastore/preferences/protobuf/w1$b;->g(Ljava/lang/Object;JI)Ljava/util/List;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    move-result v1

    .line 19
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 22
    move-result v2

    .line 23
    if-lez v1, :cond_0

    .line 25
    if-lez v2, :cond_0

    .line 27
    invoke-interface {v0, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 30
    :cond_0
    if-lez v1, :cond_1

    .line 32
    move-object p2, v0

    .line 33
    :cond_1
    invoke-static {p1, p3, p4, p2}, Landroidx/datastore/preferences/protobuf/q4;->q0(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 36
    return-void
.end method

.method e(Ljava/lang/Object;J)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<",
            "L:Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "J)",
            "Ljava/util/List<",
            "T",
            "L;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    invoke-static {p1, p2, p3, v0}, Landroidx/datastore/preferences/protobuf/w1$b;->g(Ljava/lang/Object;JI)Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
