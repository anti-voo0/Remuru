.class Landroidx/datastore/preferences/protobuf/p1$j$c;
.super Ljava/lang/Object;
.source "Internal.java"

# interfaces
.implements Ljava/util/Map$Entry;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/datastore/preferences/protobuf/p1$j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field private final a:Ljava/util/Map$Entry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map$Entry<",
            "TK;TRealValue;>;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/datastore/preferences/protobuf/p1$j;


# direct methods
.method public constructor <init>(Landroidx/datastore/preferences/protobuf/p1$j;Ljava/util/Map$Entry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "TK;TRealValue;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/datastore/preferences/protobuf/p1$j$c;->b:Landroidx/datastore/preferences/protobuf/p1$j;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p0, Landroidx/datastore/preferences/protobuf/p1$j$c;->a:Ljava/util/Map$Entry;

    .line 8
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    if-ne p1, p0, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Ljava/util/Map$Entry;

    .line 6
    if-nez v0, :cond_1

    .line 8
    goto :goto_1

    .line 9
    :cond_1
    check-cast p1, Ljava/util/Map$Entry;

    .line 11
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/p1$j$c;->getKey()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_2

    .line 25
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/p1$j$c;->getValue()Ljava/lang/Object;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/p1$j$c;->getValue()Ljava/lang/Object;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 39
    :goto_0
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_2
    :goto_1
    const/4 p1, 0x0

    .line 42
    return p1
.end method

.method public getKey()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TK;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/p1$j$c;->a:Ljava/util/Map$Entry;

    .line 3
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getValue()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/p1$j$c;->b:Landroidx/datastore/preferences/protobuf/p1$j;

    .line 3
    invoke-static {v0}, Landroidx/datastore/preferences/protobuf/p1$j;->a(Landroidx/datastore/preferences/protobuf/p1$j;)Landroidx/datastore/preferences/protobuf/p1$j$b;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/p1$j$c;->a:Ljava/util/Map$Entry;

    .line 9
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Landroidx/datastore/preferences/protobuf/p1$j$b;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/p1$j$c;->a:Ljava/util/Map$Entry;

    .line 3
    invoke-interface {v0}, Ljava/util/Map$Entry;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public setValue(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)TV;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/p1$j$c;->a:Ljava/util/Map$Entry;

    .line 3
    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/p1$j$c;->b:Landroidx/datastore/preferences/protobuf/p1$j;

    .line 5
    invoke-static {v1}, Landroidx/datastore/preferences/protobuf/p1$j;->a(Landroidx/datastore/preferences/protobuf/p1$j;)Landroidx/datastore/preferences/protobuf/p1$j$b;

    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1, p1}, Landroidx/datastore/preferences/protobuf/p1$j$b;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    invoke-interface {v0, p1}, Ljava/util/Map$Entry;->setValue(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    if-nez p1, :cond_0

    .line 19
    const/4 p1, 0x0

    .line 20
    return-object p1

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/p1$j$c;->b:Landroidx/datastore/preferences/protobuf/p1$j;

    .line 23
    invoke-static {v0}, Landroidx/datastore/preferences/protobuf/p1$j;->a(Landroidx/datastore/preferences/protobuf/p1$j;)Landroidx/datastore/preferences/protobuf/p1$j$b;

    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0, p1}, Landroidx/datastore/preferences/protobuf/p1$j$b;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method
