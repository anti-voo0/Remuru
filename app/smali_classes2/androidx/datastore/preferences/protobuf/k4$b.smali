.class public final Landroidx/datastore/preferences/protobuf/k4$b;
.super Landroidx/datastore/preferences/protobuf/i1$b;
.source "UInt64Value.java"

# interfaces
.implements Landroidx/datastore/preferences/protobuf/l4;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/datastore/preferences/protobuf/k4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/datastore/preferences/protobuf/i1$b<",
        "Landroidx/datastore/preferences/protobuf/k4;",
        "Landroidx/datastore/preferences/protobuf/k4$b;",
        ">;",
        "Landroidx/datastore/preferences/protobuf/l4;"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 1

    .prologue
    .line 2
    invoke-static {}, Landroidx/datastore/preferences/protobuf/k4;->B2()Landroidx/datastore/preferences/protobuf/k4;

    move-result-object v0

    invoke-direct {p0, v0}, Landroidx/datastore/preferences/protobuf/i1$b;-><init>(Landroidx/datastore/preferences/protobuf/i1;)V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/datastore/preferences/protobuf/k4$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/datastore/preferences/protobuf/k4$b;-><init>()V

    return-void
.end method


# virtual methods
.method public getValue()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$b;->b:Landroidx/datastore/preferences/protobuf/i1;

    .line 3
    check-cast v0, Landroidx/datastore/preferences/protobuf/k4;

    .line 5
    invoke-virtual {v0}, Landroidx/datastore/preferences/protobuf/k4;->getValue()J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public l1()Landroidx/datastore/preferences/protobuf/k4$b;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/i1$b;->S0()V

    .line 4
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$b;->b:Landroidx/datastore/preferences/protobuf/i1;

    .line 6
    check-cast v0, Landroidx/datastore/preferences/protobuf/k4;

    .line 8
    invoke-static {v0}, Landroidx/datastore/preferences/protobuf/k4;->D2(Landroidx/datastore/preferences/protobuf/k4;)V

    .line 11
    return-object p0
.end method

.method public m1(J)Landroidx/datastore/preferences/protobuf/k4$b;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/datastore/preferences/protobuf/i1$b;->S0()V

    .line 4
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/i1$b;->b:Landroidx/datastore/preferences/protobuf/i1;

    .line 6
    check-cast v0, Landroidx/datastore/preferences/protobuf/k4;

    .line 8
    invoke-static {v0, p1, p2}, Landroidx/datastore/preferences/protobuf/k4;->C2(Landroidx/datastore/preferences/protobuf/k4;J)V

    .line 11
    return-object p0
.end method
