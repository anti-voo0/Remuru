.class public final Landroidx/datastore/preferences/e$b$a;
.super Landroidx/datastore/preferences/protobuf/i1$b;
.source "PreferencesProto.java"

# interfaces
.implements Landroidx/datastore/preferences/e$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/datastore/preferences/e$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/datastore/preferences/protobuf/i1$b<",
        "Landroidx/datastore/preferences/e$b;",
        "Landroidx/datastore/preferences/e$b$a;",
        ">;",
        "Landroidx/datastore/preferences/e$c;"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 1

    .prologue
    .line 2
    invoke-static {}, Landroidx/datastore/preferences/e$b;->B2()Landroidx/datastore/preferences/e$b;

    move-result-object v0

    invoke-direct {p0, v0}, Landroidx/datastore/preferences/protobuf/i1$b;-><init>(Landroidx/datastore/preferences/protobuf/i1;)V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/datastore/preferences/e$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/datastore/preferences/e$b$a;-><init>()V

    return-void
.end method


# virtual methods
.method public B(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$b;->b:Landroidx/datastore/preferences/protobuf/i1;

    .line 6
    check-cast v0, Landroidx/datastore/preferences/e$b;

    .line 8
    invoke-virtual {v0}, Landroidx/datastore/preferences/e$b;->W()Ljava/util/Map;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public S()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/datastore/preferences/e$f;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/datastore/preferences/e$b$a;->W()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public W()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/datastore/preferences/e$f;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$b;->b:Landroidx/datastore/preferences/protobuf/i1;

    .line 3
    check-cast v0, Landroidx/datastore/preferences/e$b;

    .line 5
    invoke-virtual {v0}, Landroidx/datastore/preferences/e$b;->W()Ljava/util/Map;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$b;->b:Landroidx/datastore/preferences/protobuf/i1;

    .line 3
    check-cast v0, Landroidx/datastore/preferences/e$b;

    .line 5
    invoke-virtual {v0}, Landroidx/datastore/preferences/e$b;->W()Ljava/util/Map;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public l1()Landroidx/datastore/preferences/e$b$a;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/i1$b;->S0()V

    .line 4
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$b;->b:Landroidx/datastore/preferences/protobuf/i1;

    .line 6
    check-cast v0, Landroidx/datastore/preferences/e$b;

    .line 8
    invoke-static {v0}, Landroidx/datastore/preferences/e$b;->C2(Landroidx/datastore/preferences/e$b;)Ljava/util/Map;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroidx/datastore/preferences/protobuf/c2;

    .line 14
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/c2;->clear()V

    .line 17
    return-object p0
.end method

.method public m1(Ljava/util/Map;)Landroidx/datastore/preferences/e$b$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/datastore/preferences/e$f;",
            ">;)",
            "Landroidx/datastore/preferences/e$b$a;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/i1$b;->S0()V

    .line 4
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$b;->b:Landroidx/datastore/preferences/protobuf/i1;

    .line 6
    check-cast v0, Landroidx/datastore/preferences/e$b;

    .line 8
    invoke-static {v0}, Landroidx/datastore/preferences/e$b;->C2(Landroidx/datastore/preferences/e$b;)Ljava/util/Map;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroidx/datastore/preferences/protobuf/c2;

    .line 14
    invoke-virtual {v0, p1}, Landroidx/datastore/preferences/protobuf/c2;->putAll(Ljava/util/Map;)V

    .line 17
    return-object p0
.end method

.method public o(Ljava/lang/String;Landroidx/datastore/preferences/e$f;)Landroidx/datastore/preferences/e$f;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$b;->b:Landroidx/datastore/preferences/protobuf/i1;

    .line 6
    check-cast v0, Landroidx/datastore/preferences/e$b;

    .line 8
    invoke-virtual {v0}, Landroidx/datastore/preferences/e$b;->W()Ljava/util/Map;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Landroidx/datastore/preferences/e$f;

    .line 24
    return-object p1

    .line 25
    :cond_0
    return-object p2
.end method

.method public o1(Ljava/lang/String;Landroidx/datastore/preferences/e$f;)Landroidx/datastore/preferences/e$b$a;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/i1$b;->S0()V

    .line 10
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$b;->b:Landroidx/datastore/preferences/protobuf/i1;

    .line 12
    check-cast v0, Landroidx/datastore/preferences/e$b;

    .line 14
    invoke-static {v0}, Landroidx/datastore/preferences/e$b;->C2(Landroidx/datastore/preferences/e$b;)Ljava/util/Map;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Landroidx/datastore/preferences/protobuf/c2;

    .line 20
    invoke-virtual {v0, p1, p2}, Landroidx/datastore/preferences/protobuf/c2;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    return-object p0
.end method

.method public s1(Ljava/lang/String;)Landroidx/datastore/preferences/e$b$a;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/i1$b;->S0()V

    .line 7
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$b;->b:Landroidx/datastore/preferences/protobuf/i1;

    .line 9
    check-cast v0, Landroidx/datastore/preferences/e$b;

    .line 11
    invoke-static {v0}, Landroidx/datastore/preferences/e$b;->C2(Landroidx/datastore/preferences/e$b;)Ljava/util/Map;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/datastore/preferences/protobuf/c2;

    .line 17
    invoke-virtual {v0, p1}, Landroidx/datastore/preferences/protobuf/c2;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    return-object p0
.end method

.method public u(Ljava/lang/String;)Landroidx/datastore/preferences/e$f;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$b;->b:Landroidx/datastore/preferences/protobuf/i1;

    .line 6
    check-cast v0, Landroidx/datastore/preferences/e$b;

    .line 8
    invoke-virtual {v0}, Landroidx/datastore/preferences/e$b;->W()Ljava/util/Map;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Landroidx/datastore/preferences/e$f;

    .line 24
    return-object p1

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 27
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 30
    throw p1
.end method
